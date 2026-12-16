// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.entity.Player;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Sound;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.locale.messageDirection.MessageDirection;
import ru.cwcode.tkach.locale.messageDirection.ActionBarDirection;
import org.bukkit.persistence.PersistentDataHolder;
import ru.cwcode.cwutils.persistent.PersistentHelper;
import ru.cwcode.tkach.customenchantments.Tags;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.block.Action;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.customenchantments.config.Messages;
import org.bukkit.event.player.PlayerInteractEvent;

public class DrillToggleHandler extends EventHandler<PlayerInteractEvent>
{
    private static Messages messages;
    
    public DrillToggleHandler() {
        super(PlayerInteractEvent.class);
        this.filterScope("player_interact_event_interacted_with");
    }
    
    @Override
    public void handleEvent(final PlayerInteractEvent event, final int level, final ItemStack __, final String itemScope, final ItemExtractor.Result items) {
        if ((event.getAction() != Action.RIGHT_CLICK_AIR && event.getAction() != Action.RIGHT_CLICK_BLOCK) || event.getHand() != EquipmentSlot.HAND || !event.getPlayer().isSneaking()) {
            return;
        }
        final ItemStack offHand = event.getPlayer().getInventory().getItem(EquipmentSlot.OFF_HAND);
        if (offHand != null && offHand.getType().isEdible()) {
            return;
        }
        final ItemStack tool = event.getItem();
        if (tool == null) {
            return;
        }
        final ItemMeta meta = tool.getItemMeta();
        if (meta == null) {
            return;
        }
        final int disabled = PersistentHelper.get((PersistentDataHolder)meta, Tags.DRILL_DISABLED, 0);
        final boolean wasDisabled = disabled == 1;
        PersistentHelper.set((PersistentDataHolder)meta, Tags.DRILL_DISABLED, (int)(wasDisabled ? 0 : 1));
        final Player player = event.getPlayer();
        (wasDisabled ? DrillToggleHandler.messages.drillEnabled : DrillToggleHandler.messages.drillDisabled).send((MessageDirection)ActionBarDirection.INSTANCE, (Audience)player);
        player.playSound(net.kyori.adventure.sound.Sound.sound(Sound.BLOCK_LEVER_CLICK.key(), net.kyori.adventure.sound.Sound.Source.PLAYER, 1.0f, 1.0f));
        tool.setItemMeta(meta);
    }
}
