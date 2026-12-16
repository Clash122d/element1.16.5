// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.argument.AnnotatedParameter;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import ru.elementcraft.commons.__libraries__.litecommands.command.section.CommandSection;

public class SchematicFormatBuilder
{
    private String slash;
    private Brackets command;
    private Brackets subcommand;
    private String subcommands;
    private Brackets subcommandsBrackets;
    private Brackets argument;
    private Brackets optionalArgument;
    
    public SchematicFormatBuilder() {
        this.slash = "/";
        this.command = Brackets.NONE;
        this.subcommand = Brackets.NONE;
        this.subcommands = "|";
        this.subcommandsBrackets = Brackets.NONE;
        this.argument = Brackets.ANGLED;
        this.optionalArgument = Brackets.SQUARE;
    }
    
    public SchematicFormatBuilder slash(final String slash) {
        this.slash = slash;
        return this;
    }
    
    public SchematicFormatBuilder command(final Brackets command) {
        this.command = command;
        return this;
    }
    
    public SchematicFormatBuilder subcommand(final Brackets subcommand) {
        this.subcommand = subcommand;
        return this;
    }
    
    public SchematicFormatBuilder subcommands(final String subcommands) {
        this.subcommands = subcommands;
        return this;
    }
    
    public SchematicFormatBuilder subcommands(final Brackets subcommandsBrackets) {
        this.subcommandsBrackets = subcommandsBrackets;
        return this;
    }
    
    public SchematicFormatBuilder argument(final Brackets argument) {
        this.argument = argument;
        return this;
    }
    
    public SchematicFormatBuilder optionalArgument(final Brackets optionalArgument) {
        this.optionalArgument = optionalArgument;
        return this;
    }
    
    public SchematicFormat build() {
        return new SimpleSchematicFormat(this.slash, section -> this.command.close(section.getName()), section -> this.subcommand.close(section.getName()), commandSections -> this.subcommandsBrackets.close((String)commandSections.stream().map(CommandSection::getName).collect(Collectors.joining(this.subcommands))), argument -> argument.schematic().orElseGet(() -> this.argument.close(argument.name())), argument -> argument.schematic().orElseGet(() -> this.optionalArgument.close(argument.name())));
    }
}
