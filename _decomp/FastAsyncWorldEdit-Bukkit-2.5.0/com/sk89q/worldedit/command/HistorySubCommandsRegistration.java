// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.command.util.annotation.AllowedRegion;
import com.google.common.reflect.TypeToken;
import java.lang.annotation.Annotation;
import com.sk89q.worldedit.command.util.annotation.Time;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import com.sk89q.worldedit.WorldEditException;
import java.util.List;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import org.enginehub.piston.internal.RegistrationUtil;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.command.argument.Arguments;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.regions.Region;
import com.fastasyncworldedit.core.database.RollbackDatabase;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.entity.Player;
import java.util.UUID;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class HistorySubCommandsRegistration implements CommandRegistration<HistorySubCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<UUID> uUID_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Long> long_time_Key;
    private static final Key<Player> player_Key;
    private static final Key<World> world_Key;
    private static final Key<RollbackDatabase> rollbackDatabase_Key;
    private static final Key<Region[]> region$Array_allowedRegion_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<Arguments> arguments_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private HistorySubCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final ArgAcceptingCommandFlag otherPart;
    private final ArgAcceptingCommandFlag radiusPart;
    private final ArgAcceptingCommandFlag timeDiffPart;
    private final ArgAcceptingCommandFlag otherPart2;
    private final NoArgCommandFlag restorePart;
    private final CommandArgument otherPart3;
    private final CommandArgument indexPart;
    private final ArgAcceptingCommandFlag radiusPart2;
    private final ArgAcceptingCommandFlag timeDiffPart2;
    private final ArgAcceptingCommandFlag pagePart;
    
    private HistorySubCommandsRegistration() {
        this.otherPart = CommandParts.flag('u', TextComponent.of("String user")).withRequiredArg().argNamed(TranslatableComponent.of("other")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"me")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.uUID_Key)).build();
        this.radiusPart = CommandParts.flag('r', TextComponent.of("radius")).withRequiredArg().argNamed(TranslatableComponent.of("radius")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.integer_Key)).build();
        this.timeDiffPart = CommandParts.flag('t', TextComponent.of("Time e.g. 20s")).withRequiredArg().argNamed(TranslatableComponent.of("timeDiff")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.long_time_Key)).build();
        this.otherPart2 = CommandParts.flag('u', TextComponent.of("String user")).withRequiredArg().argNamed(TranslatableComponent.of("other")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.uUID_Key)).build();
        this.restorePart = CommandParts.flag('f', TextComponent.of("Restore instead of rollback")).build();
        this.otherPart3 = CommandParts.arg(TranslatableComponent.of("other"), TextComponent.of("Player uuid/name")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.uUID_Key)).build();
        this.indexPart = CommandParts.arg(TranslatableComponent.of("index"), TextComponent.of("edit index")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.integer_Key)).build();
        this.radiusPart2 = CommandParts.flag('r', TextComponent.of("radius")).withRequiredArg().argNamed(TranslatableComponent.of("radius")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.integer_Key)).build();
        this.timeDiffPart2 = CommandParts.flag('t', TextComponent.of("Time e.g. 20s")).withRequiredArg().argNamed(TranslatableComponent.of("timeDiff")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.long_time_Key)).build();
        this.pagePart = CommandParts.flag('p', TextComponent.of("Page to view.")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistorySubCommandsRegistration.integer_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static HistorySubCommandsRegistration builder() {
        return new HistorySubCommandsRegistration();
    }
    
    @Override
    public HistorySubCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public HistorySubCommandsRegistration containerInstance(final HistorySubCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public HistorySubCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public HistorySubCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("restore", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"rerun"));
            b.description(TextComponent.of("Rerun edits - The time uses s, m, h, d, y.\n - Import from disk: /history import"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.otherPart, (Object)this.radiusPart, (Object)this.timeDiffPart));
            b.action(this::cmd$restore);
            final Method commandMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "rerun", Player.class, World.class, RollbackDatabase.class, Region[].class, UUID.class, Integer.TYPE, Long.TYPE);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("rollback", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Undo a specific edit.  - The time uses s, m, h, d, y."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.otherPart2, (Object)this.radiusPart, (Object)this.timeDiffPart, (Object)this.restorePart));
            b.action(this::cmd$rollback);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "rollback", Player.class, World.class, RollbackDatabase.class, Region[].class, UUID.class, Integer.TYPE, Long.TYPE, Boolean.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("import", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Import history into the database - The time uses s, m, h, d, y.\n - Import from disk: /history import"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$import);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "importdb", Actor.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("info", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"summary", (Object)"summarize"));
            b.description(TextComponent.of("Summarize an edit"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.otherPart3, (Object)this.indexPart));
            b.action(this::cmd$info);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "summary", Player.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("find", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"inspect", (Object)"search", (Object)"near"));
            b.description(TextComponent.of("Find nearby edits"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.otherPart2, (Object)this.radiusPart2, (Object)this.timeDiffPart2, (Object)this.pagePart));
            b.action(this::cmd$find);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "find", Player.class, World.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class, Long.class, Integer.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("distr", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"distribution"));
            b.description(TextComponent.of("View block distribution for an edit"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.otherPart3, (Object)this.indexPart, (Object)this.pagePart));
            b.action(this::cmd$distr);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "distr", Player.class, LocalSession.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class, Integer.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("list", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("List your history"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.otherPart3, (Object)this.pagePart));
            b.action(this::cmd$list);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "list", Player.class, LocalSession.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("clear", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Clear your history"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$clear);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "clearHistory", Actor.class, LocalSession.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
        });
    }
    
    private int cmd$restore(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "rerun", Player.class, World.class, RollbackDatabase.class, Region[].class, UUID.class, Integer.TYPE, Long.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.rerun(this.extract$player(parameters), this.extract$world(parameters), this.extract$database(parameters), this.extract$allowedRegions(parameters), this.extract$other(parameters), this.extract$radius(parameters), this.extract$timeDiff(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$rollback(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "rollback", Player.class, World.class, RollbackDatabase.class, Region[].class, UUID.class, Integer.TYPE, Long.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.rollback(this.extract$player(parameters), this.extract$world(parameters), this.extract$database(parameters), this.extract$allowedRegions(parameters), this.extract$other2(parameters), this.extract$radius(parameters), this.extract$timeDiff(parameters), this.extract$restore(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$import(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "importdb", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.importdb(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$info(final CommandParameters parameters) throws WorldEditException, ExecutionException, InterruptedException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "summary", Player.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.summary(this.extract$player(parameters), this.extract$database(parameters), this.extract$arguments(parameters), this.extract$other3(parameters), this.extract$index(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$find(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "find", Player.class, World.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class, Long.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.find(this.extract$player(parameters), this.extract$world(parameters), this.extract$database(parameters), this.extract$arguments(parameters), this.extract$other2(parameters), this.extract$radius2(parameters), this.extract$timeDiff2(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$distr(final CommandParameters parameters) throws ExecutionException, InterruptedException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "distr", Player.class, LocalSession.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.distr(this.extract$player(parameters), this.extract$session(parameters), this.extract$database(parameters), this.extract$arguments(parameters), this.extract$other3(parameters), this.extract$index(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$list(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "list", Player.class, LocalSession.class, RollbackDatabase.class, Arguments.class, UUID.class, Integer.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.list(this.extract$player(parameters), this.extract$session(parameters), this.extract$database(parameters), this.extract$arguments(parameters), this.extract$other3(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$clear(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistorySubCommands.class, "clearHistory", Actor.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.clearHistory(this.extract$actor(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistorySubCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)HistorySubCommandsRegistration.player_Key));
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistorySubCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)HistorySubCommandsRegistration.world_Key));
    }
    
    private RollbackDatabase extract$database(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistorySubCommandsRegistration.rollbackDatabase_Key, "database", (Optional<RollbackDatabase>)parameters.injectedValue((Key<T>)HistorySubCommandsRegistration.rollbackDatabase_Key));
    }
    
    private Region[] extract$allowedRegions(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistorySubCommandsRegistration.region$Array_allowedRegion_Key, "allowedRegions", (Optional<Region[]>)parameters.injectedValue((Key<T>)HistorySubCommandsRegistration.region$Array_allowedRegion_Key));
    }
    
    private UUID extract$other(final CommandParameters parameters) {
        return this.otherPart.value(parameters).asSingle(HistorySubCommandsRegistration.uUID_Key);
    }
    
    private int extract$radius(final CommandParameters parameters) {
        return this.radiusPart.value(parameters).asSingle(HistorySubCommandsRegistration.integer_Key);
    }
    
    private long extract$timeDiff(final CommandParameters parameters) {
        return this.timeDiffPart.value(parameters).asSingle(HistorySubCommandsRegistration.long_time_Key);
    }
    
    private UUID extract$other2(final CommandParameters parameters) {
        return this.otherPart2.value(parameters).asSingle(HistorySubCommandsRegistration.uUID_Key);
    }
    
    private boolean extract$restore(final CommandParameters parameters) {
        return this.restorePart.in(parameters);
    }
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistorySubCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)HistorySubCommandsRegistration.actor_Key));
    }
    
    private Arguments extract$arguments(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistorySubCommandsRegistration.arguments_Key, "arguments", (Optional<Arguments>)parameters.injectedValue((Key<T>)HistorySubCommandsRegistration.arguments_Key));
    }
    
    private UUID extract$other3(final CommandParameters parameters) {
        return this.otherPart3.value(parameters).asSingle(HistorySubCommandsRegistration.uUID_Key);
    }
    
    private Integer extract$index(final CommandParameters parameters) {
        return this.indexPart.value(parameters).asSingle(HistorySubCommandsRegistration.integer_Key);
    }
    
    private Integer extract$radius2(final CommandParameters parameters) {
        return this.radiusPart2.value(parameters).asSingle(HistorySubCommandsRegistration.integer_Key);
    }
    
    private Long extract$timeDiff2(final CommandParameters parameters) {
        return this.timeDiffPart2.value(parameters).asSingle(HistorySubCommandsRegistration.long_time_Key);
    }
    
    private Integer extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(HistorySubCommandsRegistration.integer_Key);
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistorySubCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)HistorySubCommandsRegistration.localSession_Key));
    }
    
    static {
        uUID_Key = Key.of(UUID.class);
        integer_Key = Key.of(Integer.class);
        long_time_Key = Key.of(Long.class, Time.class);
        player_Key = Key.of(Player.class);
        world_Key = Key.of(World.class);
        rollbackDatabase_Key = Key.of(RollbackDatabase.class);
        region$Array_allowedRegion_Key = Key.of((com.google.common.reflect.TypeToken<Region[]>)new TypeToken<Region[]>() {}, AllowedRegion.class);
        actor_Key = Key.of(Actor.class);
        arguments_Key = Key.of(Arguments.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
