// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyNoopImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyEmbeddedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMapImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyMixedImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyFieldImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessStrategyBasicImpl;

public enum BuiltInPropertyAccessStrategies
{
    BASIC("property", (PropertyAccessStrategy)PropertyAccessStrategyBasicImpl.INSTANCE), 
    FIELD("field", (PropertyAccessStrategy)PropertyAccessStrategyFieldImpl.INSTANCE), 
    MIXED("mixed", (PropertyAccessStrategy)PropertyAccessStrategyMixedImpl.INSTANCE), 
    MAP("map", (PropertyAccessStrategy)PropertyAccessStrategyMapImpl.INSTANCE), 
    EMBEDDED("embedded", (PropertyAccessStrategy)PropertyAccessStrategyEmbeddedImpl.INSTANCE), 
    NOOP("noop", (PropertyAccessStrategy)PropertyAccessStrategyNoopImpl.INSTANCE);
    
    private final String externalName;
    private final PropertyAccessStrategy strategy;
    
    private BuiltInPropertyAccessStrategies(final String externalName, final PropertyAccessStrategy strategy) {
        this.externalName = externalName;
        this.strategy = strategy;
    }
    
    public String getExternalName() {
        return this.externalName;
    }
    
    public PropertyAccessStrategy getStrategy() {
        return this.strategy;
    }
    
    public static BuiltInPropertyAccessStrategies interpret(final String name) {
        for (final BuiltInPropertyAccessStrategies strategy : values()) {
            if (strategy.externalName.equals(name)) {
                return strategy;
            }
        }
        return null;
    }
}
