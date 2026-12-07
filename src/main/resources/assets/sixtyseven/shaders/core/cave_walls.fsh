#version 330
#moj_import <minecraft:projection.glsl>

// Cave walls, only where they lie behind something the game drew: a wall you can see straight away
// (the cave you're standing in, a cave you look into) stays as it is, the rest lights up through the
// rock. Where the game drew nothing (sky, chunks it hasn't loaded or hides) the walls show as well.
uniform sampler2D SceneDepth;

in vec4 vertexColor;

out vec4 fragColor;

// distance from the camera along the view axis, from a depth buffer value
float viewDistance(float depth) {
    return ProjMat[3][2] / (depth * 2.0 - 1.0 + ProjMat[2][2]);
}

void main() {
    if (vertexColor.a <= 0.0) {
        discard;
    }
    float scene = texelFetch(SceneDepth, ivec2(gl_FragCoord.xy), 0).r;
    if (scene < 1.0) {
        float wall = abs(viewDistance(gl_FragCoord.z));
        float drawn = abs(viewDistance(scene));
        // the depth buffer gets coarse far away; a hidden wall has at least a block of rock in front of it
        if (drawn > wall - (0.03 + wall * 0.0015)) {
            discard;
        }
    }
    fragColor = vertexColor;
}
