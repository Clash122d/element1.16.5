// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
import java.io.IOException;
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
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import java.time.ZonedDateTime;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class SnapshotCommandsRegistration implements CommandRegistration<SnapshotCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_Key;
    private static final Key<String> string_Key;
    private static final Key<ZonedDateTime> zonedDateTime_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<World> world_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private SnapshotCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final ArgAcceptingCommandFlag pagePart;
    private final CommandArgument namePart;
    private final CommandArgument indexPart;
    private final CommandArgument datePart;
    
    private SnapshotCommandsRegistration() {
        this.pagePart = CommandParts.flag('p', TextComponent.of("Page of results to return")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SnapshotCommandsRegistration.integer_Key)).build();
        this.namePart = CommandParts.arg(TranslatableComponent.of("name"), TextComponent.of("Snapshot to use")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SnapshotCommandsRegistration.string_Key)).build();
        this.indexPart = CommandParts.arg(TranslatableComponent.of("index"), TextComponent.of("The list ID to select")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SnapshotCommandsRegistration.integer_Key)).build();
        this.datePart = CommandParts.arg(TranslatableComponent.of("date"), TextComponent.of("The soonest date that may be used")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SnapshotCommandsRegistration.zonedDateTime_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static SnapshotCommandsRegistration builder() {
        return new SnapshotCommandsRegistration();
    }
    
    @Override
    public SnapshotCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public SnapshotCommandsRegistration containerInstance(final SnapshotCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public SnapshotCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public SnapshotCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("list", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("List snapshots"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.pagePart));
            b.action(this::cmd$list);
            final Method commandMethod = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "list", Actor.class, World.class, Integer.TYPE);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("use", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Choose a snapshot to use"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.namePart));
            b.action(this::cmd$use);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "use", Actor.class, World.class, LocalSession.class, String.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("sel", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Choose the snapshot based on the list id"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.indexPart));
            b.action(this::cmd$sel);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "sel", Actor.class, World.class, LocalSession.class, Integer.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("before", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Choose the nearest snapshot before a date"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.datePart));
            b.action(this::cmd$before);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "before", Actor.class, World.class, LocalSession.class, ZonedDateTime.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("after", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Choose the nearest snapshot after a date"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.datePart));
            b.action(this::cmd$after);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "after", Actor.class, World.class, LocalSession.class, ZonedDateTime.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
        });
    }
    
    private int cmd$list(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "list", Actor.class, World.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.list(this.extract$actor(parameters), this.extract$world(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$use(final CommandParameters parameters) throws IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "use", Actor.class, World.class, LocalSession.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.use(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$name(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$sel(final CommandParameters parameters) throws IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "sel", Actor.class, World.class, LocalSession.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.sel(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$index(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$before(final CommandParameters parameters) throws IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "before", Actor.class, World.class, LocalSession.class, ZonedDateTime.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.before(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$date(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$after(final CommandParameters parameters) throws IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SnapshotCommands.class, "after", Actor.class, World.class, LocalSession.class, ZonedDateTime.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.after(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$date(parameters));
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
        return RegistrationUtil.requireOptional(SnapshotCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)SnapshotCommandsRegistration.actor_Key));
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SnapshotCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)SnapshotCommandsRegistration.world_Key));
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(SnapshotCommandsRegistration.integer_Key);
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SnapshotCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)SnapshotCommandsRegistration.localSession_Key));
    }
    
    private String extract$name(final CommandParameters parameters) {
        return this.namePart.value(parameters).asSingle(SnapshotCommandsRegistration.string_Key);
    }
    
    private int extract$index(final CommandParameters parameters) {
        return this.indexPart.value(parameters).asSingle(SnapshotCommandsRegistration.integer_Key);
    }
    
    private ZonedDateTime extract$date(final CommandParameters parameters) {
        return this.datePart.value(parameters).asSingle(SnapshotCommandsRegistration.zonedDateTime_Key);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        string_Key = Key.of(String.class);
        zonedDateTime_Key = Key.of(ZonedDateTime.class);
        actor_Key = Key.of(Actor.class);
        world_Key = Key.of(World.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
