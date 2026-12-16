// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

public interface ImplicitPrimaryKeyJoinColumnNameSource extends ImplicitNameSource
{
    Identifier getReferencedTableName();
    
    Identifier getReferencedPrimaryKeyColumnName();
}
