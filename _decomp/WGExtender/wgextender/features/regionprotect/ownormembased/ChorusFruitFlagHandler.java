// 
// Decompiled by Procyon v0.6.0
// 

package wgextender.features.regionprotect.ownormembased;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import com.sk89q.worldguard.protection.flags.StateFlag;
import wgextender.features.flags.ChorusFruitUseFlag;
import wgextender.utils.WGRegionUtils;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.Listener;

public class ChorusFruitFlagHandler implements Listener
{
    @EventHandler(ignoreCancelled = true)
    public void onItemUse(final PlayerItemConsumeEvent event) {
        if (event.getItem().getType() == Material.CHORUS_FRUIT) {
            final Player player = event.getPlayer();
            if (!WGRegionUtils.canBypassProtection(event.getPlayer()) && !WGRegionUtils.isFlagAllows(player, player.getLocation(), ChorusFruitUseFlag.getInstance())) {
                player.sendMessage(String.valueOf(ChatColor.RED) + "\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0444\u0440\u0443\u043a\u0442 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446\u0438\u0438 \u0432 \u044d\u0442\u043e\u043c \u0440\u0435\u0433\u0438\u043e\u043d\u0435");
                event.setCancelled(true);
            }
        }
    }
}
