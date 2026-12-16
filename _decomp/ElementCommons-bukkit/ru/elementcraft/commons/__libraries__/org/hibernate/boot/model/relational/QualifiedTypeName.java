// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class QualifiedTypeName extends QualifiedNameImpl
{
    public QualifiedTypeName(final Identifier catalogName, final Identifier schemaName, final Identifier tableName) {
        super(catalogName, schemaName, tableName);
    }
    
    public QualifiedTypeName(final Namespace.Name schemaName, final Identifier tableName) {
        super(schemaName, tableName);
    }
    
    public Identifier getTypeName() {
        return this.getObjectName();
    }
    
    public QualifiedTypeName quote() {
        Identifier catalogName = this.getCatalogName();
        if (catalogName != null) {
            catalogName = new Identifier(catalogName.getText(), true);
        }
        Identifier schemaName = this.getSchemaName();
        if (schemaName != null) {
            schemaName = new Identifier(schemaName.getText(), true);
        }
        Identifier tableName = this.getTypeName();
        if (tableName != null) {
            tableName = new Identifier(tableName.getText(), true);
        }
        return new QualifiedTypeName(catalogName, schemaName, tableName);
    }
}
