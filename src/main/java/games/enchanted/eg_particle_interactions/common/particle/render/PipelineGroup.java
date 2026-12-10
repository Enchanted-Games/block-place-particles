package games.enchanted.eg_particle_interactions.common.particle.render;

import com.mojang.blaze3d.pipeline.RenderPipeline;

public record PipelineGroup(RenderPipeline pipeline, RenderPipeline maskPipeline) {
}
