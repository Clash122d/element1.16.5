// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.lang.annotation.Annotation;
import com.sk89q.worldedit.internal.annotation.MultiDirection;
import org.enginehub.piston.Command;
import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import java.lang.reflect.Method;
import org.enginehub.piston.internal.RegistrationUtil;
import java.util.List;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.part.CommandPart;
import java.util.Collection;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.math.BlockVector3;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.gen.CommandRegistration;

public final class ExpandCommandsRegistration implements CommandRegistration<ExpandCommands>
{
    private static final Key<Integer> integer_Key;
    private static final Key<BlockVector3> blockVector3_multiDirection_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<World> world_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private ExpandCommands containerInstance;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument amountPart;
    private final CommandArgument reverseAmountPart;
    private final CommandArgument directionPart;
    
    private ExpandCommandsRegistration() {
        this.amountPart = CommandParts.arg(TranslatableComponent.of("amount"), TextComponent.of("Amount to expand the selection by, can be `vert` to expand to the whole vertical column")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ExpandCommandsRegistration.integer_Key)).build();
        this.reverseAmountPart = CommandParts.arg(TranslatableComponent.of("reverseAmount"), TextComponent.of("Amount to expand the selection by in the other direction")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"0")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ExpandCommandsRegistration.integer_Key)).build();
        this.directionPart = CommandParts.arg(TranslatableComponent.of("direction"), TextComponent.of("Direction to expand")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"me")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ExpandCommandsRegistration.blockVector3_multiDirection_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static ExpandCommandsRegistration builder() {
        return new ExpandCommandsRegistration();
    }
    
    @Override
    public ExpandCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public ExpandCommandsRegistration containerInstance(final ExpandCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public ExpandCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("/expand", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Expand the selection area"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.amountPart, (Object)this.reverseAmountPart, (Object)this.directionPart));
            b.action(this::cmd$_expand);
        });
    }
    
    private int cmd$_expand(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ExpandCommands.class, "expand", Actor.class, World.class, LocalSession.class, Integer.TYPE, Integer.TYPE, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.expand(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$amount(parameters), this.extract$reverseAmount(parameters), this.extract$direction(parameters));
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
        return RegistrationUtil.requireOptional(ExpandCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)ExpandCommandsRegistration.actor_Key));
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ExpandCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)ExpandCommandsRegistration.world_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ExpandCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)ExpandCommandsRegistration.localSession_Key));
    }
    
    private int extract$amount(final CommandParameters parameters) {
        return this.amountPart.value(parameters).asSingle(ExpandCommandsRegistration.integer_Key);
    }
    
    private int extract$reverseAmount(final CommandParameters parameters) {
        return this.reverseAmountPart.value(parameters).asSingle(ExpandCommandsRegistration.integer_Key);
    }
    
    private List<BlockVector3> extract$direction(final CommandParameters parameters) {
        return (List<BlockVector3>)this.directionPart.value(parameters).asMultiple(ExpandCommandsRegistration.blockVector3_multiDirection_Key);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        blockVector3_multiDirection_Key = Key.of(BlockVector3.class, MultiDirection.class);
        actor_Key = Key.of(Actor.class);
        world_Key = Key.of(World.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
