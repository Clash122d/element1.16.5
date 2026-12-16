// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.metrics.christmas;

import lombok.Generated;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import ru.elementcraft.elementmetrics.common.repository.entity.PlayerAbilityChristmasEntity;
import ru.elementcraft.elementmetrics.common.metrics.CountMetric;

public class AbilityChristmasMetric extends CountMetric<PlayerAbilityChristmasEntity> implements Comparable<AbilityChristmasMetric>
{
    private final String ability;
    
    public AbilityChristmasMetric(final List<PlayerAbilityChristmasEntity> statisticsEntityList, final String ability) {
        super(statisticsEntityList, statisticsEntity -> statisticsEntity.getAbility().equals(ability));
        this.ability = ability;
    }
    
    @Override
    public String getName() {
        return this.ability + " \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u043e";
    }
    
    @Override
    public int compareTo(@NotNull final AbilityChristmasMetric other) {
        return this.ability.compareTo(other.getAbility());
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AbilityChristmasMetric)) {
            return false;
        }
        final AbilityChristmasMetric other = (AbilityChristmasMetric)o;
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
        return other instanceof AbilityChristmasMetric;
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
