//? if neoforge {
/*package games.enchanted.eg_particle_interactions.neoforge.registry;

import games.enchanted.eg_particle_interactions.common.Constants;
import games.enchanted.eg_particle_interactions.common.config.categories.GeneralOptions;
import games.enchanted.eg_particle_interactions.common.particle.vanilla.PIVanillaParticleResources;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.neoforged.neoforge.registries.DeferredHolder;

import java.util.Objects;

public class NeoParticleProviderRegistry {
    public static final DependentDeferredRegister.ParticleProviders REGISTER = DependentDeferredRegister.createParticleProviders(Constants.MOD_ID);

    public static <T extends ParticleOptions> void registerProviderWhenReady(ParticleType<T> particleType, PIVanillaParticleResources.SpriteProviderReg<T> particleProvider) {
        if(GeneralOptions.PRESERVE_VANILLA_NETWORK_COMPATIBILITY.getValue()) return;
        REGISTER.registerSpriteRegistration(DeferredHolder.create(Registries.PARTICLE_TYPE, particleTypeKey(particleType)), particleProvider::create);
    }

    private static ResourceKey<ParticleType<?>> particleTypeKey(final ParticleType<?> type) {
        return ResourceKey.create(
            Registries.PARTICLE_TYPE,
            Objects.requireNonNull(BuiltInRegistries.PARTICLE_TYPE.getKey(type), () -> "Unregistered particle type: " + type)
        );
    }
}
*///? }
