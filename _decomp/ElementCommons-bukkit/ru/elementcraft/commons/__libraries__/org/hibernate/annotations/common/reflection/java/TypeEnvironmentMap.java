// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java;

import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics.TypeEnvironment;
import java.util.HashMap;

final class TypeEnvironmentMap<K, V>
{
    private HashMap<TypeEnvironment, ContextScope> rootMap;
    private final XTypeConstruction<K, V> constructionMethod;
    
    TypeEnvironmentMap(final XTypeConstruction<K, V> constructionMethod) {
        Objects.requireNonNull(constructionMethod);
        this.constructionMethod = constructionMethod;
    }
    
    private <K, V> HashMap<TypeEnvironment, ContextScope> getOrInitRootMap() {
        if (this.rootMap == null) {
            this.rootMap = new HashMap<TypeEnvironment, ContextScope>(8, 0.5f);
        }
        return this.rootMap;
    }
    
    V getOrCompute(final TypeEnvironment context, final K subKey) {
        final ContextScope contextualMap = this.getOrInitRootMap().computeIfAbsent(context, x$0 -> new ContextScope(x$0));
        return contextualMap.getOrCompute(subKey);
    }
    
    void clear() {
        final HashMap<TypeEnvironment, ContextScope> m = this.rootMap;
        if (m != null) {
            this.rootMap = null;
            m.clear();
        }
    }
    
    private final class ContextScope extends HashMap<K, V>
    {
        private final TypeEnvironment context;
        
        private ContextScope(final TypeEnvironment context) {
            super(64, 0.85f);
            this.context = context;
        }
        
        private V getOrCompute(final K subKey) {
            return this.computeIfAbsent(subKey, (Function<? super K, ? extends V>)this::buildObject);
        }
        
        private V buildObject(final K subKey) {
            return TypeEnvironmentMap.this.constructionMethod.createInstance(subKey, this.context);
        }
    }
}
