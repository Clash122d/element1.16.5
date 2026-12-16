// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.impl;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import java.util.stream.Stream;
import org.enginehub.piston.util.StreamHelper;
import org.enginehub.piston.CommandValue;
import java.util.function.Consumer;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.exception.NoSuchFlagException;
import java.util.Optional;
import org.enginehub.piston.util.ComponentHelper;
import org.enginehub.piston.config.ColorConfig;
import com.google.common.collect.ImmutableMap;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.enginehub.piston.part.SubCommandPart;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.ArgConsumingCommandPart;
import org.enginehub.piston.ArgBinding;
import java.util.Collection;
import org.enginehub.piston.exception.ConditionFailedException;
import org.enginehub.piston.converter.FailedConversion;
import java.util.function.Supplier;
import java.util.function.Predicate;
import java.util.Objects;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.converter.ArgumentConverter;
import org.enginehub.piston.exception.ConversionFailedException;
import org.enginehub.piston.part.ArgAcceptingCommandPart;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.exception.UsageException;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.CommandParameters;
import com.google.common.base.Preconditions;
import java.util.HashSet;
import org.enginehub.piston.Command;
import com.google.common.base.Strings;
import java.util.concurrent.ThreadLocalRandom;
import org.enginehub.piston.CommandParseResult;
import org.enginehub.piston.part.CommandArgument;
import javax.annotation.Nullable;
import org.enginehub.piston.part.CommandPart;
import com.google.common.collect.ImmutableSet;
import org.enginehub.piston.part.CommandFlag;
import java.util.Set;
import org.enginehub.piston.inject.InjectedValueAccess;
import java.util.ListIterator;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandMetadata;
import org.enginehub.piston.converter.ArgumentConverterAccess;
import org.apache.logging.log4j.Logger;

class CommandParser
{
    private static final Logger LOGGER;
    private static final ThreadLocal<String> PARSE_ID;
    private final ArgumentConverterAccess converters;
    private final CommandMetadata metadata;
    private final CommandParseResultImpl.Builder parseResult;
    private final CommandParametersImpl.Builder parameters;
    private final CommandInfoCache commandInfoCache;
    private final ImmutableList<String> arguments;
    private final ListIterator<String> argIter;
    private final InjectedValueAccess context;
    private final Set<CommandFlag> seenFlags;
    private ImmutableSet.Builder<CommandPart> argBindings;
    @Nullable
    private PerCommandDetails perCommandDetails;
    @Nullable
    private CommandArgument lastFailedOptional;
    @Nullable
    private CommandParseResult result;
    private boolean justUnconsumed;
    
    private static void log(final String message, final Object... args) {
        if (CommandParser.LOGGER.isDebugEnabled()) {
            CommandParser.LOGGER.debug("[" + CommandParser.PARSE_ID.get() + "]: " + message, args);
        }
    }
    
    private static String newId() {
        final long rng = ThreadLocalRandom.current().nextLong(0L, Long.MAX_VALUE);
        return Strings.padStart(Long.toString(rng, 36), 13, '0');
    }
    
    private static void logParseStart() {
        CommandParser.PARSE_ID.set(newId());
        log("started parsing", new Object[0]);
    }
    
    CommandParser(final ArgumentConverterAccess converters, final CommandInfoCache commandInfoCache, final Command initial, final CommandMetadata metadata, final InjectedValueAccess context) {
        this.parseResult = CommandParseResultImpl.builder();
        this.parameters = CommandParametersImpl.builder();
        this.seenFlags = new HashSet<CommandFlag>();
        this.argBindings = (ImmutableSet.Builder<CommandPart>)ImmutableSet.builder();
        this.commandInfoCache = commandInfoCache;
        this.converters = converters;
        this.metadata = metadata;
        this.arguments = metadata.getArguments();
        this.argIter = (ListIterator<String>)this.arguments.listIterator();
        this.context = context;
        this.switchToCommand(initial);
    }
    
    private void buildParseResult() {
        Preconditions.checkState(this.result == null, (Object)"Multiple calls to build final result");
        if (this.argBindings.build().size() > 0 && this.argIter.hasPrevious()) {
            this.bindArgument();
        }
        this.fillInDefaults();
        this.result = this.parseResult.parameters(this.parameters.metadata(this.metadata).injectedValues(this.context).converters(this.converters).build()).build();
    }
    
    private CommandParseResult getResult() {
        return (CommandParseResult)Preconditions.checkNotNull((Object)this.result, (Object)"Not finished parsing");
    }
    
    private UsageException usageException(final Component message) {
        this.buildParseResult();
        return new UsageException(message, this.getResult());
    }
    
    private UsageException notEnoughArgumentsException() {
        return this.usageException(TextComponent.of("Not enough arguments."));
    }
    
    private UsageException tooManyArgumentsException() {
        return this.usageException(TextComponent.of("Too many arguments."));
    }
    
    private ConversionFailedException conversionFailedException(final ArgAcceptingCommandPart nextArg, final String token) {
        final ArgumentConverter<?> converter = nextArg.getTypes().stream().map(k -> this.converters.getConverter((Key<Object>)k).orElse(null)).filter(Objects::nonNull).findFirst().orElseThrow((Supplier<? extends Throwable>)IllegalStateException::new);
        this.buildParseResult();
        return new ConversionFailedException(this.getResult(), nextArg.getTextRepresentation(), converter, (FailedConversion)converter.convert(token, this.context));
    }
    
    private ConditionFailedException conditionFailed() {
        this.buildParseResult();
        return new ConditionFailedException(this.getResult().getExecutionPath());
    }
    
    private boolean testCondition(final Command.Condition condition) {
        return condition.satisfied(this.context);
    }
    
    private PerCommandDetails perCommandDetails() {
        return Objects.requireNonNull(this.perCommandDetails);
    }
    
    private String currentArgument() {
        final int argumentIndex = this.argIter.previousIndex();
        if (argumentIndex < 0) {
            throw new IllegalStateException("No argument has been asked for yet");
        }
        return (String)this.arguments.get(argumentIndex);
    }
    
    private boolean hasNextArgument() {
        return this.argIter.hasNext();
    }
    
    private String nextArgument() {
        Preconditions.checkState(this.hasNextArgument(), (Object)"No next argument present, this call should be guarded with hasNextArgument");
        if (this.argIter.hasPrevious() && !this.justUnconsumed) {
            this.bindArgument();
        }
        this.justUnconsumed = false;
        final String next = this.argIter.next();
        this.argBindings = (ImmutableSet.Builder<CommandPart>)ImmutableSet.builder();
        return next;
    }
    
    private void bindArgument() {
        final ImmutableSet<CommandPart> binding = (ImmutableSet<CommandPart>)this.argBindings.build();
        Preconditions.checkState(!binding.isEmpty() || this.currentArgument().equals("--"), "Argument never bound: %s", (Object)this.currentArgument());
        this.parseResult.addArgument(ArgBindingImpl.builder().input(this.currentArgument()).parts((Collection<CommandPart>)binding).build());
    }
    
    private void unconsumeArgument() {
        Preconditions.checkState(this.argBindings.build().isEmpty(), "Argument already bound: %s", (Object)this.currentArgument());
        Preconditions.checkState(this.argIter.hasPrevious(), (Object)"Trying to unconsume nothing");
        this.argIter.previous();
        this.justUnconsumed = true;
    }
    
    private int remainingNonFlagArguments() {
        return (int)this.arguments.stream().skip(this.argIter.previousIndex()).filter(s -> !this.isFlag(s)).count();
    }
    
    private boolean hasNextPart() {
        return this.perCommandDetails().partIter.hasNext();
    }
    
    private ArgConsumingCommandPart nextPart() {
        Preconditions.checkState(this.hasNextPart(), (Object)"No next part, this call should be guarded with hasNextPart()");
        return this.perCommandDetails().partIter.next();
    }
    
    private void unconsumePart() {
        final ListIterator<ArgConsumingCommandPart> partIter = this.perCommandDetails().partIter;
        Preconditions.checkState(partIter.hasPrevious(), (Object)"Trying to unconsume nothing");
        partIter.previous();
    }
    
    private void bind(final CommandPart part) {
        this.argBindings.add((Object)part);
    }
    
    private void switchToCommand(final Command subCommand) {
        if (this.perCommandDetails != null) {
            this.fillInDefaults();
        }
        this.parseResult.addCommand(subCommand);
        this.perCommandDetails = new PerCommandDetails(this.commandInfoCache.getInfo(subCommand));
        if (!this.testCondition(subCommand.getCondition())) {
            throw this.conditionFailed();
        }
    }
    
    private void fillInDefaults() {
        for (final ArgAcceptingCommandPart part : this.perCommandDetails().defaultsNeeded) {
            this.addValueFull(part, v -> v.values((Collection<String>)part.getDefaults()));
        }
        for (final ArgAcceptingCommandFlag flag : this.perCommandDetails().argFlagsNeeded) {
            this.addValueFull(flag, v -> v.value(""));
        }
    }
    
    private void finalizeCommand() {
        final PerCommandDetails details = this.perCommandDetails();
        if (details.remainingRequiredParts > 0) {
            final Iterator<ArgConsumingCommandPart> requiredIter = (Iterator<ArgConsumingCommandPart>)Iterators.filter((Iterator)details.partIter, CommandPart::isRequired);
            if (requiredIter.hasNext()) {
                final ArgConsumingCommandPart missing = requiredIter.next();
                if (missing instanceof CommandArgument) {
                    throw this.usageException(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("Missing argument for ")).append(missing.getTextRepresentation())).append(TextComponent.of("."))).build());
                }
                Preconditions.checkState(missing instanceof SubCommandPart, "Unknown part interface: %s", (Object)missing.getClass());
                throw this.usageException(TextComponent.of("No sub-command provided. Options: " + ((SubCommandPart)missing).getCommands().stream().distinct().map((Function<? super Object, ?>)Command::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(", "))));
            }
        }
    }
    
    CommandParseResult parse() {
        logParseStart();
        while (this.hasNextArgument()) {
            final String token = this.nextArgument();
            log("Consuming argument `{}`", token);
            final PerCommandDetails details = this.perCommandDetails();
            if (this.isFlag(token)) {
                if (token.equals("--")) {
                    log("Encountered `--`, turning off flag matching.", new Object[0]);
                    details.canMatchFlags = false;
                }
                else {
                    this.parseFlags(token.substring(1));
                }
            }
            else {
                if (this.parseRegularArgument(token)) {
                    continue;
                }
                if (this.lastFailedOptional != null) {
                    throw this.conversionFailedException(this.lastFailedOptional, token);
                }
                throw this.tooManyArgumentsException();
            }
        }
        log("Finished looking at arguments. Finalizing command.", new Object[0]);
        this.finalizeCommand();
        this.buildParseResult();
        return this.getResult();
    }
    
    private boolean isFlag(final String token) {
        return token.length() > 1 && this.perCommandDetails().canMatchFlags && token.startsWith("-") && (token.equals("--") || token.codePoints().skip(1L).allMatch(cp -> this.perCommandDetails().commandInfo.flags.containsKey((Object)(char)cp)));
    }
    
    private boolean parseSubCommand(final SubCommandPart part, final String token) {
        final CommandInfo commandInfo = this.perCommandDetails().commandInfo;
        final ImmutableMap<String, Command> subCommands = (ImmutableMap<String, Command>)commandInfo.subCommandTable.row((Object)part);
        final Command sub = (Command)subCommands.get((Object)token);
        if (sub == null) {
            return false;
        }
        this.bind(part);
        if (part.isRequired()) {
            final PerCommandDetails perCommandDetails = this.perCommandDetails();
            --perCommandDetails.remainingRequiredParts;
        }
        this.switchToCommand(sub);
        return true;
    }
    
    private TextComponent invalidSubCommandMessage(final String token, final ImmutableMap<String, Command> subCommands) {
        return ((ComponentBuilder<TextComponent, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append("Invalid sub-command '")).append(ColorConfig.mainText().wrap(token))).append("'. Options: ")).append(subCommands.values().stream().distinct().map((Function<? super Object, ?>)Command::getName).map((Function<? super Object, ?>)ColorConfig.mainText()::wrap).collect((Collector<? super Object, ?, Component>)ComponentHelper.joiningTexts(TextComponent.empty(), TextComponent.of(", "), TextComponent.empty())))).build();
    }
    
    private boolean parseRegularArgument(final String token) {
        final PerCommandDetails details = this.perCommandDetails();
        if (!this.hasNextPart()) {
            log("parseRegularArgument: no arguments to attempt matching", new Object[0]);
        }
        CommandArgument lastFailedOptionalLocal = null;
        while (this.hasNextPart()) {
            final ArgConsumingCommandPart nextArg = this.nextPart();
            if (nextArg instanceof SubCommandPart) {
                final SubCommandPart subCommandPart = (SubCommandPart)nextArg;
                if (this.parseSubCommand(subCommandPart, token)) {
                    return true;
                }
                if (nextArg.isRequired()) {
                    throw this.usageException(this.invalidSubCommandMessage(token, (ImmutableMap<String, Command>)details.commandInfo.subCommandTable.row((Object)subCommandPart)));
                }
                continue;
            }
            else {
                Preconditions.checkState(nextArg instanceof CommandArgument, "Unknown part interface: %s", (Object)nextArg.getClass());
                final CommandArgument argPart = (CommandArgument)nextArg;
                if (nextArg.isRequired()) {
                    if (!this.isAcceptedByTypeParsers(argPart, token)) {
                        throw this.conversionFailedException(argPart, token);
                    }
                    final PerCommandDetails perCommandDetails = details;
                    --perCommandDetails.remainingRequiredParts;
                    this.addValueFull(nextArg, v -> v.values((Collection<String>)this.consumeArguments(argPart, token)));
                    return true;
                }
                else {
                    if (details.commandInfo.subCommandTable.isEmpty()) {
                        final int remainingArguments = this.remainingNonFlagArguments();
                        final int diff = remainingArguments - details.remainingRequiredParts;
                        if (diff < 0) {
                            throw this.notEnoughArgumentsException();
                        }
                        if (diff == 0) {
                            continue;
                        }
                    }
                    if (this.isAcceptedByTypeParsers(argPart, token)) {
                        details.defaultsNeeded.remove(nextArg);
                        this.addValueFull(nextArg, v -> v.values((Collection<String>)this.consumeArguments(argPart, token)));
                        return true;
                    }
                    lastFailedOptionalLocal = argPart;
                }
            }
        }
        this.lastFailedOptional = lastFailedOptionalLocal;
        return false;
    }
    
    private ImmutableList<String> consumeArguments(final CommandArgument nextArg, final String first) {
        final ImmutableList.Builder<String> result = (ImmutableList.Builder<String>)ImmutableList.builder();
        this.bind(nextArg);
        result.add((Object)first);
        if (nextArg.isVariable()) {
            while (this.hasNextArgument()) {
                final String next = this.nextArgument();
                if (!this.isAcceptedByTypeParsers(nextArg, next)) {
                    this.unconsumeArgument();
                    break;
                }
                this.bind(nextArg);
                result.add((Object)next);
            }
        }
        return (ImmutableList<String>)result.build();
    }
    
    private boolean isAcceptedByTypeParsers(final ArgAcceptingCommandPart part, final String next) {
        final ImmutableSet<Key<?>> types = part.getTypes();
        return types.isEmpty() || types.stream().anyMatch(type -> {
            final Optional<? extends ArgumentConverter<?>> argumentConverter = this.converters.getConverter((Key<Object>)type);
            if (!argumentConverter.isPresent()) {
                new IllegalStateException("No argument converter for " + type);
                throw;
            }
            else {
                return ((ArgumentConverter)argumentConverter.get()).convert(next, this.context).isSuccessful();
            }
        });
    }
    
    private void parseFlags(final String flags) {
        for (int i = 0; i < flags.length(); ++i) {
            final char c = flags.charAt(i);
            final CommandFlag flag = (CommandFlag)this.perCommandDetails().commandInfo.flags.get((Object)c);
            if (flag == null) {
                this.buildParseResult();
                throw new NoSuchFlagException(this.getResult(), c);
            }
            if (this.seenFlags.contains(flag)) {
                throw this.usageException(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder("Flag ")).append(flag.getTextRepresentation())).append(" has already been specified.")).build());
            }
            if (flag instanceof ArgAcceptingCommandFlag) {
                if (i + 1 < flags.length()) {
                    throw this.usageException(TextComponent.of("Argument-accepting flags must be at the end of combined flag groups."));
                }
                this.bind(flag);
                final ArgAcceptingCommandFlag argPart = (ArgAcceptingCommandFlag)flag;
                if (!this.hasNextArgument()) {
                    throw this.notEnoughArgumentsException();
                }
                final String nextToken = this.nextArgument();
                if (!this.isAcceptedByTypeParsers(argPart, nextToken)) {
                    throw this.conversionFailedException(argPart, nextToken);
                }
                this.addValueFull(flag, v -> v.value(nextToken));
                this.bind(flag);
                this.perCommandDetails().defaultsNeeded.remove(flag);
                this.perCommandDetails().argFlagsNeeded.remove(flag);
            }
            else {
                Preconditions.checkState(flag instanceof NoArgCommandFlag);
                this.bind(flag);
                this.parameters.addPresentPart(flag);
            }
            this.seenFlags.add(flag);
        }
    }
    
    private void addValueFull(final CommandPart part, final Consumer<CommandValueImpl.Builder> valueAdder) {
        this.parameters.addPresentPart(part);
        final CommandValueImpl.Builder builder = CommandValueImpl.builder();
        valueAdder.accept(builder);
        this.parameters.addValue(part, builder.commandContextSupplier(this::getResult).partContext(part).injectedValues(this.context).manager(this.converters).build());
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
        PARSE_ID = new ThreadLocal<String>();
    }
    
    private static final class PerCommandDetails
    {
        final CommandInfo commandInfo;
        final Set<ArgAcceptingCommandPart> defaultsNeeded;
        final Set<ArgAcceptingCommandFlag> argFlagsNeeded;
        final ListIterator<ArgConsumingCommandPart> partIter;
        boolean canMatchFlags;
        int remainingRequiredParts;
        
        private PerCommandDetails(final CommandInfo commandInfo) {
            this.canMatchFlags = true;
            this.commandInfo = commandInfo;
            this.defaultsNeeded = new HashSet<ArgAcceptingCommandPart>((Collection<? extends ArgAcceptingCommandPart>)commandInfo.defaultProvided);
            this.argFlagsNeeded = StreamHelper.cast(commandInfo.flags.values().stream(), ArgAcceptingCommandFlag.class).filter(arg -> !this.defaultsNeeded.contains(arg)).collect((Collector<? super ArgAcceptingCommandFlag, ?, Set<ArgAcceptingCommandFlag>>)Collectors.toCollection((Supplier<R>)HashSet::new));
            this.partIter = (ListIterator<ArgConsumingCommandPart>)commandInfo.arguments.listIterator();
            this.remainingRequiredParts = commandInfo.requiredParts;
        }
    }
}
