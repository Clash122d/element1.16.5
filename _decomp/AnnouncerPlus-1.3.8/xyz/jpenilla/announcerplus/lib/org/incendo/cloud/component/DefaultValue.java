// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Objects;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@FunctionalInterface
public interface DefaultValue<C, T>
{
    default <C, T> DefaultValue<C, T> constant(final T value) {
        return new ConstantDefaultValue<C, T>((Object)Objects.requireNonNull(value, "value"));
    }
    
    default <C, T> DefaultValue<C, T> dynamic(final DefaultValueProvider<C, T> expression) {
        Objects.requireNonNull(expression, "expression");
        return failableDynamic(ctx -> ArgumentParseResult.success(expression.evaluateDefault(ctx)));
    }
    
    default <C, T> DefaultValue<C, T> failableDynamic(final DefaultValue<C, T> expression) {
        return new DynamicDefaultValue<C, T>((DefaultValue)Objects.requireNonNull(expression, "expression"));
    }
    
    default <C, T> DefaultValue<C, T> parsed(final String value) {
        return new ParsedDefaultValue<C, T>(value);
    }
    
    ArgumentParseResult<T> evaluateDefault(final CommandContext<C> context);
    
    public static final class ConstantDefaultValue<C, T> implements DefaultValue<C, T>
    {
        private final ArgumentParseResult<T> value;
        
        private ConstantDefaultValue(final T value) {
            this.value = ArgumentParseResult.success(value);
        }
        
        @Override
        public ArgumentParseResult<T> evaluateDefault(final CommandContext<C> context) {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            final ConstantDefaultValue<?, ?> that = (ConstantDefaultValue<?, ?>)object;
            return Objects.equals(this.value.parsedValue().get(), that.value.parsedValue().get());
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.value);
        }
    }
    
    public static final class DynamicDefaultValue<C, T> implements DefaultValue<C, T>
    {
        private final DefaultValue<C, T> defaultValue;
        
        private DynamicDefaultValue(final DefaultValue<C, T> defaultValue) {
            this.defaultValue = defaultValue;
        }
        
        @Override
        public ArgumentParseResult<T> evaluateDefault(final CommandContext<C> context) {
            return this.defaultValue.evaluateDefault(context);
        }
        
        @Override
        public boolean equals(final Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            final DynamicDefaultValue<?, ?> that = (DynamicDefaultValue<?, ?>)object;
            return Objects.equals(this.defaultValue, that.defaultValue);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.defaultValue);
        }
    }
    
    public static final class ParsedDefaultValue<C, T> implements DefaultValue<C, T>
    {
        private final String value;
        
        private ParsedDefaultValue(final String string) {
            this.value = string;
        }
        
        @Override
        public ArgumentParseResult<T> evaluateDefault(final CommandContext<C> context) {
            throw new UnsupportedOperationException();
        }
        
        public String value() {
            return this.value;
        }
        
        @Override
        public boolean equals(final Object object) {
            if (this == object) {
                return true;
            }
            if (object == null || this.getClass() != object.getClass()) {
                return false;
            }
            final ParsedDefaultValue<?, ?> that = (ParsedDefaultValue<?, ?>)object;
            return Objects.equals(this.value, that.value);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.value);
        }
    }
    
    @API(status = API.Status.STABLE)
    @FunctionalInterface
    public interface DefaultValueProvider<C, T>
    {
        T evaluateDefault(final CommandContext<C> context);
    }
}
