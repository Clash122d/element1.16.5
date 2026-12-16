// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;

public interface SchematicFormat
{
    public static final SchematicFormat ARGUMENT_ANGLED_OPTIONAL_SQUARE = new SchematicFormatBuilder().slash("/").subcommands("|").argument(Brackets.ANGLED).optionalArgument(Brackets.SQUARE).build();
    public static final SchematicFormat ARGUMENT_SQUARE_OPTIONAL_ANGLED = new SchematicFormatBuilder().slash("/").subcommands("|").argument(Brackets.SQUARE).optionalArgument(Brackets.ANGLED).build();
    
    String slash();
    
    String command(final CommandSection<?> p0);
    
    String subcommand(final CommandSection<?> p0);
    
    String subcommands(final List<? extends CommandSection<?>> p0);
    
    String argument(final AnnotatedParameter<?, ?> p0);
}
