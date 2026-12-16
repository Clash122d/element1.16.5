// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.chars;

import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.function.IntUnaryOperator;
import java.util.Objects;
import java.util.function.Function;

public final class Char2IntFunctions
{
    public static final EmptyFunction EMPTY_FUNCTION;
    
    private Char2IntFunctions() {
    }
    
    public static Char2IntFunction singleton(final char key, final int value) {
        return new Singleton(key, value);
    }
    
    public static Char2IntFunction singleton(final Character key, final Integer value) {
        return new Singleton(key, value);
    }
    
    public static Char2IntFunction synchronize(final Char2IntFunction f) {
        return new SynchronizedFunction(f);
    }
    
    public static Char2IntFunction synchronize(final Char2IntFunction f, final Object sync) {
        return new SynchronizedFunction(f, sync);
    }
    
    public static Char2IntFunction unmodifiable(final Char2IntFunction f) {
        return new UnmodifiableFunction(f);
    }
    
    public static Char2IntFunction primitive(final Function<? super Character, ? extends Integer> f) {
        Objects.requireNonNull(f);
        if (f instanceof Char2IntFunction) {
            return (Char2IntFunction)f;
        }
        if (f instanceof IntUnaryOperator) {
            final IntUnaryOperator obj = (IntUnaryOperator)f;
            Objects.requireNonNull(obj);
            return obj::applyAsInt;
        }
        return new PrimitiveFunction(f);
    }
    
    static {
        EMPTY_FUNCTION = new EmptyFunction();
    }
    
    public static class EmptyFunction extends AbstractChar2IntFunction implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        
        protected EmptyFunction() {
        }
        
        @Override
        public int get(final char k) {
            return 0;
        }
        
        @Override
        public int getOrDefault(final char k, final int defaultValue) {
            return defaultValue;
        }
        
        @Override
        public boolean containsKey(final char k) {
            return false;
        }
        
        @Override
        public int defaultReturnValue() {
            return 0;
        }
        
        @Override
        public void defaultReturnValue(final int defRetValue) {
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
            return Char2IntFunctions.EMPTY_FUNCTION;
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
            return Char2IntFunctions.EMPTY_FUNCTION;
        }
    }
    
    public static class Singleton extends AbstractChar2IntFunction implements Serializable, Cloneable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final char key;
        protected final int value;
        
        protected Singleton(final char key, final int value) {
            this.key = key;
            this.value = value;
        }
        
        @Override
        public boolean containsKey(final char k) {
            return this.key == k;
        }
        
        @Override
        public int get(final char k) {
            return (this.key == k) ? this.value : this.defRetValue;
        }
        
        @Override
        public int getOrDefault(final char k, final int defaultValue) {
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
    
    public static class SynchronizedFunction implements Char2IntFunction, Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Char2IntFunction function;
        protected final Object sync;
        
        protected SynchronizedFunction(final Char2IntFunction f, final Object sync) {
            if (f == null) {
                throw new NullPointerException();
            }
            this.function = f;
            this.sync = sync;
        }
        
        protected SynchronizedFunction(final Char2IntFunction f) {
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
        public Integer apply(final Character key) {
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
        public int defaultReturnValue() {
            synchronized (this.sync) {
                return this.function.defaultReturnValue();
            }
        }
        
        @Override
        public void defaultReturnValue(final int defRetValue) {
            synchronized (this.sync) {
                this.function.defaultReturnValue(defRetValue);
            }
        }
        
        @Override
        public boolean containsKey(final char k) {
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
        public int put(final char k, final int v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Override
        public int get(final char k) {
            synchronized (this.sync) {
                return this.function.get(k);
            }
        }
        
        @Override
        public int getOrDefault(final char k, final int defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Override
        public int remove(final char k) {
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
        public Integer put(final Character k, final Integer v) {
            synchronized (this.sync) {
                return this.function.put(k, v);
            }
        }
        
        @Deprecated
        @Override
        public Integer get(final Object k) {
            synchronized (this.sync) {
                return this.function.get(k);
            }
        }
        
        @Deprecated
        @Override
        public Integer getOrDefault(final Object k, final Integer defaultValue) {
            synchronized (this.sync) {
                return this.function.getOrDefault(k, defaultValue);
            }
        }
        
        @Deprecated
        @Override
        public Integer remove(final Object k) {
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
    
    public static class UnmodifiableFunction extends AbstractChar2IntFunction implements Serializable
    {
        private static final long serialVersionUID = -7046029254386353129L;
        protected final Char2IntFunction function;
        
        protected UnmodifiableFunction(final Char2IntFunction f) {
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
        public int defaultReturnValue() {
            return this.function.defaultReturnValue();
        }
        
        @Override
        public void defaultReturnValue(final int defRetValue) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public boolean containsKey(final char k) {
            return this.function.containsKey(k);
        }
        
        @Override
        public int put(final char k, final int v) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public int get(final char k) {
            return this.function.get(k);
        }
        
        @Override
        public int getOrDefault(final char k, final int defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Override
        public int remove(final char k) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void clear() {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Integer put(final Character k, final Integer v) {
            throw new UnsupportedOperationException();
        }
        
        @Deprecated
        @Override
        public Integer get(final Object k) {
            return this.function.get(k);
        }
        
        @Deprecated
        @Override
        public Integer getOrDefault(final Object k, final Integer defaultValue) {
            return this.function.getOrDefault(k, defaultValue);
        }
        
        @Deprecated
        @Override
        public Integer remove(final Object k) {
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
    
    public static class PrimitiveFunction implements Char2IntFunction
    {
        protected final java.util.function.Function<? super Character, ? extends Integer> function;
        
        protected PrimitiveFunction(final java.util.function.Function<? super Character, ? extends Integer> function) {
            this.function = function;
        }
        
        @Override
        public boolean containsKey(final char key) {
            return this.function.apply(key) != null;
        }
        
        @Deprecated
        @Override
        public boolean containsKey(final Object key) {
            return key != null && this.function.apply((Character)key) != null;
        }
        
        @Override
        public int get(final char key) {
            final Integer v = (Integer)this.function.apply(key);
            if (v == null) {
                return this.defaultReturnValue();
            }
            return v;
        }
        
        @Override
        public int getOrDefault(final char key, final int defaultValue) {
            final Integer v = (Integer)this.function.apply(key);
            if (v == null) {
                return defaultValue;
            }
            return v;
        }
        
        @Deprecated
        @Override
        public Integer get(final Object key) {
            if (key == null) {
                return null;
            }
            return (Integer)this.function.apply((Character)key);
        }
        
        @Deprecated
        @Override
        public Integer getOrDefault(final Object key, final Integer defaultValue) {
            if (key == null) {
                return defaultValue;
            }
            final Integer v;
            return ((v = (Integer)this.function.apply((Character)key)) == null) ? defaultValue : v;
        }
        
        @Deprecated
        @Override
        public Integer put(final Character key, final Integer value) {
            throw new UnsupportedOperationException();
        }
    }
}
