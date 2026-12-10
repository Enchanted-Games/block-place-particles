package games.enchanted.eg_particle_interactions.common.particle.component.type;

import com.mojang.serialization.Codec;

public record BooleanComponent(boolean value) {
    public static final Codec<BooleanComponent> CODEC = Codec.BOOL.xmap(
        BooleanComponent::new,
        BooleanComponent::value
    );
}
