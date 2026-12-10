package games.enchanted.eg_particle_interactions.common.particle.component.type;

import com.mojang.serialization.Codec;
import games.enchanted.eg_particle_interactions.common.particle.event.EventStack;

import java.util.List;

public record EventsComponent(List<EventStack.Event> events) {
    public static final Codec<EventsComponent> CODEC = EventStack.Event.codec().listOf().xmap(
        EventsComponent::new,
        EventsComponent::events
    );
}
