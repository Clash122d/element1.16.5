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
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.part.CommandParts;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.entity.Player;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class SuperPickaxeCommandsRegistration implements CommandRegistration<SuperPickaxeCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_Key;
    private static final Key<Double> double_Key;
    private static final Key<Player> player_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private SuperPickaxeCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument rangePart;
    private final CommandArgument rangePart2;
    
    private SuperPickaxeCommandsRegistration() {
        this.rangePart = CommandParts.arg(TranslatableComponent.of("range"), TextComponent.of("The range of the area pickaxe")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SuperPickaxeCommandsRegistration.integer_Key)).build();
        this.rangePart2 = CommandParts.arg(TranslatableComponent.of("range"), TextComponent.of("The range of the recursive pickaxe")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SuperPickaxeCommandsRegistration.double_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static SuperPickaxeCommandsRegistration builder() {
        return new SuperPickaxeCommandsRegistration();
    }
    
    @Override
    public SuperPickaxeCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public SuperPickaxeCommandsRegistration containerInstance(final SuperPickaxeCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public SuperPickaxeCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public SuperPickaxeCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("single", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Enable the single block super pickaxe mode"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$single);
            final Method commandMethod = RegistrationUtil.getCommandMethod(SuperPickaxeCommands.class, "single", Player.class, LocalSession.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("area", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Enable the area super pickaxe pickaxe mode"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.rangePart));
            b.action(this::cmd$area);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(SuperPickaxeCommands.class, "area", Player.class, LocalSession.class, Integer.TYPE);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("recursive", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"recur"));
            b.description(TextComponent.of("Enable the recursive super pickaxe pickaxe mode"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.rangePart2));
            b.action(this::cmd$recursive);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(SuperPickaxeCommands.class, "recursive", Player.class, LocalSession.class, Double.TYPE);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
        });
    }
    
    private int cmd$single(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SuperPickaxeCommands.class, "single", Player.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.single(this.extract$player(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$area(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SuperPickaxeCommands.class, "area", Player.class, LocalSession.class, Integer.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.area(this.extract$player(parameters), this.extract$session(parameters), this.extract$range(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$recursive(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SuperPickaxeCommands.class, "recursive", Player.class, LocalSession.class, Double.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.recursive(this.extract$player(parameters), this.extract$session(parameters), this.extract$range2(parameters));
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
        return RegistrationUtil.requireOptional(SuperPickaxeCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)SuperPickaxeCommandsRegistration.player_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SuperPickaxeCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)SuperPickaxeCommandsRegistration.localSession_Key));
    }
    
    private int extract$range(final CommandParameters parameters) {
        return this.rangePart.value(parameters).asSingle(SuperPickaxeCommandsRegistration.integer_Key);
    }
    
    private double extract$range2(final CommandParameters parameters) {
        return this.rangePart2.value(parameters).asSingle(SuperPickaxeCommandsRegistration.double_Key);
    }
    
    static {
        integer_Key = Key.of(Integer.class);
        double_Key = Key.of(Double.class);
        player_Key = Key.of(Player.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
