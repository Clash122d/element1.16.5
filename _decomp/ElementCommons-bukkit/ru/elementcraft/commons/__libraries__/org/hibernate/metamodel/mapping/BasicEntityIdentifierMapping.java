// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.SingleAttributeIdentifierMapping;

public interface BasicEntityIdentifierMapping extends SingleAttributeIdentifierMapping, BasicValuedModelPart
{
    default int getFetchableKey() {
        return -1;
    }
    
    boolean isNullable();
    
    boolean isInsertable();
}
