// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.api;

import net.diecode.killermoney.managers.ConfigManager;
import net.diecode.killermoney.configs.LangConfig;
import net.diecode.killermoney.configs.EntitiesConfig;
import net.diecode.killermoney.configs.DefaultConfig;

public class ConfigAPI
{
    public static DefaultConfig getDefaultConfig() {
        return DefaultConfig.getInstance();
    }
    
    public static EntitiesConfig getEntitiesConfig() {
        return EntitiesConfig.getInstance();
    }
    
    public static LangConfig getLangConfig() {
        return LangConfig.getInstance();
    }
    
    public static void reloadConfigs() {
        ConfigManager.reloadConfigs();
    }
}
