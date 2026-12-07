#version 330

// Texture clipped to a rounded rectangle (avatars, previews, banners).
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
flat in float vTopRadius;

out vec4 fragColor;

// top corners use rt, bottom corners rb (screen y points down)
float sdRoundBox(vec2 p, vec2 b, float rt, float rb) {
    float r = min(p.y < 0.0 ? rt : rb, min(b.x, b.y));
    vec2 q = abs(p) - b + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    float d = sdRoundBox(vLocal, vShape.xy, vTopRadius, vShape.z);
    float px = max(length(vec2(dFdx(vLocal.x), dFdy(vLocal.x))), 1e-5);
    float mask = clamp(0.5 - d / px, 0.0, 1.0);
    vec4 color = texture(Sampler0, vTex) * vColor;
    color.a *= mask;
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
