// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition;

import ru.elementcraft.commons.__libraries__.org.redisson.api.condition.Condition;

public class GTCondition implements Condition
{
    private final String name;
    private final Number value;
    
    public GTCondition(final String name, final Number value) {
        this.name = name;
        this.value = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Number getValue() {
        return this.value;
    }
}
