// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.gui.inventory.buttons;

import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemFlag;
import me.realized.duels.util.compat.CompatUtil;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import me.realized.duels.util.StringUtil;
import java.util.List;
import me.realized.duels.util.inventory.ItemBuilder;
import me.realized.duels.util.compat.Items;
import org.bukkit.entity.Player;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.gui.BaseButton;

public class EffectsButton extends BaseButton
{
    public EffectsButton(final DuelsPlugin plugin, final Player player) {
        super(plugin, ItemBuilder.of(Items.WATER_BREATHING_POTION.clone()).name(plugin.getLang().getMessage("GUI.inventory-view.buttons.effects.name")).lore((List<String>)player.getActivePotionEffects().stream().map(effect -> plugin.getLang().getMessage("GUI.inventory-view.buttons.effects.lore-format", "type", StringUtil.capitalize(effect.getType().getName().replace("_", " ").toLowerCase()), "amplifier", StringUtil.toRoman(effect.getAmplifier() + 1), "duration", effect.getDuration() / 20)).collect((Collector<? super Object, ?, List<Object>>)Collectors.toList())).build());
        this.editMeta(meta -> {
            if (CompatUtil.hasItemFlag()) {
                meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_POTION_EFFECTS });
            }
        });
    }
}
