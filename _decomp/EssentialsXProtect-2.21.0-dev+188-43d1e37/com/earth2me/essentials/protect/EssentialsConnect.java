// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.protect;

import com.earth2me.essentials.IConf;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.logging.Level;
import org.bukkit.plugin.Plugin;
import net.ess3.api.IEssentials;

class EssentialsConnect
{
    private final IEssentials ess;
    private final IProtect protect;
    
    EssentialsConnect(final Plugin essPlugin, final Plugin essProtect) {
        if (!essProtect.getDescription().getVersion().equals(essPlugin.getDescription().getVersion())) {
            essProtect.getLogger().log(Level.WARNING, AdventureUtil.miniToLegacy(I18n.tlLiteral("versionMismatchAll", new Object[0])));
        }
        this.ess = (IEssentials)essPlugin;
        this.protect = (IProtect)essProtect;
        final ProtectReloader pr = new ProtectReloader();
        pr.reloadConfig();
        this.ess.addReloadListener((IConf)pr);
    }
    
    IEssentials getEssentials() {
        return this.ess;
    }
    
    private class ProtectReloader implements IConf
    {
        public void reloadConfig() {
            for (final ProtectConfig protectConfig : ProtectConfig.values()) {
                if (protectConfig.isList()) {
                    EssentialsConnect.this.protect.getSettingsList().put(protectConfig, EssentialsConnect.this.ess.getSettings().getProtectList(protectConfig.getConfigName()));
                }
                else if (protectConfig.isString()) {
                    EssentialsConnect.this.protect.getSettingsString().put(protectConfig, EssentialsConnect.this.ess.getSettings().getProtectString(protectConfig.getConfigName()));
                }
                else {
                    EssentialsConnect.this.protect.getSettingsBoolean().put(protectConfig, EssentialsConnect.this.ess.getSettings().getProtectBoolean(protectConfig.getConfigName(), protectConfig.getDefaultValueBoolean()));
                }
            }
        }
    }
}
