// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.utils;

import java.util.Objects;
import java.util.NoSuchElementException;

public abstract class Maybe<T>
{
    private Maybe() {
    }
    
    public static <T> Maybe<T> just(final T value) {
        if (value == null) {
            return Just.NULL;
        }
        return new Just<T>(value);
    }
    
    public static <T> Maybe<T> nothing() {
        return Nothing.INSTANCE;
    }
    
    public abstract boolean isPresent();
    
    public abstract T get() throws NoSuchElementException;
    
    private static class Just<T> extends Maybe<T>
    {
        private static final Just NULL;
        private final T value;
        
        Just(final T value) {
            super(null);
            this.value = value;
        }
        
        @Override
        public T get() {
            return this.value;
        }
        
        @Override
        public boolean isPresent() {
            return true;
        }
        
        @Override
        public int hashCode() {
            return Objects.hashCode(this.value);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Just)) {
                return false;
            }
            final Just that = (Just)obj;
            return Objects.equals(this.get(), that.get());
        }
        
        @Override
        public String toString() {
            return "Just(" + this.value + ")";
        }
        
        static {
            NULL = new Just((T)null);
        }
    }
    
    private static class Nothing extends Maybe
    {
        static Nothing INSTANCE;
        
        private Nothing() {
            super(null);
        }
        
        @Override
        public boolean isPresent() {
            return false;
        }
        
        @Override
        public Object get() throws NoSuchElementException {
            throw new NoSuchElementException("Nothing");
        }
        
        @Override
        public String toString() {
            return "Nothing";
        }
        
        static {
            Nothing.INSTANCE = new Nothing();
        }
    }
}
