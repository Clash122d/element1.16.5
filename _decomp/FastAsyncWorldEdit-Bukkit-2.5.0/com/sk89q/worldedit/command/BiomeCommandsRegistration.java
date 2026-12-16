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
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.world.biome.BiomeType;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class BiomeCommandsRegistration implements CommandRegistration<BiomeCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_Key;
    private static final Key<BiomeType> biomeType_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<World> world_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<EditSession> editSession_Key;
    private CommandManager commandManager;
    private BiomeCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final ArgAcceptingCommandFlag pagePart;
    private final NoArgCommandFlag useLineOfSightPart;
    private final NoArgCommandFlag usePositionPart;
    private final CommandArgument targetPart;
    private final NoArgCommandFlag atPositionPart;
    
    private BiomeCommandsRegistration() {
        this.pagePart = CommandParts.flag('p', TextComponent.of("Page number.")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BiomeCommandsRegistration.integer_Key)).build();
        this.useLineOfSightPart = CommandParts.flag('t', TextComponent.of("Use the block you are looking at.")).build();
        this.usePositionPart = CommandParts.flag('p', TextComponent.of("Use the block you are currently in.")).build();
        this.targetPart = CommandParts.arg(TranslatableComponent.of("target"), TextComponent.of("Biome type.")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)BiomeCommandsRegistration.biomeType_Key)).build();
        this.atPositionPart = CommandParts.flag('p', TextComponent.of("Use your current position")).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static BiomeCommandsRegistration builder() {
        return new BiomeCommandsRegistration();
    }
    
    @Override
    public BiomeCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public BiomeCommandsRegistration containerInstance(final BiomeCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public BiomeCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public BiomeCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("biomelist", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"biomels", (Object)"/biomelist", (Object)"/listbiomes"));
            b.description(TextComponent.of("Gets all biomes available."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.pagePart));
            b.action(this::cmd$biomelist);
            final Method commandMethod = RegistrationUtil.getCommandMethod(BiomeCommands.class, "biomeList", Actor.class, Integer.TYPE);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("biomeinfo", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Get the biome of the targeted block."));
            b.footer(TextComponent.of("By default, uses all blocks in your selection."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.useLineOfSightPart, (Object)this.usePositionPart));
            b.action(this::cmd$biomeinfo);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(BiomeCommands.class, "biomeInfo", Actor.class, World.class, LocalSession.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("/setbiome", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Sets the biome of your current block or region."));
            b.footer(TextComponent.of("By default, uses all the blocks in your selection"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.targetPart, (Object)this.atPositionPart));
            b.action(this::cmd$_setbiome);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(BiomeCommands.class, "setBiome", Actor.class, World.class, LocalSession.class, EditSession.class, BiomeType.class, Boolean.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
        });
    }
    
    private int cmd$biomelist(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BiomeCommands.class, "biomeList", Actor.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.biomeList(this.extract$actor(parameters), this.extract$page(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$biomeinfo(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BiomeCommands.class, "biomeInfo", Actor.class, World.class, LocalSession.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.biomeInfo(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$useLineOfSight(parameters), this.extract$usePosition(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_setbiome(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(BiomeCommands.class, "setBiome", Actor.class, World.class, LocalSession.class, EditSession.class, BiomeType.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.setBiome(this.extract$actor(parameters), this.extract$world(parameters), this.extract$session(parameters), this.extract$editSession(parameters), this.extract$target(parameters), this.extract$atPosition(parameters));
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
        return RegistrationUtil.requireOptional(BiomeCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)BiomeCommandsRegistration.actor_Key));
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(BiomeCommandsRegistration.integer_Key);
    }
    
    private World extract$world(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BiomeCommandsRegistration.world_Key, "world", (Optional<World>)parameters.injectedValue((Key<T>)BiomeCommandsRegistration.world_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BiomeCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)BiomeCommandsRegistration.localSession_Key));
    }
    
    private boolean extract$useLineOfSight(final CommandParameters parameters) {
        return this.useLineOfSightPart.in(parameters);
    }
    
    private boolean extract$usePosition(final CommandParameters parameters) {
        return this.usePositionPart.in(parameters);
    }
    
    private EditSession extract$editSession(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(BiomeCommandsRegistration.editSession_Key, "editSession", (Optional<EditSession>)parameters.injectedValue((Key<T>)BiomeCommandsRegistration.editSession_Key));
    }
    
    private BiomeType extract$target(final CommandParameters parameters) {
        return this.targetPart.value(parameters).asSingle(BiomeCommandsRegistration.biomeType_Key);
    }
    
    private boolean extract$atPosition(final CommandParameters parameters) {
        return this.atPositionPart.in(parameters);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        biomeType_Key = Key.of(BiomeType.class);
        actor_Key = Key.of(Actor.class);
        world_Key = Key.of(World.class);
        localSession_Key = Key.of(LocalSession.class);
        editSession_Key = Key.of(EditSession.class);
    }
}
