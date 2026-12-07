#version 330

// Motion blur: the accumulated history, tinted, at the frame's retention (ColorModulator.a).
// The history's own alpha is ignored, so the blend never depends on the render target's alpha.
layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};

uniform sampler2D InSampler;

in vec2 texCoord;

out vec4 fragColor;

void main() {
    fragColor = vec4(texture(InSampler, texCoord).rgb * ColorModulator.rgb, ColorModulator.a);
}
