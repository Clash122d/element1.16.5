// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.handlers;

import org.bukkit.plugin.Plugin;
import dev.norska.uar.hooks.UARPlaceholderAPI;
import org.bukkit.Bukkit;
import dev.norska.uar.UltimateAutoRestart;

public class HooksHandler
{
    private Boolean placeholderAPIAvailable;
    private int hookCount;
    
    public HooksHandler() {
        this.placeholderAPIAvailable = false;
    }
    
    public void checkForHooks(final UltimateAutoRestart main) {
        this.hookCount = 0;
        main.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("HOOK_START", main.prefix);
        Bukkit.getScheduler().scheduleSyncDelayedTask((Plugin)main, () -> {
            if (Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null && Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                this.placeholderAPIAvailable = true;
                final UARPlaceholderAPI papiExpansion = new UARPlaceholderAPI(main2);
                papiExpansion.register();
                ++this.hookCount;
                main2.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("HOOK_SUCCESS", main2.prefix, "PlaceholderAPI");
            }
            if (this.hookCount != 0) {
                main2.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("HOOK_END_SUCCESS", main2.prefix, Integer.toString(this.hookCount));
            }
            else {
                main2.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("HOOK_END_FAIL", main2.prefix);
            }
        }, 60L);
    }
    
    public Boolean getPlaceholderAPIAvailable() {
        return this.placeholderAPIAvailable;
    }
}
