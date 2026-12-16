// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.Map;
import java.util.List;
import java.util.Set;
import java.util.Collection;

public enum PluralAttributeNature
{
    BAG((Class<?>)Collection.class, false), 
    ID_BAG((Class<?>)Collection.class, false), 
    SET((Class<?>)Set.class, false), 
    LIST((Class<?>)List.class, true), 
    ARRAY((Class<?>)Object[].class, true), 
    MAP((Class<?>)Map.class, true);
    
    private final boolean indexed;
    private final Class<?> reportedJavaType;
    
    private PluralAttributeNature(final Class<?> reportedJavaType, final boolean indexed) {
        this.reportedJavaType = reportedJavaType;
        this.indexed = indexed;
    }
    
    public Class<?> reportedJavaType() {
        return this.reportedJavaType;
    }
    
    public boolean isIndexed() {
        return this.indexed;
    }
}
