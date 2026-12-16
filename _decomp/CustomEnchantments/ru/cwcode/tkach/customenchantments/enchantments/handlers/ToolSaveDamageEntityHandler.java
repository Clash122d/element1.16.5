// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments.handlers;

import org.bukkit.event.Event;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Entity;
import net.kyori.adventure.audience.Audience;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.EventPriority;
import ru.cwcode.tkach.customenchantments.config.Messages;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class ToolSaveDamageEntityHandler extends EventHandler<EntityDamageByEntityEvent>
{
    private static Messages messages;
    
    public ToolSaveDamageEntityHandler() {
        super(EntityDamageByEntityEvent.class, EventPriority.HIGHEST);
        this.filterScope("entity_damage_by_entity_event_damager_main_hand");
    }
    
    @Override
    public void handleEvent(final EntityDamageByEntityEvent event, final int level, final ItemStack tool, final String itemScope, final ItemExtractor.Result items) {
        if (event.isCancelled()) {
            return;
        }
        final Entity damager = event.getDamager();
        if (damager instanceof final Player player) {
            final ItemMeta itemMeta = tool.getItemMeta();
            if (itemMeta instanceof final Damageable damageable) {
                if (damageable.getDamage() + 10 > tool.getType().getMaxDurability()) {
                    event.setCancelled(true);
                    ToolSaveDamageEntityHandler.messages.toolSaveNotify.send((Audience)event.getDamager());
                }
            }
        }
    }
}
