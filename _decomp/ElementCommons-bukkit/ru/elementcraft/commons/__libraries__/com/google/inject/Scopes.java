// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject;

import ru.elementcraft.commons.__libraries__.com.google.inject.internal.SingletonScope;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.BytecodeGen;
import ru.elementcraft.commons.__libraries__.com.google.inject.internal.BindingImpl;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.ExposedBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.LinkedKeyBinding;
import ru.elementcraft.commons.__libraries__.com.google.inject.spi.BindingScopingVisitor;

public class Scopes
{
    public static final Scope SINGLETON;
    public static final Scope NO_SCOPE;
    private static final BindingScopingVisitor<Boolean> IS_SINGLETON_VISITOR;
    
    private Scopes() {
    }
    
    public static boolean isSingleton(Binding<?> binding) {
        while (true) {
            final boolean singleton = binding.acceptScopingVisitor(Scopes.IS_SINGLETON_VISITOR);
            if (singleton) {
                return true;
            }
            if (binding instanceof LinkedKeyBinding) {
                final LinkedKeyBinding<?> linkedBinding = (LinkedKeyBinding)binding;
                final Injector injector = getInjector(linkedBinding);
                if (injector == null) {
                    break;
                }
                binding = injector.getBinding(linkedBinding.getLinkedKey());
            }
            else {
                if (!(binding instanceof ExposedBinding)) {
                    break;
                }
                final ExposedBinding<?> exposedBinding = (ExposedBinding)binding;
                final Injector injector = exposedBinding.getPrivateElements().getInjector();
                if (injector == null) {
                    break;
                }
                binding = injector.getBinding(exposedBinding.getKey());
            }
        }
        return false;
    }
    
    public static boolean isScoped(Binding<?> binding, final Scope scope, final Class<? extends Annotation> scopeAnnotation) {
        while (true) {
            final boolean matches = binding.acceptScopingVisitor((BindingScopingVisitor<Boolean>)new BindingScopingVisitor<Boolean>() {
                @Override
                public Boolean visitNoScoping() {
                    return false;
                }
                
                @Override
                public Boolean visitScopeAnnotation(final Class<? extends Annotation> visitedAnnotation) {
                    return visitedAnnotation == scopeAnnotation;
                }
                
                @Override
                public Boolean visitScope(final Scope visitedScope) {
                    return visitedScope == scope;
                }
                
                @Override
                public Boolean visitEagerSingleton() {
                    return false;
                }
            });
            if (matches) {
                return true;
            }
            if (binding instanceof LinkedKeyBinding) {
                final LinkedKeyBinding<?> linkedBinding = (LinkedKeyBinding)binding;
                final Injector injector = getInjector(linkedBinding);
                if (injector == null) {
                    break;
                }
                binding = injector.getBinding(linkedBinding.getLinkedKey());
            }
            else {
                if (!(binding instanceof ExposedBinding)) {
                    break;
                }
                final ExposedBinding<?> exposedBinding = (ExposedBinding)binding;
                final Injector injector = exposedBinding.getPrivateElements().getInjector();
                if (injector == null) {
                    break;
                }
                binding = injector.getBinding(exposedBinding.getKey());
            }
        }
        return false;
    }
    
    private static Injector getInjector(final LinkedKeyBinding<?> linkedKeyBinding) {
        if (linkedKeyBinding instanceof BindingImpl) {
            return ((BindingImpl)linkedKeyBinding).getInjector();
        }
        return null;
    }
    
    public static boolean isCircularProxy(final Object object) {
        return BytecodeGen.isCircularProxy(object);
    }
    
    static {
        SINGLETON = new SingletonScope();
        NO_SCOPE = new Scope() {
            @Override
            public <T> Provider<T> scope(final Key<T> key, final Provider<T> unscoped) {
                return unscoped;
            }
            
            @Override
            public String toString() {
                return "Scopes.NO_SCOPE";
            }
        };
        IS_SINGLETON_VISITOR = new BindingScopingVisitor<Boolean>() {
            @Override
            public Boolean visitNoScoping() {
                return false;
            }
            
            @Override
            public Boolean visitScopeAnnotation(final Class<? extends Annotation> scopeAnnotation) {
                return scopeAnnotation == Singleton.class || scopeAnnotation == ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton.class;
            }
            
            @Override
            public Boolean visitScope(final Scope scope) {
                return scope == Scopes.SINGLETON;
            }
            
            @Override
            public Boolean visitEagerSingleton() {
                return true;
            }
        };
    }
}
