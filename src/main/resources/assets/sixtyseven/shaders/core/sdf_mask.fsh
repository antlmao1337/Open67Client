#version 330

// Signed-distance-field mask (the 67 logo). Alpha 0.5 = edge, > 0.5 = inside.
// LineWidth > 0 turns it into a soft glow of that width (in SDF units, 0..0.5).
layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D Sampler0;

in vec4 vColor;
in vec2 vTex;
in vec2 vLocal;
flat in vec3 vShape;

out vec4 fragColor;

void main() {
    float sd = texture(Sampler0, vTex).a;
    float glow = vShape.z;
    float alpha;
    if (glow > 0.0) {
        float t = clamp((sd - (0.5 - glow)) / glow, 0.0, 1.0);
        alpha = t * t * (3.0 - 2.0 * t);
    } else {
        float w = max(fwidth(sd), 1e-4) * 0.7;
        alpha = smoothstep(0.5 - w, 0.5 + w, sd);
    }
    vec4 color = vec4(vColor.rgb, vColor.a * alpha);
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
