#version 330

// Ring segment with round caps (progress rings, spinners, timers).
// vHalf = (ring radius, half thickness); vRaw = (mid angle, half sweep) in milliradians.
// Angles: 0 = up, clockwise.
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

void main() {
    float ra = vHalf.x;
    float rb = vHalf.y;
    float mid = float(vRaw.x) / 1000.0;
    float half_ = float(vRaw.y) / 1000.0;
    vec2 u = vec2(sin(mid), -cos(mid));
    vec2 v = vec2(cos(mid), sin(mid));
    vec2 q = vec2(abs(dot(vLocal, v)), dot(vLocal, u));
    vec2 sc = vec2(sin(half_), cos(half_));
    float d = ((sc.y * q.x > sc.x * q.y) ? length(q - sc * ra) : abs(length(q) - ra)) - rb;
    float px = max(length(vec2(dFdx(vLocal.x), dFdy(vLocal.x))), 1e-5);
    float alpha = clamp(0.5 - d / px, 0.0, 1.0);
    vec4 color = vec4(vColor.rgb, vColor.a * alpha);
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
