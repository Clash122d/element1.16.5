// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;

public interface MappingDefaults
{
    public static final String DEFAULT_IDENTIFIER_COLUMN_NAME = "id";
    public static final String DEFAULT_TENANT_IDENTIFIER_COLUMN_NAME = "tenant_id";
    public static final String DEFAULT_DISCRIMINATOR_COLUMN_NAME = "class";
    public static final String DEFAULT_CASCADE_NAME = "none";
    public static final String DEFAULT_PROPERTY_ACCESS_NAME = "property";
    
    String getImplicitSchemaName();
    
    String getImplicitCatalogName();
    
    boolean shouldImplicitlyQuoteIdentifiers();
    
    String getImplicitIdColumnName();
    
    String getImplicitTenantIdColumnName();
    
    String getImplicitDiscriminatorColumnName();
    
    String getImplicitPackageName();
    
    boolean isAutoImportEnabled();
    
    String getImplicitCascadeStyleName();
    
    String getImplicitPropertyAccessorName();
    
    boolean areEntitiesImplicitlyLazy();
    
    boolean areCollectionsImplicitlyLazy();
    
    AccessType getImplicitCacheAccessType();
    
    CollectionClassification getImplicitListClassification();
}
