// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.internal.script;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceRegistryImplementor;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi.SqlScriptCommandExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.StandardServiceInitiator;

public class SqlScriptExtractorInitiator implements StandardServiceInitiator<SqlScriptCommandExtractor>
{
    public static final SqlScriptExtractorInitiator INSTANCE;
    
    @Override
    public Class<SqlScriptCommandExtractor> getServiceInitiated() {
        return SqlScriptCommandExtractor.class;
    }
    
    @Override
    public SqlScriptCommandExtractor initiateService(final Map<String, Object> configurationValues, final ServiceRegistryImplementor registry) {
        final Object explicitSettingValue = configurationValues.get("hibernate.hbm2ddl.import_files_sql_extractor");
        if (explicitSettingValue == null) {
            return SingleLineSqlScriptExtractor.INSTANCE;
        }
        if (explicitSettingValue instanceof SqlScriptCommandExtractor) {
            return (SqlScriptCommandExtractor)explicitSettingValue;
        }
        final String explicitSettingName = explicitSettingValue.toString().trim();
        if (explicitSettingName.isEmpty() || "single-line".equals(explicitSettingName)) {
            return SingleLineSqlScriptExtractor.INSTANCE;
        }
        if ("multi-line".equals(explicitSettingName)) {
            return MultiLineSqlScriptExtractor.INSTANCE;
        }
        final ClassLoaderService classLoaderService = registry.requireService(ClassLoaderService.class);
        return this.instantiateExplicitCommandExtractor(explicitSettingName, classLoaderService);
    }
    
    private SqlScriptCommandExtractor instantiateExplicitCommandExtractor(final String extractorClassName, final ClassLoaderService classLoaderService) {
        try {
            return classLoaderService.classForName(extractorClassName).newInstance();
        }
        catch (final Exception e) {
            throw new HibernateException("Could not instantiate import sql command extractor [" + extractorClassName, (Throwable)e);
        }
    }
    
    static {
        INSTANCE = new SqlScriptExtractorInitiator();
    }
}
