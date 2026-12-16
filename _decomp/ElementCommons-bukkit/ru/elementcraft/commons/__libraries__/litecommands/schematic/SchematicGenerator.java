// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.schematic;

import java.util.List;

public interface SchematicGenerator
{
    Schematic generateSchematic(final SchematicContext<?> p0, final SchematicFormat p1);
    
    List<String> generate(final SchematicContext<?> p0, final SchematicFormat p1);
    
    default SchematicGenerator simple() {
        return new SimpleSchematicGenerator();
    }
}
