// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.condition;

import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.LECondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.GECondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.LTCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.GTCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.ANDCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.ORCondition;
import ru.elementcraft.commons.__libraries__.org.redisson.liveobject.condition.EQCondition;
import java.util.Iterator;
import java.util.Collection;
import java.util.List;
import java.util.ArrayList;

public final class Conditions
{
    public static Condition in(final String name, final Object... values) {
        final List<Condition> conditions = new ArrayList<Condition>();
        for (final Object value : values) {
            conditions.add(eq(name, value));
        }
        return or((Condition[])conditions.toArray(new Condition[conditions.size()]));
    }
    
    public static Condition in(final String name, final Collection<?> values) {
        final List<Condition> conditions = new ArrayList<Condition>();
        for (final Object value : values) {
            conditions.add(eq(name, value));
        }
        return or((Condition[])conditions.toArray(new Condition[conditions.size()]));
    }
    
    public static Condition eq(final String name, final Object value) {
        return new EQCondition(name, value);
    }
    
    public static Condition or(final Condition... conditions) {
        return new ORCondition(conditions);
    }
    
    public static Condition and(final Condition... conditions) {
        return new ANDCondition(conditions);
    }
    
    public static Condition gt(final String name, final Number value) {
        return new GTCondition(name, value);
    }
    
    public static Condition lt(final String name, final Number value) {
        return new LTCondition(name, value);
    }
    
    public static Condition ge(final String name, final Number value) {
        return new GECondition(name, value);
    }
    
    public static Condition le(final String name, final Number value) {
        return new LECondition(name, value);
    }
    
    private Conditions() {
    }
}
