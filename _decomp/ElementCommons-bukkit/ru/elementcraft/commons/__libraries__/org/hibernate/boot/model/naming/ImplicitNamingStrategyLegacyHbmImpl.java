// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;

public class ImplicitNamingStrategyLegacyHbmImpl extends ImplicitNamingStrategyJpaCompliantImpl
{
    public static final ImplicitNamingStrategyLegacyHbmImpl INSTANCE;
    
    @Override
    protected String transformEntityName(final EntityNaming entityNaming) {
        return StringHelper.unqualify(entityNaming.getEntityName());
    }
    
    @Override
    public Identifier determineBasicColumnName(final ImplicitBasicColumnNameSource source) {
        return source.isCollectionElement() ? this.toIdentifier("elt", source.getBuildingContext()) : super.determineBasicColumnName(source);
    }
    
    @Override
    public Identifier determineJoinColumnName(final ImplicitJoinColumnNameSource source) {
        if (source.getAttributePath() != null) {
            return this.toIdentifier(this.transformAttributePath(source.getAttributePath()), source.getBuildingContext());
        }
        return super.determineJoinColumnName(source);
    }
    
    @Override
    public Identifier determineJoinTableName(final ImplicitJoinTableNameSource source) {
        if (source.getAssociationOwningAttributePath() != null) {
            final String name = source.getOwningPhysicalTableName() + "_" + this.transformAttributePath(source.getAssociationOwningAttributePath());
            return this.toIdentifier(name, source.getBuildingContext());
        }
        return super.determineJoinTableName(source);
    }
    
    static {
        INSTANCE = new ImplicitNamingStrategyLegacyHbmImpl();
    }
}
