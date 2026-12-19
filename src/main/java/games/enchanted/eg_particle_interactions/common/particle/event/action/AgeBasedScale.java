package games.enchanted.eg_particle_interactions.common.particle.event.action;

import com.mojang.serialization.MapCodec;
import games.enchanted.eg_particle_interactions.common.particle.ParticleInteractionsParticle;
import games.enchanted.eg_particle_interactions.common.particle.variable.ParticleVariable;
import games.enchanted.eg_particle_interactions.common.particle.variable.field.ParticleField;
import games.enchanted.eg_particle_interactions.common.particle.variable.field.ParticleFields;
import games.enchanted.eg_particle_interactions.common.particle.variable.field.modifier.numberFloat.FloatFieldModifiers;
import games.enchanted.eg_particle_interactions.common.particle.variable.field.modifier.numberFloat.NoOpFloatModifier;
import games.enchanted.eg_particle_interactions.common.particle.variable.field.modifier.numberFloat.StaticValueFloatModifier;
import games.enchanted.eg_particle_interactions.common.util.math.range.FloatRange;

public class AgeBasedScale extends AgeBasedFieldSet<Float> {
    public static final MapCodec<AgeBasedScale> CODEC = AgeBasedFieldSet.createCodec(
        ParticleFields.SCALE,
        new ParticleVariable<>(ParticleFields.SCALE, new NoOpFloatModifier()),
        new ParticleVariable<>(ParticleFields.SCALE, new StaticValueFloatModifier(0)),
        FloatFieldModifiers.CODEC,
        AgeBasedScale::new
    );

    AgeBasedScale(ParticleVariable<Float> scaleFrom, ParticleVariable<Float> scaleTo, FloatRange agePercentageRange, ParticleField<Float> field) {
        super(scaleFrom, scaleTo, agePercentageRange, field);
    }

    @Override
    protected Float remapValue(ParticleInteractionsParticle particle) {
        float percentageAlongRange = this.agePercentageRange.remapValueToPercentageAlongRange(particle.getAgePercent());
        FloatRange scaleRange = new FloatRange(this.scaleFrom.getInitial(particle), this.scaleTo.getInitial(particle));

        return scaleRange.remapPercentageIntoRange(percentageAlongRange);
    }

    @Override
    public MapCodec<? extends EventAction> codec() {
        return CODEC;
    }
}
