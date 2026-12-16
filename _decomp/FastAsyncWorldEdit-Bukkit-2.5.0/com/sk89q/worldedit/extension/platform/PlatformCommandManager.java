// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import org.enginehub.piston.suggestion.Suggestion;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayList;
import com.sk89q.worldedit.extension.input.InputParseException;
import com.sk89q.worldedit.event.platform.CommandSuggestionEvent;
import com.sk89q.worldedit.internal.util.ErrorReporting;
import org.enginehub.piston.inject.MergedValueAccess;
import com.sk89q.worldedit.entity.Player;
import org.enginehub.piston.util.ValueProvider;
import com.sk89q.worldedit.command.argument.Arguments;
import com.sk89q.worldedit.command.util.PrintCommandHelp;
import com.sk89q.worldedit.EditSession;
import org.enginehub.piston.exception.CommandException;
import org.enginehub.piston.exception.CommandExecutionException;
import org.enginehub.piston.exception.UsageException;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import org.enginehub.piston.exception.ConditionFailedException;
import com.fastasyncworldedit.core.util.StringMan;
import javax.annotation.Nullable;
import com.fastasyncworldedit.core.util.task.ThrowableSupplier;
import org.enginehub.piston.inject.MemoizingValueAccess;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.entity.Entity;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.util.eventbus.Subscribe;
import com.sk89q.worldedit.session.SessionKey;
import com.sk89q.worldedit.command.util.PermissionCondition;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.session.request.Request;
import com.sk89q.worldedit.event.platform.CommandEvent;
import java.util.function.Function;
import org.enginehub.piston.converter.ConversionResult;
import java.util.Collections;
import com.sk89q.worldedit.event.Event;
import java.util.Objects;
import com.sk89q.worldedit.internal.command.CommandArgParser;
import com.sk89q.worldedit.internal.util.Substring;
import java.util.stream.Stream;
import com.sk89q.worldedit.LocalConfiguration;
import java.util.logging.Formatter;
import com.sk89q.worldedit.util.logging.LogFormat;
import java.io.IOException;
import java.util.logging.FileHandler;
import java.io.File;
import java.util.logging.Level;
import java.util.logging.StreamHandler;
import com.sk89q.worldedit.internal.command.exception.ExceptionConverter;
import com.sk89q.worldedit.command.UtilityCommands;
import com.sk89q.worldedit.command.UtilityCommandsRegistration;
import com.sk89q.worldedit.command.SnapshotUtilCommands;
import com.sk89q.worldedit.command.SnapshotUtilCommandsRegistration;
import com.sk89q.worldedit.command.ExpandCommands;
import com.sk89q.worldedit.command.SelectionCommands;
import com.sk89q.worldedit.command.SelectionCommandsRegistration;
import com.sk89q.worldedit.command.ScriptingCommands;
import com.sk89q.worldedit.command.ScriptingCommandsRegistration;
import com.sk89q.worldedit.command.RegionCommands;
import com.sk89q.worldedit.command.RegionCommandsRegistration;
import com.sk89q.worldedit.command.NavigationCommands;
import com.sk89q.worldedit.command.NavigationCommandsRegistration;
import com.sk89q.worldedit.command.HistorySubCommands;
import com.sk89q.worldedit.command.HistorySubCommandsRegistration;
import com.sk89q.worldedit.command.HistoryCommandsRegistration;
import com.sk89q.worldedit.command.HistoryCommands;
import com.sk89q.worldedit.command.GenerationCommands;
import com.sk89q.worldedit.command.GenerationCommandsRegistration;
import com.sk89q.worldedit.command.GeneralCommands;
import com.sk89q.worldedit.command.ClipboardCommands;
import com.sk89q.worldedit.command.ClipboardCommandsRegistration;
import com.sk89q.worldedit.command.ChunkCommands;
import com.sk89q.worldedit.command.ChunkCommandsRegistration;
import com.sk89q.worldedit.command.BiomeCommands;
import com.sk89q.worldedit.command.BiomeCommandsRegistration;
import com.sk89q.worldedit.command.WorldEditCommands;
import com.sk89q.worldedit.command.WorldEditCommandsRegistration;
import com.sk89q.worldedit.command.ApplyBrushCommands;
import org.enginehub.piston.CommandManagerService;
import com.sk89q.worldedit.command.PaintBrushCommands;
import com.sk89q.worldedit.command.ToolUtilCommands;
import com.sk89q.worldedit.command.ToolUtilCommandsRegistration;
import com.sk89q.worldedit.command.ToolCommands;
import com.sk89q.worldedit.command.ToolCommandsRegistration;
import com.sk89q.worldedit.command.BrushCommands;
import com.sk89q.worldedit.command.BrushCommandsRegistration;
import com.google.common.collect.Lists;
import com.sk89q.worldedit.command.SuperPickaxeCommands;
import com.sk89q.worldedit.command.SuperPickaxeCommandsRegistration;
import com.sk89q.worldedit.command.SnapshotCommands;
import com.sk89q.worldedit.command.SnapshotCommandsRegistration;
import com.sk89q.worldedit.command.SchematicCommands;
import com.sk89q.worldedit.command.SchematicCommandsRegistration;
import com.fastasyncworldedit.core.configuration.Settings;
import javax.annotation.Nonnull;
import java.util.function.BiConsumer;
import com.sk89q.worldedit.command.util.SubCommandPermissionCondition;
import org.enginehub.piston.part.CommandPart;
import org.enginehub.piston.part.SubCommandPart;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.enginehub.piston.Command;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.Collection;
import java.util.function.Consumer;
import org.enginehub.piston.gen.CommandRegistration;
import java.util.Optional;
import org.enginehub.piston.inject.InjectedValueAccess;
import com.sk89q.worldedit.MissingWorldException;
import com.sk89q.worldedit.IncompleteRegionException;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.internal.annotation.Selection;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.extension.platform.binding.ProvideBindings;
import com.fastasyncworldedit.core.extension.platform.binding.PrimitiveBindings;
import com.fastasyncworldedit.core.extension.platform.binding.Bindings;
import com.fastasyncworldedit.core.extension.platform.binding.ConsumeBindings;
import com.sk89q.worldedit.command.argument.OffsetConverter;
import com.sk89q.worldedit.command.argument.HeightConverter;
import com.sk89q.worldedit.command.argument.SideEffectConverter;
import com.sk89q.worldedit.command.argument.ExpressionConverter;
import com.sk89q.worldedit.command.argument.LocationConverter;
import com.sk89q.worldedit.command.argument.WorldConverter;
import com.sk89q.worldedit.command.argument.RegionFactoryConverter;
import com.sk89q.worldedit.command.argument.EntityRemoverConverter;
import com.sk89q.worldedit.command.argument.BooleanConverter;
import com.sk89q.worldedit.command.argument.ZonedDateTimeConverter;
import com.sk89q.worldedit.command.argument.RegistryConverter;
import com.sk89q.worldedit.command.argument.EnumConverter;
import com.sk89q.worldedit.command.argument.Chunk3dVectorConverter;
import com.sk89q.worldedit.command.argument.VectorConverter;
import org.enginehub.piston.converter.ArgumentConverter;
import com.sk89q.worldedit.command.argument.CommaSeparatedValuesConverter;
import org.enginehub.piston.converter.ArgumentConverters;
import com.google.common.reflect.TypeToken;
import java.lang.annotation.Annotation;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.argument.FactoryConverter;
import com.sk89q.worldedit.command.argument.DirectionConverter;
import com.sk89q.worldedit.command.argument.DirectionVectorConverter;
import java.util.logging.Handler;
import org.enginehub.piston.gen.CommandCallListener;
import java.util.List;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.command.util.annotation.PreloadHandler;
import com.sk89q.worldedit.command.util.annotation.ConfirmHandler;
import com.fastasyncworldedit.core.internal.command.MethodInjector;
import com.sk89q.worldedit.internal.command.CommandLoggingHandler;
import org.enginehub.piston.inject.MapBackedValueStore;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.internal.command.CommandRegistrationHandler;
import com.sk89q.worldedit.internal.command.exception.WorldEditExceptionConverter;
import com.sk89q.worldedit.util.logging.DynamicStreamHandler;
import org.enginehub.piston.inject.InjectedValueStore;
import org.enginehub.piston.CommandManager;
import org.enginehub.piston.impl.CommandManagerServiceImpl;
import com.sk89q.worldedit.WorldEdit;
import org.apache.logging.log4j.Logger;
import java.util.regex.Pattern;

public final class PlatformCommandManager
{
    public static final Pattern COMMAND_CLEAN_PATTERN;
    private static final Logger LOGGER;
    private static final java.util.logging.Logger COMMAND_LOG;
    private final WorldEdit worldEdit;
    private final PlatformManager platformManager;
    private final CommandManagerServiceImpl commandManagerService;
    private final CommandManager commandManager;
    private final InjectedValueStore globalInjectedValues;
    private final DynamicStreamHandler dynamicHandler;
    private final WorldEditExceptionConverter exceptionConverter;
    public final CommandRegistrationHandler registration;
    private static PlatformCommandManager INSTANCE;
    
    public PlatformCommandManager(final WorldEdit worldEdit, final PlatformManager platformManager) {
        this.dynamicHandler = new DynamicStreamHandler();
        Preconditions.checkNotNull((Object)worldEdit);
        Preconditions.checkNotNull((Object)platformManager);
        PlatformCommandManager.INSTANCE = this;
        this.worldEdit = worldEdit;
        this.platformManager = platformManager;
        this.exceptionConverter = new WorldEditExceptionConverter(worldEdit);
        this.commandManagerService = new CommandManagerServiceImpl();
        this.commandManager = this.commandManagerService.newCommandManager();
        this.globalInjectedValues = MapBackedValueStore.create();
        this.registration = new CommandRegistrationHandler((List<CommandCallListener>)ImmutableList.of((Object)new CommandLoggingHandler(worldEdit, PlatformCommandManager.COMMAND_LOG), (Object)new MethodInjector(), (Object)new ConfirmHandler(), (Object)new PreloadHandler()));
        this.initialize();
    }
    
    private void initialize() {
        this.worldEdit.getEventBus().register(this);
        PlatformCommandManager.COMMAND_LOG.addHandler(this.dynamicHandler);
        this.registerAlwaysInjectedValues();
        this.registerArgumentConverters();
        this.registerAllCommands();
    }
    
    private void registerArgumentConverters() {
        DirectionVectorConverter.register(this.worldEdit, this.commandManager);
        DirectionConverter.register(this.worldEdit, this.commandManager);
        FactoryConverter.register(this.worldEdit, this.commandManager);
        for (int count = 2; count <= 3; ++count) {
            this.commandManager.registerConverter((Key<Object>)Key.of((Class<T>)Double.TYPE, Annotations.radii(count)), CommaSeparatedValuesConverter.wrapAndLimit((ArgumentConverter<Object>)ArgumentConverters.get((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)Double.TYPE)), count));
        }
        VectorConverter.register(this.commandManager);
        Chunk3dVectorConverter.register(this.commandManager);
        EnumConverter.register(this.commandManager);
        RegistryConverter.register(this.commandManager);
        ZonedDateTimeConverter.register(this.commandManager);
        BooleanConverter.register(this.commandManager);
        EntityRemoverConverter.register(this.commandManager);
        RegionFactoryConverter.register(this.commandManager);
        WorldConverter.register(this.commandManager);
        LocationConverter.register(this.commandManager);
        ExpressionConverter.register(this.commandManager);
        SideEffectConverter.register(this.commandManager);
        HeightConverter.register(this.commandManager);
        OffsetConverter.register(this.worldEdit, this.commandManager);
        this.commandManager.registerConverter((Key<Object>)Key.of((Class<T>)com.sk89q.worldedit.function.pattern.Pattern.class, Annotations.patternList()), CommaSeparatedValuesConverter.wrap(this.commandManager.getConverter((Key<Object>)Key.of((Class<T>)com.sk89q.worldedit.function.pattern.Pattern.class)).get()));
        this.registerBindings(new ConsumeBindings(this.worldEdit, this));
        this.registerBindings(new PrimitiveBindings(this.worldEdit));
        this.registerBindings(new ProvideBindings(this.worldEdit));
    }
    
    private void registerBindings(final Bindings bindings) {
        bindings.register(this.globalInjectedValues, this.commandManager);
    }
    
    private void registerAlwaysInjectedValues() {
        this.globalInjectedValues.injectValue((Key<Object>)Key.of((Class<T>)Region.class, Selection.class), context -> {
            final LocalSession localSession = context.injectedValue((Key<LocalSession>)Key.of((Class<T>)LocalSession.class)).orElseThrow(() -> new IllegalStateException("No LocalSession"));
            return context.injectedValue((Key<Object>)Key.of((Class<T>)World.class)).map(world -> {
                try {
                    return localSession.getSelection(world);
                }
                catch (final IncompleteRegionException e) {
                    this.exceptionConverter.convert(e);
                    throw new AssertionError("Should have thrown a new exception.", e);
                }
            });
        });
        this.globalInjectedValues.injectValue((Key<Object>)Key.of((Class<T>)World.class), context -> {
            final LocalSession localSession2 = context.injectedValue((Key<LocalSession>)Key.of((Class<T>)LocalSession.class)).orElseThrow(() -> new IllegalStateException("No LocalSession"));
            return context.injectedValue((Key<Object>)Key.of((Class<T>)Actor.class)).map(actor -> {
                try {
                    if (localSession.hasWorldOverride()) {
                        return localSession.getWorldOverride();
                    }
                    else if (actor instanceof Locatable && ((Locatable)actor).getExtent() instanceof World) {
                        return (World)((Locatable)actor).getExtent();
                    }
                    else {
                        throw new MissingWorldException();
                    }
                }
                catch (final MissingWorldException e2) {
                    this.exceptionConverter.convert(e2);
                    throw new AssertionError("Should have thrown a new exception.", e2);
                }
            });
        });
        this.globalInjectedValues.injectValue((Key<Object>)Key.of((Class<T>)InjectedValueAccess.class), Optional::of);
    }
    
    public <CI> void registerSubCommands(final String name, final List<String> aliases, final String desc, final CommandRegistration<CI> registration, final CI instance) {
        this.registerSubCommands(name, aliases, desc, registration, instance, m -> {});
    }
    
    private <CI> void registerSubCommands(final String name, final List<String> aliases, final String desc, final CommandRegistration<CI> registration, final CI instance, final Consumer<CommandManager> additionalConfig) {
        this.commandManager.register(name, cmd -> {
            cmd.aliases(aliases);
            cmd.description(TextComponent.of(desc));
            cmd.action(Command.Action.NULL_ACTION);
            final CommandManager manager = this.commandManagerService.newCommandManager();
            this.registration.register(manager, registration, instance);
            additionalConfig.accept(manager);
            final List<Command> subCommands = manager.getAllCommands().collect((Collector<? super Command, ?, List<Command>>)Collectors.toList());
            cmd.addPart(SubCommandPart.builder(Caption.of("worldedit.argument.action", new Object[0]), TextComponent.of("Sub-command to run.")).withCommands(subCommands).required().build());
            cmd.condition(new SubCommandPermissionCondition.Generator(subCommands).build());
        });
    }
    
    private <CI> void registerSubCommands(final String name, final List<String> aliases, final String desc, final Consumer<BiConsumer<CommandRegistration, CI>> handlerInstance, @Nonnull final Consumer<CommandManager> additionalConfig) {
        this.commandManager.register(name, cmd -> {
            cmd.aliases(aliases);
            cmd.description(TextComponent.of(desc));
            cmd.action(Command.Action.NULL_ACTION);
            final CommandManager manager = this.commandManagerService.newCommandManager();
            handlerInstance.accept((handler, instance) -> this.registration.register(manager, handler, instance));
            additionalConfig.accept(manager);
            final List<Command> subCommands = manager.getAllCommands().collect((Collector<? super Command, ?, List<Command>>)Collectors.toList());
            cmd.addPart(SubCommandPart.builder(Caption.of("worldedit.argument.action", new Object[0]), TextComponent.of("Sub-command to run.")).withCommands(subCommands).required().build());
            cmd.condition(new SubCommandPermissionCondition.Generator(subCommands).build());
        });
    }
    
    public void registerAllCommands() {
        if (Settings.settings().ENABLED_COMPONENTS.COMMANDS) {
            this.registerSubCommands("schematic", (List<String>)ImmutableList.of((Object)"schem", (Object)"/schematic", (Object)"/schem"), "Schematic commands for saving/loading areas", SchematicCommandsRegistration.builder(), new SchematicCommands(this.worldEdit));
            this.registerSubCommands("snapshot", (List<String>)ImmutableList.of((Object)"snap", (Object)"/snapshot", (Object)"/snap"), "Snapshot commands for restoring backups", SnapshotCommandsRegistration.builder(), new SnapshotCommands(this.worldEdit));
            this.registerSubCommands("superpickaxe", (List<String>)ImmutableList.of((Object)"pickaxe", (Object)"/pickaxe", (Object)"sp", (Object)"/sp"), "Super-pickaxe commands", SuperPickaxeCommandsRegistration.builder(), new SuperPickaxeCommands(this.worldEdit));
            this.registerSubCommands("brush", Lists.newArrayList((Object[])new String[] { "br", "/brush", "/br", "/tool", "tool" }), "Brushing commands", c -> {
                c.accept(BrushCommandsRegistration.builder(), new BrushCommands(this.worldEdit));
                c.accept(ToolCommandsRegistration.builder(), new ToolCommands(this.worldEdit));
                c.accept(ToolUtilCommandsRegistration.builder(), new ToolUtilCommands(this.worldEdit));
                return;
            }, manager -> {
                PaintBrushCommands.register(this.commandManagerService, manager, this.registration);
                ApplyBrushCommands.register(this.commandManagerService, manager, this.registration);
                return;
            });
            this.registerSubCommands("worldedit", (List<String>)ImmutableList.of((Object)"we", (Object)"fawe", (Object)"fastasyncworldedit"), "WorldEdit commands", WorldEditCommandsRegistration.builder(), new WorldEditCommands(this.worldEdit));
            this.registration.register(this.commandManager, BiomeCommandsRegistration.builder(), new BiomeCommands());
            this.registration.register(this.commandManager, ChunkCommandsRegistration.builder(), new ChunkCommands(this.worldEdit));
            this.registration.register(this.commandManager, ClipboardCommandsRegistration.builder(), new ClipboardCommands());
            GeneralCommands.register(this.registration, this.commandManager, this.commandManagerService, this.worldEdit);
            this.registration.register(this.commandManager, GenerationCommandsRegistration.builder(), new GenerationCommands(this.worldEdit));
            final HistoryCommands history = new HistoryCommands(this.worldEdit);
            this.registration.register(this.commandManager, HistoryCommandsRegistration.builder(), history);
            this.registerSubCommands("/history", (List<String>)ImmutableList.of((Object)"/frb"), "Manage your history", HistorySubCommandsRegistration.builder(), new HistorySubCommands(history));
            this.registration.register(this.commandManager, NavigationCommandsRegistration.builder(), new NavigationCommands(this.worldEdit));
            this.registration.register(this.commandManager, RegionCommandsRegistration.builder(), new RegionCommands());
            this.registration.register(this.commandManager, ScriptingCommandsRegistration.builder(), new ScriptingCommands(this.worldEdit));
            this.registration.register(this.commandManager, SelectionCommandsRegistration.builder(), new SelectionCommands(this.worldEdit));
            ExpandCommands.register(this.registration, this.commandManager, this.commandManagerService);
            this.registration.register(this.commandManager, SnapshotUtilCommandsRegistration.builder(), new SnapshotUtilCommands(this.worldEdit));
            this.registration.register(this.commandManager, ToolCommandsRegistration.builder(), new ToolCommands(this.worldEdit));
            this.registration.register(this.commandManager, ToolUtilCommandsRegistration.builder(), new ToolUtilCommands(this.worldEdit));
            this.registration.register(this.commandManager, UtilityCommandsRegistration.builder(), new UtilityCommands(this.worldEdit));
        }
    }
    
    public static PlatformCommandManager getInstance() {
        return PlatformCommandManager.INSTANCE;
    }
    
    public ExceptionConverter getExceptionConverter() {
        return this.exceptionConverter;
    }
    
    void registerCommandsWith(final Platform platform) {
        PlatformCommandManager.LOGGER.info("Registering commands with " + platform.getClass().getCanonicalName());
        final LocalConfiguration config = platform.getConfiguration();
        final boolean logging = config.logCommands;
        final String path = config.logFile;
        if (!logging || path.isEmpty()) {
            this.dynamicHandler.setHandler(null);
            PlatformCommandManager.COMMAND_LOG.setLevel(Level.OFF);
        }
        else {
            final File file = new File(config.getWorkingDirectoryPath().toFile(), path);
            PlatformCommandManager.COMMAND_LOG.setLevel(Level.ALL);
            PlatformCommandManager.LOGGER.info("Logging WorldEdit commands to " + file.getAbsolutePath());
            try {
                this.dynamicHandler.setHandler(new FileHandler(file.getAbsolutePath(), true));
            }
            catch (final IOException e) {
                PlatformCommandManager.LOGGER.warn("Could not use command log file " + path + ": " + e.getMessage());
            }
            this.dynamicHandler.setFormatter(new LogFormat(config.logFormat));
        }
        platform.registerCommands(this.commandManager);
    }
    
    void removeCommands() {
        this.dynamicHandler.setHandler(null);
    }
    
    private Stream<Substring> parseArgs(final String input) {
        return CommandArgParser.forArgString(input).parseArgs();
    }
    
    public int parseCommand(final String args, final Actor actor) {
        InjectedValueAccess context;
        if (actor == null) {
            context = this.globalInjectedValues;
        }
        else {
            Objects.requireNonNull(args);
            context = this.initializeInjectedValues(args::toString, actor, null, false);
        }
        return this.parseCommand(args, context);
    }
    
    public <T> T parseConverter(final String args, final InjectedValueAccess access, final Class<T> clazz) {
        final ArgumentConverter<T> converter = (ArgumentConverter<T>)this.commandManager.getConverter((Key<Object>)Key.of((Class<T>)clazz)).orElse(null);
        if (converter != null) {
            final ConversionResult<T> result = converter.convert(args, access);
            final Collection<T> values = result.orElse((Collection<T>)Collections.emptyList());
            if (!values.isEmpty()) {
                return values.iterator().next();
            }
        }
        return null;
    }
    
    public int parseCommand(final String args, final InjectedValueAccess access) {
        if (args.isEmpty()) {
            return 0;
        }
        final String[] split = this.parseArgs(args).map((Function<? super Substring, ?>)Substring::getSubstring).toArray(String[]::new);
        return this.commandManager.execute(access, (List<String>)ImmutableList.copyOf((Object[])split));
    }
    
    @Subscribe
    public void handleCommand(final CommandEvent event) {
        Request.reset();
        final Actor actor = event.getActor();
        final String args = event.getArguments();
        TaskManager.taskManager().taskNow(() -> {
            if (!Fawe.isMainThread()) {
                Thread.currentThread().setName("FAWE Thread for player: " + actor.getName());
            }
            final int space0 = args.indexOf(32);
            final String arg0 = (space0 == -1) ? args : args.substring(0, space0);
            final Optional<Command> optional = this.commandManager.getCommand(arg0);
            if (!(!optional.isPresent())) {
                final Command cmd = optional.get();
                final PermissionCondition queued = cmd.getCondition().as(PermissionCondition.class).orElse(null);
                if (queued != null && !queued.isQueued()) {
                    this.handleCommandOnCurrentThread(event);
                }
                else {
                    actor.decline();
                    actor.runAction(() -> {
                        final SessionKey key = actor.getSessionKey();
                        if (key.isActive()) {
                            this.handleCommandOnCurrentThread(event);
                        }
                    }, false, true);
                }
            }
        }, Fawe.isMainThread());
    }
    
    public void handleCommandOnCurrentThread(final CommandEvent event) {
        final Actor actor = this.platformManager.createProxyActor(event.getActor());
        final String[] split = this.parseArgs(event.getArguments()).map((Function<? super Substring, ?>)Substring::getSubstring).toArray(String[]::new);
        if (!this.commandManager.containsCommand(split[0])) {
            return;
        }
        final LocalSession session = this.worldEdit.getSessionManager().get(actor);
        Request.request().setSession(session);
        if (actor instanceof final Entity entity) {
            final Extent extent = entity.getExtent();
            if (extent instanceof final World world) {
                Request.request().setWorld(world);
            }
        }
        Objects.requireNonNull(event);
        final MemoizingValueAccess context = this.initializeInjectedValues(event::getArguments, actor, event, false);
        final ThrowableSupplier<Throwable> task = () -> this.commandManager.execute(context, (List<String>)ImmutableList.copyOf((Object[])split));
        this.handleCommandTask(task, context, session, event);
    }
    
    public void handleCommandTask(final ThrowableSupplier<Throwable> task, InjectedValueAccess context, @Nullable final LocalSession session, final CommandEvent event) {
        final Actor actor = context.injectedValue((Key<Actor>)Key.of((Class<T>)Actor.class)).orElseThrow(() -> new IllegalStateException("No player"));
        final long start = System.currentTimeMillis();
        try {
            try {
                task.get();
            }
            catch (final Throwable t) {
                Throwable next = t;
                do {
                    this.exceptionConverter.convert(next);
                    next = next.getCause();
                } while (next != null);
                throw t;
            }
        }
        catch (final ConditionFailedException e) {
            if (e.getCondition() instanceof final PermissionCondition permissionCondition) {
                actor.print(Caption.of("fawe.error.no-perm", StringMan.getString(permissionCondition.getPermissions())));
            }
            else {
                actor.print(e.getRichMessage());
            }
        }
        catch (final FaweException e2) {
            actor.print(Caption.of("fawe.cancel.reason", e2.getComponent()));
        }
        catch (final UsageException e3) {
            actor.printError(e3.getRichMessage());
        }
        catch (final CommandExecutionException e4) {
            this.handleUnknownException(actor, e4.getCause());
        }
        catch (final CommandException e5) {
            if (e5.getCause() instanceof final FaweException ex) {
                actor.print(Caption.of("fawe.cancel.reason", ex.getComponent()));
            }
            else {
                final Component msg = e5.getRichMessage();
                if (msg == TextComponent.empty()) {
                    final List<String> argList = this.parseArgs(event.getArguments()).map((Function<? super Substring, ?>)Substring::getSubstring).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
                    this.printUsage(actor, argList);
                }
                else {
                    actor.printError(msg);
                }
            }
        }
        catch (final Throwable t) {
            this.handleUnknownException(actor, t);
        }
        finally {
            if (context instanceof final MemoizingValueAccess memoizingValueAccess) {
                context = memoizingValueAccess.snapshotMemory();
            }
            final Optional<EditSession> editSessionOpt = context.injectedValue((Key<EditSession>)Key.of((Class<T>)EditSession.class));
            if (editSessionOpt.isPresent() && event.getSession() == null) {
                final EditSession editSession = editSessionOpt.get();
                editSession.close();
                session.remember(editSession);
                final long time = System.currentTimeMillis() - start;
                final double timeS = time / 1000.0;
                final int changed = editSession.getBlockChangeCount();
                final double throughput = (timeS == 0.0) ? changed : (changed / timeS);
                if (time > 1000L) {
                    actor.print(Caption.of("worldedit.command.time-elapsed", TextComponent.of(timeS), TextComponent.of(changed), TextComponent.of(Math.round(throughput))));
                }
                this.worldEdit.flushBlockBag(actor, editSession);
            }
            Request.reset();
        }
        event.setCancelled(true);
    }
    
    private void printUsage(final Actor actor, final List<String> arguments) {
        PrintCommandHelp.help(arguments, 0, false, this.getCommandManager(), actor, "//help");
    }
    
    public MemoizingValueAccess initializeInjectedValues(final Arguments arguments, final Actor actor, final Event event, final boolean isSuggestions) {
        final InjectedValueStore store = MapBackedValueStore.create();
        store.injectValue((Key<Object>)Key.of((Class<T>)Actor.class), (ValueProvider<InjectedValueAccess, Object>)ValueProvider.constant((T)actor));
        if (actor instanceof Player) {
            store.injectValue((Key<Object>)Key.of((Class<T>)Player.class), (ValueProvider<InjectedValueAccess, Object>)ValueProvider.constant((T)actor));
        }
        else {
            store.injectValue((Key<Object>)Key.of((Class<T>)Player.class), context -> {
                throw new CommandException(Caption.of("worldedit.command.player-only", new Object[0]), (ImmutableList<Command>)ImmutableList.of());
            });
        }
        store.injectValue((Key<Object>)Key.of((Class<T>)Arguments.class), (ValueProvider<InjectedValueAccess, Object>)ValueProvider.constant((T)arguments));
        store.injectValue((Key<Object>)Key.of((Class<T>)LocalSession.class), context -> {
            final LocalSession localSession = this.worldEdit.getSessionManager().get(actor);
            localSession.tellVersion(actor);
            return (Optional<Object>)Optional.of(localSession);
        });
        store.injectValue((Key<Object>)Key.of((Class<T>)Boolean.TYPE), context -> Optional.of(isSuggestions));
        store.injectValue((Key<Object>)Key.of((Class<T>)InjectedValueStore.class), (ValueProvider<InjectedValueAccess, Object>)ValueProvider.constant((T)store));
        store.injectValue((Key<Object>)Key.of((Class<T>)Event.class), (ValueProvider<InjectedValueAccess, Object>)ValueProvider.constant((T)event));
        if (event instanceof final CommandEvent commandEvent) {
            final EditSession session = commandEvent.getSession();
            if (session != null) {
                store.injectValue((Key<Object>)Key.of((Class<T>)EditSession.class), context -> Optional.of(session));
            }
        }
        return MemoizingValueAccess.wrap(MergedValueAccess.of(store, this.globalInjectedValues));
    }
    
    private void handleUnknownException(final Actor actor, final Throwable t) {
        PlatformCommandManager.LOGGER.error("An unexpected error while handling a FastAsyncWorldEdit command", t);
        ErrorReporting.trigger(actor, t);
    }
    
    @Subscribe
    public void handleCommandSuggestion(final CommandSuggestionEvent event) {
        try {
            final String rawArgs = event.getArguments();
            final int posOffset = rawArgs.startsWith("/") ? 1 : 0;
            final String arguments = rawArgs.startsWith("/") ? rawArgs.substring(1) : rawArgs;
            final List<Substring> split = this.parseArgs(arguments).collect((Collector<? super Substring, ?, List<Substring>>)Collectors.toList());
            final List<String> argStrings = split.stream().map((Function<? super Object, ?>)Substring::getSubstring).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
            final MemoizingValueAccess access = this.initializeInjectedValues(() -> arguments, event.getActor(), event, true);
            ImmutableSet<Suggestion> suggestions;
            try {
                suggestions = this.commandManager.getSuggestions(access, argStrings);
            }
            catch (final Throwable t) {
                if (!(t instanceof InputParseException) && !(t instanceof CommandException)) {
                    Throwable cause = t;
                    boolean printError = true;
                    while ((cause = cause.getCause()) != null) {
                        if (cause instanceof InputParseException || cause instanceof CommandException) {
                            printError = false;
                            break;
                        }
                    }
                    if (printError) {
                        PlatformCommandManager.LOGGER.error("Unexpected error occurred while generating suggestions for input: {}", (Object)arguments, (Object)t);
                    }
                }
                return;
            }
            event.setSuggestions((List<Substring>)suggestions.stream().map(suggestion -> {
                final int noSlashLength = arguments.length();
                final Substring original = (suggestion.getReplacedArgument() == split.size()) ? Substring.from(arguments, noSlashLength, noSlashLength) : split.get(suggestion.getReplacedArgument());
                return Substring.wrap(suggestion.getSuggestion(), original.getStart() + posOffset, original.getEnd() + posOffset);
            }).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList()));
        }
        catch (final ConditionFailedException e) {
            if (e.getCondition() instanceof PermissionCondition) {
                event.setSuggestions(new ArrayList<Substring>());
            }
        }
    }
    
    public CommandManager getCommandManager() {
        return this.commandManager;
    }
    
    static {
        COMMAND_CLEAN_PATTERN = Pattern.compile("^[/]+");
        LOGGER = LogManagerCompat.getLogger();
        COMMAND_LOG = java.util.logging.Logger.getLogger("com.sk89q.worldedit.CommandLog");
    }
}
