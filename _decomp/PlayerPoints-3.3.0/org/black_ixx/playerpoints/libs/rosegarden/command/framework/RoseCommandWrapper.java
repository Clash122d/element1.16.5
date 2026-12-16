// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.framework;

import org.bukkit.util.StringUtil;
import java.util.Collections;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import java.util.function.Consumer;
import java.util.Arrays;
import org.bukkit.permissions.Permissible;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.stream.Stream;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.Objects;
import org.bukkit.command.Command;
import org.black_ixx.playerpoints.libs.rosegarden.utils.CommandMapUtils;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractLocaleManager;
import java.util.List;
import org.bukkit.configuration.ConfigurationSection;
import java.util.Collection;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.black_ixx.playerpoints.libs.rosegarden.config.CommentedFileConfiguration;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import java.io.File;
import org.bukkit.command.defaults.BukkitCommand;

public class RoseCommandWrapper extends BukkitCommand
{
    private final String namespace;
    private final File dataFolder;
    private final RosePlugin rosePlugin;
    private final BaseRoseCommand command;
    
    public RoseCommandWrapper(final RosePlugin rosePlugin, final BaseRoseCommand command) {
        this(rosePlugin.getName().toLowerCase(), rosePlugin.getDataFolder(), rosePlugin, command);
    }
    
    public RoseCommandWrapper(final String namespace, final File dataFolder, final RosePlugin rosePlugin, final BaseRoseCommand command) {
        super("");
        this.namespace = namespace;
        this.dataFolder = dataFolder;
        this.rosePlugin = rosePlugin;
        this.command = command;
    }
    
    public void register() {
        final File commandsDirectory = new File(this.dataFolder, "commands");
        commandsDirectory.mkdirs();
        final String commandName = this.command.getCommandInfo().name();
        final File commandConfigFile = new File(commandsDirectory, commandName + ".yml");
        final boolean exists = commandConfigFile.exists();
        final CommentedFileConfiguration commandConfig = CommentedFileConfiguration.loadConfiguration(commandConfigFile);
        final AtomicBoolean modified = new AtomicBoolean(false);
        if (!exists) {
            commandConfig.addComments("This file lets you disable the command, change the name and aliases, and set the priority.", "If you edit the name/aliases at the top of this file, you will need to restart the server to see all the changes applied properly.", "Enabling the priority setting will make this command take priority over commands from other plugins on the server.");
            modified.set(true);
        }
        if (!commandConfig.contains("enabled")) {
            commandConfig.set("enabled", true);
            modified.set(true);
        }
        if (!commandConfig.contains("name")) {
            commandConfig.set("name", commandName);
            modified.set(true);
        }
        if (!commandConfig.contains("aliases")) {
            commandConfig.set("aliases", new ArrayList(this.command.getCommandInfo().aliases()));
            modified.set(true);
        }
        if (!commandConfig.contains("priority")) {
            commandConfig.set("priority", this.command.hasPriority());
            modified.set(true);
        }
        this.writeSubcommands((ConfigurationSection)commandConfig, this.command, modified);
        if (modified.get()) {
            commandConfig.save(commandConfigFile);
        }
        if (!commandConfig.getBoolean("enabled", true)) {
            return;
        }
        this.command.setNameAndAliases(commandConfig.getString("name"), commandConfig.getStringList("aliases"));
        this.loadSubCommands((ConfigurationSection)commandConfig, this.command);
        this.setName(this.command.getName());
        this.setAliases((List)this.command.getAliases());
        this.setPermission(this.command.getPermission());
        final String descriptionKey = this.command.getDescriptionKey();
        if (descriptionKey != null) {
            final AbstractLocaleManager localeManager = this.rosePlugin.getManager(AbstractLocaleManager.class);
            this.setDescription(localeManager.getCommandLocaleMessage(this.command.getDescriptionKey()));
        }
        CommandMapUtils.registerCommand(this.namespace, (Command)this, commandConfig.getBoolean("priority", false));
    }
    
    private void writeSubcommands(final ConfigurationSection section, final RoseCommand command, final AtomicBoolean modified) {
        final CommandExecutionWalker walker = new CommandExecutionWalker(command);
        while (walker.hasNext()) {
            walker.step((cmd, argument) -> true, argument -> {
                argument.subCommands().stream();
                final Class obj;
                Objects.requireNonNull(obj);
                final Stream<RoseCommand> stream;
                stream.filter(obj::isInstance);
                final Class obj2;
                Objects.requireNonNull(obj2);
                final Stream<RoseCommand> stream2;
                final List<BaseRoseCommand> editableSubcommands = stream2.map((Function<? super RoseCommand, ?>)obj2::cast).collect((Collector<? super Object, ?, List<BaseRoseCommand>>)Collectors.toList());
                if (editableSubcommands.isEmpty()) {
                    return null;
                }
                else {
                    ConfigurationSection subCommandsSection = section.getConfigurationSection("subcommands");
                    if (subCommandsSection == null) {
                        subCommandsSection = section.createSection("subcommands");
                        modified.set(true);
                    }
                    editableSubcommands.iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final BaseRoseCommand subCommand = iterator.next();
                        ConfigurationSection subCommandSection = subCommandsSection.getConfigurationSection(subCommand.getCommandInfo().name());
                        if (subCommandSection == null) {
                            subCommandSection = subCommandsSection.createSection(subCommand.getCommandInfo().name());
                            modified.set(true);
                        }
                        if (!subCommandSection.contains("name")) {
                            subCommandSection.set("name", (Object)subCommand.getCommandInfo().name());
                            modified.set(true);
                        }
                        if (!subCommandSection.contains("aliases")) {
                            subCommandSection.set("aliases", (Object)new ArrayList(subCommand.getCommandInfo().aliases()));
                            modified.set(true);
                        }
                        this.writeSubcommands(subCommandSection, subCommand, modified);
                    }
                    return null;
                }
            });
        }
    }
    
    private void loadSubCommands(final ConfigurationSection section, final BaseRoseCommand command) {
        final CommandExecutionWalker walker = new CommandExecutionWalker(command);
        while (walker.hasNext()) {
            walker.step((cmd, argument) -> true, argument -> {
                argument.subCommands().stream();
                final Class obj;
                Objects.requireNonNull(obj);
                final Stream<RoseCommand> stream;
                stream.filter(obj::isInstance);
                final Class obj2;
                Objects.requireNonNull(obj2);
                final Stream<RoseCommand> stream2;
                final List<BaseRoseCommand> editableSubcommands = stream2.map((Function<? super RoseCommand, ?>)obj2::cast).collect((Collector<? super Object, ?, List<BaseRoseCommand>>)Collectors.toList());
                if (editableSubcommands.isEmpty()) {
                    return null;
                }
                else {
                    final ConfigurationSection subCommandsSection = section.getConfigurationSection("subcommands");
                    if (subCommandsSection == null) {
                        return null;
                    }
                    else {
                        editableSubcommands.iterator();
                        final Iterator iterator;
                        while (iterator.hasNext()) {
                            final BaseRoseCommand subCommand = iterator.next();
                            final ConfigurationSection subCommandSection = subCommandsSection.getConfigurationSection(subCommand.getCommandInfo().name());
                            if (subCommandSection == null) {
                                continue;
                            }
                            else {
                                subCommand.setNameAndAliases(subCommandSection.getString("name"), subCommandSection.getStringList("aliases"));
                                this.loadSubCommands(subCommandSection, subCommand);
                            }
                        }
                        return null;
                    }
                }
            });
        }
    }
    
    public void unregister() {
        CommandMapUtils.unregisterCommand((Command)this);
    }
    
    public boolean execute(final CommandSender sender, final String commandLabel, final String[] args) {
        final AbstractLocaleManager localeManager = this.rosePlugin.getManager(AbstractLocaleManager.class);
        if (this.command.isPlayerOnly() && !(sender instanceof Player)) {
            localeManager.sendCommandMessage(sender, "only-player");
            return true;
        }
        if (!this.command.canUse((Permissible)sender)) {
            localeManager.sendCommandMessage(sender, "no-permission");
            return true;
        }
        final CommandContext context = new CommandContext(sender, commandLabel, args);
        final CommandExecutionWalker walker = new CommandExecutionWalker(this.command);
        final InputIterator inputIterator = new InputIterator(Arrays.asList(args));
        final AtomicBoolean shownErrorMessage = new AtomicBoolean();
        boolean missingArgs = false;
        while (walker.hasNext()) {
            if (!inputIterator.hasNext()) {
                final List<Argument> remainingArguments = walker.walkRemaining();
                if (remainingArguments.stream().allMatch(Argument::optional)) {
                    break;
                }
                final List<Argument> list = remainingArguments;
                final CommandContext obj = context;
                Objects.requireNonNull(obj);
                list.forEach(obj::put);
                missingArgs = true;
                break;
            }
            else {
                walker.step((command, argument) -> {
                    if (!argument.condition().test(context)) {
                        context.put(argument);
                        return true;
                    }
                    else {
                        inputIterator.clearStack();
                        final InputIterator beforeState = inputIterator.clone();
                        try {
                            final ArgumentHandler<?> handler = argument.handler();
                            final Object parsedArgument = handler.handle(context, argument, inputIterator);
                            context.put(argument, parsedArgument, inputIterator.getStack());
                            return true;
                        }
                        catch (final ArgumentHandler.HandledArgumentException e) {
                            if (argument.optional() && walker.hasNextStep()) {
                                inputIterator.restore(beforeState);
                                context.put(argument);
                                return true;
                            }
                            else {
                                final String message = localeManager.getCommandLocaleMessage(e.getMessage(), e.getPlaceholders());
                                localeManager.sendCommandMessage(sender, "invalid-argument", StringPlaceholders.of("message", message));
                                if (!walker.hasNextStep() || inputIterator.hasNext()) {
                                    shownErrorMessage.set(true);
                                }
                                context.put(argument);
                                return false;
                            }
                        }
                        catch (final Exception e2) {
                            e2.printStackTrace();
                            localeManager.sendCommandMessage(sender, "unknown-command-error");
                            shownErrorMessage.set(true);
                            context.put(argument);
                            return false;
                        }
                    }
                }, argument -> {
                    if (!argument.condition().test(context)) {
                        return null;
                    }
                    else {
                        final String input = inputIterator.next();
                        final RoseCommand match = argument.subCommands().stream().filter(subCommand -> Stream.concat((Stream<?>)Stream.of(subCommand.getName()), subCommand.getAliases().stream()).anyMatch(s -> s.equalsIgnoreCase(input))).findFirst().orElse(null);
                        if (match == null) {
                            localeManager.sendCommandMessage(sender, "invalid-subcommand");
                            shownErrorMessage.set(true);
                            context.put(argument);
                            return null;
                        }
                        else if (match.isPlayerOnly() && !(sender instanceof Player)) {
                            localeManager.sendCommandMessage(sender, "only-player");
                            shownErrorMessage.set(true);
                            context.put(argument);
                            return null;
                        }
                        else if (!match.canUse((Permissible)sender)) {
                            localeManager.sendCommandMessage(sender, "no-permission");
                            shownErrorMessage.set(true);
                            context.put(argument);
                            return null;
                        }
                        else {
                            context.put(argument, (Object)null, Collections.singletonList(input));
                            return match;
                        }
                    }
                });
            }
        }
        if (walker.isCompleted() && !missingArgs) {
            final RoseCommand commandToExecute = walker.getCurrentCommand();
            if (!commandToExecute.canUse((Permissible)sender)) {
                localeManager.sendCommandMessage(sender, "no-permission");
                return true;
            }
            commandToExecute.invoke(context);
        }
        else if (!shownErrorMessage.get()) {
            final List<Argument> allArguments = context.getArgumentsPath();
            allArguments.addAll(walker.walkRemaining());
            allArguments.addAll(walker.getUnconsumed());
            final String argumentsString = ArgumentsDefinition.getParametersString(context, allArguments);
            localeManager.sendCommandMessage(sender, "command-usage", StringPlaceholders.of("cmd", context.getCommandLabel(), "args", argumentsString));
        }
        return true;
    }
    
    public List<String> tabComplete(final CommandSender sender, final String commandLabel, final String[] args) {
        final boolean isPlayer = sender instanceof Player;
        if ((this.command.isPlayerOnly() && !isPlayer) || !this.command.canUse((Permissible)sender)) {
            return Collections.emptyList();
        }
        final CommandContext context = new CommandContext(sender, commandLabel, args);
        final CommandExecutionWalker walker = new CommandExecutionWalker(this.command);
        final InputIterator inputIterator = new InputIterator(Arrays.asList(args));
        final List<String> suggestions = new ArrayList<String>();
        while (walker.hasNext()) {
            walker.step((command, argument) -> {
                if (!argument.condition().test(context)) {
                    return Boolean.valueOf(true);
                }
                else if (!inputIterator.hasNext()) {
                    suggestions.addAll(argument.handler().suggest(context, argument, new String[0]));
                    return Boolean.valueOf(argument.optional());
                }
                else {
                    inputIterator.clearStack();
                    final InputIterator beforeState = inputIterator.clone();
                    try {
                        final ArgumentHandler<?> handler = argument.handler();
                        final String input = inputIterator.peek();
                        if (input.isEmpty()) {
                            throw new ArgumentHandler.HandledArgumentException("");
                        }
                        else {
                            final Object parsedArgument = handler.handle(context, argument, inputIterator);
                            if (!inputIterator.hasNext()) {
                                final String[] remainingArgs = inputIterator.getStack().toArray(new String[0]);
                                argument.handler().suggest(context, argument, remainingArgs).stream().filter(x -> StringUtil.startsWithIgnoreCase(x, String.join(" ", (CharSequence[])remainingArgs)));
                                Objects.requireNonNull(suggestions);
                                final Stream stream;
                                stream.forEach(suggestions::add);
                                return Boolean.valueOf(argument.optional());
                            }
                            else {
                                context.put(argument, parsedArgument, inputIterator.getStack());
                                return Boolean.valueOf(true);
                            }
                        }
                    }
                    catch (final ArgumentHandler.HandledArgumentException e) {
                        final List<String> remainingInput = new ArrayList<String>(inputIterator.getStack());
                        while (inputIterator.hasNext()) {
                            remainingInput.add(inputIterator.next());
                        }
                        final String[] remainingArgs2 = remainingInput.toArray(new String[0]);
                        argument.handler().suggest(context, argument, remainingArgs2).stream().filter(x -> StringUtil.startsWithIgnoreCase(x, String.join(" ", remainingInput)));
                        Objects.requireNonNull(suggestions);
                        final Stream stream2;
                        stream2.forEach(suggestions::add);
                        if (argument.optional() && walker.hasNextStep()) {
                            inputIterator.restore(beforeState);
                            return Boolean.valueOf(true);
                        }
                        else {
                            return Boolean.valueOf(false);
                        }
                    }
                    catch (final Exception e2) {
                        return Boolean.valueOf(false);
                    }
                }
            }, argument -> {
                if (!argument.condition().test(context)) {
                    return null;
                }
                else if (!inputIterator.hasNext()) {
                    this.streamUsableSubCommands(argument, sender).flatMap(x -> Stream.concat((Stream<?>)Stream.of(x.getName()), x.getAliases().stream()));
                    Objects.requireNonNull(suggestions);
                    final Stream<Object> stream3;
                    stream3.forEach(suggestions::add);
                    return null;
                }
                else {
                    final String input2 = inputIterator.next();
                    final RoseCommand subCommand = this.streamUsableSubCommands(argument, sender).filter(x -> Stream.concat((Stream<?>)Stream.of(x.getName()), x.getAliases().stream()).anyMatch(s -> s.equalsIgnoreCase(input))).findFirst().orElse(null);
                    if (subCommand != null) {
                        if (!inputIterator.hasNext()) {
                            return null;
                        }
                        else {
                            return subCommand;
                        }
                    }
                    else {
                        this.streamUsableSubCommands(argument, sender).flatMap(x -> Stream.concat((Stream<?>)Stream.of(x.getName()), x.getAliases().stream())).filter(x -> StringUtil.startsWithIgnoreCase(x, input));
                        Objects.requireNonNull(suggestions);
                        final Stream<Object> stream4;
                        stream4.forEach(suggestions::add);
                        return null;
                    }
                }
            });
        }
        return suggestions;
    }
    
    private Stream<RoseCommand> streamUsableSubCommands(final Argument.SubCommandArgument argument, final CommandSender sender) {
        return argument.subCommands().stream().filter(x -> x.canUse((Permissible)sender)).filter(x -> !x.isPlayerOnly() || sender instanceof Player);
    }
    
    public String getName() {
        return this.command.getName();
    }
    
    public List<String> getAliases() {
        return this.command.getAliases();
    }
    
    public String getPermission() {
        return this.command.getPermission();
    }
    
    public BaseRoseCommand getWrappedCommand() {
        return this.command;
    }
}
