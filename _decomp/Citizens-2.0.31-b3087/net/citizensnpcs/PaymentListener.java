// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs;

import org.bukkit.event.EventHandler;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.OfflinePlayer;
import net.citizensnpcs.api.event.PlayerCreateNPCEvent;
import com.google.common.base.Preconditions;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.event.Listener;

public class PaymentListener implements Listener
{
    private final Economy provider;
    
    public PaymentListener(final Economy provider) {
        Preconditions.checkNotNull((Object)provider, (Object)"provider cannot be null");
        this.provider = provider;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onPlayerCreateNPC(final PlayerCreateNPCEvent event) {
        final boolean hasAccount = this.provider.hasAccount((OfflinePlayer)event.getCreator());
        if (!hasAccount || event.getCreator().hasPermission("citizens.npc.ignore-cost")) {
            return;
        }
        final double cost = Settings.Setting.NPC_COST.asDouble();
        final EconomyResponse response = this.provider.withdrawPlayer((OfflinePlayer)event.getCreator(), cost);
        if (!response.transactionSuccess()) {
            event.setCancelled(true);
            event.setCancelReason(response.errorMessage);
            return;
        }
        final String formattedCost = this.provider.format(cost);
        Messaging.sendTr((CommandSender)event.getCreator(), "citizens.economy.money-withdrawn", formattedCost);
    }
}
