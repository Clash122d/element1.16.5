// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.spi;

import com.sekwah.advancedportals.shadowed.aopalliance.intercept.MethodInterceptor;
import java.util.List;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.Set;
import com.sekwah.advancedportals.shadowed.inject.Binding;

public interface ConstructorBinding<T> extends Binding<T>, HasDependencies
{
    InjectionPoint getConstructor();
    
    Set<InjectionPoint> getInjectableMembers();
    
    Map<Method, List<MethodInterceptor>> getMethodInterceptors();
}
