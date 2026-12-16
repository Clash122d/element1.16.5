// 
// Decompiled by Procyon v0.6.0
// 

package main.java.me.dniym.listeners;

import org.apache.logging.log4j.LogManager;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import main.java.me.dniym.utils.NBTStuff;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.Material;
import org.bukkit.event.block.BlockFormEvent;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;
import main.java.me.dniym.utils.Scheduler;
import main.java.me.dniym.enums.Msg;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityToggleGlideEvent;
import org.bukkit.event.EventHandler;
import main.java.me.dniym.enums.Protections;
import org.bukkit.event.player.PlayerSwapHandItemsEvent;
import org.apache.logging.log4j.Logger;
import main.java.me.dniym.IllegalStack;
import org.bukkit.event.Listener;

public class ProtectionListener implements Listener
{
    IllegalStack plugin;
    private static final Logger LOGGER;
    
    public ProtectionListener(final IllegalStack illegalStack) {
        this.plugin = illegalStack;
    }
    
    @EventHandler
    public void onPlayerSwapHandItemsEvent(final PlayerSwapHandItemsEvent e) {
        if (!Protections.PreventItemSwapLagExploit.isEnabled()) {
            return;
        }
        if (!fListener.getInstance().getSwapDelay().containsKey(e.getPlayer())) {
            fListener.getInstance().getSwapDelay().put(e.getPlayer(), 0L);
        }
        if (System.currentTimeMillis() < fListener.getInstance().getSwapDelay().get(e.getPlayer())) {
            e.setCancelled(true);
        }
        else {
            fListener.getInstance().getSwapDelay().put(e.getPlayer(), System.currentTimeMillis() + 750L);
        }
    }
    
    @EventHandler
    public void onElytraFlight(final EntityToggleGlideEvent e) {
        if (Protections.PreventInfiniteElytraFlight.isEnabled() && e.isGliding() && e.getEntity() instanceof Player) {
            final Player p = (Player)e.getEntity();
            if (p.getLocation().getBlockY() >= 255) {
                fListener.getLog().append2(Msg.GlideActivateMaxBuild.getValue(p, ""));
                p.setGliding(false);
                e.setCancelled(true);
            }
            Scheduler.runTaskLater((Plugin)this.plugin, () -> {
                if (p.getLocation().getBlockY() > 255 && p.isGliding()) {
                    fListener.getLog().append2(Msg.GlideAboveMaxBuild.getValue(p, ""));
                    p.setGliding(false);
                }
            }, 3250L, (Entity)p);
        }
    }
    
    @EventHandler
    public void onBlockForm(final BlockFormEvent e) {
        if (!Protections.PreventCobbleGenerators.isEnabled()) {
            return;
        }
        if (e.getNewState().getType() == Material.COBBLESTONE) {
            e.setCancelled(true);
        }
    }
    
    @EventHandler
    public void onRepairAttempt(final PrepareAnvilEvent e) {
        if (Protections.BlockRepairsInstead.isEnabled()) {
            final ItemStack is = e.getResult();
            if (NBTStuff.hasNbtTag("IllegalStack", is, "NoRepair", Protections.BlockRepairsInstead)) {
                e.setResult(new ItemStack(Material.AIR, 1));
                e.getView().close();
                fListener.getLog().append2(Msg.PlayerRepairBlocked.getValue(e.getView().getPlayer().getName()));
                return;
            }
            if (is != null && is.hasItemMeta()) {
                final ItemMeta im = is.getItemMeta();
                if (Protections.RemoveItemsMatchingName.loreNameMatch(im)) {
                    e.setResult(new ItemStack(Material.AIR, 1));
                    e.getView().close();
                    fListener.getLog().append2(Msg.PlayerRepairBlocked.getValue(e.getView().getPlayer().getName()));
                }
            }
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("IllegalStack/" + ProtectionListener.class.getSimpleName());
    }
}
