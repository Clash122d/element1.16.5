// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.datafixers;

import java.util.Iterator;
import java.util.Collection;
import blib.com.mojang.datafixers.functions.PointFreeRule;
import java.util.function.Consumer;
import java.util.function.Supplier;
import com.google.common.collect.ImmutableList;
import java.util.Objects;
import java.util.List;
import java.util.Optional;
import blib.com.mojang.datafixers.types.Type;

public interface TypeRewriteRule
{
     <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> p0);
    
    default TypeRewriteRule nop() {
        return Nop.INSTANCE;
    }
    
    default TypeRewriteRule seq(final List<TypeRewriteRule> rules) {
        return new Seq(rules);
    }
    
    default TypeRewriteRule seq(final TypeRewriteRule first, final TypeRewriteRule second) {
        if (Objects.equals(first, nop())) {
            return second;
        }
        if (Objects.equals(second, nop())) {
            return first;
        }
        return seq((List<TypeRewriteRule>)ImmutableList.of((Object)first, (Object)second));
    }
    
    default TypeRewriteRule seq(final TypeRewriteRule firstRule, final TypeRewriteRule... rules) {
        if (rules.length == 0) {
            return firstRule;
        }
        int lastRule;
        TypeRewriteRule tail;
        for (lastRule = rules.length - 1, tail = rules[lastRule]; lastRule > 0; --lastRule, tail = seq(rules[lastRule], tail)) {}
        return seq(firstRule, tail);
    }
    
    default TypeRewriteRule orElse(final TypeRewriteRule first, final TypeRewriteRule second) {
        return orElse(first, () -> second);
    }
    
    default TypeRewriteRule orElse(final TypeRewriteRule first, final Supplier<TypeRewriteRule> second) {
        return new OrElse(first, second);
    }
    
    default TypeRewriteRule all(final TypeRewriteRule rule, final boolean recurse, final boolean checkIndex) {
        return new All(rule, recurse, checkIndex);
    }
    
    default TypeRewriteRule one(final TypeRewriteRule rule) {
        return new One(rule);
    }
    
    default TypeRewriteRule once(final TypeRewriteRule rule) {
        return orElse(rule, () -> one(once(rule)));
    }
    
    default TypeRewriteRule checkOnce(final TypeRewriteRule rule, final Consumer<Type<?>> onFail) {
        return rule;
    }
    
    default TypeRewriteRule everywhere(final TypeRewriteRule rule, final PointFreeRule optimizationRule, final boolean recurse, final boolean checkIndex) {
        return new Everywhere(rule, optimizationRule, recurse, checkIndex);
    }
    
    default <B> TypeRewriteRule ifSame(final Type<B> targetType, final RewriteResult<B, ?> value) {
        return new IfSame<Object>(targetType, value);
    }
    
    public enum Nop implements TypeRewriteRule, Supplier<TypeRewriteRule>
    {
        INSTANCE;
        
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            return (Optional<RewriteResult<A, ?>>)Optional.of(RewriteResult.nop(type));
        }
        
        @Override
        public TypeRewriteRule get() {
            return this;
        }
    }
    
    public static final class Seq implements TypeRewriteRule
    {
        protected final List<TypeRewriteRule> rules;
        private final int hashCode;
        
        public Seq(final List<TypeRewriteRule> rules) {
            this.rules = (List<TypeRewriteRule>)ImmutableList.copyOf((Collection)rules);
            this.hashCode = this.rules.hashCode();
        }
        
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            RewriteResult<A, ?> result = (RewriteResult<A, ?>)RewriteResult.nop((Type<?>)type);
            for (final TypeRewriteRule rule : this.rules) {
                final Optional<RewriteResult<A, ?>> newResult = this.cap1(rule, result);
                if (!newResult.isPresent()) {
                    return Optional.empty();
                }
                result = newResult.get();
            }
            return Optional.of(result);
        }
        
        protected <A, B> Optional<RewriteResult<A, ?>> cap1(final TypeRewriteRule rule, final RewriteResult<A, B> f) {
            return rule.rewrite(f.view().newType()).map(s -> s.compose(f));
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Seq)) {
                return false;
            }
            final Seq that = (Seq)obj;
            return Objects.equals(this.rules, that.rules);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
    
    public static final class OrElse implements TypeRewriteRule
    {
        protected final TypeRewriteRule first;
        protected final Supplier<TypeRewriteRule> second;
        private final int hashCode;
        
        public OrElse(final TypeRewriteRule first, final Supplier<TypeRewriteRule> second) {
            this.first = first;
            this.second = second;
            this.hashCode = Objects.hash(first, second);
        }
        
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            final Optional<RewriteResult<A, ?>> view = this.first.rewrite(type);
            if (view.isPresent()) {
                return view;
            }
            return this.second.get().rewrite(type);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof OrElse)) {
                return false;
            }
            final OrElse that = (OrElse)obj;
            return Objects.equals(this.first, that.first) && Objects.equals(this.second, that.second);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
    
    public static class All implements TypeRewriteRule
    {
        private final TypeRewriteRule rule;
        private final boolean recurse;
        private final boolean checkIndex;
        private final int hashCode;
        
        public All(final TypeRewriteRule rule, final boolean recurse, final boolean checkIndex) {
            this.rule = rule;
            this.recurse = recurse;
            this.checkIndex = checkIndex;
            this.hashCode = Objects.hash(rule, recurse, checkIndex);
        }
        
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            return Optional.of(type.all(this.rule, this.recurse, this.checkIndex));
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof All)) {
                return false;
            }
            final All that = (All)obj;
            return Objects.equals(this.rule, that.rule) && this.recurse == that.recurse && this.checkIndex == that.checkIndex;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
    
    record One(TypeRewriteRule rule) implements TypeRewriteRule {
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            return type.one(this.rule);
        }
    }
    
    record CheckOnce(TypeRewriteRule rule, Consumer<Type<?>> onFail) implements TypeRewriteRule {
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            final Optional<RewriteResult<A, ?>> result = this.rule.rewrite(type);
            if (!result.isPresent() || result.get().view().isNop()) {
                this.onFail.accept(type);
            }
            return result;
        }
    }
    
    public static class Everywhere implements TypeRewriteRule
    {
        protected final TypeRewriteRule rule;
        protected final PointFreeRule optimizationRule;
        protected final boolean recurse;
        private final boolean checkIndex;
        private final int hashCode;
        
        public Everywhere(final TypeRewriteRule rule, final PointFreeRule optimizationRule, final boolean recurse, final boolean checkIndex) {
            this.rule = rule;
            this.optimizationRule = optimizationRule;
            this.recurse = recurse;
            this.checkIndex = checkIndex;
            this.hashCode = Objects.hash(rule, optimizationRule, recurse, checkIndex);
        }
        
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            return type.everywhere(this.rule, this.optimizationRule, this.recurse, this.checkIndex);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Everywhere)) {
                return false;
            }
            final Everywhere that = (Everywhere)obj;
            return Objects.equals(this.rule, that.rule) && Objects.equals(this.optimizationRule, that.optimizationRule) && this.recurse == that.recurse && this.checkIndex == that.checkIndex;
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
    
    public static class IfSame<B> implements TypeRewriteRule
    {
        private final Type<B> targetType;
        private final RewriteResult<B, ?> value;
        private final int hashCode;
        
        public IfSame(final Type<B> targetType, final RewriteResult<B, ?> value) {
            this.targetType = targetType;
            this.value = value;
            this.hashCode = Objects.hash(targetType, value);
        }
        
        @Override
        public <A> Optional<RewriteResult<A, ?>> rewrite(final Type<A> type) {
            return type.ifSame(this.targetType, this.value);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof IfSame)) {
                return false;
            }
            final IfSame<?> that = (IfSame<?>)obj;
            return Objects.equals(this.targetType, that.targetType) && Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            return this.hashCode;
        }
    }
}
