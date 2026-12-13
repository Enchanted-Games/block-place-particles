package games.enchanted.eg_particle_interactions.common.particle.render.layer;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import games.enchanted.eg_particle_interactions.common.compat.iris.IrisApiUser;
import games.enchanted.eg_particle_interactions.common.particle.ParticleContext;
import games.enchanted.eg_particle_interactions.common.particle.appearance.ParticleAppearance;
import games.enchanted.eg_particle_interactions.common.particle.appearance.render.RenderConfig;
import games.enchanted.eg_particle_interactions.common.particle.appearance.texture.TextureConfig;
import games.enchanted.eg_particle_interactions.common.particle.render.PIRenderPipelines;
import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

import java.util.HashMap;
import java.util.Map;
import java.util.function.BiFunction;

public record ParticleLayer(
    boolean translucent,
    Identifier atlasTexture,
    @Nullable Identifier maskAtlasTexture,
    PipelineProvider pipelineProvider
) {
    private static final Map<Identity, ParticleLayer> EXISTING_LAYERS = new HashMap<>();

    public static ParticleLayer fromAppearance(ParticleContext context, ParticleAppearance appearance) {
        TextureConfig texture = appearance.textureConfig();
        TextureConfig maskTexture = appearance.maskConfig();
        RenderConfig renderConfig = appearance.renderConfig();
        boolean hasMask = appearance.maskConfig().containsValidMaskSprites();

        Identity identity = new Identity(
            texture.getAtlas(context).texturePath(),
            hasMask ? maskTexture.getAtlas(context).texturePath() : null,
            renderConfig
        );
        if(EXISTING_LAYERS.containsKey(identity)) {
            return EXISTING_LAYERS.get(identity);
        }

        ParticleLayer layer = new ParticleLayer(
            renderConfig.isTranslucent(),
            texture.getAtlas(context).texturePath(),
            hasMask ? maskTexture.getAtlas(context).texturePath() : null,
            (oitStage, useMaskPipeline) -> {
                RenderPipelines.ParticleParameters params = new RenderPipelines.ParticleParameters(renderConfig.toPipelineVariant(), oitStage);
                return useMaskPipeline ? PIRenderPipelines.maskParticle(params) : RenderPipelines.particle(params);
            }
        );
        EXISTING_LAYERS.put(identity, layer);
        return layer;
    }

    public boolean renderWithMask() {
        return this.maskAtlasTexture != null && !IrisApiUser.INSTANCE.shaderpackActive();
    }

    @FunctionalInterface
    public interface PipelineProvider {
        @Nullable RenderPipeline get(@Nullable OitStage oitStage, boolean useMaskPipeline);
    }

    private record Identity(Identifier atlasTexture, @Nullable Identifier maskAtlasTexture, RenderConfig config) {
    }
}
