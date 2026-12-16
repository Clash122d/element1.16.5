// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ordering.ast;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;

public interface DomainPath extends OrderingExpression, SequencePart
{
    NavigablePath getNavigablePath();
    
    DomainPath getLhs();
    
    ModelPart getReferenceModelPart();
    
    default PluralAttributeMapping getPluralAttribute() {
        return this.getLhs().getPluralAttribute();
    }
    
    default String toDescriptiveText() {
        return "domain path (" + this.getNavigablePath().getFullPath();
    }
}
