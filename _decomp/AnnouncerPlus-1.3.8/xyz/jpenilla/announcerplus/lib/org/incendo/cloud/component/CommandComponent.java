// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlagParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserParameters;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.CommandManager;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Objects;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.LiteralParser;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.preprocessor.ComponentPreprocessor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Describable;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.preprocessor.PreprocessorHolder;

@API(status = API.Status.STABLE)
public class CommandComponent<C> implements Comparable<CommandComponent<C>>, PreprocessorHolder<C>, Describable
{
    private final String name;
    private final ArgumentParser<C, ?> parser;
    private final Description description;
    private final ComponentType componentType;
    private final DefaultValue<C, ?> defaultValue;
    private final TypeToken<?> valueType;
    private final SuggestionProvider<C> suggestionProvider;
    private final Collection<ComponentPreprocessor<C>> componentPreprocessors;
    
    public static <C, T> Builder<C, T> builder() {
        return new Builder<C, T>();
    }
    
    public static <C, T> Builder<C, T> builder(final String name, final ParserDescriptor<? super C, T> parserDescriptor) {
        return builder().name(name).parser(parserDescriptor);
    }
    
    public static <C, T> Builder<C, T> builder(final CloudKey<T> name, final ParserDescriptor<? super C, T> parserDescriptor) {
        return builder().key(name).parser(parserDescriptor);
    }
    
    public static <C, T> Builder<C, T> ofType(final Class<T> clazz, final String name) {
        return builder().valueType(clazz).name(name);
    }
    
    CommandComponent(final String name, final ArgumentParser<C, ?> parser, final TypeToken<?> valueType, final Description description, final ComponentType componentType, final DefaultValue<C, ?> defaultValue, final SuggestionProvider<C> suggestionProvider, final Collection<ComponentPreprocessor<C>> componentPreprocessors) {
        this.name = name;
        this.parser = parser;
        this.valueType = valueType;
        this.componentType = componentType;
        this.description = description;
        this.defaultValue = defaultValue;
        this.suggestionProvider = suggestionProvider;
        this.componentPreprocessors = new ArrayList<ComponentPreprocessor<C>>(componentPreprocessors);
    }
    
    public TypeToken<?> valueType() {
        return this.valueType;
    }
    
    public ArgumentParser<C, ?> parser() {
        return this.parser;
    }
    
    public final String name() {
        return this.name;
    }
    
    public final Collection<String> aliases() {
        if (this.parser() instanceof LiteralParser) {
            return ((LiteralParser)this.parser()).aliases();
        }
        return (Collection<String>)Collections.emptyList();
    }
    
    public final Collection<String> alternativeAliases() {
        if (this.parser() instanceof LiteralParser) {
            return ((LiteralParser)this.parser()).alternativeAliases();
        }
        return (Collection<String>)Collections.emptyList();
    }
    
    @Override
    public final Description description() {
        return this.description;
    }
    
    public final boolean required() {
        return this.componentType.required();
    }
    
    public final boolean optional() {
        return this.componentType.optional();
    }
    
    public final ComponentType type() {
        return this.componentType;
    }
    
    public DefaultValue<C, ?> defaultValue() {
        return this.defaultValue;
    }
    
    public final boolean hasDefaultValue() {
        return this.optional() && this.defaultValue() != null;
    }
    
    public final SuggestionProvider<C> suggestionProvider() {
        return this.suggestionProvider;
    }
    
    public final CommandComponent<C> addPreprocessor(final ComponentPreprocessor<C> preprocessor) {
        this.componentPreprocessors.add(Objects.requireNonNull(preprocessor, "preprocessor"));
        return this;
    }
    
    public final ArgumentParseResult<Boolean> preprocess(final CommandContext<C> context, final CommandInput input) {
        for (final ComponentPreprocessor<C> preprocessor : this.componentPreprocessors) {
            final ArgumentParseResult<Boolean> result = preprocessor.preprocess(context, input);
            if (result.failure().isPresent()) {
                return result;
            }
        }
        return ArgumentParseResult.success(true);
    }
    
    @Override
    public final Collection<ComponentPreprocessor<C>> preprocessors() {
        return Collections.unmodifiableCollection((Collection<? extends ComponentPreprocessor<C>>)this.componentPreprocessors);
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.name(), this.valueType());
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof CommandComponent) {
            final CommandComponent<?> that = (CommandComponent<?>)o;
            return this.name().equals(that.name()) && this.valueType().equals(that.valueType());
        }
        return false;
    }
    
    @Override
    public final String toString() {
        return String.format("%s{name=%s,type=%s,valueType=%s", this.getClass().getSimpleName(), this.name(), this.type(), this.valueType().getType().getTypeName());
    }
    
    @Override
    public final int compareTo(final CommandComponent<C> other) {
        if (this.type() == ComponentType.LITERAL) {
            if (other.type() == ComponentType.LITERAL) {
                return this.name().compareTo(other.name());
            }
            return -1;
        }
        else {
            if (other.type() == ComponentType.LITERAL) {
                return 1;
            }
            return 0;
        }
    }
    
    @API(status = API.Status.STABLE)
    public static class Builder<C, T>
    {
        private CommandManager<C> commandManager;
        private String name;
        private ArgumentParser<C, T> parser;
        private Description description;
        private boolean required;
        private DefaultValue<C, ?> defaultValue;
        private TypeToken<T> valueType;
        private SuggestionProvider<C> suggestionProvider;
        private final Collection<ComponentPreprocessor<C>> componentPreprocessors;
        
        protected Builder() {
            this.description = Description.empty();
            this.required = true;
            this.componentPreprocessors = new ArrayList<ComponentPreprocessor<C>>();
        }
        
        public Builder<C, T> commandManager(final CommandManager<C> commandManager) {
            this.commandManager = commandManager;
            return this;
        }
        
        public Builder<C, T> key(final CloudKey<T> cloudKey) {
            return this.name(cloudKey.name()).valueType(cloudKey.type());
        }
        
        public String name() {
            return this.name;
        }
        
        public Builder<C, T> name(final String name) {
            this.name = Objects.requireNonNull(name, "name");
            return this;
        }
        
        public Builder<C, T> valueType(final TypeToken<T> valueType) {
            this.valueType = Objects.requireNonNull(valueType, "valueType");
            return this;
        }
        
        public Builder<C, T> valueType(final Class<T> valueType) {
            return this.valueType(TypeToken.get(valueType));
        }
        
        public ParserDescriptor<C, T> parser() {
            if (this.valueType == null || this.parser == null) {
                return null;
            }
            return ParserDescriptor.of(this.parser, this.valueType);
        }
        
        public Builder<C, T> parser(final ParserDescriptor<? super C, T> parserDescriptor) {
            return this.parser(parserDescriptor.parser()).valueType(parserDescriptor.valueType());
        }
        
        public DefaultValue<C, T> defaultValue() {
            if (this.defaultValue == null) {
                return null;
            }
            return (DefaultValue<C, T>)this.defaultValue;
        }
        
        public Builder<C, T> defaultValue(final DefaultValue<? super C, T> defaultValue) {
            this.defaultValue = (DefaultValue<C, ?>)defaultValue;
            return this;
        }
        
        public Builder<C, T> required(final boolean required) {
            this.required = required;
            return this;
        }
        
        public Builder<C, T> required() {
            return this.required(true);
        }
        
        public Builder<C, T> optional() {
            return this.required(false);
        }
        
        public Builder<C, T> optional(final DefaultValue<? super C, T> defaultValue) {
            return this.optional().defaultValue(defaultValue);
        }
        
        public Description description() {
            return this.description;
        }
        
        public Builder<C, T> description(final Description description) {
            this.description = Objects.requireNonNull(description, "description");
            return this;
        }
        
        public SuggestionProvider<C> suggestionProvider() {
            return this.suggestionProvider;
        }
        
        public Builder<C, T> suggestionProvider(final SuggestionProvider<? super C> suggestionProvider) {
            this.suggestionProvider = (SuggestionProvider<C>)suggestionProvider;
            return this;
        }
        
        public Builder<C, T> preprocessor(final ComponentPreprocessor<? super C> preprocessor) {
            this.componentPreprocessors.add(Objects.requireNonNull(preprocessor, "preprocessor"));
            return this;
        }
        
        public Builder<C, T> preprocessors(final Collection<ComponentPreprocessor<C>> preprocessors) {
            this.componentPreprocessors.addAll(preprocessors);
            return this;
        }
        
        public Builder<C, T> parser(final ArgumentParser<? super C, T> parser) {
            this.parser = Objects.requireNonNull(parser, "parser");
            return this;
        }
        
        public TypedCommandComponent<C, T> build() {
            ArgumentParser<C, T> parser = null;
            if (this.parser != null) {
                parser = this.parser;
            }
            else if (this.commandManager != null) {
                parser = this.commandManager.parserRegistry().createParser(this.valueType, ParserParameters.empty()).orElse(null);
            }
            if (parser == null) {
                parser = ((ctx, input) -> ArgumentParseResult.failure(new UnsupportedOperationException("No parser was specified")));
            }
            ComponentType componentType;
            if (this.parser instanceof LiteralParser) {
                componentType = ComponentType.LITERAL;
            }
            else if (this.parser instanceof CommandFlagParser) {
                componentType = ComponentType.FLAG;
            }
            else if (this.required) {
                componentType = ComponentType.REQUIRED_VARIABLE;
            }
            else {
                componentType = ComponentType.OPTIONAL_VARIABLE;
            }
            SuggestionProvider<C> suggestionProvider;
            if (this.suggestionProvider == null) {
                suggestionProvider = parser.suggestionProvider();
            }
            else {
                suggestionProvider = this.suggestionProvider;
            }
            return new TypedCommandComponent<C, T>(Objects.requireNonNull(this.name, "name"), parser, Objects.requireNonNull(this.valueType, "valueType"), Objects.requireNonNull(this.description, "description"), componentType, this.defaultValue, suggestionProvider, Objects.requireNonNull(this.componentPreprocessors, "componentPreprocessors"));
        }
    }
    
    @API(status = API.Status.STABLE)
    public enum ComponentType
    {
        LITERAL(true), 
        REQUIRED_VARIABLE(true), 
        OPTIONAL_VARIABLE(false), 
        FLAG(false);
        
        private final boolean required;
        
        private ComponentType(final boolean required) {
            this.required = required;
        }
        
        public boolean required() {
            return this.required;
        }
        
        public boolean optional() {
            return !this.required;
        }
    }
}
