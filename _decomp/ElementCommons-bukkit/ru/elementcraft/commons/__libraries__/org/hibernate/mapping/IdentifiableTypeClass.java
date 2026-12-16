// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.List;

public interface IdentifiableTypeClass extends TableContainer
{
    IdentifiableTypeClass getSuperType();
    
    List<IdentifiableTypeClass> getSubTypes();
    
    List<Property> getDeclaredProperties();
    
    Table getImplicitTable();
    
    void applyProperty(final Property p0);
}
