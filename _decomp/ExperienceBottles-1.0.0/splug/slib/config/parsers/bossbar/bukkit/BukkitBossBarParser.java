// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.bossbar.bukkit;

import lombok.Generated;
import java.util.Iterator;
import java.util.List;
import java.util.HashSet;
import org.jetbrains.annotations.Nullable;
import org.bukkit.boss.BarFlag;
import java.util.Set;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import java.util.logging.Logger;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;

public final class BukkitBossBarParser
{
    @Nullable
    public static BukkitBossBarSettings parse(@NonNull final ConfigurationSection section, final Logger logger) {
        if (section == null) {
            throw new NullPointerException("section is marked non-null but is null");
        }
        final BarColor barColor = parseBarColor(section, logger);
        final BarStyle barStyle = parseBarStyle(section, logger);
        final Set<BarFlag> barFlags = parseBarFlags(section, logger);
        if (barColor == null || barStyle == null) {
            return null;
        }
        return new BukkitBossBarSettings(barColor, barStyle, barFlags);
    }
    
    @Nullable
    private static BarColor parseBarColor(final ConfigurationSection section, final Logger logger) {
        final String colorKey = section.getString("color");
        if (colorKey == null) {
            logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6color §f| \u0414\u043e\u0431\u0430\u0432\u044c\u0442\u0435 \u0435\u0433\u043e | \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
        }
        else {
            try {
                return BarColor.valueOf(colorKey);
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 BarColor §6%s".formatted(colorKey) + " §f | \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 §6org.bukkit.boss.BarColor §f| \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
            }
        }
        return null;
    }
    
    @Nullable
    private static BarStyle parseBarStyle(final ConfigurationSection section, final Logger logger) {
        final String styleKey = section.getString("style");
        if (styleKey == null) {
            logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6style §f| \u0414\u043e\u0431\u0430\u0432\u044c\u0442\u0435 \u0435\u0433\u043e | \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
        }
        else {
            try {
                return BarStyle.valueOf(styleKey);
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 BarStyle §6%s".formatted(styleKey) + " §f | \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 §6org.bukkit.boss.BarStyle §f| \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
            }
        }
        return null;
    }
    
    private static Set<BarFlag> parseBarFlags(final ConfigurationSection section, final Logger logger) {
        final Set<BarFlag> out = new HashSet<BarFlag>();
        final List<String> barFlagsKeys = section.getStringList("flags");
        for (String flagKey : barFlagsKeys) {
            try {
                out.add(BarFlag.valueOf(flagKey));
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 BarFlag §6%s".formatted(flagKey) + " §f | \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 §6org.bukkit.boss.BarFlag §f| \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
            }
        }
        return out;
    }
    
    @Generated
    private BukkitBossBarParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
