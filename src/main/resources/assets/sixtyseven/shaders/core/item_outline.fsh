#version 330

// Item Outliner, pass 2 of 2 (see ItemOutline.java): the vertical half of an exact distance transform over
// pass 1, then the line, its glow and the optional fill, blended over the frame.

uniform sampler2D SpreadSampler;

layout(std140) uniform OutlineConfig {
    vec4 FirstColor;   // rgb, a = opacity
    vec4 SecondColor;  // rgb, a = fill
    vec4 Shape;        // x = line width px, y = glow size px, z = glow strength, w = reach px
    vec4 Motion;       // x = time s, y = style, z = shimmer, w = pixel scale
};

out vec4 fragColor;

vec3 hsv(float h, float s, float v) {
    vec3 k = abs(fract(vec3(h) + vec3(1.0, 2.0 / 3.0, 1.0 / 3.0)) * 6.0 - 3.0);
    return v * mix(vec3(1.0), clamp(k - 1.0, 0.0, 1.0), s);
}

void main() {
    ivec2 size = textureSize(SpreadSampler, 0);
    ivec2 p = ivec2(gl_FragCoord.xy);
    int reach = int(Shape.w + 0.5);
    float norm = float(reach + 1);

    vec4 here = texelFetch(SpreadSampler, p, 0);
    float own = here.g;
    // squared distance between pixel centres to the nearest visible item pixel
    float best = 1.0e9;
    float dx = floor(here.r * norm + 0.5);
    if (dx <= float(reach)) {
        best = dx * dx;
    }
    for (int j = 1; j <= reach; j++) {
        float jj = float(j * j);
        if (jj >= best) {
            break;
        }
        for (int s = -1; s <= 1; s += 2) {
            int y = p.y + s * j;
            if (y < 0 || y >= size.y) {
                continue;
            }
            float d = floor(texelFetch(SpreadSampler, ivec2(p.x, y), 0).r * norm + 0.5);
            if (d <= float(reach)) {
                best = min(best, d * d + jj);
            }
        }
    }
    if (best > 1.0e8) {
        discard;
    }

    // colour: one colour, two flowing colours or a soft rainbow, all drifting slowly over the screen
    float u = (float(p.x) * 0.55 + float(p.y)) / float(size.y);
    vec3 colour = FirstColor.rgb;
    if (Motion.y > 1.5) {
        colour = hsv(fract(u * 0.6 - Motion.x * 0.12), 0.62, 1.0);
    } else if (Motion.y > 0.5) {
        float t = 0.5 + 0.5 * sin(6.2831853 * (u * 0.8 - Motion.x * 0.25));
        colour = mix(FirstColor.rgb, SecondColor.rgb, t);
    }

    // shimmer: a narrow band of light crossing the screen diagonally every few seconds
    float band = 0.0;
    if (Motion.z > 0.5) {
        float across = (float(p.x) + float(p.y) * 0.6) / float(size.y);
        float span = float(size.x) / float(size.y) + 1.2;
        float centre = -0.3 + fract(Motion.x / 3.5) * (span + 0.6);
        float off = (across - centre) / 0.07;
        band = exp(-off * off);
    }

    float alpha;
    if (own >= 0.5) {
        // inside the item: only the fill tint
        alpha = SecondColor.a * own * (1.0 + band);
        if (alpha <= 0.0) {
            discard;
        }
    } else {
        // distance to the item's edge (half a pixel from the nearest pixel centre)
        float edge = sqrt(best) - 0.5;
        float line = 1.0 - smoothstep(Shape.x - 0.5, Shape.x + 0.5, edge);
        float glow = 0.0;
        if (Shape.y > 0.0) {
            // bloom-like: full near the line, a soft gaussian tail that is gone by the glow size
            float t = clamp((edge - Shape.x) / Shape.y, 0.0, 1.0);
            glow = Shape.z * 0.85 * exp(-2.5 * t * t) * (1.0 - smoothstep(0.55, 1.0, t)) * (1.0 + band * 0.8);
        }
        alpha = line + glow * (1.0 - line);
    }
    colour = mix(colour, vec3(1.0), band * 0.7);
    fragColor = vec4(colour, clamp(alpha, 0.0, 1.0) * FirstColor.a);
}
