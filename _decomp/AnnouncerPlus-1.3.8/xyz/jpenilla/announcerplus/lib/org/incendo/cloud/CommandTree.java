// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import java.util.concurrent.CompletionStage;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.AmbiguousNodeException;
import java.util.HashMap;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.NoCommandInLeafException;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting.ManagerSetting;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard.LiteralParser;
import java.util.function.Consumer;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate.AggregateParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlagParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.SuggestionContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestions;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.ArgumentParseException;
import java.util.stream.Stream;
import java.util.function.Predicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParseResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.DefaultValue;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.ParsingContext;
import java.util.Optional;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.InvalidSyntaxException;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.NoPermissionException;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.PermissionResult;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.InvalidCommandSenderException;
import java.lang.reflect.Type;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.GenericTypeReflector;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.NoSuchCommandException;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.CompletableFutures;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Iterator;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
public final class CommandTree<C>
{
    private final Object commandLock;
    private final CommandNode<C> internalTree;
    private final CommandManager<C> commandManager;
    
    private CommandTree(final CommandManager<C> commandManager) {
        this.commandLock = new Object();
        this.internalTree = new CommandNode<C>(null);
        this.commandManager = commandManager;
    }
    
    public static <C> CommandTree<C> newTree(final CommandManager<C> commandManager) {
        return new CommandTree<C>(commandManager);
    }
    
    @API(status = API.Status.STABLE)
    public CommandManager<C> commandManager() {
        return this.commandManager;
    }
    
    @API(status = API.Status.STABLE)
    public Collection<CommandNode<C>> rootNodes() {
        return this.internalTree.children();
    }
    
    public CommandNode<C> getNamedNode(final String name) {
        for (final CommandNode<C> node : this.rootNodes()) {
            final CommandComponent<C> component = node.component();
            if (component != null) {
                if (component.type() != CommandComponent.ComponentType.LITERAL) {
                    continue;
                }
                for (final String alias : component.aliases()) {
                    if (alias.equalsIgnoreCase(name)) {
                        return node;
                    }
                }
            }
        }
        return null;
    }
    
    @API(status = API.Status.STABLE)
    public CompletableFuture<Command<C>> parse(final CommandContext<C> commandContext, final CommandInput commandInput, final Executor parsingExecutor) {
        return CompletableFutures.scheduleOn(parsingExecutor, () -> this.parseDirect(commandContext, commandInput, parsingExecutor)).thenApply(command -> {
            if (command != null) {
                commandContext.command(command);
            }
            return command;
        });
    }
    
    private CompletableFuture<Command<C>> parseDirect(final CommandContext<C> commandContext, final CommandInput commandInput, final Executor parsingExecutor) {
        if (this.internalTree.isLeaf() && this.internalTree.component() == null) {
            return CompletableFutures.failedFuture(new NoSuchCommandException(commandContext.sender(), new ArrayList<CommandComponent<?>>(), commandInput.peekString()));
        }
        return this.parseCommand(new ArrayList<CommandComponent<C>>(), commandContext, commandInput, this.internalTree, parsingExecutor).thenCompose(command -> {
            if (command != null && command.senderType().isPresent() && !GenericTypeReflector.isSuperType(((TypeToken)command.senderType().get()).getType(), commandContext.sender().getClass())) {
                new InvalidCommandSenderException(commandContext.sender(), ((TypeToken)command.senderType().get()).getType(), new ArrayList<CommandComponent<?>>(command.components()), command);
                final InvalidCommandSenderException throwable;
                return CompletableFutures.failedFuture(throwable);
            }
            else {
                return (CompletableFuture<Object>)CompletableFuture.completedFuture(command);
            }
        });
    }
    
    private CompletableFuture<Command<C>> parseCommand(final List<CommandComponent<C>> parsedArguments, final CommandContext<C> commandContext, final CommandInput commandInput, final CommandNode<C> root, final Executor executor) {
        final Optional<PermissionResult> permissionResult = this.determineAccess(commandContext.sender(), root);
        if (!permissionResult.isPresent()) {
            return CompletableFutures.failedFuture(new InvalidCommandSenderException(commandContext.sender(), root.nodeMeta().get(CommandNode.META_KEY_SENDER_TYPES), this.getComponentChain(root), null));
        }
        if (permissionResult.get().denied()) {
            return CompletableFutures.failedFuture(new NoPermissionException(permissionResult.get(), commandContext.sender(), this.getComponentChain(root)));
        }
        final CompletableFuture<Command<C>> parsedChild = this.attemptParseUnambiguousChild(parsedArguments, commandContext, root, commandInput, executor);
        if (parsedChild != null) {
            return parsedChild;
        }
        if (!root.children().isEmpty()) {
            CompletableFuture<Command<C>> childCompletable = CompletableFuture.completedFuture((Command<C>)null);
            for (final CommandNode<C> child : new ArrayList(root.children())) {
                if (child.component() == null) {
                    continue;
                }
                childCompletable = childCompletable.thenCompose(previousResult -> {
                    if (previousResult != null) {
                        return CompletableFuture.completedFuture(previousResult);
                    }
                    else {
                        final CommandComponent<C> component = Objects.requireNonNull(child.component());
                        final ParsingContext<C> parsingContext = commandContext.createParsingContext(component);
                        commandInput.skipWhitespace(1);
                        final CommandInput currentInput = commandInput.copy();
                        parsingContext.markStart();
                        return component.parser().parseFuture(commandContext, commandInput).thenComposeAsync(result -> {
                            parsingContext.markEnd();
                            parsingContext.success(!result.failure().isPresent());
                            parsingContext.consumedInput(currentInput, commandInput);
                            if (result.parsedValue().isPresent()) {
                                parsedArguments.add(component);
                                return (CompletableFuture<Command>)this.parseCommand(parsedArguments, commandContext, commandInput, child, executor);
                            }
                            else {
                                if (result.failure().isPresent()) {
                                    commandInput.cursor(currentInput.cursor());
                                }
                                return CompletableFuture.completedFuture((Command)null);
                            }
                        }, executor);
                    }
                });
            }
            return childCompletable.thenCompose(completedCommand -> {
                if (completedCommand != null) {
                    return CompletableFuture.completedFuture(completedCommand);
                }
                else if (root.equals(this.internalTree)) {
                    return CompletableFutures.failedFuture(new NoSuchCommandException(commandContext.sender(), (List<CommandComponent<?>>)this.getChain(root).stream().map((Function<? super Object, ?>)CommandNode::component).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), commandInput.peekString()));
                }
                else {
                    final CommandComponent<C> rootComponent2 = root.component();
                    if (rootComponent2 != null && root.command() != null && commandInput.isEmpty()) {
                        final Command<C> command = root.command();
                        final PermissionResult check = this.commandManager.testPermission(commandContext.sender(), command.commandPermission());
                        if (check.denied()) {
                            return CompletableFutures.failedFuture(new NoPermissionException(check, commandContext.sender(), this.getComponentChain(root)));
                        }
                        else {
                            return CompletableFuture.completedFuture(root.command());
                        }
                    }
                    else {
                        return CompletableFutures.failedFuture(new InvalidSyntaxException(this.commandManager.commandSyntaxFormatter().apply(commandContext.sender(), parsedArguments, root), commandContext.sender(), this.getComponentChain(root)));
                    }
                }
            });
        }
        final CommandComponent<C> rootComponent = root.component();
        if (rootComponent == null || root.command() == null || !commandInput.isEmpty()) {
            return CompletableFutures.failedFuture(new InvalidSyntaxException(this.commandManager.commandSyntaxFormatter().apply(commandContext.sender(), parsedArguments, root), commandContext.sender(), this.getComponentChain(root)));
        }
        return CompletableFuture.completedFuture(root.command());
    }
    
    private CompletableFuture<Command<C>> attemptParseUnambiguousChild(final List<CommandComponent<C>> parsedArguments, final CommandContext<C> commandContext, final CommandNode<C> root, final CommandInput commandInput, final Executor executor) {
        final C sender = commandContext.sender();
        final List<CommandNode<C>> children = root.children();
        if (!commandInput.isEmpty() && this.matchesLiteral(children, commandInput.peekString())) {
            return null;
        }
        final List<CommandNode<C>> argumentNodes = children.stream().filter(n -> n.component() != null && n.component().type() != CommandComponent.ComponentType.LITERAL).collect((Collector<? super Object, ?, List<CommandNode<C>>>)Collectors.toList());
        if (argumentNodes.size() > 1) {
            throw new IllegalStateException("Unexpected ambiguity detected, number of dynamic child nodes should not exceed 1");
        }
        if (argumentNodes.isEmpty()) {
            return null;
        }
        final CommandNode<C> child = argumentNodes.get(0);
        final Optional<PermissionResult> childCheck = this.determineAccess(sender, child);
        if (!childCheck.isPresent()) {
            return CompletableFutures.failedFuture(new InvalidCommandSenderException(sender, child.nodeMeta().get(CommandNode.META_KEY_SENDER_TYPES), this.getComponentChain(child), null));
        }
        if (!commandInput.isEmpty() && childCheck.get().denied()) {
            return CompletableFutures.failedFuture(new NoPermissionException(childCheck.get(), sender, this.getComponentChain(child)));
        }
        if (child.component() == null) {
            return null;
        }
        ArgumentParseResult<?> argumentValue = null;
        if (commandInput.isEmpty() && child.component().type() != CommandComponent.ComponentType.FLAG) {
            final CommandComponent<C> childComponent = Objects.requireNonNull(child.component());
            if (childComponent.hasDefaultValue()) {
                final DefaultValue<C, ?> defaultValue = Objects.requireNonNull(childComponent.defaultValue(), "defaultValue");
                if (defaultValue instanceof DefaultValue.ParsedDefaultValue) {
                    return this.attemptParseUnambiguousChild(parsedArguments, commandContext, root, commandInput.appendString(((DefaultValue.ParsedDefaultValue)defaultValue).value()), executor);
                }
                argumentValue = defaultValue.evaluateDefault(commandContext);
            }
            else {
                if (!child.component().required()) {
                    if (child.command() == null) {
                        CommandNode<C> node = child;
                        while (!node.isLeaf()) {
                            node = node.children().get(0);
                            final CommandComponent<C> nodeComponent = node.component();
                            if (nodeComponent != null && node.command() != null) {
                                child.command(node.command());
                            }
                        }
                    }
                    return CompletableFuture.completedFuture(child.command());
                }
                if (child.isLeaf()) {
                    final CommandComponent<C> rootComponent = root.component();
                    if (rootComponent == null || root.command() == null) {
                        final List<CommandComponent<C>> components = Objects.requireNonNull(child.command()).components();
                        return CompletableFutures.failedFuture(new InvalidSyntaxException(this.commandManager.commandSyntaxFormatter().apply(commandContext.sender(), components, child), sender, this.getComponentChain(root)));
                    }
                    final Command<C> command = root.command();
                    final PermissionResult check = this.commandManager().testPermission(sender, command.commandPermission());
                    if (check.allowed()) {
                        return CompletableFuture.completedFuture(command);
                    }
                    return CompletableFutures.failedFuture(new NoPermissionException(check, sender, this.getComponentChain(root)));
                }
                else {
                    final CommandComponent<C> rootComponent = root.component();
                    if (rootComponent == null || root.command() == null) {
                        return CompletableFutures.failedFuture(new InvalidSyntaxException(this.commandManager.commandSyntaxFormatter().apply(commandContext.sender(), parsedArguments, root), sender, this.getComponentChain(root)));
                    }
                    final Command<C> command = Objects.requireNonNull(root.command());
                    final PermissionResult check = this.commandManager().testPermission(sender, command.commandPermission());
                    if (check.allowed()) {
                        return CompletableFuture.completedFuture(command);
                    }
                    return CompletableFutures.failedFuture(new NoPermissionException(check, sender, this.getComponentChain(root)));
                }
            }
        }
        final CommandComponent<C> component = Objects.requireNonNull(child.component());
        CompletableFuture<?> parseResult;
        if (argumentValue != null) {
            if (argumentValue.parsedValue().isPresent()) {
                parseResult = CompletableFuture.completedFuture(argumentValue.parsedValue().get());
            }
            else {
                parseResult = CompletableFutures.failedFuture(this.argumentParseException(commandContext, child, argumentValue));
            }
        }
        else {
            parseResult = this.parseArgument(commandContext, child, commandInput, executor).thenApply(result -> result.parsedValue().orElse(null));
        }
        return parseResult.thenComposeAsync(value -> {
            if (value == null) {
                return CompletableFuture.completedFuture((Object)null);
            }
            else {
                commandContext.store(component.name(), value);
                if (child.isLeaf()) {
                    if (commandInput.isEmpty()) {
                        return (CompletableFuture<Object>)CompletableFuture.completedFuture(child.command());
                    }
                    else {
                        return CompletableFutures.failedFuture(new InvalidSyntaxException(this.commandManager.commandSyntaxFormatter().apply(commandContext.sender(), parsedArguments, child), sender, this.getComponentChain(root)));
                    }
                }
                else {
                    parsedArguments.add(Objects.requireNonNull(child.component()));
                    return (CompletableFuture<Object>)this.parseCommand(parsedArguments, commandContext, commandInput, child, executor);
                }
            }
        }, executor);
    }
    
    private boolean matchesLiteral(final List<CommandNode<C>> children, final String input) {
        return children.stream().map((Function<? super Object, ?>)CommandNode::component).filter(Objects::nonNull).filter(n -> n.type() == CommandComponent.ComponentType.LITERAL).flatMap(arg -> Stream.concat((Stream<?>)Stream.of(arg.name()), (Stream<?>)arg.aliases().stream())).anyMatch(arg -> arg.equals(input));
    }
    
    private CompletableFuture<ArgumentParseResult<?>> parseArgument(final CommandContext<C> commandContext, final CommandNode<C> node, final CommandInput commandInput, final Executor executor) {
        final ParsingContext<C> parsingContext = commandContext.createParsingContext(node.component());
        parsingContext.markStart();
        final ArgumentParseResult<Boolean> preParseResult = node.component().preprocess(commandContext, commandInput);
        if (!preParseResult.failure().isPresent() && preParseResult.parsedValue().orElse(false)) {
            commandInput.skipWhitespace(1);
            final CommandInput currentInput = commandInput.copy();
            return node.component().parser().parseFuture(commandContext, commandInput).thenComposeAsync(result -> {
                parsingContext.consumedInput(currentInput, commandInput);
                parsingContext.markEnd();
                parsingContext.success(false);
                if (result.failure().isPresent()) {
                    commandInput.cursor(currentInput.cursor());
                    return CompletableFutures.failedFuture(this.argumentParseException(commandContext, node, result));
                }
                else {
                    return (CompletableFuture<Object>)CompletableFuture.completedFuture(result);
                }
            }, executor);
        }
        parsingContext.markEnd();
        parsingContext.success(false);
        if (preParseResult.failure().isPresent()) {
            return CompletableFutures.failedFuture(this.argumentParseException(commandContext, node, preParseResult));
        }
        return (CompletableFuture<ArgumentParseResult<?>>)CompletableFuture.completedFuture(preParseResult);
    }
    
    private ArgumentParseException argumentParseException(final CommandContext<C> commandContext, final CommandNode<C> node, final ArgumentParseResult<?> result) {
        return new ArgumentParseException(result.failure().get(), commandContext.sender(), this.getComponentChain(node));
    }
    
    @API(status = API.Status.STABLE)
    public <S extends Suggestion> CompletableFuture<Suggestions<C, S>> getSuggestions(final CommandContext<C> context, final CommandInput commandInput, final SuggestionMapper<S> mapper, final Executor executor) {
        return CompletableFutures.scheduleOn(executor, () -> this.getSuggestionsDirect(context, commandInput, (SuggestionMapper<Suggestion>)mapper, executor));
    }
    
    private <S extends Suggestion> CompletableFuture<Suggestions<C, S>> getSuggestionsDirect(final CommandContext<C> context, final CommandInput commandInput, final SuggestionMapper<S> mapper, final Executor executor) {
        final SuggestionContext<C, S> suggestionCtx = new SuggestionContext<C, S>(this.commandManager.suggestionProcessor(), context, commandInput, mapper);
        return this.getSuggestions(suggestionCtx, commandInput, this.internalTree, executor).thenApply($ -> suggestionCtx.makeSuggestions());
    }
    
    private CompletableFuture<SuggestionContext<C, ?>> getSuggestions(final SuggestionContext<C, ?> context, final CommandInput commandInput, final CommandNode<C> root, final Executor executor) {
        if (!this.determineAccess(context.commandContext().sender(), root).map((Function<? super PermissionResult, ? extends Boolean>)PermissionResult::allowed).orElse(false)) {
            return CompletableFuture.completedFuture(context);
        }
        final List<CommandNode<C>> children = root.children();
        final List<CommandNode<C>> staticArguments = children.stream().filter(n -> n.component() != null).filter(n -> n.component().type() == CommandComponent.ComponentType.LITERAL).collect((Collector<? super Object, ?, List<CommandNode<C>>>)Collectors.toList());
        if (!commandInput.isEmpty()) {
            commandInput.skipWhitespace(1);
        }
        if (!staticArguments.isEmpty() && !commandInput.isEmpty(true)) {
            final CommandInput commandInputCopy = commandInput.copy();
            for (final CommandNode<C> child : staticArguments) {
                final CommandComponent<C> childComponent = child.component();
                if (childComponent == null) {
                    continue;
                }
                final ArgumentParseResult<?> result = childComponent.parser().parse(context.commandContext(), commandInput);
                if (result.failure().isPresent()) {
                    commandInput.cursor(commandInputCopy.cursor());
                }
                if (!result.parsedValue().isPresent()) {
                    continue;
                }
                if (commandInput.isEmpty()) {
                    break;
                }
                return this.getSuggestions(context, commandInput, child, executor);
            }
            commandInput.cursor(commandInputCopy.cursor());
        }
        CompletableFuture<SuggestionContext<C, ?>> suggestionFuture = CompletableFuture.completedFuture(context);
        if (commandInput.remainingTokens() <= 1) {
            for (final CommandNode<C> node : staticArguments) {
                suggestionFuture = suggestionFuture.thenCompose(ctx -> this.addSuggestionsForLiteralArgument(context, node, commandInput));
            }
        }
        for (final CommandNode<C> child : root.children()) {
            if (child.component() != null) {
                if (child.component().type() == CommandComponent.ComponentType.LITERAL) {
                    continue;
                }
                suggestionFuture = suggestionFuture.thenCompose(ctx -> this.addSuggestionsForDynamicArgument(context, commandInput, child, executor, false));
            }
        }
        return suggestionFuture;
    }
    
    private CompletableFuture<SuggestionContext<C, ?>> addSuggestionsForLiteralArgument(final SuggestionContext<C, ?> context, final CommandNode<C> node, final CommandInput input) {
        if (!this.determineAccess(context.commandContext().sender(), node).map((Function<? super PermissionResult, ? extends Boolean>)PermissionResult::allowed).orElse(false)) {
            return CompletableFuture.completedFuture(context);
        }
        final CommandComponent<C> component = Objects.requireNonNull(node.component());
        return component.suggestionProvider().suggestionsFuture(context.commandContext(), input.copy()).thenApply(suggestionsToAdd -> {
            final String string = input.peekString();
            suggestionsToAdd.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final Suggestion suggestion = iterator.next();
                if (!suggestion.suggestion().equals(string)) {
                    if (!suggestion.suggestion().startsWith(string)) {
                        continue;
                    }
                    else {
                        context.addSuggestion(suggestion);
                    }
                }
            }
            return context;
        });
    }
    
    private CompletableFuture<SuggestionContext<C, ?>> addSuggestionsForDynamicArgument(final SuggestionContext<C, ?> context, final CommandInput commandInput, final CommandNode<C> child, final Executor executor, final boolean inFlag) {
        final CommandComponent<C> component = child.component();
        if (component == null) {
            return CompletableFuture.completedFuture(context);
        }
        if (!inFlag && component.parser() instanceof CommandFlagParser) {
            final CommandFlagParser<C> parser = (CommandFlagParser)component.parser();
            return parser.parseCurrentFlag(context.commandContext(), commandInput, executor).thenCompose(lastFlag -> {
                if (lastFlag.isPresent()) {
                    context.commandContext().store(CommandFlagParser.FLAG_META_KEY, lastFlag.get());
                }
                else {
                    context.commandContext().remove(CommandFlagParser.FLAG_META_KEY);
                }
                return this.addSuggestionsForDynamicArgument(context, commandInput, child, executor, true);
            });
        }
        if (commandInput.isEmpty() || commandInput.remainingTokens() == 1 || (child.isLeaf() && child.component().parser() instanceof AggregateParser) || (child.isLeaf() && child.component().parser() instanceof CommandFlagParser)) {
            return this.addArgumentSuggestions(context, child, commandInput, executor);
        }
        final CommandInput commandInputOriginal = commandInput.copy();
        final ArgumentParseResult<Boolean> preParseResult = component.preprocess(context.commandContext(), commandInput);
        final boolean preParseSuccess = !preParseResult.failure().isPresent() && preParseResult.parsedValue().orElse(false);
        CompletableFuture<SuggestionContext<C, ?>> parsingFuture;
        if (!preParseSuccess) {
            parsingFuture = CompletableFuture.completedFuture((SuggestionContext<C, ?>)null);
        }
        else {
            final ParsingContext<C> parsingContext = context.commandContext().createParsingContext(child.component());
            parsingContext.markStart();
            final CommandInput preParseInput = commandInput.copy();
            parsingFuture = child.component().parser().parseFuture(context.commandContext(), commandInput).thenComposeAsync(result -> {
                final Optional<?> parsedValue = result.parsedValue();
                final boolean parseSuccess = parsedValue.isPresent();
                if (result.failure().isPresent()) {
                    commandInput.cursor(preParseInput.cursor());
                    return this.addArgumentSuggestions(context, child, commandInput, executor);
                }
                else {
                    if (child.isLeaf()) {
                        if (!commandInput.isEmpty()) {
                            return (CompletableFuture<SuggestionContext<C, ?>>)CompletableFuture.completedFuture(context);
                        }
                        else {
                            commandInput.cursor(commandInputOriginal.cursor());
                            this.addArgumentSuggestions(context, child, commandInput, executor);
                        }
                    }
                    if (parseSuccess && (!commandInput.isEmpty() || commandInput.input().endsWith(" "))) {
                        if (commandInput.isEmpty()) {
                            commandInput.moveCursor(-1);
                        }
                        context.commandContext().store(child.component().name(), parsedValue.get());
                        parsingContext.success(true);
                        return this.getSuggestions(context, commandInput, child, executor);
                    }
                    else if (!parseSuccess && commandInputOriginal.remainingTokens() > 1) {
                        commandInput.cursor(commandInputOriginal.cursor());
                        return (CompletableFuture<SuggestionContext<C, ?>>)CompletableFuture.completedFuture(context);
                    }
                    else {
                        return (CompletableFuture<SuggestionContext<C, ?>>)CompletableFuture.completedFuture((Object)null);
                    }
                }
            }, executor);
        }
        return parsingFuture.thenCompose(previousResult -> {
            if (previousResult != null) {
                return CompletableFuture.completedFuture(previousResult);
            }
            else {
                commandInput.cursor(commandInputOriginal.cursor());
                if (!preParseSuccess && commandInput.remainingTokens() > 1) {
                    return CompletableFuture.completedFuture(context);
                }
                else {
                    return (CompletableFuture<SuggestionContext>)this.addArgumentSuggestions(context, child, commandInput, executor);
                }
            }
        });
    }
    
    private CompletableFuture<SuggestionContext<C, ?>> addArgumentSuggestions(final SuggestionContext<C, ?> context, final CommandNode<C> node, final CommandInput input, final Executor executor) {
        final CommandComponent<C> component = Objects.requireNonNull(node.component());
        return this.addArgumentSuggestions(context, component, input, executor).thenCompose(ctx -> {
            final boolean isParsingFlag = component.type() == CommandComponent.ComponentType.FLAG && !node.children().isEmpty() && (!input.hasRemainingInput() || input.peek() != '-') && !context.commandContext().optional(CommandFlagParser.FLAG_META_KEY).isPresent();
            if (!isParsingFlag) {
                return CompletableFuture.completedFuture(ctx);
            }
            else {
                return CompletableFuture.allOf((CompletableFuture<?>[])node.children().stream().map(child -> this.addArgumentSuggestions(context, Objects.requireNonNull(child.component()), input, executor)).toArray(CompletableFuture[]::new)).thenApply(v -> ctx);
            }
        });
    }
    
    private CompletableFuture<SuggestionContext<C, ?>> addArgumentSuggestions(final SuggestionContext<C, ?> context, final CommandComponent<C> component, final CommandInput input, final Executor executor) {
        final CompletableFuture<? extends Iterable<? extends Suggestion>> suggestionsFuture = component.suggestionProvider().suggestionsFuture(context.commandContext(), input.copy());
        Objects.requireNonNull(context);
        return (CompletableFuture<SuggestionContext<C, ?>>)suggestionsFuture.thenAcceptAsync((Consumer<? super Iterable<? extends Suggestion>>)context::addSuggestions, executor).thenApply(in -> context);
    }
    
    public void insertCommand(final Command<C> command) {
        synchronized (this.commandLock) {
            final CommandComponent<C> flagComponent = command.flagComponent();
            final List<CommandComponent<C>> nonFlagArguments = command.nonFlagArguments();
            final int flagStartIdx = this.flagStartIndex(nonFlagArguments);
            CommandNode<C> node = this.internalTree;
            for (int i = 0; i < nonFlagArguments.size(); ++i) {
                final CommandComponent<C> component = nonFlagArguments.get(i);
                CommandNode<C> tempNode = node.getChild(component);
                if (tempNode == null) {
                    tempNode = node.addChild(component);
                }
                else if (component.type() == CommandComponent.ComponentType.LITERAL && tempNode.component() != null) {
                    for (final String alias : component.aliases()) {
                        ((LiteralParser)tempNode.component().parser()).insertAlias(alias);
                    }
                }
                if (!node.children().isEmpty()) {
                    node.sortChildren();
                }
                tempNode.parent(node);
                node = tempNode;
                if (flagComponent != null && i >= flagStartIdx) {
                    tempNode = node.addChild(flagComponent);
                    tempNode.parent(node);
                    node = tempNode;
                }
            }
            final CommandComponent<C> nodeComponent = node.component();
            if (nodeComponent != null) {
                if (node.command() != null) {
                    throw new IllegalStateException(String.format("Duplicate command chains detected. Node '%s' already has an owning command (%s)", node, node.command()));
                }
                node.command(command);
            }
            this.verifyAndRegister();
        }
    }
    
    private int flagStartIndex(final List<CommandComponent<C>> components) {
        if (this.commandManager.settings().get(ManagerSetting.LIBERAL_FLAG_PARSING)) {
            for (int i = components.size() - 1; i >= 0; --i) {
                if (components.get(i).type() == CommandComponent.ComponentType.LITERAL) {
                    return i;
                }
            }
        }
        return components.size() - 1;
    }
    
    private Optional<PermissionResult> determineAccess(final C sender, final CommandNode<C> node) {
        final Map<Type, Permission> accessMap = node.nodeMeta().getOrNull(CommandNode.META_KEY_ACCESS);
        if (accessMap == null) {
            throw new IllegalStateException("Expected access requirements to be propagated");
        }
        final Set<Permission> failed = new HashSet<Permission>();
        for (final Map.Entry<Type, Permission> entry : accessMap.entrySet()) {
            if (GenericTypeReflector.isSuperType(entry.getKey(), sender.getClass())) {
                final PermissionResult result = this.commandManager.testPermission(sender, entry.getValue());
                if (result.allowed()) {
                    return Optional.of(result);
                }
                failed.add(entry.getValue());
            }
        }
        if (failed.isEmpty()) {
            return Optional.empty();
        }
        return Optional.of(PermissionResult.denied(Permission.anyOf(failed)));
    }
    
    private void verifyAndRegister() {
        this.internalTree.children().stream().map((Function<? super Object, ?>)CommandNode::component).forEach(component -> {
            if (component.type() != CommandComponent.ComponentType.LITERAL) {
                throw new IllegalStateException("Top level command argument cannot be a variable");
            }
            else {
                return;
            }
        });
        this.checkAmbiguity(this.internalTree);
        this.getLeaves(this.internalTree).forEach(leaf -> {
            if (leaf.command() == null) {
                throw new NoCommandInLeafException(leaf.component());
            }
            else {
                final Command<C> owningCommand = leaf.command();
                this.commandManager.commandRegistrationHandler().registerCommand(owningCommand);
                return;
            }
        });
        this.getExecutorNodes(this.internalTree).forEach(this::propagateRequirements);
    }
    
    @API(status = API.Status.INTERNAL)
    public CommandNode<C> rootNode() {
        return this.internalTree;
    }
    
    private void propagateRequirements(final CommandNode<C> leafNode) {
        final Permission commandPermission = leafNode.command().commandPermission();
        Type senderType = leafNode.command().senderType().map((Function<? super TypeToken<? extends C>, ? extends Type>)TypeToken::getType).orElse(null);
        if (senderType == null) {
            senderType = Object.class;
        }
        final List<CommandNode<C>> chain = this.getChain(leafNode);
        Collections.reverse(chain);
        for (final CommandNode<C> commandArgumentNode : chain) {
            final Set<Type> senderTypes = commandArgumentNode.nodeMeta().computeIfAbsent(CommandNode.META_KEY_SENDER_TYPES, $ -> new HashSet());
            updateSenderRequirements(senderTypes, senderType);
            final Map<Type, Permission> accessMap = commandArgumentNode.nodeMeta().computeIfAbsent(CommandNode.META_KEY_ACCESS, $ -> new HashMap());
            updateAccess(accessMap, senderType, commandPermission);
        }
    }
    
    private static void updateAccess(final Map<Type, Permission> senderTypes, final Type senderType, final Permission commandPermission) {
        senderTypes.compute(senderType, (key, existing) -> {
            if (existing == null) {
                return commandPermission;
            }
            else {
                return Permission.anyOf(existing, commandPermission);
            }
        });
    }
    
    private static void updateSenderRequirements(final Set<Type> senderTypes, final Type senderType) {
        boolean add = true;
        final Iterator<Type> iterator = senderTypes.iterator();
        while (iterator.hasNext()) {
            final Type existingType = iterator.next();
            if (GenericTypeReflector.isSuperType(existingType, senderType)) {
                add = false;
                break;
            }
            if (GenericTypeReflector.isSuperType(senderType, existingType)) {
                iterator.remove();
                break;
            }
        }
        if (add) {
            senderTypes.add(senderType);
        }
    }
    
    private void checkAmbiguity(final CommandNode<C> node) throws AmbiguousNodeException {
        if (node.isLeaf()) {
            return;
        }
        final List<CommandNode<C>> childVariableArguments = node.children().stream().filter(n -> n.component() != null).filter(n -> n.component().type() != CommandComponent.ComponentType.LITERAL).collect((Collector<? super Object, ?, List<CommandNode<C>>>)Collectors.toList());
        if (childVariableArguments.size() > 1) {
            final CommandNode<C> child = childVariableArguments.get(0);
            throw new AmbiguousNodeException(node, child, (List<CommandNode<?>>)node.children().stream().filter(n -> n.component() != null).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        }
        final List<CommandNode<C>> childStaticArguments = node.children().stream().filter(n -> n.component() != null).filter(n -> n.component().type() == CommandComponent.ComponentType.LITERAL).collect((Collector<? super Object, ?, List<CommandNode<C>>>)Collectors.toList());
        final Set<String> checkedLiterals = new HashSet<String>();
        for (final CommandNode<C> child2 : childStaticArguments) {
            for (final String nameOrAlias : child2.component().aliases()) {
                if (!checkedLiterals.add(nameOrAlias)) {
                    throw new AmbiguousNodeException(node, child2, (List<CommandNode<?>>)node.children().stream().filter(n -> n.component() != null).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
                }
            }
        }
        node.children().forEach(this::checkAmbiguity);
    }
    
    @API(status = API.Status.INTERNAL)
    public List<CommandNode<C>> getLeavesRaw(final CommandNode<C> node) {
        final List<CommandNode<C>> leaves = new LinkedList<CommandNode<C>>();
        if (node.isLeaf()) {
            if (node.component() != null) {
                leaves.add(node);
            }
        }
        else {
            node.children().forEach(child -> leaves.addAll(this.getLeavesRaw(child)));
        }
        return leaves;
    }
    
    private List<CommandNode<C>> getExecutorNodes(final CommandNode<C> node) {
        final List<CommandNode<C>> leaves = new LinkedList<CommandNode<C>>();
        if (node.command() != null) {
            leaves.add(node);
        }
        for (final CommandNode<C> child : node.children()) {
            leaves.addAll(this.getExecutorNodes(child));
        }
        return leaves;
    }
    
    @API(status = API.Status.INTERNAL)
    public List<CommandNode<C>> getLeaves(final CommandNode<C> node) {
        return this.getLeavesRaw(node).stream().filter(n -> n.component() != null).collect((Collector<? super Object, ?, List<CommandNode<C>>>)Collectors.toList());
    }
    
    private List<CommandComponent<?>> getComponentChain(final CommandNode<C> end) {
        return this.getChain(end).stream().map((Function<? super Object, ?>)CommandNode::component).filter(Objects::nonNull).collect((Collector<? super Object, ?, List<CommandComponent<?>>>)Collectors.toList());
    }
    
    private List<CommandNode<C>> getChain(final CommandNode<C> end) {
        final List<CommandNode<C>> chain = new LinkedList<CommandNode<C>>();
        for (CommandNode<C> tail = end; tail != null; tail = tail.parent()) {
            chain.add(tail);
        }
        Collections.reverse(chain);
        return chain;
    }
    
    void deleteRecursively(final CommandNode<C> node, final boolean root, final Consumer<Command<C>> commandConsumer) {
        for (final CommandNode<C> child : new ArrayList(node.children())) {
            this.deleteRecursively(child, false, commandConsumer);
        }
        final CommandComponent<C> component = node.component();
        final Command<C> owner = (component == null) ? null : node.command();
        if (owner != null) {
            commandConsumer.accept(owner);
        }
        this.removeNode(node, root);
    }
    
    private void removeNode(final CommandNode<C> node, final boolean root) {
        if (root) {
            this.internalTree.removeChild(node);
        }
        else {
            Objects.requireNonNull(node.parent(), "parent").removeChild(node);
        }
    }
}
