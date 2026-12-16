// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.ToDoubleFunction;
import java.util.Objects;
import java.util.function.Function;

public final class Reference2FloatFunctions
{
    public static final EmptyFunction EMPTY_FUNCTION;
    
    private Reference2FloatFunctions() {
    }
    
    public static <K> Reference2FloatFunction<K> singleton(final K key, final float value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2FloatFunction<K> singleton(final K key, final Float value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2FloatFunction<K> synchronize(final Reference2FloatFunction<K> f) {
        return new SynchronizedFunction<K>(f);
    }
    
    public static <K> Reference2FloatFunction<K> synchronize(final Reference2FloatFunction<K> f, final Object sync) {
        return new SynchronizedFunction<K>(f, sync);
    }
    
    public static <K> Reference2FloatFunction<K> unmodifiable(final Reference2FloatFunction<? extends K> f) {
        return new UnmodifiableFunction<K>(f);
    }
    
    public static <K> Reference2FloatFunction<K> primitive(final Function<? super K, ? extends Float> f) {
        Objects.requireNonNull(f);
        if (f instanceof Reference2FloatFunction) {
            return (Reference2FloatFunction)f;
        }
        if (f instanceof ToDoubleFunction) {
            return key -> SafeMath.safeDoubleToFloat(((ToDoubleFunction)f).applyAsDouble(key));
        }
        return new PrimitiveFunction<K>(f);
    }
    
    static {
        EMPTY_FUNCTION = new EmptyFunction();
    }
    
    public static class EmptyFunction<K> extends AbstractReference2FloatFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyFunction() {
        }
        
        @Override
        public float getFloat(final Object k) {
            return 0.0f;
        }
        
        @Override
        public float getOrDefault(final Object k, final float defaultValue) {
            return defaultValue;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return false;
        }
        
        @Override
        public float defaultReturnValue() {
            return 0.0f;
        }
        
        @Override
        public void defaultReturnValue(final float defRetValue) {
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
            return Reference2FloatFunctions.EMPTY_FUNCTION;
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
            return Reference2FloatFunctions.EMPTY_FUNCTION;
        }
    }
    
    public static class Singleton<K> extends AbstractReference2FloatFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final K key;
        protected final float value;
        
        protected Singleton(final K key, final float value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.key == k;
        }
        
        @Override
        public float getFloat(final Object k) {
            return (this.key == k) ? this.value : this.defRetValue;
        }
        
        @Override
        public float getOrDefault(final Object k, final float defaultValue) {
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
    
    public static class SynchronizedFunction<K> implements Reference2FloatFunction<K>, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2FloatFunction<K> function;
        protected final Object sync;
        
        protected SynchronizedFunction(final Reference2FloatFunction<K> f, final Object sync) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = sync;
        }
        
        protected SynchronizedFunction(final Reference2FloatFunction<K> f) {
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
        public Float apply(final K key) {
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
        public float defaultReturnValue() {
            synchronized (this.sync) {
                return this.function.defaultReturnValue();
            }
        }
        
        @Override
        public void defaultReturnValue(final float defRetValue) {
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
        public float put(final K k, final float v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Override
        public float getFloat(final Object k) {
            synchronized (this.sync) {
                return this.function.getFloat(k);
            }
        }
        
        @Override
        public float getOrDefault(final Object k, final float defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Override
        public float removeFloat(final Object k) {
            synchronized (this.sync) {
                return this.function.removeFloat(k);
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
        public Float put(final K k, final Float v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Deprecated
        @Override
        public Float get(final Object k) {
            synchronized (this.sync) {
                return this.function.get(k);
            }
        }
        
        @Deprecated
        @Override
        public Float getOrDefault(final Object k, final Float defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Deprecated
        @Override
        public Float remove(final Object k) {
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
    
    public static class UnmodifiableFunction<K> extends AbstractReference2FloatFunction<K> implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2FloatFunction<? extends K> function;
        
        protected UnmodifiableFunction(final Reference2FloatFunction<? extends K> f) {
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
        public float defaultReturnValue() {
            return this.function.defaultReturnValue();
        }
        
        @Override
        public void defaultReturnValue(final float defRetValue) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.function.containsKey(k);
        }
        
        @Override
        public float put(final K k, final float v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public float getFloat(final Object k) {
            return this.function.getFloat(k);
        }
        
        @Override
        public float getOrDefault(final Object k, final float defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Override
        public float removeFloat(final Object k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Float put(final K k, final Float v) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Float get(final Object k) {
            return this.function.get(k);
        }
        
        @Deprecated
        @Override
        public Float getOrDefault(final Object k, final Float defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Deprecated
        @Override
        public Float remove(final Object k) {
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
    
    public static class PrimitiveFunction<K> implements Reference2FloatFunction<K>
    {
        protected final java.util.function.Function<? super K, ? extends Float> function;
        
        protected PrimitiveFunction(final java.util.function.Function<? super K, ? extends Float> function) {
            this.function = function;
        }
        
        @Override
        public boolean containsKey(final Object key) {
            return this.function.apply((Object)key) != null;
        }
        
        @Override
        public float getFloat(final Object key) {
            final Float v = (Float)this.function.apply((Object)key);
            if (v == null) {
                return this.defaultReturnValue();
            }
            return v;
        }
        
        @Override
        public float getOrDefault(final Object key, final float defaultValue) {
            final Float v = (Float)this.function.apply((Object)key);
            if (v == null) {
                return defaultValue;
            }
            return v;
        }
        
        @Deprecated
        @Override
        public Float get(final Object key) {
            return (Float)this.function.apply((Object)key);
        }
        
        @Deprecated
        @Override
        public Float getOrDefault(final Object key, final Float defaultValue) {
            final Float v;
            return ((v = (Float)this.function.apply((Object)key)) == null) ? defaultValue : v;
        }
        
        @Deprecated
        @Override
        public Float put(final K key, final Float value) {
            throw new UnsupportedOperationException();
        }
    }
}
