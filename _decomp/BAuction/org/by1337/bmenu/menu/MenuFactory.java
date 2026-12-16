// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bmenu.menu;

import java.util.Iterator;
import org.bukkit.event.inventory.InventoryType;
import org.by1337.bmenu.menu.requirement.Requirements;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import org.by1337.blib.util.NameKey;
import org.by1337.blib.configuration.YamlContext;

public class MenuFactory
{
    public static MenuSetting create(final YamlContext context, final MenuLoader loader) {
        final List<MenuItemBuilder> items = context.getMap("items", (Class)MenuItemBuilder.class).values().stream().sorted().toList();
        final String title = context.getAsString("menu_title");
        int size = context.getAsInteger("size");
        if (size % 9 != 0) {
            size = roundToNearestMultipleOfNine(size);
        }
        final NameKey id = Objects.requireNonNull(context.getAsNameKey("id", (NameKey)null), "missing id");
        final List<String> open_commands = context.getList("open_commands", (Class)String.class, (List)new ArrayList());
        final Requirements viewRequirement = (Requirements)context.getAs("open_requirement", (Class)Requirements.class, (Object)null);
        final InventoryType type = (InventoryType)context.getAs("type", (Class)InventoryType.class, (Object)InventoryType.CHEST);
        return new MenuSetting(items, title, size, viewRequirement, type, open_commands, context, id, loader);
    }
    
    public static int roundToNearestMultipleOfNine(final int n) {
        if (n <= 0 || n >= 54) {
            return 54;
        }
        final int remainder = n % 9;
        if (remainder < 4.5) {
            return n - remainder;
        }
        return n + (9 - remainder);
    }
    
    public static List<Integer> getSlots(final List<String> list) {
        final List<Integer> slots = new ArrayList<Integer>();
        for (final String str : list) {
            if (str.contains("-")) {
                final String[] s = str.replace(" ", "").split("-");
                for (int x = Integer.parseInt(s[0]), x2 = Integer.parseInt(s[1]), i = Math.min(x, x2); i <= Math.max(x, x2); ++i) {
                    slots.add(i);
                }
            }
            else {
                final int x3 = Integer.parseInt(str.replace(" ", ""));
                slots.add(x3);
            }
        }
        return slots;
    }
}
