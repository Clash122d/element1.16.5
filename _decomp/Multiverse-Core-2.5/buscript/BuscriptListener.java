// 
// Decompiled by Procyon v0.6.0
// 

package buscript;

import org.bukkit.event.EventHandler;
import org.bukkit.event.server.PluginDisableEvent;
import org.bukkit.event.Listener;

public class BuscriptListener implements Listener
{
    private Buscript buscript;
    
    public BuscriptListener(final Buscript buscript) {
        this.buscript = buscript;
    }
    
    @EventHandler
    public void pluginDisable(final PluginDisableEvent event) {
        if (event.getPlugin().equals(this.buscript.getPlugin())) {
            this.buscript.runTasks = false;
            this.buscript.saveData();
        }
    }
}
