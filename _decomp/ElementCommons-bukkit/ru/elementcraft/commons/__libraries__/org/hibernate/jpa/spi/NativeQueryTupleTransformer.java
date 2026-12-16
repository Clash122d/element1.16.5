// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.spi;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.TypedTupleTransformer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.Tuple;
import ru.elementcraft.commons.__libraries__.org.hibernate.transform.ResultTransformer;

public class NativeQueryTupleTransformer implements ResultTransformer<Tuple>, TypedTupleTransformer<Tuple>
{
    public static final NativeQueryTupleTransformer INSTANCE;
    
    @Override
    public Tuple transformTuple(final Object[] tuple, final String[] aliases) {
        return new NativeTupleImpl(tuple, aliases);
    }
    
    @Override
    public Class<Tuple> getTransformedType() {
        return Tuple.class;
    }
    
    static {
        INSTANCE = new NativeQueryTupleTransformer();
    }
    
    private static class NativeTupleElementImpl<X> implements TupleElement<X>
    {
        private final Class<? extends X> javaType;
        private final String alias;
        
        public NativeTupleElementImpl(final Class<? extends X> javaType, final String alias) {
            this.javaType = javaType;
            this.alias = alias;
        }
        
        @Override
        public Class<? extends X> getJavaType() {
            return this.javaType;
        }
        
        @Override
        public String getAlias() {
            return this.alias;
        }
    }
    
    private static class NativeTupleImpl implements Tuple
    {
        private final Object[] tuple;
        private final int size;
        private final Map<String, Object> aliasToValue;
        private final Map<String, String> aliasReferences;
        
        public NativeTupleImpl(final Object[] tuple, final String[] aliases) {
            this.aliasToValue = new LinkedHashMap<String, Object>();
            this.aliasReferences = new LinkedHashMap<String, String>();
            if (tuple == null) {
                throw new HibernateException("Tuple must not be null");
            }
            if (aliases == null) {
                throw new HibernateException("Aliases must not be null");
            }
            if (tuple.length != aliases.length) {
                throw new HibernateException("Got different size of tuples and aliases");
            }
            this.tuple = tuple;
            for (int i = 0; i < tuple.length; ++i) {
                final String alias = aliases[i];
                if (alias != null) {
                    this.aliasToValue.put(alias, tuple[i]);
                    this.aliasReferences.put(alias.toLowerCase(Locale.ROOT), alias);
                }
            }
            this.size = tuple.length;
        }
        
        @Override
        public <X> X get(final String alias, final Class<X> type) {
            final Object untyped = this.get(alias);
            return (untyped != null) ? type.cast(untyped) : null;
        }
        
        @Override
        public Object get(final String alias) {
            final String aliasReference = this.aliasReferences.get(alias.toLowerCase(Locale.ROOT));
            if (aliasReference != null && this.aliasToValue.containsKey(aliasReference)) {
                return this.aliasToValue.get(aliasReference);
            }
            throw new IllegalArgumentException("Unknown alias [" + alias);
        }
        
        @Override
        public <X> X get(final int i, final Class<X> type) {
            final Object untyped = this.get(i);
            return (untyped != null) ? type.cast(untyped) : null;
        }
        
        @Override
        public Object get(final int i) {
            if (i < 0) {
                throw new IllegalArgumentException("requested tuple index must be greater than zero");
            }
            if (i >= this.size) {
                throw new IllegalArgumentException("requested tuple index exceeds actual tuple size");
            }
            return this.tuple[i];
        }
        
        @Override
        public Object[] toArray() {
            return this.tuple;
        }
        
        @Override
        public String toString() {
            return Arrays.toString(this.tuple);
        }
        
        @Override
        public List<TupleElement<?>> getElements() {
            final List<TupleElement<?>> elements = new ArrayList<TupleElement<?>>(this.size);
            for (final Map.Entry<String, Object> entry : this.aliasToValue.entrySet()) {
                elements.add(new NativeTupleElementImpl<Object>(this.getValueClass(entry.getValue()), entry.getKey()));
            }
            return elements;
        }
        
        private Class<?> getValueClass(final Object value) {
            Class<?> valueClass = Object.class;
            if (value != null) {
                valueClass = value.getClass();
            }
            return valueClass;
        }
        
        @Override
        public <X> X get(final TupleElement<X> tupleElement) {
            return this.get(tupleElement.getAlias(), (Class<X>)tupleElement.getJavaType());
        }
    }
}
