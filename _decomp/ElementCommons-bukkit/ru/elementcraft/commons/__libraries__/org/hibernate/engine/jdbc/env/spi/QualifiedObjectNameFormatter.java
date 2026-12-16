// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.env.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedName;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedTableName;

public interface QualifiedObjectNameFormatter
{
    String format(final QualifiedTableName p0, final Dialect p1);
    
    String format(final QualifiedSequenceName p0, final Dialect p1);
    
    String format(final QualifiedName p0, final Dialect p1);
}
