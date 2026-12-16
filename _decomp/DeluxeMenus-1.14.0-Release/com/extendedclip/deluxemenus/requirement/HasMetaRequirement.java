// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import org.bukkit.entity.Player;
import com.extendedclip.deluxemenus.DeluxeMenus;
import com.extendedclip.deluxemenus.menu.MenuHolder;

public class HasMetaRequirement extends Requirement
{
    private final String key;
    private final String value;
    private final String type;
    private final boolean invert;
    
    public HasMetaRequirement(final String key, final String type, final String value, final boolean invert) {
        this.key = key;
        this.type = type.toUpperCase();
        this.value = value;
        this.invert = invert;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        final Player player = holder.getViewer();
        if (player == null) {
            return false;
        }
        final String parsedKey = holder.setPlaceholders(this.key);
        String metaVal = DeluxeMenus.getInstance().getPersistentMetaHandler().getMeta(player, parsedKey, this.type, null);
        if (metaVal == null) {
            return this.invert;
        }
        final String expected = holder.setPlaceholders(this.value);
        metaVal = holder.setPlaceholders(metaVal);
        final String type = this.type;
        switch (type) {
            case "STRING":
            case "BOOLEAN": {
                return this.invert != metaVal.equalsIgnoreCase(expected);
            }
            case "INTEGER":
            case "LONG": {
                try {
                    final long metaNum = Long.parseLong(metaVal);
                    final long toCheck = Long.parseLong(expected);
                    final boolean pass = metaNum >= toCheck;
                    return this.invert != pass;
                }
                catch (final Exception ex) {}
            }
            case "DOUBLE": {
                try {
                    final double metaNum2 = Double.parseDouble(metaVal);
                    final double toCheck2 = Double.parseDouble(expected);
                    final boolean pass = metaNum2 >= toCheck2;
                    return this.invert != pass;
                }
                catch (final Exception ex2) {}
                break;
            }
        }
        return this.invert;
    }
}
