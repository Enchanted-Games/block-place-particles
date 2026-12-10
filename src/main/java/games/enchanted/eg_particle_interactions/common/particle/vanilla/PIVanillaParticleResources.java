package games.enchanted.eg_particle_interactions.common.particle.vanilla;

import games.enchanted.eg_particle_interactions.common.ParticleInteractionsMod;
import games.enchanted.eg_particle_interactions.common.platform.PlatformHelper;
import net.minecraft.client.particle.ParticleProvider;
import net.minecraft.client.particle.SpriteSet;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;

public class PIVanillaParticleResources {
    static {
        register(
            ParticleInteractionsMod.id("custom"),
            PIVanillaParticles.PI_PARTICLE_SPAWNER,
            ParticleSpawnerVanillaParticle.Provider::new
        );
    }

    private static <T extends ParticleOptions> void register(
        Identifier particleID,
        @Nullable ParticleType<T> type,
        SpriteProviderReg<T> provider
    ) {
        if(type == null) return;

        PlatformHelper.registerParticleProvider(type, provider);
    }

    @FunctionalInterface
    public interface SpriteProviderReg<T extends ParticleOptions> {
        ParticleProvider<T> create(SpriteSet spriteSet);
    }

    public static void init() {
    }
}
