// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.section;

import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.List;
import ru.elementcraft.commons.__libraries__.panda_std.Option;
import ru.elementcraft.commons.__libraries__.litecommands.factory.CommandState;
import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;

class SectionAnnotationResolver implements FactoryAnnotationResolver<Section>
{
    @Override
    public Option<CommandState> resolve(final Section annotation, CommandState commandState) {
        if (annotation.route().isEmpty()) {
            return Option.none();
        }
        final List<String[]> aliasesList = Arrays.stream(annotation.aliases()).map(s -> s.split(" ")).collect((Collector<? super Object, ?, List<String[]>>)Collectors.toList());
        final String[] command = annotation.route().split(" ");
        commandState = commandState.name(command[command.length - 1]);
        for (final String[] aliases : aliasesList) {
            commandState = commandState.alias(aliases[command.length - 1]);
        }
        for (int index = 0; index < command.length - 1; ++index) {
            final List<String> aliases2 = new ArrayList<String>();
            for (final String[] alias : aliasesList) {
                aliases2.add(alias[index]);
            }
            commandState = commandState.routeBefore(new CommandState.Route(command[index], aliases2));
        }
        return Option.of(commandState);
    }
    
    @Override
    public Class<Section> getAnnotationClass() {
        return Section.class;
    }
}
