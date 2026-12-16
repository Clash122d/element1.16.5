// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming;

public class ImplicitNamingStrategyLegacyJpaImpl extends ImplicitNamingStrategyJpaCompliantImpl
{
    public static final ImplicitNamingStrategyLegacyJpaImpl INSTANCE;
    
    @Override
    public Identifier determineCollectionTableName(final ImplicitCollectionTableNameSource source) {
        Identifier identifier = this.toIdentifier(source.getOwningPhysicalTableName().getText() + "_" + this.transformAttributePath(source.getOwningAttributePath()), source.getBuildingContext());
        if (source.getOwningPhysicalTableName().isQuoted()) {
            identifier = Identifier.quote(identifier);
        }
        return identifier;
    }
    
    @Override
    public Identifier determineJoinTableName(final ImplicitJoinTableNameSource source) {
        final String ownerPortion = source.getOwningPhysicalTableName();
        String ownedPortion;
        if (source.getNonOwningPhysicalTableName() != null) {
            ownedPortion = source.getNonOwningPhysicalTableName();
        }
        else {
            ownedPortion = this.transformAttributePath(source.getAssociationOwningAttributePath());
        }
        return this.toIdentifier(ownerPortion + "_" + ownedPortion, source.getBuildingContext());
    }
    
    @Override
    public Identifier determineJoinColumnName(final ImplicitJoinColumnNameSource source) {
        String name;
        if (source.getNature() == ImplicitJoinColumnNameSource.Nature.ELEMENT_COLLECTION || source.getAttributePath() == null) {
            name = source.getReferencedTableName().getText() + "_" + source.getReferencedColumnName().getText();
        }
        else {
            name = this.transformAttributePath(source.getAttributePath()) + "_" + source.getReferencedColumnName().getText();
        }
        return this.toIdentifier(name, source.getBuildingContext());
    }
    
    static {
        INSTANCE = new ImplicitNamingStrategyLegacyJpaImpl();
    }
}
