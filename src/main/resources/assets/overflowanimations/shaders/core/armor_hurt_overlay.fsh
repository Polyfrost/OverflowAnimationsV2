#version 330
//? if >=26.3 {
#extension GL_ARB_separate_shader_objects : require
//?}

//? if <26.3 {
//#moj_import <minecraft:fog.glsl>
//?} else {
#include <minecraft:fog.glsl>
//?}

//? if <26.3 {
//in float sphericalVertexDistance;
//in float cylindricalVertexDistance;
//in vec4 overlayColor;
//in vec4 lightMapColor;
//?} else {
layout(location = 0) in float sphericalVertexDistance;
layout(location = 1) in float cylindricalVertexDistance;
layout(location = 2) in vec4 overlayColor;
layout(location = 3) in vec4 lightMapColor;
//?}

//? if <26.3 {
//out vec4 fragColor;
//?} else {
layout(location = 0) out vec4 fragColor;
//?}

void main() {
    if (overlayColor.a >= 1.0) {
        discard;
    }
    vec4 color = vec4(overlayColor.rgb * lightMapColor.rgb, 1.0 - overlayColor.a);
    fragColor = apply_fog(color, sphericalVertexDistance, cylindricalVertexDistance, FogEnvironmentalStart, FogEnvironmentalEnd, FogRenderDistanceStart, FogRenderDistanceEnd, FogColor);
}