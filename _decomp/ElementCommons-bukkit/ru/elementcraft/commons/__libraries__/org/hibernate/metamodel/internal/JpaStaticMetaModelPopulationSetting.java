// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.Map;

public enum JpaStaticMetaModelPopulationSetting
{
    ENABLED, 
    DISABLED, 
    SKIP_UNSUPPORTED;
    
    public static JpaStaticMetaModelPopulationSetting parse(final String setting) {
        if ("enabled".equalsIgnoreCase(setting)) {
            return JpaStaticMetaModelPopulationSetting.ENABLED;
        }
        if ("disabled".equalsIgnoreCase(setting)) {
            return JpaStaticMetaModelPopulationSetting.DISABLED;
        }
        return JpaStaticMetaModelPopulationSetting.SKIP_UNSUPPORTED;
    }
    
    public static JpaStaticMetaModelPopulationSetting determineJpaStaticMetaModelPopulationSetting(final Map configurationValues) {
        return parse(determineSetting(configurationValues));
    }
    
    private static String determineSetting(final Map configurationValues) {
        return ConfigurationHelper.getString("hibernate.jpa.static_metamodel.population", configurationValues);
    }
}
