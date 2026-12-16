// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.FetchOptions;

public interface EntityDiscriminatorMapping extends DiscriminatorMapping, FetchOptions
{
    public static final String DISCRIMINATOR_ROLE_NAME = "{discriminator}";
    public static final String LEGACY_DISCRIMINATOR_NAME = "class";
    
    default boolean matchesRoleName(final String name) {
        return "{discriminator}".equals(name) || "class".equalsIgnoreCase(name);
    }
    
    default String getPartName() {
        return "{discriminator}";
    }
    
    default String getFetchableName() {
        return this.getPartName();
    }
    
    boolean hasPhysicalColumn();
    
    default int getFetchableKey() {
        return -2;
    }
    
    default FetchOptions getMappedFetchOptions() {
        return this;
    }
    
    default FetchStyle getStyle() {
        return FetchStyle.JOIN;
    }
    
    default FetchTiming getTiming() {
        return FetchTiming.IMMEDIATE;
    }
}
