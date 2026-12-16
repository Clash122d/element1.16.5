// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.lang.annotation.Annotation;
import com.sk89q.worldedit.command.util.annotation.Confirm;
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
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class HistoryCommandsRegistration implements CommandRegistration<HistoryCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<Integer> integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_LIMIT_Key;
    private static final Key<String> string_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private HistoryCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument timesPart;
    private final CommandArgument playerNamePart;
    private final CommandArgument timesPart2;
    private final CommandArgument playerNamePart2;
    
    private HistoryCommandsRegistration() {
        this.timesPart = CommandParts.arg(TranslatableComponent.of("times"), TextComponent.of("Number of undoes to perform")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistoryCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_LIMIT_Key)).build();
        this.playerNamePart = CommandParts.arg(TranslatableComponent.of("player"), TextComponent.of("Undo this player's operations")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistoryCommandsRegistration.string_Key)).build();
        this.timesPart2 = CommandParts.arg(TranslatableComponent.of("times"), TextComponent.of("Number of redoes to perform")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistoryCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_LIMIT_Key)).build();
        this.playerNamePart2 = CommandParts.arg(TranslatableComponent.of("player"), TextComponent.of("Redo this player's operations")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)HistoryCommandsRegistration.string_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static HistoryCommandsRegistration builder() {
        return new HistoryCommandsRegistration();
    }
    
    @Override
    public HistoryCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public HistoryCommandsRegistration containerInstance(final HistoryCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public HistoryCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public HistoryCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("undo", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/undo"));
            b.description(TextComponent.of("Undoes the last action (from history)"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.timesPart, (Object)this.playerNamePart));
            b.action(this::cmd$undo);
            final Method commandMethod = RegistrationUtil.getCommandMethod(HistoryCommands.class, "undo", Actor.class, LocalSession.class, Integer.TYPE, String.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("redo", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/redo"));
            b.description(TextComponent.of("Redoes the last action (from history)"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.timesPart2, (Object)this.playerNamePart2));
            b.action(this::cmd$redo);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(HistoryCommands.class, "redo", Actor.class, LocalSession.class, Integer.TYPE, String.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("clearhistory", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/clearhistory"));
            b.description(TextComponent.of("Clear your history"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$clearhistory);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(HistoryCommands.class, "clearHistory", Actor.class, LocalSession.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
        });
    }
    
    private int cmd$undo(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistoryCommands.class, "undo", Actor.class, LocalSession.class, Integer.TYPE, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.undo(this.extract$actor(parameters), this.extract$session(parameters), this.extract$times(parameters), this.extract$playerName(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$redo(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistoryCommands.class, "redo", Actor.class, LocalSession.class, Integer.TYPE, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.redo(this.extract$actor(parameters), this.extract$session(parameters), this.extract$times2(parameters), this.extract$playerName2(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$clearhistory(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(HistoryCommands.class, "clearHistory", Actor.class, LocalSession.class);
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
    
    private Actor extract$actor(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistoryCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)HistoryCommandsRegistration.actor_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(HistoryCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)HistoryCommandsRegistration.localSession_Key));
    }
    
    private int extract$times(final CommandParameters parameters) {
        return this.timesPart.value(parameters).asSingle(HistoryCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_LIMIT_Key);
    }
    
    private String extract$playerName(final CommandParameters parameters) {
        return this.playerNamePart.value(parameters).asSingle(HistoryCommandsRegistration.string_Key);
    }
    
    private int extract$times2(final CommandParameters parameters) {
        return this.timesPart2.value(parameters).asSingle(HistoryCommandsRegistration.integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_LIMIT_Key);
    }
    
    private String extract$playerName2(final CommandParameters parameters) {
        return this.playerNamePart2.value(parameters).asSingle(HistoryCommandsRegistration.string_Key);
    }
    
    static {
        integer_confirmcom_sk89q_worldedit_command_util_annotation_Confirm_Processor_LIMIT_Key = Key.of(Integer.class, new Object() {
            Annotation a(@Confirm(Confirm.Processor.LIMIT) final Object ah) {
                try {
                    return this.getClass().getDeclaredMethod("a", Object.class).getParameterAnnotations()[0][0];
                }
                catch (final NoSuchMethodException e) {
                    throw new RuntimeException(e);
                }
            }
        }.a(null));
        string_Key = Key.of(String.class);
        actor_Key = Key.of(Actor.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
