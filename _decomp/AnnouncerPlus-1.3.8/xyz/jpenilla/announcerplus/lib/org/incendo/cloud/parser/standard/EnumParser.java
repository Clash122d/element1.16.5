// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionKeys;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.parsing.ParserException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Locale;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Set;
import java.util.Collections;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.EnumSet;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.BlockingSuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.STABLE)
public final class EnumParser<C, E extends Enum<E>> implements ArgumentParser<C, E>, BlockingSuggestionProvider.Strings<C>
{
    private final Class<E> enumClass;
    private final EnumSet<E> acceptedValues;
    
    @API(status = API.Status.STABLE)
    public static <C, E extends Enum<E>> ParserDescriptor<C, E> enumParser(final Class<E> enumClass) {
        return ParserDescriptor.of(new EnumParser<C, E>(enumClass), enumClass);
    }
    
    @API(status = API.Status.STABLE)
    public static <C, E extends Enum<E>> CommandComponent.Builder<C, E> enumComponent(final Class<E> enumClass) {
        return CommandComponent.builder().parser(enumParser(enumClass));
    }
    
    public EnumParser(final Class<E> enumClass) {
        this.enumClass = enumClass;
        this.acceptedValues = EnumSet.allOf(enumClass);
    }
    
    public Class<E> enumClass() {
        return this.enumClass;
    }
    
    public Collection<E> acceptedValues() {
        return (Collection<E>)Collections.unmodifiableSet((Set<?>)this.acceptedValues);
    }
    
    @Override
    public ArgumentParseResult<E> parse(final CommandContext<C> commandContext, final CommandInput commandInput) {
        final String input = commandInput.readString();
        for (final E value : this.acceptedValues) {
            if (value.name().equalsIgnoreCase(input)) {
                return ArgumentParseResult.success(value);
            }
        }
        return ArgumentParseResult.failure(new EnumParseException(input, this.enumClass, commandContext));
    }
    
    @Override
    public Iterable<String> stringSuggestions(final CommandContext<C> commandContext, final CommandInput input) {
        return EnumSet.allOf(this.enumClass).stream().map(e -> e.name().toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, Iterable<String>>)Collectors.toList());
    }
    
    @API(status = API.Status.STABLE)
    public static final class EnumParseException extends ParserException
    {
        private final String input;
        private final Class<? extends Enum<?>> enumClass;
        
        public EnumParseException(final String input, final Class<? extends Enum<?>> enumClass, final CommandContext<?> context) {
            super(EnumParser.class, context, StandardCaptionKeys.ARGUMENT_PARSE_FAILURE_ENUM, new CaptionVariable[] { CaptionVariable.of("input", input), CaptionVariable.of("acceptableValues", join(enumClass)) });
            this.input = input;
            this.enumClass = enumClass;
        }
        
        private static String join(final Class<? extends Enum> clazz) {
            final EnumSet<?> enumSet = EnumSet.allOf((Class<?>)clazz);
            return enumSet.stream().map(e -> e.toString().toLowerCase(Locale.ROOT)).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
        }
        
        public String input() {
            return this.input;
        }
        
        public Class<? extends Enum<?>> enumClass() {
            return this.enumClass;
        }
        
        @Override
        public boolean equals(final Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || this.getClass() != o.getClass()) {
                return false;
            }
            final EnumParseException that = (EnumParseException)o;
            return this.input.equals(that.input) && this.enumClass.equals(that.enumClass);
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.input, this.enumClass);
        }
    }
}
