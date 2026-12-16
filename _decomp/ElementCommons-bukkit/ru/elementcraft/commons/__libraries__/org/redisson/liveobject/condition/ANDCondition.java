// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition;

import ru.elementcraft.commons.__libraries__.org.redisson.api.condition.Condition;

public class ANDCondition implements Condition
{
    private final Condition[] conditions;
    
    public ANDCondition(final Condition[] conditions) {
        this.conditions = conditions;
    }
    
    public Condition[] getConditions() {
        return this.conditions;
    }
}
