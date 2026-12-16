// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import java.util.Optional;
import java.io.IOException;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.util.io.file.FilenameException;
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
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.NoArgCommandFlag;
import org.enginehub.piston.part.CommandArgument;
import org.enginehub.piston.gen.CommandCallListener;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.CommandManager;
import com.sk89q.worldedit.command.argument.Arguments;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.extension.platform.Actor;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.command.util.CommandPermissionsConditionGenerator;
import org.enginehub.piston.gen.CommandRegistration;

public final class SchematicCommandsRegistration implements CommandRegistration<SchematicCommands>, CommandPermissionsConditionGenerator.Registration
{
    private static final Key<String> string_Key;
    private static final Key<Integer> integer_Key;
    private static final Key<Actor> actor_Key;
    private static final Key<LocalSession> localSession_Key;
    private static final Key<Arguments> arguments_Key;
    private CommandManager commandManager;
    private SchematicCommands containerInstance;
    private CommandPermissionsConditionGenerator commandPermissionsConditionGenerator;
    private ImmutableList<CommandCallListener> listeners;
    private final CommandArgument formatNamePart;
    private final CommandArgument filenamePart;
    private final NoArgCommandFlag overwritePart;
    private final CommandArgument fileNamePart;
    private final CommandArgument directoryPart;
    private final NoArgCommandFlag allowOverwritePart;
    private final NoArgCommandFlag globalPart;
    private final ArgAcceptingCommandFlag pagePart;
    private final NoArgCommandFlag oldFirstPart;
    private final NoArgCommandFlag newFirstPart;
    private final ArgAcceptingCommandFlag formatNamePart2;
    private final CommandArgument filterPart;
    
    private SchematicCommandsRegistration() {
        this.formatNamePart = CommandParts.arg(TranslatableComponent.of("formatName"), TextComponent.of("Format name.")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"fast")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SchematicCommandsRegistration.string_Key)).build();
        this.filenamePart = CommandParts.arg(TranslatableComponent.of("filename"), TextComponent.of("File name.")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SchematicCommandsRegistration.string_Key)).build();
        this.overwritePart = CommandParts.flag('o', TextComponent.of("Overwrite/replace existing clipboard(s)")).build();
        this.fileNamePart = CommandParts.arg(TranslatableComponent.of("fileName"), TextComponent.of("File name, requires extension.")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SchematicCommandsRegistration.string_Key)).build();
        this.directoryPart = CommandParts.arg(TranslatableComponent.of("directory"), TextComponent.of("Directory.")).defaultsTo((Iterable<String>)ImmutableList.of()).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SchematicCommandsRegistration.string_Key)).build();
        this.allowOverwritePart = CommandParts.flag('f', TextComponent.of("Overwrite an existing file.")).build();
        this.globalPart = CommandParts.flag('g', TextComponent.of("Bypasses per-player-schematic folders")).build();
        this.pagePart = CommandParts.flag('p', TextComponent.of("Page to view.")).withRequiredArg().argNamed(TranslatableComponent.of("page")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"1")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SchematicCommandsRegistration.integer_Key)).build();
        this.oldFirstPart = CommandParts.flag('d', TextComponent.of("Sort by date, oldest first")).build();
        this.newFirstPart = CommandParts.flag('n', TextComponent.of("Sort by date, newest first")).build();
        this.formatNamePart2 = CommandParts.flag('f', TextComponent.of("Restricts by format.")).withRequiredArg().argNamed(TranslatableComponent.of("formatName")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SchematicCommandsRegistration.string_Key)).build();
        this.filterPart = CommandParts.arg(TranslatableComponent.of("filter"), TextComponent.of("Filter for schematics")).defaultsTo((Iterable<String>)ImmutableList.of((Object)"all")).ofTypes((Collection<Key<?>>)ImmutableList.of((Object)SchematicCommandsRegistration.string_Key)).build();
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.of();
    }
    
    public static SchematicCommandsRegistration builder() {
        return new SchematicCommandsRegistration();
    }
    
    @Override
    public SchematicCommandsRegistration commandManager(final CommandManager commandManager) {
        this.commandManager = commandManager;
        return this;
    }
    
    @Override
    public SchematicCommandsRegistration containerInstance(final SchematicCommands containerInstance) {
        this.containerInstance = containerInstance;
        return this;
    }
    
    @Override
    public SchematicCommandsRegistration commandPermissionsConditionGenerator(final CommandPermissionsConditionGenerator commandPermissionsConditionGenerator) {
        this.commandPermissionsConditionGenerator = commandPermissionsConditionGenerator;
        return this;
    }
    
    @Override
    public SchematicCommandsRegistration listeners(final Collection<CommandCallListener> listeners) {
        this.listeners = (ImmutableList<CommandCallListener>)ImmutableList.copyOf((Collection)listeners);
        return this;
    }
    
    @Override
    public void build() {
        this.commandManager.register("loadall", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Load multiple clipboards (paste will randomly choose one)"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.formatNamePart, (Object)this.filenamePart, (Object)this.overwritePart));
            b.action(this::cmd$loadall);
            final Method commandMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "loadall", Actor.class, LocalSession.class, String.class, String.class, Boolean.TYPE);
            final Command.Condition condition = this.commandPermissionsConditionGenerator.generateCondition(commandMethod);
            b.condition(condition);
            return;
        });
        this.commandManager.register("clear", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Clear your clipboard"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$clear);
            final Method commandMethod2 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "clear", Actor.class, LocalSession.class);
            final Command.Condition condition2 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod2);
            b.condition(condition2);
            return;
        });
        this.commandManager.register("unload", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Remove a clipboard from your multi-clipboard"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.fileNamePart));
            b.action(this::cmd$unload);
            final Method commandMethod3 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "unload", Actor.class, LocalSession.class, String.class);
            final Command.Condition condition3 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod3);
            b.condition(condition3);
            return;
        });
        this.commandManager.register("move", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"m"));
            b.description(TextComponent.of("Move your loaded schematic"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.directoryPart));
            b.action(this::cmd$move);
            final Method commandMethod4 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "move", Actor.class, LocalSession.class, String.class);
            final Command.Condition condition4 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod4);
            b.condition(condition4);
            return;
        });
        this.commandManager.register("load", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Load a schematic into your clipboard"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.filenamePart, (Object)this.formatNamePart));
            b.action(this::cmd$load);
            final Method commandMethod5 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "load", Actor.class, LocalSession.class, String.class, String.class);
            final Command.Condition condition5 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod5);
            b.condition(condition5);
            return;
        });
        this.commandManager.register("save", b -> {
            b.aliases((Collection<String>)ImmutableList.of());
            b.description(TextComponent.of("Save your clipboard into a schematic file"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.filenamePart, (Object)this.formatNamePart, (Object)this.allowOverwritePart, (Object)this.globalPart));
            b.action(this::cmd$save);
            final Method commandMethod6 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "save", Actor.class, LocalSession.class, String.class, String.class, Boolean.TYPE, Boolean.TYPE);
            final Command.Condition condition6 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod6);
            b.condition(condition6);
            return;
        });
        this.commandManager.register("formats", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"listformats", (Object)"f"));
            b.description(TextComponent.of("List available formats"));
            b.parts((Collection<CommandPart>)ImmutableList.of());
            b.action(this::cmd$formats);
            final Method commandMethod7 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "formats", Actor.class);
            final Command.Condition condition7 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod7);
            b.condition(condition7);
            return;
        });
        this.commandManager.register("list", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"all", (Object)"ls"));
            b.description(TextComponent.of("List saved schematics"));
            b.footer(TextComponent.of("Note: Format is not fully verified until loading."));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.pagePart, (Object)this.oldFirstPart, (Object)this.newFirstPart, (Object)this.formatNamePart2, (Object)this.filterPart));
            b.action(this::cmd$list);
            final Method commandMethod8 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "list", Actor.class, LocalSession.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE, String.class, String.class, Arguments.class);
            final Command.Condition condition8 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod8);
            b.condition(condition8);
            return;
        });
        this.commandManager.register("delete", b -> {
            b.aliases((Collection<String>)ImmutableList.of((Object)"d"));
            b.description(TextComponent.of("Delete a saved schematic"));
            b.parts((Collection<CommandPart>)ImmutableList.of((Object)this.filenamePart));
            b.action(this::cmd$delete);
            final Method commandMethod9 = RegistrationUtil.getCommandMethod(SchematicCommands.class, "delete", Actor.class, LocalSession.class, String.class);
            final Command.Condition condition9 = this.commandPermissionsConditionGenerator.generateCondition(commandMethod9);
            b.condition(condition9);
        });
    }
    
    private int cmd$loadall(final CommandParameters parameters) throws FilenameException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "loadall", Actor.class, LocalSession.class, String.class, String.class, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.loadall(this.extract$actor(parameters), this.extract$session(parameters), this.extract$formatName(parameters), this.extract$filename(parameters), this.extract$overwrite(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$clear(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "clear", Actor.class, LocalSession.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.clear(this.extract$actor(parameters), this.extract$session(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$unload(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "unload", Actor.class, LocalSession.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.unload(this.extract$actor(parameters), this.extract$session(parameters), this.extract$fileName(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$move(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "move", Actor.class, LocalSession.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.move(this.extract$actor(parameters), this.extract$session(parameters), this.extract$directory(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$load(final CommandParameters parameters) throws FilenameException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "load", Actor.class, LocalSession.class, String.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.load(this.extract$actor(parameters), this.extract$session(parameters), this.extract$filename(parameters), this.extract$formatName(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$save(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "save", Actor.class, LocalSession.class, String.class, String.class, Boolean.TYPE, Boolean.TYPE);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.save(this.extract$actor(parameters), this.extract$session(parameters), this.extract$filename(parameters), this.extract$formatName(parameters), this.extract$allowOverwrite(parameters), this.extract$global(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$formats(final CommandParameters parameters) {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "formats", Actor.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.formats(this.extract$actor(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$list(final CommandParameters parameters) throws WorldEditException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "list", Actor.class, LocalSession.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE, String.class, String.class, Arguments.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.list(this.extract$actor(parameters), this.extract$session(parameters), this.extract$page(parameters), this.extract$oldFirst(parameters), this.extract$newFirst(parameters), this.extract$formatName2(parameters), this.extract$filter(parameters), this.extract$arguments(parameters));
            final int result = 1;
            RegistrationUtil.listenersAfterCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
            return result;
        }
        catch (final Throwable t) {
            RegistrationUtil.listenersAfterThrow((List<CommandCallListener>)this.listeners, cmdMethod, parameters, t);
            throw t;
        }
    }
    
    private int cmd$delete(final CommandParameters parameters) throws WorldEditException, IOException {
        final Method cmdMethod = RegistrationUtil.getCommandMethod(SchematicCommands.class, "delete", Actor.class, LocalSession.class, String.class);
        RegistrationUtil.listenersBeforeCall((List<CommandCallListener>)this.listeners, cmdMethod, parameters);
        try {
            this.containerInstance.delete(this.extract$actor(parameters), this.extract$session(parameters), this.extract$filename(parameters));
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
        return RegistrationUtil.requireOptional(SchematicCommandsRegistration.actor_Key, "actor", (Optional<Actor>)parameters.injectedValue((Key<T>)SchematicCommandsRegistration.actor_Key));
    }
    
    private LocalSession extract$session(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SchematicCommandsRegistration.localSession_Key, "session", (Optional<LocalSession>)parameters.injectedValue((Key<T>)SchematicCommandsRegistration.localSession_Key));
    }
    
    private String extract$formatName(final CommandParameters parameters) {
        return this.formatNamePart.value(parameters).asSingle(SchematicCommandsRegistration.string_Key);
    }
    
    private String extract$filename(final CommandParameters parameters) {
        return this.filenamePart.value(parameters).asSingle(SchematicCommandsRegistration.string_Key);
    }
    
    private boolean extract$overwrite(final CommandParameters parameters) {
        return this.overwritePart.in(parameters);
    }
    
    private String extract$fileName(final CommandParameters parameters) {
        return this.fileNamePart.value(parameters).asSingle(SchematicCommandsRegistration.string_Key);
    }
    
    private String extract$directory(final CommandParameters parameters) {
        return this.directoryPart.value(parameters).asSingle(SchematicCommandsRegistration.string_Key);
    }
    
    private boolean extract$allowOverwrite(final CommandParameters parameters) {
        return this.allowOverwritePart.in(parameters);
    }
    
    private boolean extract$global(final CommandParameters parameters) {
        return this.globalPart.in(parameters);
    }
    
    private int extract$page(final CommandParameters parameters) {
        return this.pagePart.value(parameters).asSingle(SchematicCommandsRegistration.integer_Key);
    }
    
    private boolean extract$oldFirst(final CommandParameters parameters) {
        return this.oldFirstPart.in(parameters);
    }
    
    private boolean extract$newFirst(final CommandParameters parameters) {
        return this.newFirstPart.in(parameters);
    }
    
    private String extract$formatName2(final CommandParameters parameters) {
        return this.formatNamePart2.value(parameters).asSingle(SchematicCommandsRegistration.string_Key);
    }
    
    private String extract$filter(final CommandParameters parameters) {
        return this.filterPart.value(parameters).asSingle(SchematicCommandsRegistration.string_Key);
    }
    
    private Arguments extract$arguments(final CommandParameters parameters) {
        return RegistrationUtil.requireOptional(SchematicCommandsRegistration.arguments_Key, "arguments", (Optional<Arguments>)parameters.injectedValue((Key<T>)SchematicCommandsRegistration.arguments_Key));
    }
    
    static {
        string_Key = Key.of(String.class);
        integer_Key = Key.of(Integer.class);
        actor_Key = Key.of(Actor.class);
        localSession_Key = Key.of(LocalSession.class);
        arguments_Key = Key.of(Arguments.class);
    }
}
