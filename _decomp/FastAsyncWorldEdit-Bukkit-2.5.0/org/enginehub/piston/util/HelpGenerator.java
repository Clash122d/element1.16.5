// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.util;

import com.sk89q.worldedit.util.formatting.text.ComponentBuilder;
import org.enginehub.piston.part.ArgAcceptingCommandFlag;
import org.enginehub.piston.part.CommandFlag;
import org.enginehub.piston.part.ArgAcceptingCommandPart;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.enginehub.piston.part.CommandArgument;
import java.util.List;
import com.google.common.collect.UnmodifiableIterator;
import org.enginehub.piston.part.SubCommandPart;
import org.enginehub.piston.part.CommandPart;
import java.util.Iterator;
import org.enginehub.piston.CommandMetadata;
import org.enginehub.piston.config.TextConfig;
import org.enginehub.piston.config.ColorConfig;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.util.formatting.text.Component;
import org.enginehub.piston.inject.InjectedValueAccess;
import org.enginehub.piston.NoInputCommandParameters;
import org.enginehub.piston.CommandParameters;
import org.enginehub.piston.ArgBinding;
import com.google.common.collect.ImmutableList;
import org.enginehub.piston.Command;
import org.enginehub.piston.CommandParseResult;

public class HelpGenerator
{
    private final CommandParseResult parseResult;
    
    public static HelpGenerator create(final Iterable<Command> commands) {
        final ImmutableList<Command> executionPath = (ImmutableList<Command>)ImmutableList.copyOf((Iterable)commands);
        return create(new CommandParseResult() {
            @Override
            public ImmutableList<Command> getExecutionPath() {
                return executionPath;
            }
            
            @Override
            public ImmutableList<ArgBinding> getBoundArguments() {
                return (ImmutableList<ArgBinding>)ImmutableList.of();
            }
            
            @Override
            public CommandParameters getParameters() {
                return NoInputCommandParameters.builder().injectedValues(InjectedValueAccess.EMPTY).build();
            }
        });
    }
    
    public static HelpGenerator create(final CommandParseResult parseResult) {
        return new HelpGenerator(parseResult);
    }
    
    private HelpGenerator(final CommandParseResult parseResult) {
        this.parseResult = parseResult;
    }
    
    public Component getFullName() {
        final TextComponent.Builder usage = TextComponent.builder();
        String name = ((Command)this.parseResult.getExecutionPath().get(0)).getName();
        final CommandMetadata metadata = this.parseResult.getParameters().getMetadata();
        if (metadata != null) {
            name = metadata.getCalledName();
        }
        usage.append(ColorConfig.mainText().wrap(TextConfig.commandPrefixValue(), TextComponent.of(name)));
        for (final String input : this.parseResult.getOriginalArguments()) {
            usage.append(TextComponent.space());
            usage.append(ColorConfig.mainText().wrap(input));
        }
        return ((ComponentBuilder<Component, B>)usage).build();
    }
    
    public Component getUsage() {
        final TextComponent.Builder usage = ((ComponentBuilder<C, TextComponent.Builder>)TextComponent.builder()).append(ColorConfig.mainText().wrap(TextConfig.commandPrefixValue()));
        final Iterator<Command> iterator = (Iterator<Command>)this.parseResult.getExecutionPath().iterator();
        while (iterator.hasNext()) {
            final Command command = iterator.next();
            String name = command.getName();
            if (command == this.parseResult.getExecutionPath().get(0)) {
                final CommandMetadata metadata = this.parseResult.getParameters().getMetadata();
                if (metadata != null) {
                    name = metadata.getCalledName();
                }
            }
            usage.append(ColorConfig.mainText().wrap(name));
            List<CommandPart> reducedParts;
            if (iterator.hasNext()) {
                final ImmutableList.Builder<CommandPart> parts = (ImmutableList.Builder<CommandPart>)ImmutableList.builder();
                for (final CommandPart part : command.getParts()) {
                    if (part instanceof SubCommandPart) {
                        break;
                    }
                    parts.add((Object)part);
                }
                reducedParts = (List<CommandPart>)parts.build();
            }
            else {
                reducedParts = (List<CommandPart>)command.getParts();
            }
            if (!reducedParts.isEmpty()) {
                usage.append(TextComponent.space());
            }
            PartHelper.appendUsage(reducedParts.stream(), usage);
            if (iterator.hasNext()) {
                usage.append(TextComponent.space());
            }
        }
        return ((ComponentBuilder<Component, B>)usage).build();
    }
    
    public Component getFullHelp() {
        final Command primary = this.parseResult.getPrimaryCommand();
        final ImmutableList.Builder<Component> builder = (ImmutableList.Builder<Component>)ImmutableList.builder();
        builder.add((Object)primary.getDescription());
        builder.add((Object)TextComponent.of("\nUsage: "));
        builder.add((Object)this.getUsage());
        this.appendArguments(builder);
        this.appendFlags(builder);
        primary.getFooter().ifPresent(footer -> builder.add((Object)TextComponent.newline()).add((Object)footer));
        return ColorConfig.helpText().wrap((List<Component>)builder.build());
    }
    
    private void appendArguments(final ImmutableList.Builder<Component> builder) {
        final Command primary = this.parseResult.getPrimaryCommand();
        final List<CommandArgument> args = primary.getParts().stream().filter(x -> x instanceof CommandArgument).map(x -> x).collect((Collector<? super Object, ?, List<CommandArgument>>)Collectors.toList());
        if (args.size() > 0) {
            builder.add((Object)TextComponent.newline());
            builder.add((Object)TextComponent.of("Arguments:\n"));
            final Iterator<CommandArgument> iterator = args.iterator();
            while (iterator.hasNext()) {
                final CommandArgument arg = iterator.next();
                builder.add((Object)TextComponent.of("  ")).add((Object)arg.getTextRepresentation());
                this.addDefaultInfo(builder, arg);
                builder.add((Object)TextComponent.of(": ")).add((Object)arg.getDescription());
                if (iterator.hasNext()) {
                    builder.add((Object)TextComponent.newline());
                }
            }
        }
    }
    
    private void appendFlags(final ImmutableList.Builder<Component> builder) {
        final Command primary = this.parseResult.getPrimaryCommand();
        final List<CommandFlag> flags = primary.getParts().stream().filter(x -> x instanceof CommandFlag).map(x -> x).collect((Collector<? super Object, ?, List<CommandFlag>>)Collectors.toList());
        if (flags.size() > 0) {
            builder.add((Object)TextComponent.newline());
            builder.add((Object)TextComponent.of("Flags:\n"));
            final Iterator<CommandFlag> iterator = flags.iterator();
            while (iterator.hasNext()) {
                final CommandFlag flag = iterator.next();
                builder.add((Object)ColorConfig.mainText().wrap("  -" + flag.getName()));
                if (flag instanceof ArgAcceptingCommandFlag) {
                    this.addDefaultInfo(builder, (ArgAcceptingCommandPart)flag);
                }
                builder.add((Object)TextComponent.of(": ")).add((Object)flag.getDescription());
                if (iterator.hasNext()) {
                    builder.add((Object)TextComponent.newline());
                }
            }
        }
    }
    
    private void addDefaultInfo(final ImmutableList.Builder<Component> builder, final ArgAcceptingCommandPart arg) {
        if (arg.getDefaults().isEmpty()) {
            return;
        }
        builder.add((Object)TextComponent.of(" (defaults to "));
        String value;
        if (arg.getDefaults().size() == 1) {
            value = (String)arg.getDefaults().get(0);
            if (value.trim().isEmpty()) {
                value = "none";
            }
        }
        else {
            value = arg.getDefaults().stream().filter(s -> s.trim().length() > 0).collect((Collector<? super Object, ?, String>)Collectors.joining(", ", "[", "]"));
        }
        builder.add((Object)TextComponent.of(value));
        builder.add((Object)TextComponent.of(")"));
    }
}
