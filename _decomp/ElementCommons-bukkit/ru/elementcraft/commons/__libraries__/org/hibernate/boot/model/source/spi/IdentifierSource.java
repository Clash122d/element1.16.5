// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.IdentifierGeneratorDefinition;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.EntityIdentifierNature;

public interface IdentifierSource extends ToolingHintContextContainer
{
    EntityIdentifierNature getNature();
    
    IdentifierGeneratorDefinition getIdentifierGeneratorDescriptor();
}
