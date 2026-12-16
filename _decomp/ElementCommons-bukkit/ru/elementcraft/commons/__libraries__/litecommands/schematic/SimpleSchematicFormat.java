// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;
import java.util.function.Function;

class SimpleSchematicFormat implements SchematicFormat
{
    private final String slash;
    private final Function<CommandSection<?>, String> command;
    private final Function<CommandSection<?>, String> subcommand;
    private final Function<List<CommandSection<?>>, String> subcommands;
    private final Function<AnnotatedParameter<?, ?>, String> argument;
    private final Function<AnnotatedParameter<?, ?>, String> optionalArgument;
    
    SimpleSchematicFormat(final String slash, final Function<CommandSection<?>, String> command, final Function<CommandSection<?>, String> subcommand, final Function<List<CommandSection<?>>, String> subcommands, final Function<AnnotatedParameter<?, ?>, String> argument, final Function<AnnotatedParameter<?, ?>, String> optionalArgument) {
        this.slash = slash;
        this.command = command;
        this.subcommand = subcommand;
        this.subcommands = subcommands;
        this.argument = argument;
        this.optionalArgument = optionalArgument;
    }
    
    @Override
    public String slash() {
        return this.slash;
    }
    
    @Override
    public String command(final CommandSection<?> command) {
        return this.command.apply(command);
    }
    
    @Override
    public String subcommand(final CommandSection<?> subcommand) {
        return this.subcommand.apply(subcommand);
    }
    
    @Override
    public String subcommands(final List<? extends CommandSection<?>> subcommands) {
        return this.subcommands.apply(new ArrayList<CommandSection<?>>(subcommands));
    }
    
    @Override
    public String argument(final AnnotatedParameter<?, ?> state) {
        return state.argument().isOptional() ? this.optionalArgument.apply(state) : this.argument.apply(state);
    }
}
