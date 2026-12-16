// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.commands;

import net.axay.antidisconnectspam.main.Manager;

public class ConfigCommand
{
    public static void save() {
        Manager.getPlugin().getPluginConfigManager().saveAllConfigs();
        Manager.getPlugin().getPluginConfigManager().loadAllConfigsAndSettingsInv();
    }
    
    public static void reload() {
        Manager.getPlugin().getPluginConfigManager().loadAllConfigsAndSettingsInv();
    }
}
