// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Database;

public abstract class ObjectNameNormalizer
{
    private Database database;
    
    public Identifier normalizeIdentifierQuoting(final String identifierText) {
        return this.database().toIdentifier(identifierText);
    }
    
    public Database database() {
        if (this.database == null) {
            this.database = this.getBuildingContext().getMetadataCollector().getDatabase();
        }
        return this.database;
    }
    
    public Identifier normalizeIdentifierQuoting(final Identifier identifier) {
        return this.database().getJdbcEnvironment().getIdentifierHelper().normalizeQuoting(identifier);
    }
    
    public String normalizeIdentifierQuotingAsString(final String identifierText) {
        final Identifier identifier = this.normalizeIdentifierQuoting(identifierText);
        return (identifier == null) ? null : identifier.render(this.database().getDialect());
    }
    
    public String toDatabaseIdentifierText(final String identifierText) {
        return this.database().getDialect().quote(this.normalizeIdentifierQuotingAsString(identifierText));
    }
    
    public Identifier determineLogicalName(final String explicitName, final NamingStrategyHelper namingStrategyHelper) {
        Identifier logicalName;
        if (StringHelper.isEmpty(explicitName)) {
            logicalName = namingStrategyHelper.determineImplicitName(this.getBuildingContext());
        }
        else {
            logicalName = namingStrategyHelper.handleExplicitName(explicitName, this.getBuildingContext());
        }
        logicalName = this.getBuildingContext().getMetadataCollector().getDatabase().getJdbcEnvironment().getIdentifierHelper().normalizeQuoting(logicalName);
        return logicalName;
    }
    
    public String applyGlobalQuoting(final String text) {
        return this.database().getJdbcEnvironment().getIdentifierHelper().applyGlobalQuoting(text).render(this.database().getDialect());
    }
    
    protected abstract MetadataBuildingContext getBuildingContext();
}
