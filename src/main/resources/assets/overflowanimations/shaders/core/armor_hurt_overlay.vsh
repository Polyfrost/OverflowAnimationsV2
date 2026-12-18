#version 330
//? if >=26.3 {
#extension GL_ARB_separate_shader_objects : require
//?}

//? if >=26.1 <26.3 {
//#moj_import <minecraft:sample_lightmap.glsl>
//?} elif >=26.3 {
#include <minecraft:sample_lightmap.glsl>
//?}

//? if <26.3 {
//#moj_import <minecraft:fog.glsl>
//#moj_import <minecraft:dynamictransforms.glsl>
//#moj_import <minecraft:projection.glsl>
//?} else {
#include <minecraft:fog.glsl>
#include <minecraft:dynamictransforms.glsl>
#include <minecraft:projection.glsl>
//?}

uniform sampler2D Sampler1;
uniform sampler2D Sampler2;

//? if <26.3 {
//in vec3 Position;
//in ivec2 UV1;
//in ivec2 UV2;
//?} else {
layout(location = 0) in vec3 Position;
layout(location = 1) in ivec2 UV1;
layout(location = 2) in ivec2 UV2;
//?}

//? if <26.3 {
//out float sphericalVertexDistance;
//out float cylindricalVertexDistance;
//out vec4 overlayColor;
//out vec4 lightMapColor;
//?} else {
layout(location = 0) out float sphericalVertexDistance;
layout(location = 1) out float cylindricalVertexDistance;
layout(location = 2) out vec4 overlayColor;
layout(location = 3) out vec4 lightMapColor;
//?}

void main() {
    gl_Position = ProjMat * ModelViewMat * vec4(Position, 1.0);
    sphericalVertexDistance = fog_spherical_distance(Position);
    cylindricalVertexDistance = fog_cylindrical_distance(Position);
    overlayColor = texelFetch(Sampler1, UV1, 0);
//? if <26.1 {
//    lightMapColor = texelFetch(Sampler2, UV2 / 16, 0);
//?} else {
    lightMapColor = sample_lightmap(Sampler2, UV2);
//?}
}