// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TypeDefinitionRegistry;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.config.spi.ConfigurationService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.ObjectNameNormalizer;

public interface MetadataBuildingContext
{
    BootstrapContext getBootstrapContext();
    
    MetadataBuildingOptions getBuildingOptions();
    
    MappingDefaults getMappingDefaults();
    
    InFlightMetadataCollector getMetadataCollector();
    
    ObjectNameNormalizer getObjectNameNormalizer();
    
    @Incubating
    default int getPreferredSqlTypeCodeForBoolean() {
        return ConfigurationHelper.getPreferredSqlTypeCodeForBoolean(this.getBootstrapContext().getServiceRegistry());
    }
    
    @Incubating
    default int getPreferredSqlTypeCodeForDuration() {
        return ConfigurationHelper.getPreferredSqlTypeCodeForDuration(this.getBootstrapContext().getServiceRegistry());
    }
    
    @Incubating
    default int getPreferredSqlTypeCodeForUuid() {
        return ConfigurationHelper.getPreferredSqlTypeCodeForUuid(this.getBootstrapContext().getServiceRegistry());
    }
    
    @Incubating
    default int getPreferredSqlTypeCodeForInstant() {
        return ConfigurationHelper.getPreferredSqlTypeCodeForInstant(this.getBootstrapContext().getServiceRegistry());
    }
    
    @Incubating
    default int getPreferredSqlTypeCodeForArray() {
        return ConfigurationHelper.getPreferredSqlTypeCodeForArray(this.getBootstrapContext().getServiceRegistry());
    }
    
    @Incubating
    default boolean isPreferJavaTimeJdbcTypesEnabled() {
        return isPreferJavaTimeJdbcTypesEnabled(this.getBootstrapContext().getServiceRegistry());
    }
    
    @Incubating
    default boolean isPreferNativeEnumTypesEnabled() {
        return isPreferNativeEnumTypesEnabled(this.getBootstrapContext().getServiceRegistry());
    }
    
    default boolean isPreferJavaTimeJdbcTypesEnabled(final ServiceRegistry serviceRegistry) {
        return isPreferJavaTimeJdbcTypesEnabled(serviceRegistry.requireService(ConfigurationService.class));
    }
    
    default boolean isPreferNativeEnumTypesEnabled(final ServiceRegistry serviceRegistry) {
        return isPreferNativeEnumTypesEnabled(serviceRegistry.requireService(ConfigurationService.class));
    }
    
    default boolean isPreferJavaTimeJdbcTypesEnabled(final ConfigurationService configurationService) {
        return ConfigurationHelper.getBoolean("hibernate.type.java_time_use_direct_jdbc", configurationService.getSettings(), false);
    }
    
    default boolean isPreferNativeEnumTypesEnabled(final ConfigurationService configurationService) {
        return ConfigurationHelper.getBoolean("hibernate.type.prefer_native_enum_types", configurationService.getSettings(), false);
    }
    
    TypeDefinitionRegistry getTypeDefinitionRegistry();
    
    String getCurrentContributorName();
}
