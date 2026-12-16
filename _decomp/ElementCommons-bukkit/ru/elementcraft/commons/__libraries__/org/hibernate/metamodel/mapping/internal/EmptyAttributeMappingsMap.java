// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsMap;

public final class EmptyAttributeMappingsMap implements AttributeMappingsMap
{
    public static final EmptyAttributeMappingsMap INSTANCE;
    
    @Override
    public void forEachValue(final Consumer<? super AttributeMapping> action) {
    }
    
    @Override
    public int size() {
        return 0;
    }
    
    @Override
    public AttributeMapping get(final String name) {
        return null;
    }
    
    @Override
    public Iterable<AttributeMapping> valueIterator() {
        return Collections.EMPTY_LIST;
    }
    
    static {
        INSTANCE = new EmptyAttributeMappingsMap();
    }
}
