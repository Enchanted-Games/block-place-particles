package games.enchanted.eg_particle_interactions.common.particle.component.type;

import com.mojang.serialization.Codec;
import games.enchanted.eg_particle_interactions.common.particle.appearance.ParticleAppearance;
import games.enchanted.eg_particle_interactions.common.particle.appearance.ParticleAppearanceManager;

public record AppearanceComponent(ParticleAppearance.Reference value) {
    public static final Codec<AppearanceComponent> CODEC = ParticleAppearanceManager.referenceCodec().xmap(
        AppearanceComponent::new,
        AppearanceComponent::value
    );
}
