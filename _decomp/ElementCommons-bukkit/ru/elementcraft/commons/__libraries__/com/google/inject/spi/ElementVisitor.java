// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public interface ElementVisitor<V>
{
     <T> V visit(final Binding<T> binding);
    
    V visit(final InterceptorBinding binding);
    
    V visit(final ScopeBinding binding);
    
    V visit(final TypeConverterBinding binding);
    
    V visit(final InjectionRequest<?> request);
    
    V visit(final StaticInjectionRequest request);
    
     <T> V visit(final ProviderLookup<T> lookup);
    
     <T> V visit(final MembersInjectorLookup<T> lookup);
    
    V visit(final Message message);
    
    V visit(final PrivateElements elements);
    
    V visit(final TypeListenerBinding binding);
    
    V visit(final ProvisionListenerBinding binding);
    
    V visit(final RequireExplicitBindingsOption option);
    
    V visit(final DisableCircularProxiesOption option);
    
    V visit(final RequireAtInjectOnConstructorsOption option);
    
    V visit(final RequireExactBindingAnnotationsOption option);
    
    V visit(final ModuleAnnotatedMethodScannerBinding binding);
}
