// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.bytes;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.SafeMath;
import java.util.function.IntUnaryOperator;
import java.util.Objects;
import java.util.function.Function;

public final class Byte2CharFunctions
{
    public static final EmptyFunction EMPTY_FUNCTION;
    
    private Byte2CharFunctions() {
    }
    
    public static Byte2CharFunction singleton(final byte key, final char value) {
        return new Singleton(key, value);
    }
    
    public static Byte2CharFunction singleton(final Byte key, final Character value) {
        return new Singleton(key, value);
    }
    
    public static Byte2CharFunction synchronize(final Byte2CharFunction f) {
        return new SynchronizedFunction(f);
    }
    
    public static Byte2CharFunction synchronize(final Byte2CharFunction f, final Object sync) {
        return new SynchronizedFunction(f, sync);
    }
    
    public static Byte2CharFunction unmodifiable(final Byte2CharFunction f) {
        return new UnmodifiableFunction(f);
    }
    
    public static Byte2CharFunction primitive(final Function<? super Byte, ? extends Character> f) {
        Objects.requireNonNull(f);
        if (f instanceof Byte2CharFunction) {
            return (Byte2CharFunction)f;
        }
        if (f instanceof IntUnaryOperator) {
            return key -> SafeMath.safeIntToChar(((IntUnaryOperator)f).applyAsInt(key));
        }
        return new PrimitiveFunction(f);
    }
    
    static {
        EMPTY_FUNCTION = new EmptyFunction();
    }
    
    public static class EmptyFunction extends AbstractByte2CharFunction implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyFunction() {
        }
        
        @Override
        public char get(final byte k) {
            return '\0';
        }
        
        @Override
        public char getOrDefault(final byte k, final char defaultValue) {
            return defaultValue;
        }
        
        @Override
        public boolean containsKey(final byte k) {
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
            return Byte2CharFunctions.EMPTY_FUNCTION;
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
            return Byte2CharFunctions.EMPTY_FUNCTION;
        }
    }
    
    public static class Singleton extends AbstractByte2CharFunction implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final byte key;
        protected final char value;
        
        protected Singleton(final byte key, final char value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public boolean containsKey(final byte k) {
            return this.key == k;
        }
        
        @Override
        public char get(final byte k) {
            return (this.key == k) ? this.value : this.defRetValue;
        }
        
        @Override
        public char getOrDefault(final byte k, final char defaultValue) {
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
    
    public static class SynchronizedFunction implements Byte2CharFunction, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Byte2CharFunction function;
        protected final Object sync;
        
        protected SynchronizedFunction(final Byte2CharFunction f, final Object sync) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = sync;
        }
        
        protected SynchronizedFunction(final Byte2CharFunction f) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = this;
        }
        
        @Deprecated
        @Override
        public int applyAsInt(final int operand) {
            synchronized (this.sync) {
                return this.function.applyAsInt(operand);
            }
        }
        
        @Deprecated
        @Override
        public Character apply(final Byte key) {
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
        public boolean containsKey(final byte k) {
            synchronized (this.sync) {
                return this.function.containsKey(k);
            }
        }
        
        @Deprecated
        @Override
        public boolean containsKey(final Object k) {
            synchronized (this.sync) {
                return this.function.containsKey(k);
            }
        }
        
        @Override
        public char put(final byte k, final char v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Override
        public char get(final byte k) {
            synchronized (this.sync) {
                return this.function.get(k);
            }
        }
        
        @Override
        public char getOrDefault(final byte k, final char defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Override
        public char remove(final byte k) {
            synchronized (this.sync) {
                return this.function.remove(k);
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
        public Character put(final Byte k, final Character v) {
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
    
    public static class UnmodifiableFunction extends AbstractByte2CharFunction implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Byte2CharFunction function;
        
        protected UnmodifiableFunction(final Byte2CharFunction f) {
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
        public boolean containsKey(final byte k) {
            return this.function.containsKey(k);
        }
        
        @Override
        public char put(final byte k, final char v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public char get(final byte k) {
            return this.function.get(k);
        }
        
        @Override
        public char getOrDefault(final byte k, final char defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Override
        public char remove(final byte k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Character put(final Byte k, final Character v) {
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
    
    public static class PrimitiveFunction implements Byte2CharFunction
    {
        protected final java.util.function.Function<? super Byte, ? extends Character> function;
        
        protected PrimitiveFunction(final java.util.function.Function<? super Byte, ? extends Character> function) {
            this.function = function;
        }
        
        @Override
        public boolean containsKey(final byte key) {
            return this.function.apply(key) != null;
        }
        
        @Deprecated
        @Override
        public boolean containsKey(final Object key) {
            return key != null && this.function.apply((Byte)key) != null;
        }
        
        @Override
        public char get(final byte key) {
            final Character v = (Character)this.function.apply(key);
            if (v == null) {
                return this.defaultReturnValue();
            }
            return v;
        }
        
        @Override
        public char getOrDefault(final byte key, final char defaultValue) {
            final Character v = (Character)this.function.apply(key);
            if (v == null) {
                return defaultValue;
            }
            return v;
        }
        
        @Deprecated
        @Override
        public Character get(final Object key) {
            if (key == null) {
                return null;
            }
            return (Character)this.function.apply((Byte)key);
        }
        
        @Deprecated
        @Override
        public Character getOrDefault(final Object key, final Character defaultValue) {
            if (key == null) {
                return defaultValue;
            }
            final Character v;
            return ((v = (Character)this.function.apply((Byte)key)) == null) ? defaultValue : v;
        }
        
        @Deprecated
        @Override
        public Character put(final Byte key, final Character value) {
            throw new UnsupportedOperationException();
        }
    }
}
