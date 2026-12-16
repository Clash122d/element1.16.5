// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public interface QualifiedName
{
    Identifier getCatalogName();
    
    Identifier getSchemaName();
    
    Identifier getObjectName();
    
    String render();
}
