// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.listener;

import java.util.List;
import net.william278.husksync.user.OnlineUser;
import net.william278.husksync.data.Data;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import net.william278.husksync.data.BukkitData;
import net.william278.husksync.user.BukkitUser;
import org.bukkit.event.entity.PlayerDeathEvent;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.BukkitHuskSync;

public class PaperEventListener extends BukkitEventListener
{
    public PaperEventListener(@NotNull final BukkitHuskSync plugin) {
        super(plugin);
    }
    
    @Override
    public void handlePlayerDeath(@NotNull final PlayerDeathEvent event) {
        final OnlineUser user = BukkitUser.adapt(event.getEntity(), this.plugin);
        if (this.cancelPlayerEvent(user.getUuid())) {
            event.getDrops().clear();
            event.getItemsToKeep().clear();
            return;
        }
        if (!this.plugin.getSettings().doSaveOnDeath()) {
            return;
        }
        final int maxInventorySize = 41;
        final List<ItemStack> itemsToSave = switch (this.plugin.getSettings().getDeathItemsMode()) {
            default -> throw new IncompatibleClassChangeError();
            case DROPS -> event.getDrops();
            case ITEMS_TO_KEEP -> event.getItemsToKeep();
        };
        if (itemsToSave.size() > 41) {
            itemsToSave.subList(41, itemsToSave.size()).clear();
        }
        super.saveOnPlayerDeath(user, BukkitData.Items.ItemArray.adapt(itemsToSave));
    }
}
