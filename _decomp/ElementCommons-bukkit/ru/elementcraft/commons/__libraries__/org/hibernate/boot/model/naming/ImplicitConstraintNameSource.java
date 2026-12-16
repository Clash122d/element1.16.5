// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import java.util.List;

public interface ImplicitConstraintNameSource extends ImplicitNameSource
{
    Identifier getTableName();
    
    List<Identifier> getColumnNames();
    
    Identifier getUserProvidedIdentifier();
}
