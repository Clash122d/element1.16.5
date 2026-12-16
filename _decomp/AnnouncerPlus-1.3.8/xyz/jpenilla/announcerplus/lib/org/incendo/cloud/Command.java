// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.PredicatePermission;
import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate.AggregateParserTripletBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Triplet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate.AggregateParserPairBuilder;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate.AggregateParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.DefaultValue;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlag;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlagParser;
import java.util.Collection;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.LiteralParser;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import java.util.Iterator;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.CommandDescription;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.meta.CommandMeta;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutionHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class Command<C>
{
    private final List<CommandComponent<C>> components;
    private final CommandComponent<C> flagComponent;
    private final CommandExecutionHandler<C> commandExecutionHandler;
    private final Type senderType;
    private final Permission permission;
    private final CommandMeta commandMeta;
    private final CommandDescription commandDescription;
    
    @API(status = API.Status.INTERNAL)
    public Command(final List<CommandComponent<C>> commandComponents, final CommandExecutionHandler<C> commandExecutionHandler, final Type senderType, final Permission permission, final CommandMeta commandMeta, final CommandDescription commandDescription) {
        this.components = Objects.requireNonNull(commandComponents, "Command components may not be null");
        if (this.components.isEmpty()) {
            throw new IllegalArgumentException("At least one command component is required");
        }
        this.flagComponent = this.components.stream().filter(ca -> ca.type() == CommandComponent.ComponentType.FLAG).findFirst().orElse(null);
        boolean foundOptional = false;
        for (final CommandComponent<C> component : this.components) {
            if (component.name().isEmpty()) {
                throw new IllegalArgumentException("Component names may not be empty");
            }
            if (foundOptional && component.required()) {
                throw new IllegalArgumentException(String.format("Command component '%s' cannot be placed after an optional argument", component.name()));
            }
            if (component.required()) {
                continue;
            }
            foundOptional = true;
        }
        this.commandExecutionHandler = commandExecutionHandler;
        this.senderType = senderType;
        this.permission = permission;
        this.commandMeta = commandMeta;
        this.commandDescription = commandDescription;
    }
    
    @API(status = API.Status.STABLE)
    public static <C> Builder<C> newBuilder(final String commandName, final CommandMeta commandMeta, final Description description, final String... aliases) {
        final List<CommandComponent<C>> commands = new ArrayList<CommandComponent<C>>();
        final ParserDescriptor<C, String> staticParser = LiteralParser.literal(commandName, aliases);
        commands.add((CommandComponent<C>)CommandComponent.builder(commandName, (ParserDescriptor<? super Object, String>)staticParser).description(description).build());
        return new Builder<C>((CommandManager)null, commandMeta, (Type)null, (List)commands, (CommandExecutionHandler)CommandExecutionHandler.noOpCommandExecutionHandler(), Permission.empty(), (Collection)Collections.emptyList(), CommandDescription.empty());
    }
    
    public static <C> Builder<C> newBuilder(final String commandName, final CommandMeta commandMeta, final String... aliases) {
        final List<CommandComponent<C>> commands = new ArrayList<CommandComponent<C>>();
        final ParserDescriptor<C, String> staticParser = LiteralParser.literal(commandName, aliases);
        commands.add((CommandComponent<C>)CommandComponent.builder().name(commandName).parser((ParserDescriptor<? super Object, String>)staticParser).build());
        return new Builder<C>((CommandManager)null, commandMeta, (Type)null, (List)commands, (CommandExecutionHandler)CommandExecutionHandler.noOpCommandExecutionHandler(), Permission.empty(), (Collection)Collections.emptyList(), CommandDescription.empty());
    }
    
    @API(status = API.Status.STABLE)
    public List<CommandComponent<C>> components() {
        return new ArrayList<CommandComponent<C>>(this.components);
    }
    
    @API(status = API.Status.STABLE)
    public CommandComponent<C> rootComponent() {
        return this.components.get(0);
    }
    
    @API(status = API.Status.EXPERIMENTAL)
    public List<CommandComponent<C>> nonFlagArguments() {
        final List<CommandComponent<C>> components = new ArrayList<CommandComponent<C>>(this.components);
        if (this.flagComponent() != null) {
            components.remove(this.flagComponent());
        }
        return components;
    }
    
    @API(status = API.Status.STABLE)
    public CommandComponent<C> flagComponent() {
        return this.flagComponent;
    }
    
    @API(status = API.Status.STABLE)
    public CommandFlagParser<C> flagParser() {
        final CommandComponent<C> flagComponent = this.flagComponent();
        if (flagComponent == null) {
            return null;
        }
        return (CommandFlagParser)flagComponent.parser();
    }
    
    @API(status = API.Status.STABLE)
    public CommandExecutionHandler<C> commandExecutionHandler() {
        return this.commandExecutionHandler;
    }
    
    @API(status = API.Status.STABLE)
    public Optional<TypeToken<? extends C>> senderType() {
        if (this.senderType == null) {
            return Optional.empty();
        }
        return Optional.of(TypeToken.get(this.senderType));
    }
    
    @API(status = API.Status.STABLE)
    public Permission commandPermission() {
        return this.permission;
    }
    
    @API(status = API.Status.STABLE)
    public CommandMeta commandMeta() {
        return this.commandMeta;
    }
    
    @API(status = API.Status.STABLE)
    public CommandDescription commandDescription() {
        return this.commandDescription;
    }
    
    @Override
    public final String toString() {
        final StringBuilder stringBuilder = new StringBuilder();
        for (final CommandComponent<C> component : this.components()) {
            stringBuilder.append(component.name()).append(' ');
        }
        final String build = stringBuilder.toString();
        return build.substring(0, build.length() - 1);
    }
    
    @API(status = API.Status.STABLE)
    public static final class Builder<C>
    {
        private final CommandMeta commandMeta;
        private final List<CommandComponent<C>> commandComponents;
        private final CommandExecutionHandler<C> commandExecutionHandler;
        private final Type senderType;
        private final Permission permission;
        private final CommandManager<C> commandManager;
        private final Collection<CommandFlag<?>> flags;
        private final CommandDescription commandDescription;
        
        private Builder(final CommandManager<C> commandManager, final CommandMeta commandMeta, final Type senderType, final List<CommandComponent<C>> commandComponents, final CommandExecutionHandler<C> commandExecutionHandler, final Permission permission, final Collection<CommandFlag<?>> flags, final CommandDescription commandDescription) {
            this.commandManager = commandManager;
            this.senderType = senderType;
            this.commandComponents = Objects.requireNonNull(commandComponents, "Components may not be null");
            this.commandExecutionHandler = Objects.requireNonNull(commandExecutionHandler, "Execution handler may not be null");
            this.permission = Objects.requireNonNull(permission, "Permission may not be null");
            this.commandMeta = Objects.requireNonNull(commandMeta, "Meta may not be null");
            this.flags = Objects.requireNonNull(flags, "Flags may not be null");
            this.commandDescription = Objects.requireNonNull(commandDescription, "Command description may not be null");
        }
        
        @API(status = API.Status.STABLE)
        public TypeToken<? extends C> senderType() {
            if (this.senderType == null) {
                return null;
            }
            return (TypeToken<? extends C>)TypeToken.get(this.senderType);
        }
        
        @API(status = API.Status.STABLE)
        public Permission commandPermission() {
            return this.permission;
        }
        
        @API(status = API.Status.STABLE)
        public CommandMeta meta() {
            return this.commandMeta;
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C> apply(final Applicable<C> applicable) {
            return applicable.applyToCommandBuilder(this);
        }
        
        @API(status = API.Status.STABLE)
        public <V> Builder<C> meta(final CloudKey<V> key, final V value) {
            final CommandMeta commandMeta = CommandMeta.builder().with(this.commandMeta).with(key, value).build();
            return new Builder<C>(this.commandManager, commandMeta, this.senderType, this.commandComponents, this.commandExecutionHandler, this.permission, this.flags, this.commandDescription);
        }
        
        public Builder<C> manager(final CommandManager<C> commandManager) {
            return new Builder<C>(commandManager, this.commandMeta, this.senderType, this.commandComponents, this.commandExecutionHandler, this.permission, this.flags, this.commandDescription);
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C> commandDescription(final CommandDescription commandDescription) {
            return new Builder<C>(this.commandManager, this.commandMeta, this.senderType, this.commandComponents, this.commandExecutionHandler, this.permission, this.flags, commandDescription);
        }
        
        public CommandDescription commandDescription() {
            return this.commandDescription;
        }
        
        public Builder<C> commandDescription(final Description commandDescription) {
            return this.commandDescription(CommandDescription.commandDescription(commandDescription));
        }
        
        public Builder<C> commandDescription(final Description commandDescription, final Description verboseCommandDescription) {
            return this.commandDescription(CommandDescription.commandDescription(commandDescription, verboseCommandDescription));
        }
        
        public Builder<C> literal(final String main, final String... aliases) {
            return this.required(main, LiteralParser.literal(main, aliases));
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C> literal(final String main, final Description description, final String... aliases) {
            return this.required(main, LiteralParser.literal(main, aliases), description);
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final String name, final CommandComponent.Builder<? super C, T> builder) {
            return this.argument(builder.name(name).required());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final CommandComponent.Builder<? super C, T> builder) {
            return this.argument(builder.name(name).optional());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final CommandComponent.Builder<? super C, T> builder) {
            return this.argument((CommandComponent.Builder<? super C, Object>)builder.required());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CommandComponent.Builder<? super C, T> builder) {
            return this.argument((CommandComponent.Builder<? super C, Object>)builder.optional());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final String name, final ParserDescriptor<? super C, T> parser) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final String name, final ParserDescriptor<? super C, T> parser, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final Description description) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final Description description, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final String name, final ParserDescriptor<? super C, T> parser, final Description description) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> required(final String name, final ParserDescriptor<? super C, T> parser, final Description description, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional().build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional().suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional().build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional().suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser, final Description description) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).optional().build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser, final Description description, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).optional().suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final Description description) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).optional().build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final Description description, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).description(description).optional().suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue, final Description description) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).description(description).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final String name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue, final Description description, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).description(description).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue, final Description description) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).description(description).build());
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> optional(final CloudKey<T> name, final ParserDescriptor<? super C, T> parser, final DefaultValue<? super C, T> defaultValue, final Description description, final SuggestionProvider<? super C> suggestions) {
            return this.argument((CommandComponent<? super C>)CommandComponent.builder(name, (ParserDescriptor<? super Object, T>)parser).optional((DefaultValue<? super Object, T>)defaultValue).description(description).suggestionProvider((SuggestionProvider<? super Object>)suggestions).build());
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C> argument(final CommandComponent<? super C> argument) {
            final List<CommandComponent<C>> commandComponents = new ArrayList<CommandComponent<C>>(this.commandComponents);
            commandComponents.add((CommandComponent<C>)argument);
            return new Builder<C>(this.commandManager, this.commandMeta, this.senderType, commandComponents, this.commandExecutionHandler, this.permission, this.flags, this.commandDescription);
        }
        
        @API(status = API.Status.STABLE)
        public <T> Builder<C> argument(final CommandComponent.Builder<? super C, T> builder) {
            if (this.commandManager != null) {
                return this.argument((CommandComponent<? super C>)builder.commandManager(this.commandManager).build());
            }
            return this.argument((CommandComponent<? super C>)builder.build());
        }
        
        @API(status = API.Status.STABLE)
        public <U, V> Builder<C> requiredArgumentPair(final String name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V> Builder<C> requiredArgumentPair(final CloudKey<Pair<U, V>> name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V> Builder<C> optionalArgumentPair(final String name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V> Builder<C> optionalArgumentPair(final CloudKey<Pair<U, V>> name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, O> Builder<C> requiredArgumentPair(final String name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final AggregateParserPairBuilder.Mapper<C, U, V, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).withMapper(outputType, mapper).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, O> Builder<C> requiredArgumentPair(final CloudKey<O> name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final AggregateParserPairBuilder.Mapper<C, U, V, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).withMapper(outputType, mapper).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, O> Builder<C> optionalArgumentPair(final String name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final AggregateParserPairBuilder.Mapper<C, U, V, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).withMapper(outputType, mapper).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, O> Builder<C> optionalArgumentPair(final CloudKey<O> name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final AggregateParserPairBuilder.Mapper<C, U, V, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.pairBuilder(firstName, firstParser, secondName, secondParser).withMapper(outputType, mapper).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W> Builder<C> requiredArgumentTriplet(final String name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W> Builder<C> requiredArgumentTriplet(final CloudKey<Triplet<U, V, W>> name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W> Builder<C> optionalArgumentTriplet(final String name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W> Builder<C> optionalArgumentTriplet(final CloudKey<Triplet<U, V, W>> name, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W, O> Builder<C> requiredArgumentTriplet(final String name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final AggregateParserTripletBuilder.Mapper<C, U, V, W, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).withMapper(outputType, mapper).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W, O> Builder<C> requiredArgumentTriplet(final CloudKey<O> name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final AggregateParserTripletBuilder.Mapper<C, U, V, W, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.required(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).withMapper(outputType, mapper).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W, O> Builder<C> optionalArgumentTriplet(final String name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final AggregateParserTripletBuilder.Mapper<C, U, V, W, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).withMapper(outputType, mapper).build(), description);
        }
        
        @API(status = API.Status.STABLE)
        public <U, V, W, O> Builder<C> optionalArgumentTriplet(final CloudKey<O> name, final TypeToken<O> outputType, final String firstName, final ParserDescriptor<C, U> firstParser, final String secondName, final ParserDescriptor<C, V> secondParser, final String thirdName, final ParserDescriptor<C, W> thirdParser, final AggregateParserTripletBuilder.Mapper<C, U, V, W, O> mapper, final Description description) {
            if (this.commandManager == null) {
                throw new IllegalStateException("This cannot be called from a command that has no command manager attached");
            }
            return this.optional(name, AggregateParser.tripletBuilder(firstName, firstParser, secondName, secondParser, thirdName, thirdParser).withMapper(outputType, mapper).build(), description);
        }
        
        public Builder<C> handler(final CommandExecutionHandler<C> commandExecutionHandler) {
            return new Builder<C>(this.commandManager, this.commandMeta, this.senderType, this.commandComponents, commandExecutionHandler, this.permission, this.flags, this.commandDescription);
        }
        
        public Builder<C> futureHandler(final CommandExecutionHandler.FutureCommandExecutionHandler<C> commandExecutionHandler) {
            return this.handler(commandExecutionHandler);
        }
        
        @API(status = API.Status.STABLE)
        public CommandExecutionHandler<C> handler() {
            return this.commandExecutionHandler;
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C> prependHandler(final CommandExecutionHandler<C> handler) {
            return this.handler(CommandExecutionHandler.delegatingExecutionHandler((List<CommandExecutionHandler<C>>)Arrays.asList(handler, this.handler())));
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C> appendHandler(final CommandExecutionHandler<C> handler) {
            return this.handler(CommandExecutionHandler.delegatingExecutionHandler((List<CommandExecutionHandler<C>>)Arrays.asList(this.handler(), handler)));
        }
        
        public <N extends C> Builder<N> senderType(final Class<? extends N> senderType) {
            return this.senderType((TypeToken<? extends N>)TypeToken.get((Class<? extends N>)senderType));
        }
        
        public <N extends C> Builder<N> senderType(final TypeToken<? extends N> senderType) {
            return new Builder<N>((CommandManager<N>)this.commandManager, this.commandMeta, senderType.getType(), (List<CommandComponent<N>>)this.commandComponents, (CommandExecutionHandler<N>)this.commandExecutionHandler, this.permission, this.flags, this.commandDescription);
        }
        
        public Builder<C> permission(final Permission permission) {
            return new Builder<C>(this.commandManager, this.commandMeta, this.senderType, this.commandComponents, this.commandExecutionHandler, permission, this.flags, this.commandDescription);
        }
        
        public Builder<C> permission(final PredicatePermission<C> permission) {
            return new Builder<C>(this.commandManager, this.commandMeta, this.senderType, this.commandComponents, this.commandExecutionHandler, permission, this.flags, this.commandDescription);
        }
        
        public Builder<C> permission(final String permission) {
            return new Builder<C>(this.commandManager, this.commandMeta, this.senderType, this.commandComponents, this.commandExecutionHandler, Permission.of(permission), this.flags, this.commandDescription);
        }
        
        public <N extends C> Builder<N> proxies(final Command<N> command) {
            Builder<N> builder;
            if (command.senderType().isPresent()) {
                builder = this.senderType((TypeToken<? extends N>)command.senderType().get());
            }
            else {
                builder = (Builder<N>)this;
            }
            for (final CommandComponent<N> component : command.components()) {
                if (component.type() == CommandComponent.ComponentType.LITERAL) {
                    continue;
                }
                builder = builder.argument(component);
            }
            if (this.permission.permissionString().isEmpty()) {
                builder = builder.permission(command.commandPermission());
            }
            return builder.handler(((Command<Object>)command).commandExecutionHandler);
        }
        
        public <T> Builder<C> flag(final CommandFlag<T> flag) {
            final List<CommandFlag<?>> flags = new ArrayList<CommandFlag<?>>(this.flags);
            flags.add(flag);
            return new Builder<C>(this.commandManager, this.commandMeta, this.senderType, this.commandComponents, this.commandExecutionHandler, this.permission, (Collection<CommandFlag<?>>)Collections.unmodifiableList((List<?>)flags), this.commandDescription);
        }
        
        public <T> Builder<C> flag(final CommandFlag.Builder<C, T> builder) {
            return this.flag(builder.build());
        }
        
        public Command<C> build() {
            final List<CommandComponent<C>> commandComponents = new ArrayList<CommandComponent<C>>(this.commandComponents);
            if (!this.flags.isEmpty()) {
                final CommandFlagParser<C> flagParser = new CommandFlagParser<C>(this.flags);
                final CommandComponent<C> flagComponent = (CommandComponent<C>)CommandComponent.builder().name("flags").parser((ArgumentParser<? super Object, Object>)flagParser).valueType(Object.class).description(Description.of("Command flags")).build();
                commandComponents.add(flagComponent);
            }
            return new Command<C>(Collections.unmodifiableList((List<? extends CommandComponent<C>>)commandComponents), this.commandExecutionHandler, this.senderType, this.permission, this.commandMeta, this.commandDescription);
        }
        
        @API(status = API.Status.STABLE)
        @FunctionalInterface
        public interface Applicable<C>
        {
            @API(status = API.Status.STABLE)
            Builder<C> applyToCommandBuilder(final Builder<C> builder);
        }
    }
}
