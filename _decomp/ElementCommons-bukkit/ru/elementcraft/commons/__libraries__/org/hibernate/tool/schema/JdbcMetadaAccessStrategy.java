// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.Map;
import java.util.Locale;

public enum JdbcMetadaAccessStrategy
{
    INDIVIDUALLY, 
    GROUPED;
    
    @Override
    public String toString() {
        return super.toString().toLowerCase(Locale.ROOT);
    }
    
    public static JdbcMetadaAccessStrategy interpretSetting(final Map options) {
        if (options == null) {
            return interpretHbm2ddlSetting(null);
        }
        if (ConfigurationHelper.getBoolean("hibernate.synonyms", options)) {
            return JdbcMetadaAccessStrategy.INDIVIDUALLY;
        }
        return interpretHbm2ddlSetting(options.get("hibernate.hbm2ddl.jdbc_metadata_extraction_strategy"));
    }
    
    public static JdbcMetadaAccessStrategy interpretHbm2ddlSetting(final Object value) {
        if (value == null) {
            return JdbcMetadaAccessStrategy.GROUPED;
        }
        final String name = value.toString().trim();
        if (name.isEmpty()) {
            return JdbcMetadaAccessStrategy.GROUPED;
        }
        for (final JdbcMetadaAccessStrategy strategy : values()) {
            if (strategy.toString().equalsIgnoreCase(name)) {
                return strategy;
            }
        }
        throw new IllegalArgumentException("Unrecognized 'hibernate.hbm2ddl.jdbc_metadata_extraction_strategy' value: '" + value);
    }
}
