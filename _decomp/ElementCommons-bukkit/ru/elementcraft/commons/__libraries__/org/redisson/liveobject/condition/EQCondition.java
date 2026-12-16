// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition;

import ru.elementcraft.commons.__libraries__.org.redisson.api.condition.Condition;

public class EQCondition implements Condition
{
    private final String name;
    private final Object value;
    
    public EQCondition(final String name, final Object value) {
        this.name = name;
        this.value = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Object getValue() {
        return this.value;
    }
}
