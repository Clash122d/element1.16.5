// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
import com.sk89q.worldedit.WorldEditException;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.Command;
import java.lang.reflect.Method;
import org.enginehub.piston.internal.RegistrationUtil;
import java.util.List;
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

public final class ScriptingCommandsRegistration implements CommandRegistration<ScriptingCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<String> string_Key;
    private static final Key<Player> player_Key;
    private static final Key<LocalSession> localSession_Key;
    private CommandManager commandManager;
    private ScriptingCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument filenamePart;
    private final CommandArgument argsPart;
    
    private ScriptingCommandsRegistration() {
        this.filenamePart = CommandParts.arg(TranslatableComponent.of("filename"), TextComponent.of("Filename of the CraftScript to load")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ScriptingCommandsRegistration.string_Key)).build();
        this.argsPart = CommandParts.arg(TranslatableComponent.of("args"), TextComponent.of("Arguments to the CraftScript")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)ScriptingCommandsRegistration.string_Key)).variable(true).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static ScriptingCommandsRegistration builder() {
        return new ScriptingCommandsRegistration();
    }
    
    @Override
    public ScriptingCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public ScriptingCommandsRegistration containerInstance(final ScriptingCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public ScriptingCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public ScriptingCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("cs", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/cs"));
            b.description(TextComponent.of("Execute a CraftScript"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.filenamePart, (Object)this.argsPart));
            b.action(this::cmd$cs);
            final Method commandMethod = RegistrationUtil.getCommandMethod(ScriptingCommands.class, "execute", Player.class, LocalSession.class, String.class, List.class);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register(".s", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"/.s"));
            b.description(TextComponent.of("Execute last CraftScript"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.argsPart));
            b.action(this::cmd$_s);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(ScriptingCommands.class, "executeLast", Player.class, LocalSession.class, List.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
        });
    }
    
    private int cmd$cs(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ScriptingCommands.class, "execute", Player.class, LocalSession.class, String.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.execute(this.extract$player(parameters), this.extract$session(parameters), this.extract$filename(parameters), this.extract$args(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$_s(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(ScriptingCommands.class, "executeLast", Player.class, LocalSession.class, List.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.executeLast(this.extract$player(parameters), this.extract$session(parameters), this.extract$args(parameters));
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
        return RegistrationUtil.requireOptional(ScriptingCommandsRegistration.player_Key, "player", (Optional<Player>)parameters.injectedValue((Key<T>)ScriptingCommandsRegistration.player_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(ScriptingCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)ScriptingCommandsRegistration.localSession_Key));
    }
    
    private String extract$filename(final CommandParameters parameters) {
        return this.filenamePart.value(parameters).asSingle(ScriptingCommandsRegistration.string_Key);
    }
    
    private List<String> extract$args(final CommandParameters parameters) {
        return (List<String>)this.argsPart.value(parameters).asMultiple(ScriptingCommandsRegistration.string_Key);
    }
    
    static {
        string_Key = Key.of(String.class);
        player_Key = Key.of(Player.class);
        localSession_Key = Key.of(LocalSession.class);
    }
}
