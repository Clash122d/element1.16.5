// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class QualifiedNameImpl extends QualifiedNameParser.NameParts implements QualifiedName
{
    public QualifiedNameImpl(final Namespace.Name schemaName, final Identifier objectName) {
        this(schemaName.getCatalog(), schemaName.getSchema(), objectName);
    }
    
    public QualifiedNameImpl(final Identifier catalogName, final Identifier schemaName, final Identifier objectName) {
        super(catalogName, schemaName, objectName);
    }
}
