// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SchemaManager
{
    void exportMappedObjects(final boolean p0);
    
    void dropMappedObjects(final boolean p0);
    
    void validateMappedObjects();
    
    void truncateMappedObjects();
}
