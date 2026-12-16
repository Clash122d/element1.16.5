// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.metrics.spell;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityWinterEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class AbilityWinterMetric extends CountMetric<PlayerAbilityWinterEntity> implements Comparable<AbilityWinterMetric>
{
    private final String ability;
    
    public AbilityWinterMetric(final List<PlayerAbilityWinterEntity> statisticsEntityList, final String ability) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getAbility().equals(ability));
        this.ability = ability;
    }
    
    @Override
    public String getName() {
        return this.ability;
    }
    
    @Override
    public int compareTo(@NotNull final AbilityWinterMetric other) {
        return this.ability.compareTo(other.getAbility());
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbilityWinterMetric)) {
            return false;
        }
        final AbilityWinterMetric other = (AbilityWinterMetric)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$ability = this.getAbility();
        final Object other$ability = other.getAbility();
        if (this$ability == null) {
            if (other$ability == null) {
                return true;
            }
        }
        else if (this$ability.equals(other$ability)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof AbilityWinterMetric;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $ability = this.getAbility();
        result = result * 59 + (($ability == null) ? 43 : $ability.hashCode());
        return result;
    }
    
    @Generated
    public String getAbility() {
        return this.ability;
    }
}
