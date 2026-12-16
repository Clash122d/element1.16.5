// 
// Decompiled by Procyon v0.6.0
// 

package com.comphenix.protocol.wrappers;

import java.util.Optional;
import java.util.function.Function;

public abstract class Either<L, R>
{
    public abstract <T> T map(final Function<L, T> p0, final Function<R, T> p1);
    
    public abstract Optional<L> left();
    
    public abstract Optional<R> right();
    
    public static <L, R> Either<L, R> left(final L value) {
        return new Left<L, R>(value);
    }
    
    public static <L, R> Either<L, R> right(final R value) {
        return new Right<L, R>(value);
    }
    
    public static class Left<L, R> extends Either<L, R>
    {
        private final L value;
        
        protected Left(final L value) {
            this.value = value;
        }
        
        @Override
        public <T> T map(final Function<L, T> leftConsumer, final Function<R, T> rightConsumer) {
            return leftConsumer.apply(this.value);
        }
        
        @Override
        public Optional<L> left() {
            return Optional.ofNullable(this.value);
        }
        
        @Override
        public Optional<R> right() {
            return Optional.empty();
        }
    }
    
    public static class Right<L, R> extends Either<L, R>
    {
        private final R value;
        
        protected Right(final R value) {
            this.value = value;
        }
        
        @Override
        public <T> T map(final Function<L, T> leftConsumer, final Function<R, T> rightConsumer) {
            return rightConsumer.apply(this.value);
        }
        
        @Override
        public Optional<L> left() {
            return Optional.empty();
        }
        
        @Override
        public Optional<R> right() {
            return Optional.ofNullable(this.value);
        }
    }
}
