// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import java.util.List;
import org.enginehub.piston.internal.RegistrationUtil;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.command.util.HookMode;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class WorldEditCommandsRegistration implements CommandRegistration<WorldEditCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<HookMode> hookMode_Key;
    private static final Key<String> string_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<Player> player_Key;
    private CommandManager commandManager;
    private WorldEditCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument hookModePart;
    private final CommandArgument timezonePart;
    private final NoArgCommandFlag listSubCommandsPart;
    private final ArgAcceptingCommandFlag pagePart;
    private final CommandArgument commandPart;
    
    private WorldEditCommandsRegistration() {
        this.hookModePart = CommandParts.arg(TranslatableComponent.of("hookMode"), TextComponent.of("The mode to set the trace hook to")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)WorldEditCommandsRegistration.hookMode_Key)).build();
        this.timezonePart = CommandParts.arg(TranslatableComponent.of("timezone"), TextComponent.of("The timezone to set")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)WorldEditCommandsRegistration.string_Key)).build();
        this.listSubCommandsPart = CommandParts.flag('s', TextComponent.of("List sub-commands of the given command, if applicable")).build();
        this.pagePart = CommandParts.flag('p', TextComponent.of("The page to retrieve")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)WorldEditCommandsRegistration.integer_Key)).build();
        this.commandPart = CommandParts.arg(TranslatableComponent.of("command"), TextComponent.of("The command to retrieve help for")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)WorldEditCommandsRegistration.string_Key)).variable(true).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static WorldEditCommandsRegistration builder() {
        return new WorldEditCommandsRegistration();
    }
    
    @Override
    public WorldEditCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public WorldEditCommandsRegistration containerInstance(final WorldEditCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public WorldEditCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public WorldEditCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("version", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"ver"));
            b.description(TextComponent.of("Get the FAWE version"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$version);
            final Method commandMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "version", Actor.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("reload", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Reload configuration and translations"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$reload);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "reload", Actor.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("debugpaste", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Writes a report of latest.log, config.yml, worldedit-config.yml, strings.json to https://athion.net/ISPaster/paste"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$debugpaste);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "report", Actor.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("threads", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Print all thread stacks"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$threads);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "threads", Actor.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("trace", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Toggles trace hook"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.hookModePart));
            b.action(this::cmd$trace);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "trace", Actor.class, LocalSession.class, HookMode.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("cui", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Complete CUI handshake (internal usage)"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$cui);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "cui", Player.class, LocalSession.class);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("tz", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Set your timezone for snapshots"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.timezonePart));
            b.action(this::cmd$tz);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "tz", Actor.class, LocalSession.class, String.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("help", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Displays help for WorldEdit commands"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.listSubCommandsPart, (Object)this.pagePart, (Object)this.commandPart));
            b.action(this::cmd$help);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "help", Actor.class, Boolean.TYPE, Integer.TYPE, List.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
        });
    }
    
    private int cmd$version(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "version", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.version(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$reload(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "reload", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.reload(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$debugpaste(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "report", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.report(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$threads(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "threads", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.threads(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$trace(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "trace", Actor.class, LocalSession.class, HookMode.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.trace(this.extract$actor(parameters), this.extract$session(parameters), this.extract$hookMode(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$cui(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "cui", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.cui(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$tz(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "tz", Actor.class, LocalSession.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.tz(this.extract$actor(parameters), this.extract$session(parameters), this.extract$timezone(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$help(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(WorldEditCommands.class, "help", Actor.class, Boolean.TYPE, Integer.TYPE, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.help(this.extract$actor(parameters), this.extract$listSubCommands(parameters), this.extract$page(parameters), this.extract$command(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(WorldEditCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)WorldEditCommandsRegistration.actor_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(WorldEditCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)WorldEditCommandsRegistration.localSession_Key));
    }
    
    private HookMode extract$hookMode(final CommandParameters parameters) {
        return this.hookModePart.value(parameters).asSingle(WorldEditCommandsRegistration.hookMode_Key);
    }
    
    private Player extract$player(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(WorldEditCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)WorldEditCommandsRegistration.player_Key));
    }
    
    private String extract$timezone(final CommandParameters parameters) {
        return this.timezonePart.value(parameters).asSingle(WorldEditCommandsRegistration.string_Key);
    }
    
    private boolean extract$listSubCommands(final CommandParameters parameters) {
        return this.listSubCommandsPart.in(parameters);
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(WorldEditCommandsRegistration.integer_Key);
    }
    
    private List<String> extract$command(final CommandParameters parameters) {
        return (List<String>)this.commandPart.value(parameters).asMultiple(WorldEditCommandsRegistration.string_Key);
    }
    
    static {
        hookMode_Key = Key.of(HookMode.class);
        string_Key = Key.of(String.class);
        integer_Key = Key.of(Integer.class);
        actor_Key = Key.of(Actor.class);
        localSession_Key = Key.of(LocalSession.class);
        player_Key = Key.of(Player.class);
    }
}
