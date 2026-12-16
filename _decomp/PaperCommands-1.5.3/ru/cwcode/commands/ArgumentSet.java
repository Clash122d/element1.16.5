// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands;

import java.util.Collections;
import ru.cwcode.cwutils.text.StringUtils;
import net.kyori.adventure.text.event.ClickEvent;
import ru.cwcode.commands.preconditions.PreconditionRequirements;
import ru.cwcode.commands.preconditions.PreconditionProcessor;
import ru.cwcode.commands.preconditions.PreconditionResult;
import net.kyori.adventure.text.TextComponent;
import ru.cwcode.commands.color.ColorGenerationStrategy;
import ru.cwcode.commands.preconditions.impl.OnlyForPlayersPrecondition;
import ru.cwcode.commands.preconditions.impl.OnlyForNonPlayersPrecondition;
import java.util.Arrays;
import ru.cwcode.commands.preconditions.impl.PredicatePrecondition;
import ru.cwcode.commands.api.Sender;
import java.util.function.Predicate;
import java.util.List;
import java.util.Collection;
import ru.cwcode.commands.arguments.ComplexArg;
import java.util.ArrayList;
import java.util.Iterator;
import ru.cwcode.commands.preconditions.impl.PermissionPrecondition;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.commands.api.CommandsAPI;
import java.util.logging.Logger;
import ru.cwcode.commands.arguments.spaced.SpacedArgument;
import java.util.ArrayDeque;
import ru.cwcode.commands.arguments.ExactStringArg;
import net.kyori.adventure.text.Component;
import ru.cwcode.commands.preconditions.Precondition;
import java.util.Deque;
import ru.cwcode.commands.executor.AbstractExecutor;

public class ArgumentSet implements Permissible
{
    protected final Argument[] arguments;
    protected final AbstractExecutor executor;
    Deque<Precondition> preconditions;
    String permission;
    boolean spacedLastArgument;
    int optionalStart;
    Component help;
    private String confirmableString;
    private long timeToConfirm;
    private boolean hidden;
    
    public ArgumentSet(final AbstractExecutor executor, final ExactStringArg exactStringArg, final Argument... arguments) {
        this(executor, exactStringArg.getExactString(), collectArgs(exactStringArg, arguments));
    }
    
    public ArgumentSet(final AbstractExecutor executor, final String permission, final Argument... arguments) {
        this.preconditions = new ArrayDeque<Precondition>();
        this.spacedLastArgument = false;
        this.confirmableString = "";
        this.timeToConfirm = 0L;
        this.hidden = false;
        this.arguments = this.unboxComplexArgs(arguments);
        this.executor = executor;
        this.permission = permission;
        int pos = 0;
        final int len = arguments.length - 1;
        int optionalStart = -1;
        for (final Argument argument : arguments) {
            if (argument instanceof SpacedArgument) {
                if (pos != len) {
                    Logger.getGlobal().warning(CommandsAPI.l10n.get("argumentSet.spaced.mustBeLast", this.getClass().getName()));
                }
                else {
                    this.spacedLastArgument = true;
                }
            }
            if (argument.isOptional()) {
                if (optionalStart == -1) {
                    optionalStart = pos;
                }
            }
            else if (optionalStart != -1) {
                Logger.getGlobal().warning(CommandsAPI.l10n.get("argumentSet.spaced.cannotBeLast", this.getClass().getName()));
                optionalStart = -10;
            }
            ++pos;
        }
        this.optionalStart = optionalStart;
    }
    
    @NotNull
    private static Argument[] collectArgs(final ExactStringArg exactStringArg, final Argument[] arguments) {
        final Argument[] args = new Argument[arguments.length + 1];
        args[0] = exactStringArg;
        System.arraycopy(arguments, 0, args, 1, arguments.length);
        return args;
    }
    
    void updatePermissionPrecondition() {
        for (final Precondition precondition : this.preconditions) {
            if (precondition instanceof PermissionPrecondition) {
                return;
            }
        }
        this.preconditions.addFirst(new PermissionPrecondition(this));
    }
    
    private Argument[] unboxComplexArgs(final Argument[] arguments) {
        final List<Argument> args = new ArrayList<Argument>();
        for (final Argument argument : arguments) {
            if (argument instanceof ComplexArg) {
                final ComplexArg ca = (ComplexArg)argument;
                args.addAll(ca.getArgs());
            }
            else {
                args.add(argument);
            }
        }
        return args.toArray(new Argument[0]);
    }
    
    public ArgumentSet(final AbstractExecutor executor, final Argument... arguments) {
        this(executor, "", arguments);
    }
    
    public ArgumentSet(final ArgumentSet toClone, final Argument... newArgs) {
        this.preconditions = new ArrayDeque<Precondition>();
        this.spacedLastArgument = false;
        this.confirmableString = "";
        this.timeToConfirm = 0L;
        this.hidden = false;
        this.arguments = newArgs;
        this.executor = toClone.executor;
        this.preconditions = toClone.preconditions;
        this.permission = toClone.permission;
        this.spacedLastArgument = toClone.spacedLastArgument;
        this.optionalStart = toClone.optionalStart;
        this.help = toClone.help;
        this.confirmableString = toClone.confirmableString;
        this.timeToConfirm = toClone.timeToConfirm;
    }
    
    public ArgumentSet canExecute(final Predicate<Sender> canExecute) {
        this.preconditions.add(new PredicatePrecondition(canExecute));
        return this;
    }
    
    public ArgumentSet preconditions(final Precondition... preconditions) {
        this.preconditions.addAll(Arrays.asList(preconditions));
        return this;
    }
    
    public ArgumentSet blockForPlayers() {
        this.preconditions.add(OnlyForNonPlayersPrecondition.getInstance());
        return this;
    }
    
    public ArgumentSet blockForNonPlayers() {
        this.preconditions.add(OnlyForPlayersPrecondition.getInstance());
        return this;
    }
    
    public ArgumentSet help(final Component help) {
        this.help = help;
        return this;
    }
    
    public ArgumentSet help(final String help) {
        this.help = Component.text(help);
        return this;
    }
    
    public ArgumentSet confirmWith(final String confirmableString, final long timeToConfirm) {
        this.confirmableString = confirmableString;
        this.timeToConfirm = timeToConfirm;
        return this;
    }
    
    public boolean hasHelp() {
        return this.help != null;
    }
    
    public Component toComponent(final Sender sender, final ColorGenerationStrategy color) {
        final PreconditionResult preconditions = this.checkPreconditions(sender);
        TextComponent argumentsAccumulator = Component.empty();
        for (final Argument arg : this.arguments) {
            argumentsAccumulator = (TextComponent)argumentsAccumulator.append(Component.space()).append(arg.toComponent(color, preconditions.canPerform()));
        }
        return argumentsAccumulator.append(Component.text(this.spacedLastArgument ? "..." : "")).append(sender.isOp() ? Component.text(" " + this.permission, color.permissions(preconditions.canPerform())) : Component.empty());
    }
    
    protected boolean canPerformedBy(final Sender sender) {
        return this.checkPreconditions(sender).canPerform();
    }
    
    protected PreconditionResult checkPreconditions(final Sender sender) {
        return PreconditionProcessor.process(sender, this.preconditions);
    }
    
    protected boolean checkPreconditions(final Sender sender, final PreconditionRequirements requirements) {
        return PreconditionProcessor.process(sender, this.preconditions).isSatisfy(requirements);
    }
    
    public void execute(final Sender sender, final String[] args, final Command command) {
        if (this.timeToConfirm != 0L) {
            sender.sendMessage(Component.text(CommandsAPI.l10n.get("argumentSet.confirm.1", new Object[0]), command.getColorScheme().main()).append(Component.text(this.confirmableString, command.getColorScheme().accent(true))).append(Component.text(CommandsAPI.l10n.get("argumentSet.confirm.2", new Object[0]), command.getColorScheme().main())).clickEvent(ClickEvent.runCommand(this.confirmableString)));
            sender.confirm(this.confirmableString, this.timeToConfirm, () -> this.executor.prepare(sender, args, this, command), () -> sender.sendMessage(Component.text(CommandsAPI.l10n.get("argumentSet.confirm.expired", new Object[0]), command.getColorScheme().main())));
        }
        else {
            this.executor.prepare(sender, args, this, command);
        }
    }
    
    @Override
    public String toString() {
        return this.executor.getClass().getSimpleName() + ": " + this.getArgumentsString() + (this.spacedLastArgument ? "..." : "");
    }
    
    private String getArgumentsString() {
        if (this.arguments.length == 0) {
            return "[]";
        }
        final StringBuilder result = new StringBuilder();
        for (final Argument arg : this.arguments) {
            result.append(arg.toReadableString()).append(", ");
        }
        result.delete(result.length() - 2, result.length());
        return "[" + String.valueOf(result);
    }
    
    public boolean shouldShowInHelp(final List<String> args) {
        return !this.isEmpty() && (args.isEmpty() || args.get(0).isEmpty() || !this.firstArgIsExactStringArg() || StringUtils.startWithIgnoreCase(((ExactStringArg)this.arguments[0]).getExactString(), args.get(0)));
    }
    
    private boolean isEmpty() {
        return this.arguments.length == 0;
    }
    
    private boolean firstArgIsExactStringArg() {
        return this.arguments.length > 0 && this.arguments[0] instanceof ExactStringArg;
    }
    
    public ArgumentSet hidden() {
        this.hidden = true;
        return this;
    }
    
    public boolean isHidden() {
        return this.hidden;
    }
    
    protected ArgumentFitnessResult isArgumentsFit(final Sender sender, String... args) {
        if (args.length != this.arguments.length && !this.spacedLastArgument) {
            return ArgumentFitnessResult.NOT_FIT;
        }
        if (args.length < this.arguments.length) {
            return ArgumentFitnessResult.NOT_FIT;
        }
        if (this.spacedLastArgument) {
            final String[] copy = Arrays.copyOfRange(args, 0, this.arguments.length);
            copy[this.arguments.length - 1] = String.join(" ", (CharSequence[])Arrays.copyOfRange(args, this.arguments.length - 1, args.length));
            args = copy;
        }
        final List<String> argList = List.of(args);
        for (int i = 0; i < args.length; ++i) {
            if (!this.arguments[i].valid(sender, args[i], argList)) {
                return new ArgumentFitnessResult(this, this.arguments[i], args[i]);
            }
        }
        return ArgumentFitnessResult.SUCCESS;
    }
    
    protected List<String> getCompletesFor(List<String> written, final Sender sender) {
        int skipBecauseSpaced = 0;
        if (this.arguments.length == 0) {
            return Collections.emptyList();
        }
        if (this.spacedLastArgument && this.arguments.length < written.size()) {
            skipBecauseSpaced = written.size() - this.arguments.length;
            final String writtenLastSpacedString = String.join(" ", written.subList(this.arguments.length - 1, written.size()));
            written = written.subList(0, this.arguments.length);
            written.set(this.arguments.length - 1, writtenLastSpacedString);
        }
        if (this.arguments.length >= written.size()) {
            for (int i = 0; i < written.size() - 1; ++i) {
                if (!this.arguments[i].valid(sender, written.get(i), written)) {
                    return Collections.emptyList();
                }
            }
            final List<String> completionOfLastArg = new ArrayList<String>();
            for (final String completionLine : this.arguments[written.size() - 1].completions(sender, written)) {
                if (skipBecauseSpaced > 0) {
                    final List<String> parts = List.of(completionLine.split(" "));
                    if (skipBecauseSpaced >= parts.size()) {
                        continue;
                    }
                    completionOfLastArg.add(String.join(" ", parts.subList(skipBecauseSpaced, parts.size())));
                }
                else {
                    completionOfLastArg.add(completionLine);
                }
            }
            return completionOfLastArg;
        }
        return Collections.emptyList();
    }
    
    @Override
    public String getPermission() {
        return this.permission;
    }
}
