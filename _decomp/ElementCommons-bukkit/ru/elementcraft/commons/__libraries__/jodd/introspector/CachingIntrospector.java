// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import ru.elementcraft.commons.__libraries__.jodd.util.TypeCache;

public class CachingIntrospector implements ClassIntrospector
{
    protected final TypeCache<ClassDescriptor> cache;
    protected final boolean scanAccessible;
    protected final boolean enhancedProperties;
    protected final boolean includeFieldsAsProperties;
    protected final String[] propertyFieldPrefix;
    
    public CachingIntrospector() {
        this(true, true, true, null);
    }
    
    public CachingIntrospector(final boolean scanAccessible, final boolean enhancedProperties, final boolean includeFieldsAsProperties, final String[] propertyFieldPrefix) {
        this.cache = TypeCache.createDefault();
        this.scanAccessible = scanAccessible;
        this.enhancedProperties = enhancedProperties;
        this.includeFieldsAsProperties = includeFieldsAsProperties;
        this.propertyFieldPrefix = propertyFieldPrefix;
    }
    
    @Override
    public ClassDescriptor lookup(final Class type) {
        return this.cache.get((Class<Object>)type, t -> new ClassDescriptor(t, this.scanAccessible, this.enhancedProperties, this.includeFieldsAsProperties, this.propertyFieldPrefix));
    }
    
    @Override
    public void reset() {
        this.cache.clear();
    }
}
