// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.internal;

import ru.elementcraft.commons.__libraries__.com.google.common.base.Objects;
import ru.elementcraft.commons.__libraries__.com.google.inject.TypeLiteral;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scope;
import ru.elementcraft.commons.__libraries__.com.google.inject.Scopes;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.UntargettedBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderKeyBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderInstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ProviderBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.LinkedKeyBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.InstanceBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ExposedBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ConvertedConstantBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ConstructorBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Binding;
import ru.elementcraft.commons.__libraries__.com.google.inject.Injector;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingScopingVisitor;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.DefaultBindingTargetVisitor;

class Indexer extends DefaultBindingTargetVisitor<Object, IndexedBinding> implements BindingScopingVisitor<Object>
{
    final Injector injector;
    private static final Object EAGER_SINGLETON;
    
    Indexer(final Injector injector) {
        this.injector = injector;
    }
    
    boolean isIndexable(final Binding<?> binding) {
        return binding.getKey().getAnnotation() instanceof Element;
    }
    
    private Object scope(final Binding<?> binding) {
        return binding.acceptScopingVisitor((BindingScopingVisitor<Object>)this);
    }
    
    @Override
    public IndexedBinding visit(final ConstructorBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.CONSTRUCTOR, this.scope(binding), binding.getConstructor());
    }
    
    @Override
    public IndexedBinding visit(final ConvertedConstantBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.CONSTANT, this.scope(binding), binding.getValue());
    }
    
    @Override
    public IndexedBinding visit(final ExposedBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.EXPOSED, this.scope(binding), binding);
    }
    
    @Override
    public IndexedBinding visit(final InstanceBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.INSTANCE, this.scope(binding), binding.getInstance());
    }
    
    @Override
    public IndexedBinding visit(final LinkedKeyBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.LINKED_KEY, this.scope(binding), binding.getLinkedKey());
    }
    
    @Override
    public IndexedBinding visit(final ProviderBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.PROVIDED_BY, this.scope(binding), this.injector.getBinding(binding.getProvidedKey()));
    }
    
    @Override
    public IndexedBinding visit(final ProviderInstanceBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.PROVIDER_INSTANCE, this.scope(binding), binding.getUserSuppliedProvider());
    }
    
    @Override
    public IndexedBinding visit(final ProviderKeyBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.PROVIDER_KEY, this.scope(binding), binding.getProviderKey());
    }
    
    @Override
    public IndexedBinding visit(final UntargettedBinding<?> binding) {
        return new IndexedBinding(binding, BindingType.UNTARGETTED, this.scope(binding), null);
    }
    
    @Override
    public Object visitEagerSingleton() {
        return Indexer.EAGER_SINGLETON;
    }
    
    @Override
    public Object visitNoScoping() {
        return Scopes.NO_SCOPE;
    }
    
    @Override
    public Object visitScope(final Scope scope) {
        return scope;
    }
    
    @Override
    public Object visitScopeAnnotation(final Class<? extends Annotation> scopeAnnotation) {
        return scopeAnnotation;
    }
    
    static {
        EAGER_SINGLETON = new Object();
    }
    
    enum BindingType
    {
        INSTANCE, 
        PROVIDER_INSTANCE, 
        PROVIDER_KEY, 
        LINKED_KEY, 
        UNTARGETTED, 
        CONSTRUCTOR, 
        CONSTANT, 
        EXPOSED, 
        PROVIDED_BY;
    }
    
    static class IndexedBinding
    {
        final String annotationName;
        final Element.Type annotationType;
        final TypeLiteral<?> typeLiteral;
        final Object scope;
        final BindingType type;
        final Object extraEquality;
        
        IndexedBinding(final Binding<?> binding, final BindingType type, final Object scope, final Object extraEquality) {
            this.scope = scope;
            this.type = type;
            this.extraEquality = extraEquality;
            this.typeLiteral = binding.getKey().getTypeLiteral();
            final Element annotation = (Element)binding.getKey().getAnnotation();
            this.annotationName = annotation.setName();
            this.annotationType = annotation.type();
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (!(obj instanceof IndexedBinding)) {
                return false;
            }
            final IndexedBinding o = (IndexedBinding)obj;
            return this.type == o.type && Objects.equal(this.scope, o.scope) && this.typeLiteral.equals(o.typeLiteral) && this.annotationType == o.annotationType && this.annotationName.equals(o.annotationName) && Objects.equal(this.extraEquality, o.extraEquality);
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.type, this.scope, this.typeLiteral, this.annotationType, this.annotationName, this.extraEquality);
        }
    }
}
