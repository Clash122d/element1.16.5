// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.placeholders.conditions;

import java.util.Iterator;
import me.neznamy.tab.shared.placeholders.conditions.simple.SimpleCondition;
import me.neznamy.tab.api.TabPlayer;
import java.util.List;

public class ConditionAND extends Condition
{
    public ConditionAND(final String name, final List<String> conditions, final String yes, final String no) {
        super(name, conditions, yes, no);
    }
    
    @Override
    public boolean isMet(final TabPlayer p) {
        for (final SimpleCondition condition : this.subconditions) {
            if (!condition.isMet(p)) {
                return false;
            }
        }
        return true;
    }
}
