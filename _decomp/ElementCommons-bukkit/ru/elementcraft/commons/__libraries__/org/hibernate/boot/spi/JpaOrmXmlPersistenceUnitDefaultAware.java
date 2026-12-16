// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

public interface JpaOrmXmlPersistenceUnitDefaultAware
{
    void apply(final JpaOrmXmlPersistenceUnitDefaults p0);
    
    public interface JpaOrmXmlPersistenceUnitDefaults
    {
        String getDefaultSchemaName();
        
        String getDefaultCatalogName();
        
        boolean shouldImplicitlyQuoteIdentifiers();
    }
}
