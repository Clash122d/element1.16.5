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
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class SnapshotUtilCommandsRegistration implements CommandRegistration<SnapshotUtilCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<String> string_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<World> world_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<EditSession> editSession_Key;
    private CommandManager commandManager;
    private SnapshotUtilCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument snapshotNamePart;
    private final NoArgCommandFlag restoreBiomesPart;
    private final NoArgCommandFlag restoreEntitiesPart;
    
    private SnapshotUtilCommandsRegistration() {
        this.snapshotNamePart = CommandParts.arg(TranslatableComponent.of("snapshot"), TextComponent.of("The snapshot to restore")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SnapshotUtilCommandsRegistration.string_Key)).build();
        this.restoreBiomesPart = CommandParts.flag('b', TextComponent.of("If biomes should be restored. If restoring from pre-1.15 to 1.15+, biomes may not be exactly the same due to 3D biomes.")).build();
        this.restoreEntitiesPart = CommandParts.flag('e', TextComponent.of("If entities should be restored. Will cause issues with duplicate entities if all original entities were not removed.")).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static SnapshotUtilCommandsRegistration builder() {
        return new SnapshotUtilCommandsRegistration();
    }
    
    @Override
    public SnapshotUtilCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public SnapshotUtilCommandsRegistration containerInstance(final SnapshotUtilCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public SnapshotUtilCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public SnapshotUtilCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("restore", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/restore"));
            b.description(TextComponent.of("Restore the selection from a snapshot"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.snapshotNamePart, (Object)this.restoreBiomesPart, (Object)this.restoreEntitiesPart));
            b.action(this::cmd$restore);
            final Method commandMethod = RegistrationUtil.getCommandMethod(SnapshotUtilCommands.class, "restore", Actor.class, World.class, LocalSession.class, EditSession.class, String.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
        });
    }
    
    private int cmd$restore(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SnapshotUtilCommands.class, "restore", Actor.class, World.class, LocalSession.class, EditSession.class, String.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.restore(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$snapshotName(parameters), this.extract$restoreBiomes(parameters), this.extract$restoreEntities(parameters));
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
        return RegistrationUtil.requireOptional(SnapshotUtilCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)SnapshotUtilCommandsRegistration.actor_Key));
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SnapshotUtilCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)SnapshotUtilCommandsRegistration.world_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SnapshotUtilCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)SnapshotUtilCommandsRegistration.localSession_Key));
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SnapshotUtilCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)SnapshotUtilCommandsRegistration.editSession_Key));
    }
    
    private String extract$snapshotName(final CommandParameters parameters) {
        return this.snapshotNamePart.value(parameters).asSingle(SnapshotUtilCommandsRegistration.string_Key);
    }
    
    private boolean extract$restoreBiomes(final CommandParameters parameters) {
        return this.restoreBiomesPart.in(parameters);
    }
    
    private boolean extract$restoreEntities(final CommandParameters parameters) {
        return this.restoreEntitiesPart.in(parameters);
    }
    
    static {
        string_Key = Key.of(String.class);
        actor_Key = Key.of(Actor.class);
        world_Key = Key.of(World.class);
        localSession_Key = Key.of(LocalSession.class);
        editSession_Key = Key.of(EditSession.class);
    }
}
