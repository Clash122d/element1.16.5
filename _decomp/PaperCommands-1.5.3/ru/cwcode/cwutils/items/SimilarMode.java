// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import java.util.List;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.ItemStack;

public enum SimilarMode permits SimilarMode$1, SimilarMode$2, SimilarMode$3, SimilarMode$4
{
    MATERIAL {
        @Override
        public boolean compare(final ItemStack item1, final ItemStack item2) {
            return super.compare(item1, item2) && item1.getType() == item2.getType();
        }
    }, 
    DURABILITY {
        @Override
        public boolean compare(final ItemStack item1, final ItemStack item2) {
            if (super.compare(item1, item2)) {
                final boolean item1Damageable = item1.getItemMeta() instanceof Damageable;
                final boolean item2Damageable = item2.getItemMeta() instanceof Damageable;
                return (!item1Damageable && !item2Damageable) || (item1Damageable && item2Damageable && ((Damageable)item1).getDamage() == ((Damageable)item2).getDamage());
            }
            return false;
        }
    }, 
    DISPLAYNAME {
        @Override
        public boolean compare(final ItemStack item1, final ItemStack item2) {
            if (!super.compare(item1, item2)) {
                return false;
            }
            final Component item1DisplayName = item1.getItemMeta().displayName();
            final Component item2DisplayName = item2.getItemMeta().displayName();
            if (item1DisplayName == null && item2DisplayName == null) {
                return true;
            }
            if (item1DisplayName == null || item2DisplayName == null) {
                return false;
            }
            final String item1DisplayNameText = LegacyComponentSerializer.legacySection().serialize(item1DisplayName);
            final String item2DisplayNameText = LegacyComponentSerializer.legacySection().serialize(item2DisplayName);
            return item1DisplayNameText.equals(item2DisplayNameText);
        }
    }, 
    LORE {
        @Override
        public boolean compare(final ItemStack item1, final ItemStack item2) {
            if (!super.compare(item1, item2)) {
                return false;
            }
            final List<Component> item1Lore = item1.getItemMeta().lore();
            final List<Component> item2Lore = item2.getItemMeta().lore();
            if (item1Lore == null && item2Lore == null) {
                return true;
            }
            if (item1Lore == null || item2Lore == null) {
                return false;
            }
            if (item1Lore.size() != item2Lore.size()) {
                return false;
            }
            if (item1Lore.isEmpty()) {
                return true;
            }
            for (int index = 0; index < item1Lore.size(); ++index) {
                final Component item1LoreLine = item1Lore.get(index);
                final Component item2LoreLine = item2Lore.get(index);
                if (item1LoreLine != null || item2LoreLine != null) {
                    if (item1LoreLine == null || item2LoreLine == null) {
                        return false;
                    }
                    final String item1LoreLineText = LegacyComponentSerializer.legacySection().serialize(item1LoreLine);
                    final String item2LoreLineText = LegacyComponentSerializer.legacySection().serialize(item2LoreLine);
                    if (!item1LoreLineText.equals(item2LoreLineText)) {
                        return false;
                    }
                }
            }
            return true;
        }
    };
    
    public boolean compare(final ItemStack item1, final ItemStack item2) {
        return item1 != null && item2 != null;
    }
}
