// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import java.util.stream.Stream;
import java.util.function.Function;
import java.util.Objects;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.command.execute.ArgumentExecutor;
import java.util.Optional;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class SimpleSchematicGenerator implements SchematicGenerator
{
    @Override
    public Schematic generateSchematic(final SchematicContext<?> context, final SchematicFormat schematicFormat) {
        return new Schematic(this.generate(context, schematicFormat));
    }
    
    @Override
    public List<String> generate(final SchematicContext<?> context, final SchematicFormat schematicFormat) {
        final Invocation<?> invocation = context.getInvocation();
        final List<? extends CommandSection<?>> sections = context.getSections();
        if (sections.isEmpty()) {
            return Collections.emptyList();
        }
        final Iterator<String> iterator = Arrays.stream(invocation.arguments()).iterator();
        final CommandSection<?> command = (CommandSection<?>)sections.get(0);
        final Optional<? extends ArgumentExecutor<?>> executor = context.getExecutor();
        final CommandSection<?> lastSection = (CommandSection<?>)sections.get(sections.size() - 1);
        final List<CommandSection<?>> subcommand = sections.stream().skip(1L).collect((Collector<? super Object, ?, List<CommandSection<?>>>)Collectors.toList());
        final StringBuilder known = new StringBuilder();
        known.append(schematicFormat.slash());
        known.append(schematicFormat.command(command));
        if (!iterator.hasNext()) {
            return this.unknown(known.toString(), lastSection, schematicFormat);
        }
        if (executor.isPresent()) {
            for (final CommandSection<?> commandSection : subcommand) {
                if (!iterator.hasNext()) {
                    return this.unknown(known.toString(), commandSection, schematicFormat);
                }
                iterator.next();
                known.append(" ");
                known.append(schematicFormat.subcommand(commandSection));
            }
            for (final AnnotatedParameter<?, ?> argument : context.getAllArguments()) {
                known.append(" ");
                known.append(schematicFormat.argument(argument));
            }
        }
        else {
            known.append(" ");
            known.append(schematicFormat.subcommands(lastSection.childrenSection()));
        }
        return Collections.singletonList(known.toString());
    }
    
    private List<String> unknown(final String text, final CommandSection<?> section, final SchematicFormat schematicFormat) {
        final List<String> schematics = new ArrayList<String>();
        for (final CommandSection<?> child : section.childrenSection()) {
            schematics.addAll(this.unknown(text + " " + child.getName(), child, schematicFormat));
        }
        for (final ArgumentExecutor<?> executor : section.executors()) {
            schematics.add(text + " " + this.executor(executor, schematicFormat));
        }
        return schematics;
    }
    
    private String executor(final ArgumentExecutor<?> executor, final SchematicFormat schematicFormat) {
        final Stream<Object> stream = executor.annotatedParameters().stream();
        Objects.requireNonNull(schematicFormat);
        return stream.map((Function<? super Object, ?>)schematicFormat::argument).collect((Collector<? super Object, ?, String>)Collectors.joining(" "));
    }
}
