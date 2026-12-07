#version 330

// Textured shape: UV0 = texture coordinates, UV1 = local position (1/8 units),
// UV2 = half extents (1/8 units), LineWidth = corner radius,
// Position.z = radius of the two top corners when > 0 (banners: rounded top, square bottom).
layout(std140) uniform DynamicTransforms {
    mat4 ModelViewMat;
    vec4 ColorModulator;
    vec3 ModelOffset;
    mat4 TextureMat;
};
layout(std140) uniform Projection {
    mat4 ProjMat;
};

in vec3 Position;
in vec4 Color;
in vec2 UV0;
in ivec2 UV1;
in ivec2 UV2;
in float LineWidth;

out vec4 vColor;
out vec2 vTex;
out vec2 vLocal;
flat out vec3 vShape;
flat out float vTopRadius;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position.xy, 0.0, 1.0);
    vColor = Color;
    vTex = UV0;
    vLocal = vec2(UV1) / 8.0;
    vShape = vec3(vec2(UV2) / 8.0, LineWidth);
    vTopRadius = Position.z > 0.0 ? Position.z : LineWidth;
}
