// 
// Decompiled by Procyon v0.6.0
// 

package buscript;

import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginEnableEvent;
import org.bukkit.event.Listener;

public class VaultListener implements Listener
{
    private Buscript buscript;
    
    public VaultListener(final Buscript buscript) {
        this.buscript = buscript;
    }
    
    @EventHandler
    public void pluginEnable(final PluginEnableEvent event) {
        if (event.getPlugin().getName().equals("Vault")) {
            this.buscript.setupVault();
        }
    }
    
    @EventHandler
    public void pluginDisable(final PluginDisableEvent event) {
        if (event.getPlugin().getName().equals("Vault")) {
            this.buscript.disableVault();
        }
    }
}
