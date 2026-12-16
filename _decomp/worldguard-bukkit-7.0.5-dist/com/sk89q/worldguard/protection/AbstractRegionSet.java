// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection;

import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.protection.flags.StateFlag;
import javax.annotation.Nullable;
import com.sk89q.worldguard.protection.association.RegionAssociable;

public abstract class AbstractRegionSet implements ApplicableRegionSet
{
    @Override
    public boolean testState(@Nullable final RegionAssociable subject, final StateFlag... flags) {
        return StateFlag.test(this.queryState(subject, flags));
    }
    
    @Nullable
    @Override
    public StateFlag.State queryState(@Nullable final RegionAssociable subject, final StateFlag... flags) {
        StateFlag.State value = null;
        for (final StateFlag flag : flags) {
            value = StateFlag.combine(value, this.queryValue(subject, (Flag<StateFlag.State>)flag));
            if (value == StateFlag.State.DENY) {
                break;
            }
        }
        return value;
    }
}
