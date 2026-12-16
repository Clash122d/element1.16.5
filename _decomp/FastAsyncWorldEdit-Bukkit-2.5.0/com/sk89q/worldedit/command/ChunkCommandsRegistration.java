// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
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
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.entity.Player;
import java.time.ZonedDateTime;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class ChunkCommandsRegistration implements CommandRegistration<ChunkCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_Key;
    private static final Key<ZonedDateTime> zonedDateTime_Key;
    private static final Key<Player> player_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<World> world_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private ChunkCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final ArgAcceptingCommandFlag pagePart;
    private final ArgAcceptingCommandFlag beforeTimePart;
    
    private ChunkCommandsRegistration() {
        this.pagePart = CommandParts.flag('p', TextComponent.of("Page number.")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ChunkCommandsRegistration.integer_Key)).build();
        this.beforeTimePart = CommandParts.flag('o', TextComponent.of("Only delete chunks older than the specified time.")).withRequiredArg().argNamed(TranslatableComponent.of("beforeTime")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ChunkCommandsRegistration.zonedDateTime_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static ChunkCommandsRegistration builder() {
        return new ChunkCommandsRegistration();
    }
    
    @Override
    public ChunkCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public ChunkCommandsRegistration containerInstance(final ChunkCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public ChunkCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public ChunkCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("chunkinfo", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/chunkinfo"));
            b.description(TextComponent.of("Get information about the chunk you're inside"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$chunkinfo);
            final Method commandMethod = RegistrationUtil.getCommandMethod(ChunkCommands.class, "chunkInfo", Player.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("listchunks", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/listchunks"));
            b.description(TextComponent.of("List chunks that your selection includes"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.pagePart));
            b.action(this::cmd$listchunks);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(ChunkCommands.class, "listChunks", Actor.class, World.class, LocalSession.class, Integer.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("delchunks", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/delchunks"));
            b.description(TextComponent.of("Delete chunks that your selection includes"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.beforeTimePart));
            b.action(this::cmd$delchunks);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(ChunkCommands.class, "deleteChunks", Actor.class, World.class, LocalSession.class, ZonedDateTime.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
        });
    }
    
    private int cmd$chunkinfo(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ChunkCommands.class, "chunkInfo", Player.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.chunkInfo(this.extract$player(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$listchunks(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ChunkCommands.class, "listChunks", Actor.class, World.class, LocalSession.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.listChunks(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$delchunks(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ChunkCommands.class, "deleteChunks", Actor.class, World.class, LocalSession.class, ZonedDateTime.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.deleteChunks(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$beforeTime(parameters));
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
        return RegistrationUtil.requireOptional(ChunkCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)ChunkCommandsRegistration.player_Key));
    }
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ChunkCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)ChunkCommandsRegistration.actor_Key));
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ChunkCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)ChunkCommandsRegistration.world_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ChunkCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)ChunkCommandsRegistration.localSession_Key));
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(ChunkCommandsRegistration.integer_Key);
    }
    
    private ZonedDateTime extract$beforeTime(final CommandParameters parameters) {
        return this.beforeTimePart.value(parameters).asSingle(ChunkCommandsRegistration.zonedDateTime_Key);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        zonedDateTime_Key = Key.of(ZonedDateTime.class);
        player_Key = Key.of(Player.class);
        actor_Key = Key.of(Actor.class);
        world_Key = Key.of(World.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
