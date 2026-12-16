// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.GenerationType;

@FunctionalInterface
public interface GeneratorDefinitionResolver
{
    IdentifierGeneratorDefinition resolveGeneratorDefinition(final GenerationType p0, final String p1);
}
