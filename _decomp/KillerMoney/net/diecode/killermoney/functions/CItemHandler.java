// 
// Decompiled by Procyon v0.6.0
// 

package net.diecode.killermoney.functions;

import net.diecode.killermoney.enums.KMPermission;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.diecode.killermoney.Utils;
import java.util.Random;
import net.diecode.killermoney.enums.RunMethod;
import net.diecode.killermoney.objects.CItem;
import java.util.ArrayList;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.LivingEntity;
import net.diecode.killermoney.objects.CItemProperties;
import org.bukkit.event.EventHandler;
import net.diecode.killermoney.events.KMCItemDropEvent;
import org.bukkit.event.Listener;

public class CItemHandler implements Listener
{
    @EventHandler
    public void onItemDrop(final KMCItemDropEvent e) {
        if (e.isCancelled()) {
            return;
        }
        e.getCItem().increaseLimitCounter(e.getKiller().getUniqueId(), e.getItemStack().getAmount());
        e.getLocation().getWorld().dropItemNaturally(e.getLocation(), e.getItemStack());
    }
    
    public static void process(final CItemProperties cItemProperties, final LivingEntity victim, final Player killer, final Location location) {
        final ArrayList<CItem> cItems = new ArrayList<CItem>();
        if (cItemProperties.getRunMethod() == RunMethod.ALL) {
            for (final CItem cItem : cItemProperties.getCItems()) {
                cItems.add(cItem);
            }
        }
        else {
            final CItem cItem2 = cItemProperties.getCItems().get(new Random().nextInt(cItemProperties.getCItems().size()));
            cItems.add(cItem2);
        }
        for (final CItem cItem : cItems) {
            if (cItem.chanceGen()) {
                if (cItem.getPermission() != null && !cItem.getPermission().isEmpty() && !killer.hasPermission(cItem.getPermission())) {
                    continue;
                }
                if (!hasItemLimitBypass(killer) && cItem.isReachedLimit(killer.getUniqueId())) {
                    continue;
                }
                final ItemStack item = cItem.getItemStack().clone();
                final int remaningLimit = cItem.getLimit() - cItem.getCurrentLimitValue(killer.getUniqueId());
                if (cItem.getMinAmount() > 0 && cItem.getMaxAmount() > 0) {
                    int amount = Utils.randomNumber(cItem.getMinAmount(), cItem.getMaxAmount());
                    if (cItem.getLimit() > 0 && amount > remaningLimit) {
                        amount = remaningLimit;
                    }
                    item.setAmount(amount);
                }
                Bukkit.getPluginManager().callEvent((Event)new KMCItemDropEvent(cItem, item, killer, victim, location));
            }
        }
    }
    
    public static boolean hasItemLimitBypass(final Player player) {
        return player.hasPermission(KMPermission.BYPASS_ITEM_LIMIT.get());
    }
}
