// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.introspector;

import ru.elementcraft.commons.__libraries__.jodd.util.ClassUtil;
import ru.elementcraft.commons.__libraries__.jodd.util.TypeCache;

public class MapperFunctionInstances
{
    private static final MapperFunctionInstances MAPPER_FUNCTION_INSTANCES;
    protected TypeCache<MapperFunction> typeCache;
    
    public MapperFunctionInstances() {
        this.typeCache = (TypeCache<MapperFunction>)TypeCache.createDefault();
    }
    
    public static MapperFunctionInstances get() {
        return MapperFunctionInstances.MAPPER_FUNCTION_INSTANCES;
    }
    
    public MapperFunction lookup(final Class<? extends MapperFunction> mapperFunctionClass) {
        return this.typeCache.get(mapperFunctionClass, c -> {
            try {
                return ClassUtil.newInstance((Class<MapperFunction<?, ?>>)mapperFunctionClass);
            }
            catch (final Exception ex) {
                new IllegalArgumentException("Invalid mapper class " + c, ex);
                throw;
            }
        });
    }
    
    static {
        MAPPER_FUNCTION_INSTANCES = new MapperFunctionInstances();
    }
}
