// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import io.github.gonalez.znpcs.cache.TypeCache;
import io.github.gonalez.znpcs.cache.CachePackage;
import com.google.common.collect.Iterables;
import java.util.HashMap;
import org.bukkit.entity.EntityType;
import java.lang.reflect.Method;
import java.util.Map;
import org.bukkit.entity.Entity;

public class CustomizationLoader
{
    private final Class<? extends Entity> entityClass;
    private final Map<String, Method> methods;
    
    public CustomizationLoader(final EntityType entityType, final Iterable<String> methodsName) {
        this(entityType.getEntityClass(), methodsName);
    }
    
    protected CustomizationLoader(final Class<? extends Entity> entityClass, final Iterable<String> methodsName) {
        this.entityClass = entityClass;
        this.methods = this.loadMethods(methodsName);
    }
    
    protected Map<String, Method> loadMethods(final Iterable<String> iterable) {
        final Map<String, Method> builder = new HashMap<String, Method>();
        for (final Method method : this.entityClass.getMethods()) {
            if (!builder.containsKey(method.getName()) && Iterables.contains((Iterable)iterable, (Object)method.getName())) {
                for (final Class<?> parameter : method.getParameterTypes()) {
                    final TypeProperty typeProperty = TypeProperty.forType(parameter);
                    if (typeProperty == null && parameter.isEnum()) {
                        new TypeCache.BaseCache.EnumLoader(new TypeCache.CacheBuilder(CachePackage.DEFAULT).withClassName(parameter.getTypeName())).load();
                    }
                }
                builder.put(method.getName(), method);
            }
        }
        return builder;
    }
    
    public boolean contains(final String name) {
        return this.methods.containsKey(name);
    }
    
    public Map<String, Method> getMethods() {
        return this.methods;
    }
}
