// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import org.jetbrains.annotations.NotNull;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.kyori.adventure.text.Component;
import ru.cwcode.commands.preconditions.PreconditionResult;
import ru.cwcode.commands.preconditions.PreconditionProcessor;
import ru.cwcode.commands.preconditions.CommandPreconditionResult;
import ru.cwcode.commands.preconditions.PreconditionRequirements;
import ru.cwcode.commands.preconditions.impl.PermissionPrecondition;
import java.util.Iterator;
import ru.cwcode.commands.permissions.ProcessResult;
import java.util.Collection;
import ru.cwcode.commands.preconditions.impl.PredicatePrecondition;
import ru.cwcode.commands.api.Sender;
import java.util.function.Predicate;
import ru.cwcode.commands.color.ColoredScheme;
import net.kyori.adventure.text.format.TextColor;
import ru.cwcode.commands.color.DefaultColorGenerationStrategy;
import ru.cwcode.commands.permissions.DefaultPermissionGenerationStrategy;
import java.util.Arrays;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.ArrayDeque;
import java.util.ArrayList;
import ru.cwcode.commands.preconditions.Precondition;
import java.util.Deque;
import ru.cwcode.commands.permissions.PermissionGenerationStrategy;
import ru.cwcode.commands.color.ColorGenerationStrategy;
import java.util.List;

public class Command implements Permissible
{
    protected List<ArgumentSet> argumentSets;
    String name;
    ColorGenerationStrategy color;
    PermissionGenerationStrategy permissions;
    List<String> aliases;
    boolean isSubcommand;
    String description;
    String permission;
    Deque<Precondition> preconditions;
    Help help;
    Command parent;
    Command[] subcommands;
    DebugMode debug;
    
    public Command(final String name, final List<String> aliases) {
        this(name);
        this.aliases(aliases);
    }
    
    public Command(final String name) {
        this.argumentSets = new ArrayList<ArgumentSet>();
        this.color = null;
        this.permissions = null;
        this.aliases = new ArrayList<String>();
        this.isSubcommand = false;
        this.description = null;
        this.preconditions = new ArrayDeque<Precondition>();
        this.parent = null;
        this.subcommands = new Command[0];
        this.debug = DebugMode.valueOf(CommandsAPI.getConfig().get("debug.default.mode", "NONE"));
        this.name = name;
        this.permission = name;
    }
    
    public Command aliases(final List<String> aliases) {
        this.aliases = aliases;
        return this;
    }
    
    public Command(final String name, final AbstractExecutor executor) {
        this(name);
        this.arguments(new ArgumentSet(executor, name, new Argument[0]));
    }
    
    public Command arguments(final ArgumentSet... arguments) {
        for (final ArgumentSet set : arguments) {
            this.argumentSets.add(set);
            if (this.debug.is(DebugMode.DETAILED)) {
                this.debug.print(CommandsAPI.l10n.get("command.debug.registeredArgumentSet", this.name, set));
            }
            if (set.optionalStart >= 0) {
                for (int i = set.arguments.length - 1; i >= set.optionalStart; --i) {
                    this.argumentSets.add(new ArgumentSet(set, (Argument[])Arrays.copyOfRange(set.arguments, 0, i)).hidden());
                    if (this.debug.is(DebugMode.DETAILED)) {
                        this.debug.print(CommandsAPI.l10n.get("command.debug.optionalAdapt", set));
                    }
                }
            }
        }
        return this;
    }
    
    public Command(final String name, final String permission, final AbstractExecutor executor) {
        this(name, permission);
        this.arguments(new ArgumentSet(executor, name, new Argument[0]));
    }
    
    public Command(final String name, final String permission) {
        this(name);
        this.permission = permission;
    }
    
    public Command(final String name, final AbstractExecutor executor, final Argument... arguments) {
        this(name);
        this.arguments(new ArgumentSet(executor, "", arguments));
    }
    
    @Deprecated(forRemoval = true)
    public Command setIgnoreExecutionPossibility(final boolean ignoreExecutionPossibility) {
        return this;
    }
    
    public Command aliases(final String... aliases) {
        this.aliases = List.of(aliases);
        return this;
    }
    
    public List<String> aliases() {
        return this.aliases;
    }
    
    public Command subCommands(final Command... subcommands) {
        this.subcommands = subcommands;
        for (final Command subcommand : subcommands) {
            subcommand.isSubcommand = true;
            subcommand.parent = this;
            subcommand.debug = this.debug;
            if (this.debug.is(DebugMode.DETAILED)) {
                this.debug.print(CommandsAPI.l10n.get("command.debug.registeredSubcommand", this.getName(), subcommand.getName()));
            }
        }
        return this;
    }
    
    public void register() {
        if (this.isSubcommand) {
            return;
        }
        if (this.debug != DebugMode.NONE) {
            this.updateDebug(this.debug);
        }
        if (this.permissions == null) {
            this.permissions = new DefaultPermissionGenerationStrategy();
        }
        if (this.color == null) {
            this.color = DefaultColorGenerationStrategy.INSTANCE;
        }
        this.name = this.name.toLowerCase();
        this.updatePermissions(this.permission);
        CommandsAPI.getPlatform().registerCommand(this);
    }
    
    public void clearArgumentSets() {
        this.argumentSets.clear();
    }
    
    public Command help(final Help help) {
        this.help = help;
        return this;
    }
    
    public Command description(final String shortDescription) {
        this.description = shortDescription;
        return this;
    }
    
    public String description() {
        return this.description;
    }
    
    public Command debug(final DebugMode mode) {
        this.debug = mode;
        return this;
    }
    
    public Command getRootCommand() {
        if (this.isSubcommand) {
            return this.parent.getRootCommand();
        }
        return this;
    }
    
    public ColorGenerationStrategy getColorScheme() {
        if (this.color == null) {
            return this.parent.getColorScheme();
        }
        return this.color;
    }
    
    public Command setColorScheme(final ColorGenerationStrategy colorGenerationStrategy) {
        this.color = colorGenerationStrategy;
        return this;
    }
    
    public Command setColorScheme(final TextColor color) {
        this.setColorScheme(new ColoredScheme(color));
        return this;
    }
    
    public String getName() {
        return this.name;
    }
    
    public Command setName(final String name) {
        if (this.isSubcommand) {
            this.name = name;
        }
        return this;
    }
    
    @Override
    public String getPermission() {
        return this.permission;
    }
    
    PermissionGenerationStrategy getPermissions() {
        if (this.permissions != null) {
            return this.permissions;
        }
        if (this.parent == null) {
            return null;
        }
        return this.parent.getPermissions();
    }
    
    public Command setPermissions(final PermissionGenerationStrategy strategy) {
        this.permissions = strategy;
        return this;
    }
    
    public Command canExecute(final Predicate<Sender> canExecute) {
        this.preconditions.add(new PredicatePrecondition(canExecute));
        return this;
    }
    
    public Command preconditions(final Precondition... preconditions) {
        this.preconditions.addAll(Arrays.asList(preconditions));
        return this;
    }
    
    protected void updatePermissions(String permissions) {
        ProcessResult result;
        if (this.isSubcommand) {
            result = this.getPermissions().processSubCommand(permissions, this.permission, this.name);
            if (this.debug.is(DebugMode.DETAILED)) {
                this.debug.print(CommandsAPI.l10n.get("command.debug.subcommandPermissionSet", this.name, result.getPermission()));
            }
        }
        else {
            result = this.getPermissions().processCommand(this.permission, this.name);
            if (this.debug.is(DebugMode.DETAILED)) {
                this.debug.print(CommandsAPI.l10n.get("command.debug.commandPermissionSet", this.name, result.getPermission()));
            }
        }
        permissions = result.getNextPermissions();
        this.permission = result.getPermission();
        this.updatePermissionPrecondition();
        for (final Command subcommand : this.subcommands) {
            subcommand.updatePermissions(permissions);
        }
        for (ArgumentSet argumentSet : this.argumentSets) {
            argumentSet.permission = this.getPermissions().processArgumentSet(permissions, argumentSet.permission, this.permission);
            argumentSet.updatePermissionPrecondition();
            if (this.debug.is(DebugMode.DETAILED)) {
                this.debug.print(CommandsAPI.l10n.get("command.debug.argumentSetPermissionSet", this.name + String.valueOf(argumentSet), argumentSet.permission));
            }
        }
    }
    
    private void updatePermissionPrecondition() {
        for (final Precondition precondition : this.preconditions) {
            if (precondition instanceof PermissionPrecondition) {
                return;
            }
        }
        this.preconditions.addFirst(new PermissionPrecondition(this));
    }
    
    protected void onExecute(final Sender sender, final String[] args, final ArgumentSet founded) {
        final long start = System.nanoTime();
        founded.execute(sender, args, this);
        if (this.debug.is(DebugMode.REDUCED)) {
            this.debug.print(CommandsAPI.l10n.get("command.debug.executionTook", founded, System.nanoTime() - start, (System.nanoTime() - start) / 1000000L));
        }
    }
    
    protected List<Command> getSubcommandsFor(final Sender sender, final PreconditionRequirements requirements) {
        final List<Command> list = new ArrayList<Command>();
        for (final Command command : this.subcommands) {
            if (command.checkPreconditions(sender, requirements)) {
                list.add(command);
            }
        }
        return list;
    }
    
    protected boolean canPerformedBy(final Sender sender) {
        return this.checkPreconditions(sender).getResult().canPerform();
    }
    
    protected CommandPreconditionResult checkPreconditions(final Sender sender) {
        return new CommandPreconditionResult(this, PreconditionProcessor.process(sender, this.preconditions));
    }
    
    protected boolean checkPreconditions(final Sender sender, final PreconditionRequirements requirements) {
        return PreconditionProcessor.process(sender, this.preconditions).isSatisfy(requirements);
    }
    
    protected Command getSubcommandFor(final String arg, final Sender sender) {
        for (final Command command : this.subcommands) {
            if ((command.name.equalsIgnoreCase(arg) || command.aliases.contains(arg)) && command.checkPreconditions(sender, PreconditionRequirements.CAN_PERFORM_AND_CAN_SEE)) {
                return command;
            }
        }
        return null;
    }
    
    protected List<ArgumentSet> getArgumentSetsFor(final Sender sender, final PreconditionRequirements requirements) {
        final List<ArgumentSet> list = new ArrayList<ArgumentSet>();
        for (final ArgumentSet arg : this.argumentSets) {
            if (arg.checkPreconditions(sender, requirements)) {
                list.add(arg);
            }
        }
        return list;
    }
    
    protected ArgumentSearchResult searchForArgumentSet(final Sender sender, final String... args) {
        final ArgumentSearchResult result = new ArgumentSearchResult();
        for (final ArgumentSet set : this.argumentSets) {
            final PreconditionResult preconditionResult = set.checkPreconditions(sender);
            final ArgumentFitnessResult fitnessResult = set.isArgumentsFit(sender, args);
            String errorMessage = null;
            if (!preconditionResult.canPerform()) {
                if (preconditionResult.getCannotPerformMessage() == null) {
                    continue;
                }
                errorMessage = preconditionResult.getCannotPerformMessage();
            }
            if (fitnessResult.success()) {
                if (errorMessage == null) {
                    return result.founded(set);
                }
                return result.error(set, errorMessage);
            }
            else {
                if (!preconditionResult.canSee()) {
                    continue;
                }
                result.add(fitnessResult);
            }
        }
        return result;
    }
    
    protected void onError(final Sender sender, final String label, final String[] args, final ArgumentSearchResult argumentSearchResult) {
        if (this.help != null) {
            this.help.sendTo(sender, this, label, args);
            return;
        }
        if (argumentSearchResult.getErrorMessage() != null) {
            this.showErrorMessage(sender, label, argumentSearchResult);
        }
        else if (argumentSearchResult.canShowDetailedHelp()) {
            this.showDetailedHelp(sender, label, argumentSearchResult);
        }
        else {
            this.showFullHelp(sender, label, args);
        }
    }
    
    private void showErrorMessage(final Sender sender, final String label, final ArgumentSearchResult argumentSearchResult) {
        final List<Component> toSend = new ArrayList<Component>();
        toSend.add(Component.empty());
        toSend.add(argumentSearchResult.getFounded().toComponent(sender, this.getColorScheme()));
        toSend.add(Component.text("\u21b3 ").append(Component.text(argumentSearchResult.getErrorMessage())).color(this.getColorScheme().accent(true)));
        toSend.add(Component.empty());
        for (final Component line : toSend) {
            sender.sendMessage(line);
        }
    }
    
    protected void showFullHelp(final Sender sender, final String label, final String[] args) {
        if (this.help == null) {
            this.sendAutoHelp(sender, label, args);
        }
        else {
            this.help.sendTo(sender, this, label, args);
        }
    }
    
    private void updateDebug(final DebugMode debug) {
        this.debug = debug;
        for (final Command subcommand : this.subcommands) {
            subcommand.updateDebug(debug);
        }
    }
    
    private void showDetailedHelp(final Sender sender, final String label, final ArgumentSearchResult argumentSearchResult) {
        final Component written = Component.text("  /" + this.getFullCommandPath(label), this.getColorScheme().written(true));
        final List<Component> toSend = new ArrayList<Component>();
        toSend.add(Component.empty());
        for (final ArgumentFitnessResult invalidResult : argumentSearchResult.getInvalidResults()) {
            final ArgumentSet argumentSet = invalidResult.getArgumentSet();
            if (argumentSet.hasHelp()) {
                toSend.add(argumentSet.help);
            }
            else {
                toSend.add(written.append(argumentSet.toComponent(sender, this.getColorScheme())));
                toSend.add(Component.text("\u21b3 ").append(invalidResult.getInvalidArgument().invalidMessage(this, sender, invalidResult.getInvalidStringArgument())).color(this.getColorScheme().accent(true)));
            }
            toSend.add(Component.empty());
        }
        for (final Component row : toSend) {
            sender.sendMessage(row);
        }
    }
    
    private void sendAutoHelp(final Sender sender, final String label, final String[] args) {
        final ColorGenerationStrategy color = this.getColorScheme();
        final Component written = Component.text("  /" + this.getFullCommandPath(label));
        final List<Component> toSend = new ArrayList<Component>();
        for (Command subcommand : this.getSubcommandsFor(sender, PreconditionRequirements.ONLY_CAN_SEE)) {
            final boolean canPerformedBy = subcommand.canPerformedBy(sender);
            toSend.add(written.color(color.written(canPerformedBy)).append(Component.text(" " + subcommand.name, color.subcommand(canPerformedBy))).append(sender.isOp() ? Component.text(subcommand.permission, color.permissions(canPerformedBy)) : Component.empty()));
        }
        boolean previousWasEmptyLine = false;
        for (final ArgumentSet argumentSet : this.filterArgumentSets(this.getArgumentSetsFor(sender, PreconditionRequirements.ONLY_CAN_SEE), args)) {
            if (argumentSet.isHidden()) {
                continue;
            }
            final boolean canPerformedBy2 = argumentSet.canPerformedBy(sender);
            final boolean hasHelp = argumentSet.hasHelp();
            if (!previousWasEmptyLine && hasHelp) {
                toSend.add(Component.empty());
            }
            toSend.add(written.color(color.written(canPerformedBy2)).append(argumentSet.toComponent(sender, color)));
            if (hasHelp) {
                toSend.add(Component.text("\u21b3 ").append(argumentSet.help).color(color.accent(canPerformedBy2)));
                toSend.add(Component.empty());
                previousWasEmptyLine = true;
            }
            else {
                previousWasEmptyLine = false;
            }
        }
        this.sendDescription(sender, color);
        sender.sendMessage("");
        if (toSend.isEmpty()) {
            sender.sendMessage(Component.text(CommandsAPI.l10n.get("command.noContinuation", new Object[0]), color.main()));
        }
        else {
            sender.sendMessage(Component.text(CommandsAPI.l10n.get("command.continuations", new Object[0]), color.main()));
            sender.sendMessage("");
            for (final Component row : toSend) {
                sender.sendMessage(row);
            }
        }
    }
    
    private List<ArgumentSet> filterArgumentSets(final List<ArgumentSet> argumentSets, final String[] args) {
        if (args.length == 0) {
            return argumentSets;
        }
        final List<ArgumentSet> relevantArgumentSets = argumentSets.stream().filter(x -> x.shouldShowInHelp(List.of(args))).collect((Collector<? super Object, ?, List<ArgumentSet>>)Collectors.toList());
        if (relevantArgumentSets.isEmpty()) {
            return argumentSets;
        }
        return relevantArgumentSets;
    }
    
    private void sendDescription(final Sender sender, final ColorGenerationStrategy color) {
        if (this.description != null) {
            sender.sendMessage("");
            sender.sendMessage(Component.text(CommandsAPI.l10n.get("command.description", new Object[0]), color.main()));
            boolean firstLine = true;
            final String[] split = this.description.split("\n");
            for (int length = split.length, i = 0; i < length; ++i) {
                final String part = split[i];
                sender.sendMessage(Component.text((firstLine ? "\u21b3 " : "  ") + part, color.accent(true)));
                firstLine = false;
            }
        }
    }
    
    @NotNull
    public String getFullCommandPath(final String label) {
        final StringBuilder writtenString = new StringBuilder();
        for (Command rootCommand = this; rootCommand.isSubcommand; rootCommand = rootCommand.parent) {
            writtenString.insert(0, " " + rootCommand.name);
        }
        writtenString.insert(0, label);
        return writtenString.toString();
    }
    
    private int getCommandPathLength() {
        int length = 0;
        for (Command parent = this; parent != null; parent = parent.parent) {
            ++length;
        }
        return length;
    }
}
