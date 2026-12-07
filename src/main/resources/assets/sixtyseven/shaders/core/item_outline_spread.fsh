#version 330

// Item Outliner, pass 1 of 2 (see ItemOutline.java).
// R: horizontal distance to the nearest visible item pixel, as a fraction of reach + 1 (1 = none in reach).
// G: this pixel's own visible coverage.
// Visible means the item's depth in the mask is not behind the frame's depth: where the arm is in front of
// the item, the item does not count, so no line is drawn over the arm.

uniform sampler2D MaskSampler;
uniform sampler2D MaskDepthSampler;
uniform sampler2D SceneDepthSampler;

layout(std140) uniform OutlineConfig {
    vec4 FirstColor;   // rgb, a = opacity
    vec4 SecondColor;  // rgb, a = fill
    vec4 Shape;        // x = line width px, y = glow size px, z = glow strength, w = reach px
    vec4 Motion;       // x = time s, y = style, z = shimmer, w = pixel scale
};

out vec4 fragColor;

ivec2 size;

float visible(ivec2 p) {
    if (p.x < 0 || p.x >= size.x) {
        return 0.0;
    }
    float a = texelFetch(MaskSampler, p, 0).a;
    if (a <= 0.0) {
        return 0.0;
    }
    float item = texelFetch(MaskDepthSampler, p, 0).r;
    float scene = texelFetch(SceneDepthSampler, p, 0).r;
    return item <= scene + 0.00002 ? a : 0.0;
}

void main() {
    size = textureSize(MaskSampler, 0);
    ivec2 p = ivec2(gl_FragCoord.xy);
    int reach = int(Shape.w + 0.5);
    float own = visible(p);
    int best = reach + 1;
    if (own >= 0.5) {
        best = 0;
    } else {
        for (int k = 1; k <= reach; k++) {
            if (visible(p + ivec2(k, 0)) >= 0.5 || visible(p - ivec2(k, 0)) >= 0.5) {
                best = k;
                break;
            }
        }
    }
    fragColor = vec4(float(best) / float(reach + 1), own, 0.0, 1.0);
}
