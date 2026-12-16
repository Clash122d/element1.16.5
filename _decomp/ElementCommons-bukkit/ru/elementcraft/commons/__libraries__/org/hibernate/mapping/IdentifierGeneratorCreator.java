// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.CustomIdGeneratorCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
@FunctionalInterface
public interface IdentifierGeneratorCreator
{
    Generator createGenerator(final CustomIdGeneratorCreationContext p0);
}
