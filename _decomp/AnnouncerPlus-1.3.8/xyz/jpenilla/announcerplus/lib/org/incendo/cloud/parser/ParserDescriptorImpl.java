// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import javax.annotation.Nullable;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "ParserDescriptor", generator = "Immutables")
@Immutable
final class ParserDescriptorImpl<C, T> implements ParserDescriptor<C, T>
{
    private final ArgumentParser<C, T> parser;
    private final TypeToken<T> valueType;
    
    private ParserDescriptorImpl(final ArgumentParser<C, T> parser, final TypeToken<T> valueType) {
        this.parser = Objects.requireNonNull(parser, "parser");
        this.valueType = Objects.requireNonNull(valueType, "valueType");
    }
    
    private ParserDescriptorImpl(final ParserDescriptorImpl<C, T> original, final ArgumentParser<C, T> parser, final TypeToken<T> valueType) {
        this.parser = parser;
        this.valueType = valueType;
    }
    
    @Override
    public ArgumentParser<C, T> parser() {
        return this.parser;
    }
    
    @Override
    public TypeToken<T> valueType() {
        return this.valueType;
    }
    
    public final ParserDescriptorImpl<C, T> withParser(final ArgumentParser<C, T> value) {
        if (this.parser == value) {
            return this;
        }
        final ArgumentParser<C, T> newValue = Objects.requireNonNull(value, "parser");
        return new ParserDescriptorImpl<C, T>(this, newValue, this.valueType);
    }
    
    public final ParserDescriptorImpl<C, T> withValueType(final TypeToken<T> value) {
        if (this.valueType == value) {
            return this;
        }
        final TypeToken<T> newValue = Objects.requireNonNull(value, "valueType");
        return new ParserDescriptorImpl<C, T>(this, this.parser, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof ParserDescriptorImpl && this.equalTo(0, (ParserDescriptorImpl<?, ?>)another));
    }
    
    private boolean equalTo(final int synthetic, final ParserDescriptorImpl<?, ?> another) {
        return this.parser.equals(another.parser) && this.valueType.equals(another.valueType);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.parser.hashCode();
        h += (h << 5) + this.valueType.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "ParserDescriptor{parser=" + this.parser + ", valueType=" + this.valueType + "}";
    }
    
    public static <C, T> ParserDescriptorImpl<C, T> of(final ArgumentParser<C, T> parser, final TypeToken<T> valueType) {
        return new ParserDescriptorImpl<C, T>(parser, valueType);
    }
    
    public static <C, T> ParserDescriptorImpl<C, T> copyOf(final ParserDescriptor<C, T> instance) {
        if (instance instanceof ParserDescriptorImpl) {
            return (ParserDescriptorImpl)instance;
        }
        return of(instance.parser(), instance.valueType());
    }
}
