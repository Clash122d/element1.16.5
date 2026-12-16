// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import ru.elementcraft.commons.__libraries__.org.hibernate.generator.Generator;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGenerator;

@Deprecated(forRemoval = true)
public interface IdentifierAttribute extends Attribute
{
    boolean isVirtual();
    
    boolean isEmbedded();
    
    @Deprecated
    IdentifierGenerator getIdentifierGenerator();
    
    Generator getGenerator();
    
    boolean isIdentifierAssignedByInsert();
    
    boolean hasIdentifierMapper();
}
