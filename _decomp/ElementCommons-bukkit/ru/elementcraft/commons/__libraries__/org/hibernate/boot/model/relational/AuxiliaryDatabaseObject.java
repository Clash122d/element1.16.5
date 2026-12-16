// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.Serializable;

public interface AuxiliaryDatabaseObject extends Exportable, Serializable
{
    boolean appliesToDialect(final Dialect p0);
    
    boolean beforeTablesOnCreation();
    
    String[] sqlCreateStrings(final SqlStringGenerationContext p0);
    
    String[] sqlDropStrings(final SqlStringGenerationContext p0);
    
    public interface Expandable
    {
        void addDialectScope(final String p0);
    }
}
