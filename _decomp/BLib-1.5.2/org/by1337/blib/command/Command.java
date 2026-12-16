// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.jetbrains.annotations.NotNull;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.context.StringRange;
import java.util.Collections;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.function.Function;
import com.mojang.brigadier.suggestion.Suggestion;
import java.util.Iterator;
import org.by1337.blib.text.MessageFormatter;
import org.by1337.blib.lang.Lang;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.hook.papi.PapiEscaper;
import com.google.common.base.Joiner;
import org.by1337.blib.BLib;
import java.util.ArrayList;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;
import net.kyori.adventure.text.Component;
import java.util.HashSet;
import org.by1337.blib.command.requires.Requires;
import java.util.List;
import org.by1337.blib.command.argument.Argument;
import java.util.LinkedList;
import java.util.Map;

public class Command<T>
{
    private final String command;
    private final Map<String, Command<T>> subcommands;
    private final LinkedList<Argument<T>> arguments;
    private final List<Requires<T>> requires;
    private final HashSet<String> aliases;
    private CommandExecutor<T> executor;
    @Nullable
    private Component usage;
    
    public Command(final String command) {
        this.subcommands = new HashMap<String, Command<T>>();
        this.arguments = new LinkedList<Argument<T>>();
        this.requires = new ArrayList<Requires<T>>();
        this.aliases = new HashSet<String>();
        this.executor = ((sender, args) -> {});
        this.command = command;
    }
    
    public Command<T> aliases(final String alias) {
        this.aliases.add(alias);
        return this;
    }
    
    public Command<T> usage(final Component usage) {
        this.usage = usage;
        return this;
    }
    
    public Command<T> usage(final String usage) {
        this.usage = BLib.getApi().getMessage().componentBuilder(usage);
        return this;
    }
    
    public Command<T> addSubCommand(final Command<T> subcommand) {
        this.subcommands.put(subcommand.command, subcommand);
        return this;
    }
    
    public Command<T> argument(final Argument<T> argument) {
        this.arguments.add(argument);
        return this;
    }
    
    public Command<T> requires(final Requires<T> requirement) {
        this.requires.add(requirement);
        return this;
    }
    
    public Command<T> executor(final CommandExecutor<T> executor) {
        this.executor = executor;
        return this;
    }
    
    public void process(final T sender, final String[] args) throws CommandException {
        this.process(sender, new StringReader(PapiEscaper.escape(Joiner.on(" ").join((Object[])args))));
    }
    
    public void process(final T sender, final StringReader reader) throws CommandException {
        for (final Requires<T> requirement : this.requires) {
            if (!requirement.check(sender)) {
                return;
            }
        }
        if (reader.hasNext()) {
            final int point = reader.getCursor();
            final Command<T> subCommand = this.findSubCommand(reader.readToSpace());
            if (subCommand != null) {
                reader.pop();
                subCommand.process(sender, reader);
                return;
            }
            reader.setCursor(point);
        }
        final Iterator<Argument<T>> argumentIterator = this.arguments.iterator();
        final ArgumentMap<String, Object> argumentMap = new ArgumentMap<String, Object>();
        while (argumentIterator.hasNext()) {
            final Argument<T> argument = argumentIterator.next();
            if (!argument.checkRequires(sender)) {
                break;
            }
            argument.process(sender, reader, argumentMap);
            if (!reader.hasNext()) {
                break;
            }
            if (reader.peek() != ' ') {
                continue;
            }
            reader.pop();
        }
        if (!reader.hasNext()) {
            this.executor.execute(sender, argumentMap);
            return;
        }
        if (this.usage != null && sender instanceof CommandSender) {
            final CommandSender commandSender = (CommandSender)sender;
            commandSender.sendMessage(this.usage);
            return;
        }
        throw new CommandSyntaxError(MessageFormatter.apply(Lang.getMessage("too-many-arguments"), reader.getExtra()));
    }
    
    @Nullable
    private Command<T> findSubCommand(final String name) {
        final Command<T> cmd = this.subcommands.get(name);
        if (cmd == null) {
            for (final Command<T> value : this.subcommands.values()) {
                if (value.aliases.contains(name)) {
                    return value;
                }
            }
        }
        return cmd;
    }
    
    @Deprecated
    public List<String> getTabCompleter(final T sender, final String[] args) {
        return this.tabComplete(sender, args);
    }
    
    public List<String> tabComplete(final T sender, final String[] args) {
        final Suggestions suggestions = this.tabComplete(sender, new StringReader(PapiEscaper.escape(Joiner.on(" ").join((Object[])args))));
        return suggestions.getList().stream().map(Suggestion::getText).toList();
    }
    
    @NotNull
    public Suggestions tabComplete(final T sender, final StringReader reader) {
        try {
            final Suggestions suggestions = this.getTabCompleter0(sender, reader);
            Suggestions suggestions2;
            if (suggestions == null) {
                final StringRange stringRange;
                suggestions2 = new Suggestions(stringRange, (List)Collections.emptyList());
                stringRange = new StringRange(0, 0);
            }
            else {
                suggestions2 = suggestions;
            }
            return suggestions2;
        }
        catch (final CommandSyntaxError e) {
            final SuggestionsBuilder builder = new SuggestionsBuilder(reader.getString(), reader.getCursor());
            builder.suggest(e.getMessage());
            return builder.build();
        }
    }
    
    @Nullable
    private Suggestions getTabCompleter0(final T sender, final StringReader reader) throws CommandSyntaxError {
        for (final Requires<T> requirement : this.requires) {
            if (!requirement.check(sender)) {
                return null;
            }
        }
        if (reader.hasNext()) {
            final int point = reader.getCursor();
            final Command<T> subCommand = this.findSubCommand(reader.readToSpace());
            if (subCommand != null && reader.hasNext()) {
                reader.pop();
                return subCommand.getTabCompleter0(sender, reader);
            }
            reader.setCursor(point);
        }
        final Iterator<Argument<T>> argumentIterator = this.arguments.iterator();
        final ArgumentMap<String, Object> argumentMap = new ArgumentMap<String, Object>();
        final String input = reader.getString();
        SuggestionsBuilder builder = new SuggestionsBuilder(input, Math.min(reader.getCursor(), input.length()));
        while (argumentIterator.hasNext()) {
            final int start = reader.getCursor();
            final Argument<T> argument = argumentIterator.next();
            if (!argument.checkRequires(sender)) {
                break;
            }
            builder = builder.createOffset(start);
            if (!argument.isHide()) {
                argument.tabCompleter(sender, reader, argumentMap, builder);
            }
            if (!reader.hasNext()) {
                break;
            }
            if (reader.peek() != ' ') {
                continue;
            }
            reader.pop();
        }
        final List<String> list = this.subcommands.values().stream().filter(c -> c.checkReq(sender)).map((Function<? super Command<T>, ?>)Command::getCommand).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
        if (reader.hasNext()) {
            final String lastWord = reader.readToSpace();
            if (!lastWord.isEmpty()) {
                final String s;
                list.removeIf(s -> !s.startsWith(lastWord));
            }
        }
        final Iterator<String> iterator2 = list.iterator();
        while (iterator2.hasNext()) {
            final String s = iterator2.next();
            builder.suggest(s);
        }
        return builder.build();
    }
    
    public boolean checkReq(final T sender) {
        for (final Requires<T> requirement : this.requires) {
            if (!requirement.check(sender)) {
                return false;
            }
        }
        return true;
    }
    
    public boolean allowAsync() {
        for (final Argument<T> argument : this.arguments) {
            if (!argument.allowAsync()) {
                return false;
            }
        }
        for (final Command<T> value : this.subcommands.values()) {
            if (!value.allowAsync()) {
                return false;
            }
        }
        return true;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public Map<String, Command<T>> getSubcommands() {
        return this.subcommands;
    }
    
    public LinkedList<Argument<T>> getArguments() {
        return this.arguments;
    }
    
    public List<Requires<T>> getRequires() {
        return this.requires;
    }
    
    public HashSet<String> getAliases() {
        return this.aliases;
    }
    
    public CommandExecutor<T> getExecutor() {
        return this.executor;
    }
    
    @Override
    public String toString() {
        return "Command(command=" + this.getCommand() + ", subcommands=" + String.valueOf(this.getSubcommands()) + ", arguments=" + String.valueOf(this.getArguments()) + ", requires=" + String.valueOf(this.getRequires()) + ", aliases=" + String.valueOf(this.getAliases()) + ", executor=" + String.valueOf(this.getExecutor());
    }
}
