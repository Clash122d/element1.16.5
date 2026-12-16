// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.util.annotation.AnnotationAccessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Pair;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionVariable;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.Caption;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.tuple.Triplet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.CommandPredicate;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.postprocessor.CommandPostprocessingContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessingContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.State;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.meta.CommandMeta;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag.CommandFlag;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.function.Predicate;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import java.util.Iterator;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.AndPermission;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.OrPermission;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.PredicatePermission;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.PermissionResult;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import java.util.Collections;
import java.util.function.Consumer;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContextFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.StandardCaptionsProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.postprocessor.AcceptingCommandPostprocessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.postprocessor.CommandPostprocessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.AcceptingCommandPreprocessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.preprocessor.CommandPreprocessor;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.DelegatingSuggestionFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.StandardCommandContextFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.FilteringSuggestionProcessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.syntax.StandardCommandSyntaxFormatter;
import java.util.HashSet;
import java.util.LinkedList;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.StandardParserRegistry;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.ExecutionCoordinator;
import java.util.concurrent.atomic.AtomicReference;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionMapper;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.HelpHandlerFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionRegistry;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandRegistrationHandler;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProcessor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.syntax.CommandSyntaxFormatter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption.CaptionFormatter;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.execution.CommandExecutor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.exception.handling.ExceptionController;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.Suggestion;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionFactory;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.injection.ParameterInjectorRegistry;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserRegistry;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.ServicePipeline;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting.ManagerSetting;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.setting.Configurable;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.state.RegistrationState;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.state.Stateful;

@API(status = API.Status.STABLE)
public abstract class CommandManager<C> implements Stateful<RegistrationState>, CommandBuilderSource<C>
{
    private final Configurable<ManagerSetting> settings;
    private final ServicePipeline servicePipeline;
    private final ParserRegistry<C> parserRegistry;
    private final Collection<Command<C>> commands;
    private final ParameterInjectorRegistry<C> parameterInjectorRegistry;
    private final CommandTree<C> commandTree;
    private final SuggestionFactory<C, ? extends Suggestion> suggestionFactory;
    private final Set<CloudCapability> capabilities;
    private final ExceptionController<C> exceptionController;
    private final CommandExecutor<C> commandExecutor;
    private CaptionFormatter<C, String> captionVariableReplacementHandler;
    private CommandSyntaxFormatter<C> commandSyntaxFormatter;
    private SuggestionProcessor<C> suggestionProcessor;
    private CommandRegistrationHandler<C> commandRegistrationHandler;
    private CaptionRegistry<C> captionRegistry;
    private HelpHandlerFactory<C> helpHandlerFactory;
    private SuggestionMapper<? extends Suggestion> mapper;
    private final AtomicReference<RegistrationState> state;
    
    protected CommandManager(final ExecutionCoordinator<C> executionCoordinator, final CommandRegistrationHandler<C> commandRegistrationHandler) {
        this.settings = Configurable.enumConfigurable(ManagerSetting.class);
        this.servicePipeline = ServicePipeline.builder().build();
        this.parserRegistry = new StandardParserRegistry<C>();
        this.commands = new LinkedList<Command<C>>();
        this.parameterInjectorRegistry = new ParameterInjectorRegistry<C>();
        this.capabilities = new HashSet<CloudCapability>();
        this.exceptionController = new ExceptionController<C>();
        this.captionVariableReplacementHandler = CaptionFormatter.placeholderReplacing();
        this.commandSyntaxFormatter = new StandardCommandSyntaxFormatter<C>(this);
        this.suggestionProcessor = new FilteringSuggestionProcessor<C>();
        this.helpHandlerFactory = HelpHandlerFactory.standard(this);
        this.mapper = SuggestionMapper.identity();
        this.state = new AtomicReference<RegistrationState>(RegistrationState.BEFORE_REGISTRATION);
        final CommandContextFactory<C> commandContextFactory = new StandardCommandContextFactory<C>(this);
        this.commandTree = CommandTree.newTree(this);
        this.commandRegistrationHandler = commandRegistrationHandler;
        this.suggestionFactory = new DelegatingSuggestionFactory<C, Suggestion>(this, this.commandTree, commandContextFactory, executionCoordinator, suggestion -> this.mapper.map(suggestion));
        this.commandExecutor = new StandardCommandExecutor<C>(this, executionCoordinator, commandContextFactory);
        this.servicePipeline.registerServiceType((TypeToken<? extends Service<Object, Object>>)new TypeToken<CommandPreprocessor<C>>() {}, (Service<Object, Object>)new AcceptingCommandPreprocessor());
        this.servicePipeline.registerServiceType((TypeToken<? extends Service<Object, Object>>)new TypeToken<CommandPostprocessor<C>>() {}, (Service<Object, Object>)new AcceptingCommandPostprocessor());
        (this.captionRegistry = CaptionRegistry.captionRegistry()).registerProvider(new StandardCaptionsProvider<C>());
        this.parameterInjectorRegistry().registerInjector(CommandContext.class, (context, annotationAccessor) -> context);
    }
    
    @API(status = API.Status.STABLE)
    public CommandExecutor<C> commandExecutor() {
        return this.commandExecutor;
    }
    
    @API(status = API.Status.STABLE)
    public SuggestionFactory<C, ? extends Suggestion> suggestionFactory() {
        return this.suggestionFactory;
    }
    
    public SuggestionMapper<? extends Suggestion> suggestionMapper() {
        return this.mapper;
    }
    
    public void appendSuggestionMapper(final SuggestionMapper<? extends Suggestion> mapper) {
        this.suggestionMapper(this.suggestionMapper().then(mapper));
    }
    
    public void suggestionMapper(final SuggestionMapper<? extends Suggestion> mapper) {
        this.mapper = Objects.requireNonNull(mapper, "mapper");
    }
    
    public CommandManager<C> command(final Command<? extends C> command) {
        if (!this.transitionIfPossible(RegistrationState.BEFORE_REGISTRATION, RegistrationState.REGISTERING) && !this.isCommandRegistrationAllowed()) {
            throw new IllegalStateException("Unable to register commands because the manager is no longer in a registration state. Your platform may allow unsafe registrations by enabling the appropriate manager setting.");
        }
        this.commandTree.insertCommand((Command<C>)command);
        this.commands.add((Command<C>)command);
        return this;
    }
    
    @API(status = API.Status.STABLE)
    public CommandManager<C> command(final CommandFactory<C> commandFactory) {
        commandFactory.createCommands(this).forEach(this::command);
        return this;
    }
    
    public CommandManager<C> command(final Command.Builder<? extends C> command) {
        return this.command(command.manager((CommandManager<? extends C>)this).build());
    }
    
    @API(status = API.Status.STABLE)
    public CaptionFormatter<C, String> captionFormatter() {
        return this.captionVariableReplacementHandler;
    }
    
    @API(status = API.Status.STABLE)
    public void captionFormatter(final CaptionFormatter<C, String> captionFormatter) {
        this.captionVariableReplacementHandler = captionFormatter;
    }
    
    @API(status = API.Status.STABLE)
    public CommandSyntaxFormatter<C> commandSyntaxFormatter() {
        return this.commandSyntaxFormatter;
    }
    
    @API(status = API.Status.STABLE)
    public void commandSyntaxFormatter(final CommandSyntaxFormatter<C> commandSyntaxFormatter) {
        this.commandSyntaxFormatter = commandSyntaxFormatter;
    }
    
    public CommandRegistrationHandler<C> commandRegistrationHandler() {
        return this.commandRegistrationHandler;
    }
    
    @API(status = API.Status.STABLE)
    protected final void commandRegistrationHandler(final CommandRegistrationHandler<C> commandRegistrationHandler) {
        this.requireState(RegistrationState.BEFORE_REGISTRATION);
        this.commandRegistrationHandler = commandRegistrationHandler;
    }
    
    @API(status = API.Status.STABLE)
    protected final void registerCapability(final CloudCapability capability) {
        this.capabilities.add(capability);
    }
    
    @API(status = API.Status.STABLE)
    public boolean hasCapability(final CloudCapability capability) {
        return this.capabilities.contains(capability);
    }
    
    @API(status = API.Status.STABLE)
    public Collection<CloudCapability> capabilities() {
        return (Collection<CloudCapability>)Collections.unmodifiableSet((Set<?>)new HashSet<Object>(this.capabilities));
    }
    
    @API(status = API.Status.STABLE)
    public PermissionResult testPermission(final C sender, final Permission permission) {
        if (permission instanceof PredicatePermission) {
            return ((PredicatePermission)permission).testPermission(sender);
        }
        if (permission instanceof OrPermission) {
            for (final Permission innerPermission : permission.permissions()) {
                final PermissionResult result = this.testPermission(sender, innerPermission);
                if (result.allowed()) {
                    return result;
                }
            }
            return PermissionResult.denied(permission);
        }
        if (permission instanceof AndPermission) {
            for (final Permission innerPermission : permission.permissions()) {
                final PermissionResult result = this.testPermission(sender, innerPermission);
                if (!result.allowed()) {
                    return result;
                }
            }
            return PermissionResult.allowed(permission);
        }
        return PermissionResult.of(permission.isEmpty() || this.hasPermission(sender, permission.permissionString()), permission);
    }
    
    @API(status = API.Status.STABLE)
    public final CaptionRegistry<C> captionRegistry() {
        return this.captionRegistry;
    }
    
    @API(status = API.Status.STABLE)
    public final void captionRegistry(final CaptionRegistry<C> captionRegistry) {
        this.captionRegistry = captionRegistry;
    }
    
    public abstract boolean hasPermission(final C sender, final String permission);
    
    @API(status = API.Status.EXPERIMENTAL)
    public void deleteRootCommand(final String rootCommand) throws CloudCapability.CloudCapabilityMissingException {
        if (!this.hasCapability(CloudCapability.StandardCapabilities.ROOT_COMMAND_DELETION)) {
            throw new CloudCapability.CloudCapabilityMissingException(CloudCapability.StandardCapabilities.ROOT_COMMAND_DELETION);
        }
        final CommandNode<C> node = this.commandTree.getNamedNode(rootCommand);
        if (node == null || node.component() == null) {
            return;
        }
        this.commandRegistrationHandler.unregisterRootCommand(node.component());
        final CommandTree<C> commandTree = this.commandTree;
        final CommandNode<C> node2 = node;
        final boolean root = true;
        final Collection<Command<C>> commands = this.commands;
        Objects.requireNonNull(commands);
        commandTree.deleteRecursively(node2, root, (Consumer<Command<C>>)commands::remove);
    }
    
    @API(status = API.Status.STABLE)
    public Collection<String> rootCommands() {
        return this.commandTree.rootNodes().stream().map((Function<? super CommandNode<C>, ?>)CommandNode::component).filter(Objects::nonNull).filter(component -> component.type() == CommandComponent.ComponentType.LITERAL).map((Function<? super Object, ?>)CommandComponent::name).collect((Collector<? super Object, ?, Collection<String>>)Collectors.toList());
    }
    
    @Override
    public final Command.Builder<C> decorateBuilder(final Command.Builder<C> builder) {
        return builder.manager(this);
    }
    
    @API(status = API.Status.STABLE)
    public <T> CommandComponent.Builder<C, T> componentBuilder(final Class<T> type, final String name) {
        return CommandComponent.ofType(type, name).commandManager(this);
    }
    
    public CommandFlag.Builder<C, Void> flagBuilder(final String name) {
        return CommandFlag.builder(name);
    }
    
    @API(status = API.Status.STABLE)
    public CommandTree<C> commandTree() {
        return this.commandTree;
    }
    
    @Override
    public CommandMeta createDefaultCommandMeta() {
        return CommandMeta.empty();
    }
    
    public void registerCommandPreProcessor(final CommandPreprocessor<C> processor) {
        this.servicePipeline.registerServiceImplementation((TypeToken<? extends Service<Object, Object>>)new TypeToken<CommandPreprocessor<C>>() {}, (Service<Object, Object>)processor, (Collection<Predicate<Object>>)Collections.emptyList());
    }
    
    public void registerCommandPostProcessor(final CommandPostprocessor<C> processor) {
        this.servicePipeline.registerServiceImplementation((TypeToken<? extends Service<Object, Object>>)new TypeToken<CommandPostprocessor<C>>() {}, (Service<Object, Object>)processor, (Collection<Predicate<Object>>)Collections.emptyList());
    }
    
    @API(status = API.Status.STABLE)
    public State preprocessContext(final CommandContext<C> context, final CommandInput commandInput) {
        this.servicePipeline.pump(CommandPreprocessingContext.of(context, commandInput)).through((TypeToken<? extends Service<CommandPreprocessingContext<C>, Object>>)new TypeToken<CommandPreprocessor<C>>() {}).complete();
        return context.optional("__COMMAND_PRE_PROCESSED__").orElse("").isEmpty() ? State.REJECTED : State.ACCEPTED;
    }
    
    public State postprocessContext(final CommandContext<C> context, final Command<C> command) {
        this.servicePipeline.pump(CommandPostprocessingContext.of(context, command)).through((TypeToken<? extends Service<CommandPostprocessingContext<C>, Object>>)new TypeToken<CommandPostprocessor<C>>() {}).complete();
        return context.optional("__COMMAND_POST_PROCESSED__").orElse("").isEmpty() ? State.REJECTED : State.ACCEPTED;
    }
    
    public SuggestionProcessor<C> suggestionProcessor() {
        return this.suggestionProcessor;
    }
    
    public void suggestionProcessor(final SuggestionProcessor<C> suggestionProcessor) {
        this.suggestionProcessor = suggestionProcessor;
    }
    
    @API(status = API.Status.STABLE)
    public ParserRegistry<C> parserRegistry() {
        return this.parserRegistry;
    }
    
    public final ParameterInjectorRegistry<C> parameterInjectorRegistry() {
        return this.parameterInjectorRegistry;
    }
    
    @API(status = API.Status.STABLE)
    public final ExceptionController<C> exceptionController() {
        return this.exceptionController;
    }
    
    @API(status = API.Status.STABLE)
    public final Collection<Command<C>> commands() {
        return Collections.unmodifiableCollection((Collection<? extends Command<C>>)this.commands);
    }
    
    @API(status = API.Status.STABLE)
    public final HelpHandler<C> createHelpHandler() {
        return this.helpHandlerFactory.createHelpHandler(cmd -> true);
    }
    
    @API(status = API.Status.STABLE)
    public final HelpHandler<C> createHelpHandler(final CommandPredicate<C> filter) {
        return this.helpHandlerFactory.createHelpHandler(filter);
    }
    
    @API(status = API.Status.STABLE)
    public final HelpHandlerFactory<C> helpHandlerFactory() {
        return this.helpHandlerFactory;
    }
    
    @API(status = API.Status.STABLE)
    public final void helpHandlerFactory(final HelpHandlerFactory<C> helpHandlerFactory) {
        this.helpHandlerFactory = helpHandlerFactory;
    }
    
    @API(status = API.Status.STABLE)
    public Configurable<ManagerSetting> settings() {
        return this.settings;
    }
    
    @Override
    public final RegistrationState state() {
        return this.state.get();
    }
    
    @Override
    public final boolean transitionIfPossible(final RegistrationState in, final RegistrationState out) {
        return this.state.compareAndSet(in, out) || this.state.get() == out;
    }
    
    @API(status = API.Status.STABLE)
    protected final void lockRegistration() {
        if (this.state() == RegistrationState.BEFORE_REGISTRATION) {
            this.transitionOrThrow(RegistrationState.BEFORE_REGISTRATION, RegistrationState.AFTER_REGISTRATION);
            return;
        }
        this.transitionOrThrow(RegistrationState.REGISTERING, RegistrationState.AFTER_REGISTRATION);
    }
    
    @API(status = API.Status.STABLE)
    public boolean isCommandRegistrationAllowed() {
        return this.settings().get(ManagerSetting.ALLOW_UNSAFE_REGISTRATION) || this.state.get() != RegistrationState.AFTER_REGISTRATION;
    }
    
    protected void registerDefaultExceptionHandlers(final Consumer<Triplet<CommandContext<C>, Caption, List<CaptionVariable>>> messageSender, final Consumer<Pair<String, Throwable>> logger) {
        final DefaultExceptionHandlers<C> defaultExceptionHandlers = new DefaultExceptionHandlers<C>(messageSender, logger, this.exceptionController);
        defaultExceptionHandlers.register();
    }
}
