// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.config.ConfigurationHelper;
import java.util.Map;

public enum JpaMetaModelPopulationSetting
{
    ENABLED, 
    DISABLED, 
    IGNORE_UNSUPPORTED;
    
    public static JpaMetaModelPopulationSetting parse(final String setting) {
        if ("enabled".equalsIgnoreCase(setting)) {
            return JpaMetaModelPopulationSetting.ENABLED;
        }
        if ("disabled".equalsIgnoreCase(setting)) {
            return JpaMetaModelPopulationSetting.DISABLED;
        }
        return JpaMetaModelPopulationSetting.IGNORE_UNSUPPORTED;
    }
    
    public static JpaMetaModelPopulationSetting determineJpaMetaModelPopulationSetting(final Map configurationValues) {
        final String setting = ConfigurationHelper.getString("hibernate.jpa.metamodel.population", configurationValues);
        return parse(setting);
    }
}
