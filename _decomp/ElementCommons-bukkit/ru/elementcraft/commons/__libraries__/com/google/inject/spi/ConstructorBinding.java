// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.org.aopalliance.intercept.MethodInterceptor;
import java.util.List;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public interface ConstructorBinding<T> extends Binding<T>, HasDependencies
{
    InjectionPoint getConstructor();
    
    Set<InjectionPoint> getInjectableMembers();
    
    Map<Method, List<MethodInterceptor>> getMethodInterceptors();
}
