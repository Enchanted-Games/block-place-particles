package games.enchanted.eg_particle_interactions.common.compat.iris;

import games.enchanted.eg_particle_interactions.common.particle.render.PIRenderPipelines;
import net.irisshaders.iris.api.v0.IrisApi;
import net.irisshaders.iris.api.v0.IrisProgram;
import net.minecraft.client.renderer.pipeline.RenderPipelines;

public class IrisApiUserImpl implements IrisApiUser {
    @Override
    public void doIrisStuff() {
        var api = IrisApi.getInstance();
        api.assignPipeline(PIRenderPipelines.maskParticle(new RenderPipelines.ParticleParameters(PIRenderPipelines.BACKFACE_CUTOUT_PARTICLE_VARIANT, null)), IrisProgram.PARTICLES);
        api.assignPipeline(PIRenderPipelines.maskParticle(new RenderPipelines.ParticleParameters(PIRenderPipelines.BACKFACE_TRANSLUCENT_PARTICLE_VARIANT, null)), IrisProgram.PARTICLES);
        api.assignPipeline(RenderPipelines.particle(new RenderPipelines.ParticleParameters(PIRenderPipelines.BACKFACE_CUTOUT_PARTICLE_VARIANT, null)), IrisProgram.PARTICLES);
        api.assignPipeline(RenderPipelines.particle(new RenderPipelines.ParticleParameters(PIRenderPipelines.BACKFACE_TRANSLUCENT_PARTICLE_VARIANT, null)), IrisProgram.PARTICLES);
    }

    @Override
    public boolean shaderpackActive() {
        return IrisApi.getInstance().isShaderPackInUse();
    }
}
