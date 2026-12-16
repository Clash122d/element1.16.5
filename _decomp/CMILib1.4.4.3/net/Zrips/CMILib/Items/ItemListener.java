// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import net.Zrips.CMILib.Entities.MobHeadInfo;
import java.util.List;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Entities.CMIEntityType;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.CMILibConfig;
import net.Zrips.CMILib.NBT.CMINBT;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.Listener;

public class ItemListener implements Listener
{
    @EventHandler(priority = EventPriority.LOWEST)
    public void onPlayerPickupItemEvent(final PlayerPickupItemEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player player = event.getPlayer();
        final ItemStack item = event.getItem().getItemStack();
        final CMIMaterial type = CMIMaterial.get(item.getType());
        if (!type.isMonsterHead() && !type.isPlayerHead()) {
            return;
        }
        final CMINBT nbt = new CMINBT(item);
        final String playerName = nbt.getString("SkullOwner.Name");
        if (playerName != null) {
            final ItemMeta meta = item.getItemMeta();
            if (CMILibConfig.playerNameForItemStack && !playerName.contains(" ") && !playerName.contains("-")) {
                meta.setDisplayName(LC.info_playerHeadName.get("[playerName]", playerName));
            }
            item.setItemMeta(meta);
        }
        else {
            final List<String> textures = nbt.getList("SkullOwner.Properties.textures");
            if (textures != null) {
                final String texture = textures.get(0).split("Value:\"", 2)[1].split("\"", 2)[0];
                final CMIEntityType entityType = CMIEntityType.getByTexture(texture);
                if (entityType != null) {
                    final MobHeadInfo headinfo = entityType.getHeadInfo(texture);
                    if (headinfo != null && headinfo.getCustomName() != null) {
                        final ItemMeta meta2 = item.getItemMeta();
                        meta2.setDisplayName(LC.info_mobHeadName.get("[mobName]", headinfo.getCustomName()));
                        item.setItemMeta(meta2);
                    }
                    else {
                        final ItemMeta meta2 = item.getItemMeta();
                        meta2.setDisplayName(LC.info_mobHeadName.get("[mobName]", entityType.getTranslatedName()));
                        item.setItemMeta(meta2);
                    }
                }
            }
        }
    }
}
