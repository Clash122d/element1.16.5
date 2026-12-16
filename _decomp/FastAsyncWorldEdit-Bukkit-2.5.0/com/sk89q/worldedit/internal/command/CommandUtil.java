// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.command;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import com.fastasyncworldedit.core.configuration.Caption;
import java.util.stream.Stream;
import org.enginehub.piston.part.CommandPart;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.exception.CommandException;
import com.google.common.collect.ImmutableList;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterables;
import com.sk89q.worldedit.internal.util.Substring;
import com.sk89q.worldedit.extension.platform.PlatformCommandManager;
import org.enginehub.piston.part.SubCommandPart;
import java.util.Map;
import com.sk89q.worldedit.util.formatting.text.format.TextColor;
import org.enginehub.piston.inject.Key;
import com.sk89q.worldedit.extension.platform.Actor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.Objects;
import java.util.function.Predicate;
import java.util.Optional;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.NoInputCommandParameters;
import com.sk89q.worldedit.util.formatting.text.event.ClickEvent;
import com.sk89q.worldedit.util.formatting.text.TranslatableComponent;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import org.enginehub.piston.Command;
import java.util.Comparator;
import com.sk89q.worldedit.util.formatting.text.Component;

public class CommandUtil
{
    private static final Component DEPRECATION_MARKER;
    private static final Comparator<Command> BY_CLEAN_NAME;
    
    private static Component makeDeprecatedFooter(final String reason, final Component replacement) {
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(CommandUtil.DEPRECATION_MARKER)).append(" " + reason)).append(TextComponent.newline())).build();
    }
    
    public static Component createNewCommandReplacementText(final String suggestedCommand) {
        return ((ComponentBuilder<Component, B>)((ComponentBuilder<C, TranslatableComponent.Builder>)TranslatableComponent.builder("worldedit.command.deprecation-message")).append(TextComponent.of(suggestedCommand).clickEvent(ClickEvent.suggestCommand(suggestedCommand)))).build();
    }
    
    public static Command deprecate(final Command command, final String reason, final ReplacementMessageGenerator replacementMessageGenerator) {
        final Component deprecatedWarning = makeDeprecatedFooter(reason, replacementMessageGenerator.getReplacement(command, NoInputCommandParameters.builder().build()));
        return command.toBuilder().action(parameters -> deprecatedCommandWarning(parameters, command, reason, replacementMessageGenerator)).footer(command.getFooter().map(existingFooter -> existingFooter.append(TextComponent.newline()).append(deprecatedWarning)).orElse(deprecatedWarning)).build();
    }
    
    public static Optional<Component> footerWithoutDeprecation(final Command command) {
        final Optional<Object> map = command.getFooter().filter(footer -> anyComponent(footer, Predicate.isEqual(CommandUtil.DEPRECATION_MARKER))).map(footer -> Optional.of(replaceDeprecation(footer)));
        Objects.requireNonNull(command);
        return (Optional<Component>)map.orElseGet(command::getFooter);
    }
    
    public static Optional<Component> deprecationWarning(final Command command) {
        final Optional<Object> map = command.getFooter().map((Function<? super Component, ?>)CommandUtil::extractDeprecation);
        Objects.requireNonNull(command);
        return (Optional<Component>)map.orElseGet(command::getFooter);
    }
    
    public static boolean isDeprecated(final Command command) {
        return command.getFooter().filter(footer -> anyComponent(footer, Predicate.isEqual(CommandUtil.DEPRECATION_MARKER))).isPresent();
    }
    
    private static boolean anyComponent(final Component component, final Predicate<Component> test) {
        return test.test(component) || component.children().stream().anyMatch(x -> anyComponent(x, test));
    }
    
    private static Component replaceDeprecation(final Component component) {
        if (component.children().stream().anyMatch(Predicate.isEqual(CommandUtil.DEPRECATION_MARKER))) {
            return TextComponent.empty();
        }
        return component.children((List<Component>)component.children().stream().map((Function<? super Object, ?>)CommandUtil::replaceDeprecation).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
    }
    
    private static Optional<Component> extractDeprecation(final Component component) {
        if (component.children().stream().anyMatch(Predicate.isEqual(CommandUtil.DEPRECATION_MARKER))) {
            return Optional.of(component);
        }
        return component.children().stream().map((Function<? super Object, ?>)CommandUtil::extractDeprecation).filter(Optional::isPresent).map((Function<? super Object, ? extends Component>)Optional::get).findAny();
    }
    
    private static int deprecatedCommandWarning(final CommandParameters parameters, final Command command, final String reason, final ReplacementMessageGenerator generator) throws Exception {
        parameters.injectedValue((Key<Object>)Key.of((Class<T>)Actor.class)).ifPresent(actor -> sendDeprecationMessage(parameters, command, reason, generator, actor));
        return command.getAction().run(parameters);
    }
    
    private static void sendDeprecationMessage(final CommandParameters parameters, final Command command, final String reason, final ReplacementMessageGenerator generator, final Actor actor) {
        final Component replacement = generator.getReplacement(command, parameters);
        actor.print(((ComponentBuilder<Component, B>)((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder(reason + ". ", TextColor.GOLD)).append(replacement)).build());
    }
    
    public static Map<String, Command> getSubCommands(final Command currentCommand) {
        return currentCommand.getParts().stream().filter(p -> p instanceof SubCommandPart).flatMap(p -> ((SubCommandPart)p).getCommands().stream()).collect(Collectors.toMap((Function<? super Object, ? extends String>)Command::getName, (Function<? super Object, ? extends Command>)Function.identity()));
    }
    
    private static String clean(final String input) {
        return PlatformCommandManager.COMMAND_CLEAN_PATTERN.matcher(input).replaceAll("");
    }
    
    public static Comparator<Command> byCleanName() {
        return CommandUtil.BY_CLEAN_NAME;
    }
    
    public static List<String> fixSuggestions(final String arguments, final List<Substring> suggestions) {
        final Substring lastArg = (Substring)Iterables.getLast((Iterable)CommandArgParser.spaceSplit(arguments));
        return suggestions.stream().map(suggestion -> onlyOnLastQuotedWord(lastArg, suggestion)).map(suggestion -> suggestLast(lastArg, suggestion)).filter(Optional::isPresent).map((Function<? super Object, ?>)Optional::get).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
    
    private static Substring onlyOnLastQuotedWord(final Substring lastArg, final Substring suggestion) {
        if (suggestion.getSubstring().startsWith(lastArg.getSubstring())) {
            return suggestion;
        }
        final String substr = suggestion.getSubstring();
        final int sp = substr.lastIndexOf(32);
        if (sp < 0) {
            return suggestion;
        }
        return Substring.wrap(substr.substring(sp + 1), suggestion.getStart() + sp + 1, suggestion.getEnd());
    }
    
    private static Optional<String> suggestLast(final Substring last, final Substring suggestion) {
        if (suggestion.getStart() == last.getEnd() && !last.getSubstring().equals("\"")) {
            if (last.getSubstring().isEmpty()) {
                return Optional.of(suggestion.getSubstring());
            }
            return Optional.of(last.getSubstring() + " " + suggestion.getSubstring());
        }
        else {
            final StringBuilder builder = new StringBuilder(last.getSubstring());
            final int start = suggestion.getStart() - last.getStart();
            final int end = suggestion.getEnd() - last.getStart();
            if (start < 0) {
                return Optional.empty();
            }
            Preconditions.checkState(end <= builder.length(), "Suggestion ends too late, last=%s, suggestion=", (Object)last, (Object)suggestion);
            builder.replace(start, end, suggestion.getSubstring());
            return Optional.of(builder.toString());
        }
    }
    
    public static void checkCommandArgument(final boolean condition, final String message) {
        checkCommandArgument(condition, TextComponent.of(message));
    }
    
    public static void checkCommandArgument(final boolean condition, final Component message) {
        if (!condition) {
            throw new CommandException(message, (ImmutableList<Command>)ImmutableList.of());
        }
    }
    
    public static <T> T requireIV(final Key<T> type, final String name, final InjectedValueAccess injectedValueAccess) {
        return injectedValueAccess.injectedValue(type).orElseThrow(() -> new IllegalStateException("No injected value for " + name + " (type " + type));
    }
    
    private CommandUtil() {
    }
    
    static {
        DEPRECATION_MARKER = Caption.of("worldedit.command.deprecation", new Object[0]);
        BY_CLEAN_NAME = Comparator.comparing(c -> clean(c.getName()));
    }
    
    public interface ReplacementMessageGenerator
    {
        default ReplacementMessageGenerator forNewCommand(final NewCommandGenerator generator) {
            return (oldCommand, oldParameters) -> {
                final String suggestedCommand = generator.newCommand(oldCommand, oldParameters);
                return CommandUtil.createNewCommandReplacementText(suggestedCommand);
            };
        }
        
        Component getReplacement(final Command oldCommand, final CommandParameters oldParameters);
    }
    
    public interface NewCommandGenerator
    {
        String newCommand(final Command oldCommand, final CommandParameters oldParameters);
    }
}
