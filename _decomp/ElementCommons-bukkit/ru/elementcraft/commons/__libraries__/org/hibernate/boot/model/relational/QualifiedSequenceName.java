// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class QualifiedSequenceName extends QualifiedNameImpl
{
    public QualifiedSequenceName(final Identifier catalogName, final Identifier schemaName, final Identifier sequenceName) {
        super(catalogName, schemaName, sequenceName);
    }
    
    public QualifiedSequenceName(final Namespace.Name schemaName, final Identifier sequenceName) {
        super(schemaName, sequenceName);
    }
    
    public Identifier getSequenceName() {
        return this.getObjectName();
    }
}
