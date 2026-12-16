// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.spi;

import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;

public abstract class DefaultElementVisitor<V> implements ElementVisitor<V>
{
    protected V visitOther(final Element element) {
        return null;
    }
    
    @Override
    public V visit(final Message message) {
        return this.visitOther(message);
    }
    
    @Override
    public <T> V visit(final Binding<T> binding) {
        return this.visitOther(binding);
    }
    
    @Override
    public V visit(final InterceptorBinding interceptorBinding) {
        return this.visitOther(interceptorBinding);
    }
    
    @Override
    public V visit(final ScopeBinding scopeBinding) {
        return this.visitOther(scopeBinding);
    }
    
    @Override
    public V visit(final TypeConverterBinding typeConverterBinding) {
        return this.visitOther(typeConverterBinding);
    }
    
    @Override
    public <T> V visit(final ProviderLookup<T> providerLookup) {
        return this.visitOther(providerLookup);
    }
    
    @Override
    public V visit(final InjectionRequest<?> injectionRequest) {
        return this.visitOther(injectionRequest);
    }
    
    @Override
    public V visit(final StaticInjectionRequest staticInjectionRequest) {
        return this.visitOther(staticInjectionRequest);
    }
    
    @Override
    public V visit(final PrivateElements privateElements) {
        return this.visitOther(privateElements);
    }
    
    @Override
    public <T> V visit(final MembersInjectorLookup<T> lookup) {
        return this.visitOther(lookup);
    }
    
    @Override
    public V visit(final TypeListenerBinding binding) {
        return this.visitOther(binding);
    }
    
    @Override
    public V visit(final ProvisionListenerBinding binding) {
        return this.visitOther(binding);
    }
    
    @Override
    public V visit(final DisableCircularProxiesOption option) {
        return this.visitOther(option);
    }
    
    @Override
    public V visit(final RequireExplicitBindingsOption option) {
        return this.visitOther(option);
    }
    
    @Override
    public V visit(final RequireAtInjectOnConstructorsOption option) {
        return this.visitOther(option);
    }
    
    @Override
    public V visit(final RequireExactBindingAnnotationsOption option) {
        return this.visitOther(option);
    }
    
    @Override
    public V visit(final ModuleAnnotatedMethodScannerBinding binding) {
        return this.visitOther(binding);
    }
}
