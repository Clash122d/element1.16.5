// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

import java.lang.reflect.Type;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.Preconditions;
import java.lang.reflect.ParameterizedType;

public abstract class ClassToken<T>
{
    private final Class<T> typeClass;
    
    protected ClassToken() {
        final Type superClass = this.getClass().getGenericSuperclass();
        Preconditions.checkArgument(superClass instanceof ParameterizedType, superClass + " isn't parameterized");
        final Type runtimeType = ((ParameterizedType)superClass).getActualTypeArguments()[0];
        final Class<?> typeClass = ReflectUtils.getClassFromType(runtimeType);
        Preconditions.checkArgument(typeClass != null, runtimeType + " doesn't declare a class");
        this.typeClass = (Class<T>)typeClass;
    }
    
    public final Class<T> asClass() {
        return this.typeClass;
    }
}
