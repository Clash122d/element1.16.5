// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;

public class SimpleAuxiliaryDatabaseObject extends AbstractAuxiliaryDatabaseObject
{
    private static final String CATALOG_NAME_PLACEHOLDER = "${catalog}";
    private static final String SCHEMA_NAME_PLACEHOLDER = "${schema}";
    private final String catalogName;
    private final String schemaName;
    private final String[] createStrings;
    private final String[] dropStrings;
    
    private static String extractName(final Identifier identifier) {
        return (identifier == null) ? null : identifier.getText();
    }
    
    public SimpleAuxiliaryDatabaseObject(final Namespace namespace, final String createString, final String dropString, final Set<String> dialectScopes, final boolean beforeTables) {
        this(namespace, new String[] { createString }, new String[] { dropString }, dialectScopes, beforeTables);
    }
    
    public SimpleAuxiliaryDatabaseObject(final Namespace namespace, final String[] createStrings, final String[] dropStrings, final Set<String> dialectScopes, final boolean beforeTables) {
        this(dialectScopes, extractName(namespace.getPhysicalName().getCatalog()), extractName(namespace.getPhysicalName().getSchema()), createStrings, dropStrings, beforeTables);
    }
    
    public SimpleAuxiliaryDatabaseObject(final Namespace namespace, final String createString, final String dropString, final Set<String> dialectScopes) {
        this(namespace, new String[] { createString }, new String[] { dropString }, dialectScopes);
    }
    
    public SimpleAuxiliaryDatabaseObject(final Namespace namespace, final String[] createStrings, final String[] dropStrings, final Set<String> dialectScopes) {
        this(dialectScopes, extractName(namespace.getPhysicalName().getCatalog()), extractName(namespace.getPhysicalName().getSchema()), createStrings, dropStrings);
    }
    
    public SimpleAuxiliaryDatabaseObject(final Set<String> dialectScopes, final String catalogName, final String schemaName, final String[] createStrings, final String[] dropStrings, final boolean beforeTables) {
        super(beforeTables, dialectScopes);
        this.catalogName = catalogName;
        this.schemaName = schemaName;
        this.createStrings = createStrings;
        this.dropStrings = dropStrings;
    }
    
    public SimpleAuxiliaryDatabaseObject(final Set<String> dialectScopes, final String catalogName, final String schemaName, final String[] createStrings, final String[] dropStrings) {
        super(dialectScopes);
        this.catalogName = catalogName;
        this.schemaName = schemaName;
        this.createStrings = createStrings;
        this.dropStrings = dropStrings;
    }
    
    @Override
    public String[] sqlCreateStrings(final SqlStringGenerationContext context) {
        final String[] copy = new String[this.createStrings.length];
        for (int i = 0, max = this.createStrings.length; i < max; ++i) {
            copy[i] = this.injectCatalogAndSchema(this.createStrings[i], context);
        }
        return copy;
    }
    
    @Override
    public String[] sqlDropStrings(final SqlStringGenerationContext context) {
        final String[] copy = new String[this.dropStrings.length];
        for (int i = 0, max = this.dropStrings.length; i < max; ++i) {
            copy[i] = this.injectCatalogAndSchema(this.dropStrings[i], context);
        }
        return copy;
    }
    
    protected String getCatalogName() {
        return this.catalogName;
    }
    
    protected String getSchemaName() {
        return this.schemaName;
    }
    
    private String injectCatalogAndSchema(final String ddlString, final SqlStringGenerationContext context) {
        final Identifier defaultedCatalogName = context.catalogWithDefault((this.catalogName == null) ? null : context.toIdentifier(this.catalogName));
        final Identifier defaultedSchemaName = context.schemaWithDefault((this.schemaName == null) ? null : context.toIdentifier(this.schemaName));
        String rtn = StringHelper.replace(ddlString, "${catalog}", (defaultedCatalogName == null) ? "" : defaultedCatalogName.getText());
        rtn = StringHelper.replace(rtn, "${schema}", (defaultedSchemaName == null) ? "" : defaultedSchemaName.getText());
        return rtn;
    }
}
