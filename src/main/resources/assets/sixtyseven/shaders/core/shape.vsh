#version 330

// 67client shape vertex shader.
// Every shape is one quad; the fragment shaders evaluate a signed distance field in the
// shape's own local space, so edges stay anti-aliased at any scale or position.
//   UV0        position relative to the shape centre (shape units)
//   UV1        half extents * 8
//   UV2        packed corner radii (tl | tr << 8, br | bl << 8) or raw shader parameters
//   LineWidth  stroke width (0 = filled)
//   Position.z feather / blur sigma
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
out vec2 vLocal;
flat out vec2 vHalf;
flat out vec4 vRadii;
flat out ivec2 vRaw;
flat out float vFeather;
flat out float vStroke;

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position.xy, 0.0, 1.0);
    vColor = Color;
    vLocal = UV0;
    vHalf = vec2(UV1) / 8.0;
    vRadii = vec4(float(UV2.x & 255), float((UV2.x >> 8) & 255), float(UV2.y & 255), float((UV2.y >> 8) & 255));
    vRaw = UV2;
    vFeather = Position.z;
    vStroke = LineWidth;
}
