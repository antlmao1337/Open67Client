#version 330

// Soft shadow / glow: a rounded box convolved with a gaussian (erf falloff on the SDF).
// vFeather carries sigma.
layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

in vec4 vColor;
in vec2 vLocal;
flat in vec2 vHalf;
flat in vec4 vRadii;
flat in ivec2 vRaw;
flat in float vFeather;
flat in float vStroke;

out vec4 fragColor;

float sdRoundBox(vec2 p, vec2 b, vec4 radii) {
    float r = p.x > 0.0 ? (p.y > 0.0 ? radii.z : radii.y) : (p.y > 0.0 ? radii.w : radii.x);
    r = min(r, min(b.x, b.y));
    vec2 q = abs(p) - b + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

// erf approximation, max error ~5e-4
float erfApprox(float x) {
    float s = sign(x);
    float a = abs(x);
    float t = 1.0 + (0.278393 + (0.230389 + 0.078108 * (a * a)) * a) * a;
    t *= t;
    return s - s / (t * t);
}

void main() {
    float sigma = max(vFeather, 0.25);
    float d = sdRoundBox(vLocal, vHalf, vRadii);
    float alpha = 0.5 - 0.5 * erfApprox(d / (sigma * 1.41421356));
    // ordered dither keeps large soft gradients free of banding
    float n = fract(52.9829189 * fract(dot(gl_FragCoord.xy, vec2(0.06711056, 0.00583715))));
    alpha += (n - 0.5) / 255.0;
    vec4 color = vec4(vColor.rgb, vColor.a * clamp(alpha, 0.0, 1.0));
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
