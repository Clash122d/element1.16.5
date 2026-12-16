// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.manager;

import org.bukkit.entity.minecart.CommandMinecart;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.manager.AbstractLocaleManager;

public class LocaleManager extends AbstractLocaleManager
{
    public LocaleManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
    }
    
    public String getCurrencyName(final int value) {
        if (value == 1 || value == -1) {
            return this.getLocaleMessage("currency-singular");
        }
        return this.getLocaleMessage("currency-plural");
    }
    
    @Override
    protected void handleMessage(final CommandSender sender, final String message) {
        if (!Bukkit.isPrimaryThread() && (sender instanceof BlockCommandSender || sender instanceof CommandMinecart)) {
            this.rosePlugin.getScheduler().runTask(() -> super.handleMessage(sender, message));
        }
        else {
            super.handleMessage(sender, message);
        }
    }
}
