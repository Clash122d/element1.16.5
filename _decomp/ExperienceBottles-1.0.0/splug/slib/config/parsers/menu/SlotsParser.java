// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.menu;

import lombok.Generated;
import java.util.Iterator;
import java.util.List;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Logger;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;

public final class SlotsParser
{
    public static Set<Integer> parseSlots(@NonNull final ConfigurationSection itemSection, final Logger logger) {
        if (itemSection == null) {
            throw new NullPointerException("itemSection is marked non-null but is null");
        }
        final Set<String> keys = itemSection.getKeys(false);
        if (keys.contains("menu-slot")) {
            return Set.of(itemSection.getInt("menu-slot"));
        }
        if (keys.contains("menu-slots")) {
            final Set<Integer> menuSlots = new HashSet<Integer>();
            final List<String> menuSlotsStrings = itemSection.getStringList("menu-slots");
            for (final String slots : menuSlotsStrings) {
                final String[] contents = slots.split("-");
                if (contents.length != 2) {
                    logger.warning("§f[§c\u041a\u043e\u043d\u0444\u0438\u0433§f] [§c\u041c\u0435\u043d\u044e§f] §c\u041d\u0435\u0443\u0434\u0430\u0447\u043d\u0430\u044f \u043e\u0431\u0440\u0430\u0431\u043e\u0442\u043a\u0430 \u0441\u0435\u043a\u0446\u0438\u0438 §6menu-slots §f| \u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 \u0444\u043e\u0440\u043c\u0430\u0442: §6%s §f| \u043f\u0443\u0442\u044c: %s".formatted(slots, itemSection.getCurrentPath()));
                }
                else {
                    try {
                        for (int i = Integer.parseInt(contents[0]); i <= Integer.parseInt(contents[1]); ++i) {
                            menuSlots.add(i);
                        }
                    }
                    catch (final NumberFormatException e) {
                        logger.warning("§f[§c\u041a\u043e\u043d\u0444\u0438\u0433§f] [§c\u041c\u0435\u043d\u044e§f] §c\u041d\u0435\u0443\u0434\u0430\u0447\u043d\u0430\u044f \u043e\u0431\u0440\u0430\u0431\u043e\u0442\u043a\u0430 \u0441\u0435\u043a\u0446\u0438\u0438 §6menu-slots §f| \u041e\u0448\u0438\u0431\u043a\u0430 \u0447\u0438\u0441\u043b\u043e\u0432\u043e\u0433\u043e \u0444\u043e\u0440\u043c\u0430\u0442\u0430: §6%s §f| \u043e\u0448\u0438\u0431\u043a\u0430: §c%s §f| \u043f\u0443\u0442\u044c: %s".formatted(slots, e.getMessage(), itemSection.getCurrentPath()));
                    }
                }
            }
            return menuSlots;
        }
        logger.warning("§f[§c\u041a\u043e\u043d\u0444\u0438\u0433§f] [§c\u041c\u0435\u043d\u044e§f] §c\u041d\u0435\u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u044b \u0441\u0435\u043a\u0446\u0438\u0438 §6menu-slot §c\u0438 §6menu-slots §f|" + " \u041f\u0440\u0435\u0434\u043c\u0435\u0442 \u0431\u0443\u0434\u0435\u0442 \u043e\u0442\u043e\u0431\u0440\u0430\u0436\u0435\u043d \u0432 §b0 §f\u0441\u043b\u043e\u0442\u0435 §f| \u043f\u0443\u0442\u044c: %s".formatted(itemSection.getCurrentPath()));
        return Set.of(0);
    }
    
    @Generated
    private SlotsParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    @Override
    public String toString() {
        return "SlotsParser()";
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        return o == this || o instanceof SlotsParser;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int result = 1;
        return 1;
    }
}
