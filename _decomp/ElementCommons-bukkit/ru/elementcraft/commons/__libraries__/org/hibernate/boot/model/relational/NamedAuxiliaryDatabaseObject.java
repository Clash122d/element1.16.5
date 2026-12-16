// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import java.util.Set;

public class NamedAuxiliaryDatabaseObject extends SimpleAuxiliaryDatabaseObject implements Exportable
{
    private final String name;
    
    public NamedAuxiliaryDatabaseObject(final String name, final Namespace namespace, final String[] createStrings, final String[] dropStrings, final Set<String> dialectScopes) {
        super(namespace, createStrings, dropStrings, dialectScopes);
        this.name = name;
    }
    
    public NamedAuxiliaryDatabaseObject(final String name, final Namespace namespace, final String[] createStrings, final String[] dropStrings, final Set<String> dialectScopes, final boolean beforeTables) {
        super(namespace, createStrings, dropStrings, dialectScopes, beforeTables);
        this.name = name;
    }
    
    public NamedAuxiliaryDatabaseObject(final String name, final Namespace namespace, final String createString, final String dropString, final Set<String> dialectScopes) {
        super(namespace, createString, dropString, dialectScopes);
        this.name = name;
    }
    
    public NamedAuxiliaryDatabaseObject(final String name, final Namespace namespace, final String createString, final String dropString, final Set<String> dialectScopes, final boolean beforeTables) {
        super(namespace, createString, dropString, dialectScopes, beforeTables);
        this.name = name;
    }
    
    @Override
    public String getExportIdentifier() {
        return new QualifiedNameImpl(Identifier.toIdentifier(this.getCatalogName()), Identifier.toIdentifier(this.getSchemaName()), Identifier.toIdentifier(this.name)).render();
    }
}
