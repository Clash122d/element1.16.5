// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.settings.buttons;

import me.realized.duels.setting.Settings;
import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.BaseButton;

public class RequestSendButton extends BaseButton
{
    public RequestSendButton(final DuelsPlugin plugin) {
        super(plugin, ItemBuilder.of(Items.GREEN_PANE.clone()).name(plugin.getLang().getMessage("GUI.settings.buttons.send.name")).build());
    }
    
    @Override
    public void onClick(final Player player) {
        final Settings settings = this.settingManager.getSafely(player);
        if (settings.getTarget() == null) {
            settings.reset();
            player.closeInventory();
            return;
        }
        final Player target = Bukkit.getPlayer(settings.getTarget());
        if (target == null) {
            settings.reset();
            player.closeInventory();
            this.lang.sendMessage((CommandSender)player, "ERROR.player.no-longer-online", new Object[0]);
            return;
        }
        if (!settings.isOwnInventory() && settings.getKit() == null) {
            player.closeInventory();
            this.lang.sendMessage((CommandSender)player, "ERROR.duel.mode-unselected", new Object[0]);
            return;
        }
        player.closeInventory();
        this.requestManager.send(player, target, settings);
    }
}
