package games.enchanted.eg_particle_interactions.common.particle.appearance.render;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import games.enchanted.eg_particle_interactions.common.particle.render.PIRenderPipelines;
import games.enchanted.eg_particle_interactions.common.particle.render.PipelineGroup;
import net.minecraft.client.renderer.pipeline.variant.ParticleRenderPipelineVariant;
import net.minecraft.util.StringRepresentable;

public record RenderConfig(AlphaHandling alphaHandling, boolean backfaceCulling) {
    public static final RenderConfig DEFAULT = new RenderConfig(AlphaHandling.CUTOUT, true);

    public static final Codec<RenderConfig> CODEC = RecordCodecBuilder.create(i -> i
        .group(
            StringRepresentable.fromEnum(AlphaHandling::values).optionalFieldOf("alpha_handling", DEFAULT.alphaHandling).forGetter(RenderConfig::alphaHandling),
            Codec.BOOL.optionalFieldOf("backface_culling", DEFAULT.backfaceCulling).forGetter(RenderConfig::backfaceCulling)
        )
        .apply(
            i,
            RenderConfig::new
        )
    );

    public boolean isTranslucent() {
        return this.alphaHandling() == AlphaHandling.TRANSLUCENT;
    }

    public ParticleRenderPipelineVariant toPipelineVariant() {
        if(this.alphaHandling() == AlphaHandling.CUTOUT) {
            if(this.backfaceCulling()) {
                return ParticleRenderPipelineVariant.OPAQUE;
            }
            return PIRenderPipelines.BACKFACE_CUTOUT_PARTICLE_VARIANT;
        }

        if(this.backfaceCulling()) {
            return ParticleRenderPipelineVariant.TRANSLUCENT;
        }
        return PIRenderPipelines.BACKFACE_TRANSLUCENT_PARTICLE_VARIANT;
    }
}
