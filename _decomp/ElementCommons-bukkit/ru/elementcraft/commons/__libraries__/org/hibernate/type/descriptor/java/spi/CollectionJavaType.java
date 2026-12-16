// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.collection.CollectionPersister;
import java.util.Map;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.PersistentCollection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.MapSemantics;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ArrayJavaType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.collection.spi.CollectionSemantics;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.AbstractClassJavaType;

public class CollectionJavaType<C> extends AbstractClassJavaType<C>
{
    private final CollectionSemantics<C, ?> semantics;
    
    public CollectionJavaType(final Class<? extends C> type, final CollectionSemantics<C, ?> semantics) {
        super(type);
        this.semantics = semantics;
    }
    
    public CollectionSemantics<C, ?> getSemantics() {
        return this.semantics;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators context) {
        return null;
    }
    
    @Override
    public JavaType<C> createJavaType(final ParameterizedType parameterizedType, final TypeConfiguration typeConfiguration) {
        final Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        switch (this.semantics.getCollectionClassification()) {
            case ARRAY: {
                return (JavaType<C>)new ArrayJavaType(javaTypeRegistry.resolveDescriptor(((Class)parameterizedType.getRawType()).getComponentType()));
            }
            case BAG:
            case ID_BAG:
            case LIST:
            case SET:
            case SORTED_SET:
            case ORDERED_SET: {
                return (JavaType<C>)new BasicCollectionJavaType(parameterizedType, javaTypeRegistry.resolveDescriptor(actualTypeArguments[actualTypeArguments.length - 1]), (CollectionSemantics<Collection, Object>)this.semantics);
            }
            default: {
                return new UnknownBasicJavaType<C>(parameterizedType, new MapMutabilityPlan<C, Object, Object>((MapSemantics)this.semantics, javaTypeRegistry.resolveDescriptor(actualTypeArguments[0]), javaTypeRegistry.resolveDescriptor(actualTypeArguments[actualTypeArguments.length - 1])));
            }
        }
    }
    
    @Override
    public C fromString(final CharSequence string) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X> X unwrap(final C value, final Class<X> type, final WrapperOptions options) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X> C wrap(final X value, final WrapperOptions options) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean areEqual(final C one, final C another) {
        if (one == another) {
            return true;
        }
        if (one instanceof PersistentCollection) {
            final PersistentCollection<?> pc = (PersistentCollection<?>)one;
            return pc.wasInitialized() && (pc.isWrapper(another) || pc.isDirectlyProvidedCollection(another));
        }
        if (another instanceof PersistentCollection) {
            final PersistentCollection<?> pc = (PersistentCollection<?>)another;
            return pc.wasInitialized() && (pc.isWrapper(one) || pc.isDirectlyProvidedCollection(one));
        }
        return Objects.equals(one, another);
    }
    
    @Override
    public int extractHashCode(final C x) {
        throw new UnsupportedOperationException();
    }
    
    private static class MapMutabilityPlan<C extends Map<K, V>, K, V> implements MutabilityPlan<C>
    {
        private final MapSemantics<C, K, V> semantics;
        private final MutabilityPlan<K> keyPlan;
        private final MutabilityPlan<V> valuePlan;
        
        public MapMutabilityPlan(final MapSemantics<C, K, V> semantics, final JavaType<K> keyType, final JavaType<V> valueType) {
            this.semantics = semantics;
            this.keyPlan = keyType.getMutabilityPlan();
            this.valuePlan = valueType.getMutabilityPlan();
        }
        
        @Override
        public boolean isMutable() {
            return true;
        }
        
        @Override
        public C deepCopy(final C value) {
            if (value == null) {
                return null;
            }
            final C copy = this.semantics.instantiateRaw(value.size(), null);
            for (final Map.Entry<K, V> entry : value.entrySet()) {
                copy.put(this.keyPlan.deepCopy(entry.getKey()), this.valuePlan.deepCopy(entry.getValue()));
            }
            return copy;
        }
        
        @Override
        public Serializable disassemble(final C value, final SharedSessionContract session) {
            return this.deepCopy((Serializable)value);
        }
        
        @Override
        public C assemble(final Serializable cached, final SharedSessionContract session) {
            return this.deepCopy((C)cached);
        }
    }
}
