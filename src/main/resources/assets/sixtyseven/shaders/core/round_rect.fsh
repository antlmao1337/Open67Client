#version 330

// Rounded rectangle (independent corner radii): fill or inner stroke, analytically anti-aliased.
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

// radii = (top-left, top-right, bottom-right, bottom-left); screen y points down
float sdRoundBox(vec2 p, vec2 b, vec4 radii) {
    float r = p.x > 0.0 ? (p.y > 0.0 ? radii.z : radii.y) : (p.y > 0.0 ? radii.w : radii.x);
    r = min(r, min(b.x, b.y));
    vec2 q = abs(p) - b + r;
    return length(max(q, 0.0)) + min(max(q.x, q.y), 0.0) - r;
}

void main() {
    float d = sdRoundBox(vLocal, vHalf, vRadii);
    if (vStroke > 0.0) {
        d = abs(d + vStroke * 0.5) - vStroke * 0.5;
    }
    // one screen pixel expressed in shape units
    float px = max(length(vec2(dFdx(vLocal.x), dFdy(vLocal.x))), 1e-5);
    float feather = max(px, vFeather);
    float alpha = clamp(0.5 - d / feather, 0.0, 1.0);
    vec4 color = vec4(vColor.rgb, vColor.a * alpha);
    if (color.a <= 0.0) {
        discard;
    }
    fragColor = color * ColorModulator;
}
