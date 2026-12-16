// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command.util;

import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import org.enginehub.piston.inject.InjectedValueStore;
import com.sk89q.worldedit.util.formatting.component.CommandListBox;
import java.util.Comparator;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.inject.Key;
import org.enginehub.piston.inject.MapBackedValueStore;
import java.util.stream.Stream;
import java.util.Iterator;
import com.google.common.base.Joiner;
import com.sk89q.worldedit.util.formatting.component.InvalidComponentException;
import java.util.Map;
import com.google.common.collect.Iterables;
import com.sk89q.worldedit.util.formatting.component.CommandUsageBox;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import com.sk89q.worldedit.internal.command.CommandUtil;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.fastasyncworldedit.core.configuration.Caption;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.List;
import java.util.Optional;
import org.enginehub.piston.Command;
import org.enginehub.piston.CommandManager;

public class PrintCommandHelp
{
    private PrintCommandHelp() {
    }
    
    private static Command detectCommand(final CommandManager manager, final String command) {
        Optional<Command> mapping = manager.getCommand(command);
        if (mapping.isPresent()) {
            return mapping.get();
        }
        if (command.startsWith("/")) {
            mapping = manager.getCommand(command.substring(1));
            return mapping.orElse(null);
        }
        mapping = manager.getCommand("/" + command);
        return mapping.orElse(null);
    }
    
    public static void help(final List<String> commandPath, final int page, final boolean listSubCommands, final CommandManager manager, final Actor actor, final String helpRootCommand) throws InvalidComponentException {
        if (commandPath.isEmpty()) {
            printCommands(page, manager.getAllCommands(), actor, (List<Command>)ImmutableList.of(), helpRootCommand);
            return;
        }
        final List<Command> visited = new ArrayList<Command>();
        Command currentCommand = detectCommand(manager, commandPath.get(0));
        if (currentCommand == null) {
            actor.print(Caption.of("worldedit.help.command-not-found", TextComponent.of(commandPath.get(0))));
            return;
        }
        visited.add(currentCommand);
        for (int i = 1; i < commandPath.size(); ++i) {
            final String subCommand = commandPath.get(i);
            final Map<String, Command> subCommands = CommandUtil.getSubCommands(currentCommand);
            if (subCommands.isEmpty()) {
                actor.print(Caption.of("worldedit.help.no-subcommands", TextComponent.of(toCommandString(visited)), TextComponent.of(subCommand)));
                final CommandUsageBox box = new CommandUsageBox(visited, visited.stream().map((Function<? super Object, ?>)Command::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(" ")), helpRootCommand);
                actor.print(box.create());
                return;
            }
            if (!subCommands.containsKey(subCommand)) {
                actor.print(Caption.of("worldedit.help.subcommand-not-found", TextComponent.of(subCommand), TextComponent.of(toCommandString(visited))));
                printCommands(page, CommandUtil.getSubCommands((Command)Iterables.getLast((Iterable)visited)).values().stream(), actor, visited, helpRootCommand);
                return;
            }
            currentCommand = subCommands.get(subCommand);
            visited.add(currentCommand);
        }
        final Map<String, Command> subCommands2 = CommandUtil.getSubCommands(currentCommand);
        if (subCommands2.isEmpty() || !listSubCommands) {
            final CommandUsageBox box2 = new CommandUsageBox(visited, toCommandString(visited), helpRootCommand);
            actor.print(box2.create());
        }
        else {
            printCommands(page, subCommands2.values().stream(), actor, visited, helpRootCommand);
        }
    }
    
    private static String toCommandString(final List<Command> visited) {
        return "/" + Joiner.on(" ").join((Iterator)visited.stream().map((Function<? super Object, ?>)Command::getName).iterator());
    }
    
    private static void printCommands(final int page, final Stream<Command> commandStream, final Actor actor, final List<Command> commandList, final String helpRootCommand) throws InvalidComponentException {
        final InjectedValueStore store = MapBackedValueStore.create();
        store.injectValue((Key<Object>)Key.of((Class<T>)Actor.class), context -> Optional.of(actor));
        String command = null;
        final List<Command> commands = commandStream.filter(command -> command.getCondition().satisfied(store)).sorted(CommandUtil.byCleanName()).collect((Collector<? super Command, ?, List<Command>>)Collectors.toList());
        final String used = commandList.isEmpty() ? null : toCommandString(commandList);
        final CommandListBox box = new CommandListBox((used == null) ? "Help" : ("Subcommands: " + used), helpRootCommand + " -s -p %page%" + ((used == null) ? "" : /* invokedynamic(!) */ProcyonInvokeDynamicHelper_1.invoke(used)), helpRootCommand);
        if (!actor.isPlayer()) {
            box.formatForConsole();
        }
        for (Command mapping : commands) {
            final String alias = (commandList.isEmpty() ? "/" : "") + mapping.getName();
            command = Stream.concat(commandList.stream(), (Stream<?>)Stream.of(mapping)).map((Function<? super Object, ?>)Command::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(" ", "/", ""));
            box.appendCommand(alias, mapping.getDescription(), command);
        }
        actor.print(box.create(page));
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_1
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_1.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_1.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_1.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_1.LOOKUP;
                try {
                    handle = ((CallSite)StringConcatFactory.makeConcatWithConstants(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, String.class), " \u0001")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_1.fence = 1;
                ProcyonInvokeDynamicHelper_1.handle = handle;
                ProcyonInvokeDynamicHelper_1.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(String p0) {
            try {
                return ProcyonInvokeDynamicHelper_1.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
