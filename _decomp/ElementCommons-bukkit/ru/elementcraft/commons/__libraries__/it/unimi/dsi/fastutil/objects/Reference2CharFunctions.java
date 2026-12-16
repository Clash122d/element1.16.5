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

public final class Reference2CharFunctions
{
    public static final EmptyFunction EMPTY_FUNCTION;
    
    private Reference2CharFunctions() {
    }
    
    public static <K> Reference2CharFunction<K> singleton(final K key, final char value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2CharFunction<K> singleton(final K key, final Character value) {
        return new Singleton<K>(key, value);
    }
    
    public static <K> Reference2CharFunction<K> synchronize(final Reference2CharFunction<K> f) {
        return new SynchronizedFunction<K>(f);
    }
    
    public static <K> Reference2CharFunction<K> synchronize(final Reference2CharFunction<K> f, final Object sync) {
        return new SynchronizedFunction<K>(f, sync);
    }
    
    public static <K> Reference2CharFunction<K> unmodifiable(final Reference2CharFunction<? extends K> f) {
        return new UnmodifiableFunction<K>(f);
    }
    
    public static <K> Reference2CharFunction<K> primitive(final Function<? super K, ? extends Character> f) {
        Objects.requireNonNull(f);
        if (f instanceof Reference2CharFunction) {
            return (Reference2CharFunction)f;
        }
        if (f instanceof ToIntFunction) {
            return key -> SafeMath.safeIntToChar(((ToIntFunction)f).applyAsInt(key));
        }
        return new PrimitiveFunction<K>(f);
    }
    
    static {
        EMPTY_FUNCTION = new EmptyFunction();
    }
    
    public static class EmptyFunction<K> extends AbstractReference2CharFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyFunction() {
        }
        
        @Override
        public char getChar(final Object k) {
            return '\0';
        }
        
        @Override
        public char getOrDefault(final Object k, final char defaultValue) {
            return defaultValue;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return false;
        }
        
        @Override
        public char defaultReturnValue() {
            return '\0';
        }
        
        @Override
        public void defaultReturnValue(final char defRetValue) {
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
            return Reference2CharFunctions.EMPTY_FUNCTION;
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
            return Reference2CharFunctions.EMPTY_FUNCTION;
        }
    }
    
    public static class Singleton<K> extends AbstractReference2CharFunction<K> implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final K key;
        protected final char value;
        
        protected Singleton(final K key, final char value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.key == k;
        }
        
        @Override
        public char getChar(final Object k) {
            return (this.key == k) ? this.value : this.defRetValue;
        }
        
        @Override
        public char getOrDefault(final Object k, final char defaultValue) {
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
    
    public static class SynchronizedFunction<K> implements Reference2CharFunction<K>, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2CharFunction<K> function;
        protected final Object sync;
        
        protected SynchronizedFunction(final Reference2CharFunction<K> f, final Object sync) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = sync;
        }
        
        protected SynchronizedFunction(final Reference2CharFunction<K> f) {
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
        public Character apply(final K key) {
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
        public char defaultReturnValue() {
            synchronized (this.sync) {
                return this.function.defaultReturnValue();
            }
        }
        
        @Override
        public void defaultReturnValue(final char defRetValue) {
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
        public char put(final K k, final char v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Override
        public char getChar(final Object k) {
            synchronized (this.sync) {
                return this.function.getChar(k);
            }
        }
        
        @Override
        public char getOrDefault(final Object k, final char defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Override
        public char removeChar(final Object k) {
            synchronized (this.sync) {
                return this.function.removeChar(k);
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
        public Character put(final K k, final Character v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Deprecated
        @Override
        public Character get(final Object k) {
            synchronized (this.sync) {
                return this.function.get(k);
            }
        }
        
        @Deprecated
        @Override
        public Character getOrDefault(final Object k, final Character defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Deprecated
        @Override
        public Character remove(final Object k) {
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
    
    public static class UnmodifiableFunction<K> extends AbstractReference2CharFunction<K> implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Reference2CharFunction<? extends K> function;
        
        protected UnmodifiableFunction(final Reference2CharFunction<? extends K> f) {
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
        public char defaultReturnValue() {
            return this.function.defaultReturnValue();
        }
        
        @Override
        public void defaultReturnValue(final char defRetValue) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean containsKey(final Object k) {
            return this.function.containsKey(k);
        }
        
        @Override
        public char put(final K k, final char v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public char getChar(final Object k) {
            return this.function.getChar(k);
        }
        
        @Override
        public char getOrDefault(final Object k, final char defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Override
        public char removeChar(final Object k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Character put(final K k, final Character v) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Character get(final Object k) {
            return this.function.get(k);
        }
        
        @Deprecated
        @Override
        public Character getOrDefault(final Object k, final Character defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Deprecated
        @Override
        public Character remove(final Object k) {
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
    
    public static class PrimitiveFunction<K> implements Reference2CharFunction<K>
    {
        protected final java.util.function.Function<? super K, ? extends Character> function;
        
        protected PrimitiveFunction(final java.util.function.Function<? super K, ? extends Character> function) {
            this.function = function;
        }
        
        @Override
        public boolean containsKey(final Object key) {
            return this.function.apply((Object)key) != null;
        }
        
        @Override
        public char getChar(final Object key) {
            final Character v = (Character)this.function.apply((Object)key);
            if (v == null) {
                return this.defaultReturnValue();
            }
            return v;
        }
        
        @Override
        public char getOrDefault(final Object key, final char defaultValue) {
            final Character v = (Character)this.function.apply((Object)key);
            if (v == null) {
                return defaultValue;
            }
            return v;
        }
        
        @Deprecated
        @Override
        public Character get(final Object key) {
            return (Character)this.function.apply((Object)key);
        }
        
        @Deprecated
        @Override
        public Character getOrDefault(final Object key, final Character defaultValue) {
            final Character v;
            return ((v = (Character)this.function.apply((Object)key)) == null) ? defaultValue : v;
        }
        
        @Deprecated
        @Override
        public Character put(final K key, final Character value) {
            throw new UnsupportedOperationException();
        }
    }
}
