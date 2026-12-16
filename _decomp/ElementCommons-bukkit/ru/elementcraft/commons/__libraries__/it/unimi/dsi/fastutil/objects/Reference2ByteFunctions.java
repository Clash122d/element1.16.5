// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.ToIntFunction;
import java.util.Objects;
import java.util.function.Function;

public final class Reference2ByteFunctions
{
    public static final EmptyFunction EMPTY_FUNCTION;
    
    private Reference2ByteFunctions() {
    }
    
    public static <K> Reference2ByteFunction<K> singleton(final K key, final byte value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2ByteFunction<K> singleton(final K key, final Byte value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2ByteFunction<K> synchronize(final Reference2ByteFunction<K> f) {
        return new SynchronizedFunction<K>(f);
    }
    
    public static <K> Reference2ByteFunction<K> synchronize(final Reference2ByteFunction<K> f, final Object sync) {
        return new SynchronizedFunction<K>(f, sync);
    }
    
    public static <K> Reference2ByteFunction<K> unmodifiable(final Reference2ByteFunction<? extends K> f) {
        return new UnmodifiableFunction<K>(f);
    }
    
    public static <K> Reference2ByteFunction<K> primitive(final Function<? super K, ? extends Byte> f) {
        Objects.requireNonNull(f);
        if (f instanceof Reference2ByteFunction) {
            return (Reference2ByteFunction)f;
        }
        if (f instanceof ToIntFunction) {
            return key -> SafeMath.safeIntToByte(((ToIntFunction)f).applyAsInt(key));
        }
        return new PrimitiveFunction<K>(f);
    }
    
    static {
        EMPTY_FUNCTION = new EmptyFunction();
    }
    
    public static class EmptyFunction<K> extends AbstractReference2ByteFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyFunction() {
        }
        
        @Override
        public byte getByte(final Object k) {
            return 0;
        }
        
        @Override
        public byte getOrDefault(final Object k, final byte defaultValue) {
            return defaultValue;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return false;
        }
        
        @Override
        public byte defaultReturnValue() {
            return 0;
        }
        
        @Override
        public void defaultReturnValue(final byte defRetValue) {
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
            return Reference2ByteFunctions.EMPTY_FUNCTION;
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
            return Reference2ByteFunctions.EMPTY_FUNCTION;
        }
    }
    
    public static class Singleton<K> extends AbstractReference2ByteFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final K key;
        protected final byte value;
        
        protected Singleton(final K key, final byte value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.key == k;
        }
        
        @Override
        public byte getByte(final Object k) {
            return (this.key == k) ? this.value : this.defRetValue;
        }
        
        @Override
        public byte getOrDefault(final Object k, final byte defaultValue) {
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
    
    public static class SynchronizedFunction<K> implements Reference2ByteFunction<K>, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2ByteFunction<K> function;
        protected final Object sync;
        
        protected SynchronizedFunction(final Reference2ByteFunction<K> f, final Object sync) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = sync;
        }
        
        protected SynchronizedFunction(final Reference2ByteFunction<K> f) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = this;
        }
        
        @Override
        public int applyAsInt(final K operand) {
            synchronized (this.sync) {
                return this.function.applyAsInt(operand);
            }
        }
        
        @Deprecated
        @Override
        public Byte apply(final K key) {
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
        public byte defaultReturnValue() {
            synchronized (this.sync) {
                return this.function.defaultReturnValue();
            }
        }
        
        @Override
        public void defaultReturnValue(final byte defRetValue) {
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
        public byte put(final K k, final byte v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Override
        public byte getByte(final Object k) {
            synchronized (this.sync) {
                return this.function.getByte(k);
            }
        }
        
        @Override
        public byte getOrDefault(final Object k, final byte defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Override
        public byte removeByte(final Object k) {
            synchronized (this.sync) {
                return this.function.removeByte(k);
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
        public Byte put(final K k, final Byte v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Deprecated
        @Override
        public Byte get(final Object k) {
            synchronized (this.sync) {
                return this.function.get(k);
            }
        }
        
        @Deprecated
        @Override
        public Byte getOrDefault(final Object k, final Byte defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Deprecated
        @Override
        public Byte remove(final Object k) {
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
    
    public static class UnmodifiableFunction<K> extends AbstractReference2ByteFunction<K> implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2ByteFunction<? extends K> function;
        
        protected UnmodifiableFunction(final Reference2ByteFunction<? extends K> f) {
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
        public byte defaultReturnValue() {
            return this.function.defaultReturnValue();
        }
        
        @Override
        public void defaultReturnValue(final byte defRetValue) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.function.containsKey(k);
        }
        
        @Override
        public byte put(final K k, final byte v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public byte getByte(final Object k) {
            return this.function.getByte(k);
        }
        
        @Override
        public byte getOrDefault(final Object k, final byte defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Override
        public byte removeByte(final Object k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Byte put(final K k, final Byte v) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Byte get(final Object k) {
            return this.function.get(k);
        }
        
        @Deprecated
        @Override
        public Byte getOrDefault(final Object k, final Byte defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Deprecated
        @Override
        public Byte remove(final Object k) {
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
    
    public static class PrimitiveFunction<K> implements Reference2ByteFunction<K>
    {
        protected final java.util.function.Function<? super K, ? extends Byte> function;
        
        protected PrimitiveFunction(final java.util.function.Function<? super K, ? extends Byte> function) {
            this.function = function;
        }
        
        @Override
        public boolean containsKey(final Object key) {
            return this.function.apply((Object)key) != null;
        }
        
        @Override
        public byte getByte(final Object key) {
            final Byte v = (Byte)this.function.apply((Object)key);
            if (v == null) {
                return this.defaultReturnValue();
            }
            return v;
        }
        
        @Override
        public byte getOrDefault(final Object key, final byte defaultValue) {
            final Byte v = (Byte)this.function.apply((Object)key);
            if (v == null) {
                return defaultValue;
            }
            return v;
        }
        
        @Deprecated
        @Override
        public Byte get(final Object key) {
            return (Byte)this.function.apply((Object)key);
        }
        
        @Deprecated
        @Override
        public Byte getOrDefault(final Object key, final Byte defaultValue) {
            final Byte v;
            return ((v = (Byte)this.function.apply((Object)key)) == null) ? defaultValue : v;
        }
        
        @Deprecated
        @Override
        public Byte put(final K key, final Byte value) {
            throw new UnsupportedOperationException();
        }
    }
}
