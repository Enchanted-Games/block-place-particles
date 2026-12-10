package games.enchanted.eg_particle_interactions.common.particle.component.type;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

public record IntangibleLayersComponent(boolean terrain, boolean fluids) {
    public static final IntangibleLayersComponent COLLIDE_WITH_ALL = new IntangibleLayersComponent(false, false);

    public static final Codec<IntangibleLayersComponent> CODEC = RecordCodecBuilder.create(i -> i
        .group(
            Codec.BOOL.optionalFieldOf("terrain", false).forGetter(IntangibleLayersComponent::terrain),
            Codec.BOOL.optionalFieldOf("fluids", false).forGetter(IntangibleLayersComponent::fluids)
        ).apply(
            i,
            IntangibleLayersComponent::new
        )
    );
}
