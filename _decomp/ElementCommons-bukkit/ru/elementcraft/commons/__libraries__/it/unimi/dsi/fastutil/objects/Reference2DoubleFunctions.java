// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.function.ToDoubleFunction;
import java.util.Objects;
import java.util.function.Function;

public final class Reference2DoubleFunctions
{
    public static final EmptyFunction EMPTY_FUNCTION;
    
    private Reference2DoubleFunctions() {
    }
    
    public static <K> Reference2DoubleFunction<K> singleton(final K key, final double value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2DoubleFunction<K> singleton(final K key, final Double value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2DoubleFunction<K> synchronize(final Reference2DoubleFunction<K> f) {
        return new SynchronizedFunction<K>(f);
    }
    
    public static <K> Reference2DoubleFunction<K> synchronize(final Reference2DoubleFunction<K> f, final Object sync) {
        return new SynchronizedFunction<K>(f, sync);
    }
    
    public static <K> Reference2DoubleFunction<K> unmodifiable(final Reference2DoubleFunction<? extends K> f) {
        return new UnmodifiableFunction<K>(f);
    }
    
    public static <K> Reference2DoubleFunction<K> primitive(final Function<? super K, ? extends Double> f) {
        Objects.requireNonNull(f);
        if (f instanceof Reference2DoubleFunction) {
            return (Reference2DoubleFunction)f;
        }
        if (f instanceof ToDoubleFunction) {
            return key -> ((ToDoubleFunction)f).applyAsDouble(key);
        }
        return new PrimitiveFunction<K>(f);
    }
    
    static {
        EMPTY_FUNCTION = new EmptyFunction();
    }
    
    public static class EmptyFunction<K> extends AbstractReference2DoubleFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyFunction() {
        }
        
        @Override
        public double getDouble(final Object k) {
            return 0.0;
        }
        
        @Override
        public double getOrDefault(final Object k, final double defaultValue) {
            return defaultValue;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return false;
        }
        
        @Override
        public double defaultReturnValue() {
            return 0.0;
        }
        
        @Override
        public void defaultReturnValue(final double defRetValue) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int size() {
            return 0;
        }
        
        @Override
        public void clear() {
        }
        
        public Object clone() {
            return Reference2DoubleFunctions.EMPTY_FUNCTION;
        }
        
        @Override
        public int hashCode() {
            return 0;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o instanceof Function && ((Function)o).size() == 0;
        }
        
        @Override
        public String toString() {
            return "{}";
        }
        
        private Object readResolve() {
            return Reference2DoubleFunctions.EMPTY_FUNCTION;
        }
    }
    
    public static class Singleton<K> extends AbstractReference2DoubleFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final K key;
        protected final double value;
        
        protected Singleton(final K key, final double value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.key == k;
        }
        
        @Override
        public double getDouble(final Object k) {
            return (this.key == k) ? this.value : this.defRetValue;
        }
        
        @Override
        public double getOrDefault(final Object k, final double defaultValue) {
            return (this.key == k) ? this.value : defaultValue;
        }
        
        @Override
        public int size() {
            return 1;
        }
        
        public Object clone() {
            return this;
        }
    }
    
    public static class SynchronizedFunction<K> implements Reference2DoubleFunction<K>, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2DoubleFunction<K> function;
        protected final Object sync;
        
        protected SynchronizedFunction(final Reference2DoubleFunction<K> f, final Object sync) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = sync;
        }
        
        protected SynchronizedFunction(final Reference2DoubleFunction<K> f) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = this;
        }
        
        @Override
        public double applyAsDouble(final K operand) {
            synchronized (this.sync) {
                return this.function.applyAsDouble(operand);
            }
        }
        
        @Deprecated
        @Override
        public Double apply(final K key) {
            synchronized (this.sync) {
                return this.function.apply(key);
            }
        }
        
        @Override
        public int size() {
            synchronized (this.sync) {
                return this.function.size();
            }
        }
        
        @Override
        public double defaultReturnValue() {
            synchronized (this.sync) {
                return this.function.defaultReturnValue();
            }
        }
        
        @Override
        public void defaultReturnValue(final double defRetValue) {
            synchronized (this.sync) {
                this.function.defaultReturnValue(defRetValue);
            }
        }
        
        @Override
        public boolean containsKey(final Object k) {
            synchronized (this.sync) {
                return this.function.containsKey(k);
            }
        }
        
        @Override
        public double put(final K k, final double v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Override
        public double getDouble(final Object k) {
            synchronized (this.sync) {
                return this.function.getDouble(k);
            }
        }
        
        @Override
        public double getOrDefault(final Object k, final double defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Override
        public double removeDouble(final Object k) {
            synchronized (this.sync) {
                return this.function.removeDouble(k);
            }
        }
        
        @Override
        public void clear() {
            synchronized (this.sync) {
                this.function.clear();
            }
        }
        
        @Deprecated
        @Override
        public Double put(final K k, final Double v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Deprecated
        @Override
        public Double get(final Object k) {
            synchronized (this.sync) {
                return this.function.get(k);
            }
        }
        
        @Deprecated
        @Override
        public Double getOrDefault(final Object k, final Double defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Deprecated
        @Override
        public Double remove(final Object k) {
            synchronized (this.sync) {
                return this.function.remove(k);
            }
        }
        
        @Override
        public int hashCode() {
            synchronized (this.sync) {
                return this.function.hashCode();
            }
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            synchronized (this.sync) {
                return this.function.equals(o);
            }
        }
        
        @Override
        public String toString() {
            synchronized (this.sync) {
                return this.function.toString();
            }
        }
        
        private void writeObject(final ObjectOutputStream s) throws IOException {
            synchronized (this.sync) {
                s.defaultWriteObject();
            }
        }
    }
    
    public static class UnmodifiableFunction<K> extends AbstractReference2DoubleFunction<K> implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2DoubleFunction<? extends K> function;
        
        protected UnmodifiableFunction(final Reference2DoubleFunction<? extends K> f) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
        }
        
        @Override
        public int size() {
            return this.function.size();
        }
        
        @Override
        public double defaultReturnValue() {
            return this.function.defaultReturnValue();
        }
        
        @Override
        public void defaultReturnValue(final double defRetValue) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.function.containsKey(k);
        }
        
        @Override
        public double put(final K k, final double v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public double getDouble(final Object k) {
            return this.function.getDouble(k);
        }
        
        @Override
        public double getOrDefault(final Object k, final double defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Override
        public double removeDouble(final Object k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double put(final K k, final Double v) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Double get(final Object k) {
            return this.function.get(k);
        }
        
        @Deprecated
        @Override
        public Double getOrDefault(final Object k, final Double defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Deprecated
        @Override
        public Double remove(final Object k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int hashCode() {
            return this.function.hashCode();
        }
        
        @Override
        public boolean equals(final Object o) {
            return o == this || this.function.equals(o);
        }
        
        @Override
        public String toString() {
            return this.function.toString();
        }
    }
    
    public static class PrimitiveFunction<K> implements Reference2DoubleFunction<K>
    {
        protected final java.util.function.Function<? super K, ? extends Double> function;
        
        protected PrimitiveFunction(final java.util.function.Function<? super K, ? extends Double> function) {
            this.function = function;
        }
        
        @Override
        public boolean containsKey(final Object key) {
            return this.function.apply((Object)key) != null;
        }
        
        @Override
        public double getDouble(final Object key) {
            final Double v = (Double)this.function.apply((Object)key);
            if (v == null) {
                return this.defaultReturnValue();
            }
            return v;
        }
        
        @Override
        public double getOrDefault(final Object key, final double defaultValue) {
            final Double v = (Double)this.function.apply((Object)key);
            if (v == null) {
                return defaultValue;
            }
            return v;
        }
        
        @Deprecated
        @Override
        public Double get(final Object key) {
            return (Double)this.function.apply((Object)key);
        }
        
        @Deprecated
        @Override
        public Double getOrDefault(final Object key, final Double defaultValue) {
            final Double v;
            return ((v = (Double)this.function.apply((Object)key)) == null) ? defaultValue : v;
        }
        
        @Deprecated
        @Override
        public Double put(final K key, final Double value) {
            throw new UnsupportedOperationException();
        }
    }
}
