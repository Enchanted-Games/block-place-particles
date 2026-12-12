package games.enchanted.eg_particle_interactions.common.particle.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import games.enchanted.eg_particle_interactions.common.ParticleInteractionsMod;
import games.enchanted.eg_particle_interactions.common.particle.render.vertex.PIVertexFormats;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.variant.ParticleRenderPipelineVariant;
import net.minecraft.resources.Identifier;

import com.mojang.renderpearl.api.pipeline.*;
import org.jspecify.annotations.NonNull;

public class PIRenderPipelines {
    private static final Identifier MASK_PARTICLE_SHADER = ParticleInteractionsMod.id("core/mask_particle");
    public static final String MASK_SAMPLER_SEMANTIC_NAME = "MaskSampler";

    public static final ParticleRenderPipelineVariant BACKFACE_CUTOUT_PARTICLE_VARIANT = new ParticleRenderPipelineVariant(
        "eg_particle_interactions_backface_cutout",
        ColorTargetState.DEFAULT,
        DepthStencilState.DEFAULT,
        false,
        false
    );

    public static final ParticleRenderPipelineVariant BACKFACE_TRANSLUCENT_PARTICLE_VARIANT = new ParticleRenderPipelineVariant(
        "eg_particle_interactions_backface_translucent",
        new ColorTargetState(BlendFunction.TRANSLUCENT),
        DepthStencilState.DEFAULT,
        true,
        false
    );

    public static RenderPipeline maskParticle(RenderPipelines.@NonNull ParticleParameters params) {
        return RenderPipelines.dynamicPipeline(
            params,
            "eg_particle_interactions_mask_particle",
            parameters -> {
                RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
                    .withVertexShader(MASK_PARTICLE_SHADER)
                    .withFragmentShader(MASK_PARTICLE_SHADER)
                    .withBindGroupLayout(BindGroupLayouts.SAMPLER0)
                    .withVertexBinding(0, PIVertexFormats.MASK_PARTICLE_VERTEX_FORMAT)
                    .withBindGroupLayout(BindGroupLayout.builder().withUniform(MASK_SAMPLER_SEMANTIC_NAME, UniformType.COMBINED_IMAGE_SAMPLER).build())
                    .withPrimitiveTopology(PrimitiveTopology.QUADS)
                    .withCull(parameters.variant().cull());
                return RenderPipelines.finishDynamicPipeline(
                    builder,
                    //? if neoforge {
                    /*ParticleInteractionsMod.id(
                    *///? }
                    "eg_particle_interactions_mask_particles_" + parameters.variant().name()
                    //? if neoforge {
                    /*),
                    *///? } else {
                    ,
                    //? }
                    parameters.variant().supportsOit(),
                    parameters.oitStage(),
                    nonOitBuilder -> nonOitBuilder.withColorTargetState(parameters.variant().nonOitColorTargetState())
                        .withDepthStencilState(parameters.variant().nonOitDepthStencilState())
                        .withBindGroupLayout(BindGroupLayouts.SAMPLER2),
                    null,
                    oitAccumulateBuilder -> oitAccumulateBuilder.withBindGroupLayout(BindGroupLayouts.SAMPLER2),
                    null
                );
            }
        );
    }


//    private static final RenderPipeline.Snippet MASK_PARTICLE_SNIPPET = RenderPipeline.builder()
//        .withVertexBinding(0, PIVertexFormats.MASK_PARTICLE_VERTEX_FORMAT)
//        .withBindGroupLayout(BindGroupLayout.builder().withUniform(MASK_SAMPLER_SEMANTIC_NAME, UniformType.COMBINED_IMAGE_SAMPLER).build())
//        .withVertexShader(MASK_PARTICLE_SHADER)
//        .withFragmentShader(MASK_PARTICLE_SHADER)
//        .buildSnippet();
//
//
//    public static final RenderPipeline BACKFACE_TRANSLUCENT_PARTICLE = RenderPipeline.builder(RenderPipelinesAccessor.eg_particle_interactions$getParticleSnippet())
//        .withLocation(ParticleInteractionsMod.id("pipeline/translucent_backface_particle"))
//        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
//        .withCull(false)
//    .build();
//
//    public static final OitPipelineSet BACKFACE_OIT_PARTICLE = OitPipelineSet.builder("eg_particle_interactions_backface_particle", RenderPipeline.builder(
//            RenderPipelinesAccessor.eg_particle_interactions$getOitParticleSnippet()
//        )
//        .withLocation(ParticleInteractionsMod.id("pipeline/oit_backface_particle"))
//        .withCull(false))
//    .build();
//
//    public static final RenderPipeline BACKFACE_CUTOUT_PARTICLE = RenderPipeline.builder(RenderPipelinesAccessor.eg_particle_interactions$getParticleSnippet())
//        .withLocation(ParticleInteractionsMod.id("pipeline/cutout_backface_particle"))
//        .withColorTargetState(ColorTargetState.DEFAULT)
//        .withCull(false)
//    .build();
//
//
//    public static final RenderPipeline MASK_BACKFACE_TRANSLUCENT_PARTICLE = RenderPipeline.builder(
//            RenderPipelinesAccessor.eg_particle_interactions$getParticleSnippet(),
//            MASK_PARTICLE_SNIPPET
//        )
//        .withLocation(ParticleInteractionsMod.id("pipeline/translucent_mask_backface_particle"))
//        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
//        .withCull(false)
//    .build();
//
//    public static final OitPipelineSet MASK_BACKFACE_OIT_PARTICLE = OitPipelineSet.builder("eg_particle_interactions_oit_mask_backface_particle", RenderPipeline.builder(
//            RenderPipelinesAccessor.eg_particle_interactions$getOitParticleSnippet(),
//            MASK_PARTICLE_SNIPPET
//        )
//        .withLocation(ParticleInteractionsMod.id("pipeline/oit_mask_backface_particle"))
//        .withCull(false))
//    .build();
//
//    public static final RenderPipeline MASK_BACKFACE_CUTOUT_PARTICLE = RenderPipeline.builder(
//            RenderPipelinesAccessor.eg_particle_interactions$getParticleSnippet(),
//            MASK_PARTICLE_SNIPPET
//        )
//        .withLocation(ParticleInteractionsMod.id("pipeline/cutout_mask_backface_particle"))
//        .withColorTargetState(ColorTargetState.DEFAULT)
//        .withCull(false)
//    .build();
//
//
//    public static final RenderPipeline MASK_TRANSLUCENT_PARTICLE = RenderPipeline.builder(
//            RenderPipelinesAccessor.eg_particle_interactions$getParticleSnippet(),
//            MASK_PARTICLE_SNIPPET
//        )
//        .withLocation(ParticleInteractionsMod.id("pipeline/translucent_mask_particle"))
//        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
//    .build();
//
//    public static final OitPipelineSet MASK_OIT_PARTICLE = OitPipelineSet.builder("eg_particle_interactions_oit_mask_particle", RenderPipeline.builder(
//            RenderPipelinesAccessor.eg_particle_interactions$getOitParticleSnippet(),
//            MASK_PARTICLE_SNIPPET
//        )
//        .withLocation(ParticleInteractionsMod.id("pipeline/oit_mask_particle")))
//    .build();
//
//    public static final RenderPipeline MASK_CUTOUT_PARTICLE = RenderPipeline.builder(
//            RenderPipelinesAccessor.eg_particle_interactions$getParticleSnippet(),
//            MASK_PARTICLE_SNIPPET
//        )
//        .withLocation(ParticleInteractionsMod.id("pipeline/cutout_mask_particle"))
//        .withColorTargetState(ColorTargetState.DEFAULT)
//    .build();
}
