// 
// Decompiled by Procyon v0.6.0
// 

package splug.experiencebottles.listeners;

import org.bukkit.event.EventHandler;
import org.bukkit.inventory.ItemStack;
import splug.slib.utils.items.PDCUtils;
import org.bukkit.persistence.PersistentDataType;
import splug.experiencebottles.general.ExperienceBottle;
import org.bukkit.Material;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import splug.experiencebottles.ExperienceBottles;
import splug.slib.listeners.AbstractListener;

public class PlayerInteractListener extends AbstractListener<ExperienceBottles>
{
    public PlayerInteractListener(final ExperienceBottles plugin) {
        super(plugin);
    }
    
    @EventHandler
    private void on(final PlayerInteractEvent event) {
        if (event.getAction() == Action.LEFT_CLICK_AIR || event.getAction() == Action.LEFT_CLICK_BLOCK) {
            return;
        }
        final ItemStack item = event.getItem();
        if (item == null || !item.getType().equals((Object)Material.EXPERIENCE_BOTTLE) || item.getItemMeta().getPersistentDataContainer().isEmpty()) {
            return;
        }
        final String key = PDCUtils.getData(item, ExperienceBottle.getNKey(), (org.bukkit.persistence.PersistentDataType<?, String>)PersistentDataType.STRING);
        final ExperienceBottle expBottle = this.getPlugin().getManager().getByKey(key);
        if (expBottle == null) {
            return;
        }
        event.setCancelled(true);
        expBottle.use(event.getPlayer());
        item.setAmount(item.getAmount() - 1);
    }
}
