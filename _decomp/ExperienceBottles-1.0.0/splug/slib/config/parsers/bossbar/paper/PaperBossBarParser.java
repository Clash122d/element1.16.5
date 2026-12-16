// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.config.parsers.bossbar.paper;

import lombok.Generated;
import java.util.Iterator;
import java.util.List;
import java.util.HashSet;
import org.jetbrains.annotations.Nullable;
import java.util.Set;
import net.kyori.adventure.bossbar.BossBar;
import java.util.logging.Logger;
import lombok.NonNull;
import org.bukkit.configuration.ConfigurationSection;

public final class PaperBossBarParser
{
    @Nullable
    public static PaperBossBarSettings parse(@NonNull final ConfigurationSection section, final Logger logger) {
        if (section == null) {
            throw new NullPointerException("section is marked non-null but is null");
        }
        final BossBar.Color barColor = parseBarColor(section, logger);
        final BossBar.Overlay barOverlay = parseBarOverlay(section, logger);
        final Set<BossBar.Flag> barFlags = parseBarFlags(section, logger);
        if (barColor == null || barOverlay == null) {
            return null;
        }
        return new PaperBossBarSettings(barColor, barOverlay, barFlags);
    }
    
    @Nullable
    private static BossBar.Color parseBarColor(final ConfigurationSection section, final Logger logger) {
        final String colorKey = section.getString("color");
        if (colorKey == null) {
            logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6color §f| \u0414\u043e\u0431\u0430\u0432\u044c\u0442\u0435 \u0435\u0433\u043e | \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
        }
        else {
            try {
                return BossBar.Color.valueOf(colorKey);
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 BossBar.Color §6%s".formatted(colorKey) + " §f | \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 §6net.kyori.adventure.bossbar.BossBar.Color §f| \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
            }
        }
        return null;
    }
    
    @Nullable
    private static BossBar.Overlay parseBarOverlay(final ConfigurationSection section, final Logger logger) {
        final String styleKey = section.getString("overlay");
        if (styleKey == null) {
            logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u043e \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 §6overlay §f| \u0414\u043e\u0431\u0430\u0432\u044c\u0442\u0435 \u0435\u0433\u043e | \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
        }
        else {
            try {
                return BossBar.Overlay.valueOf(styleKey);
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 BossBar.Overlay §6%s".formatted(styleKey) + " §f | \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 §6net.kyori.adventure.bossbar.BossBar.Overlay §f| \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
            }
        }
        return null;
    }
    
    private static Set<BossBar.Flag> parseBarFlags(final ConfigurationSection section, final Logger logger) {
        final Set<BossBar.Flag> out = new HashSet<BossBar.Flag>();
        final List<String> barFlagsKeys = section.getStringList("flags");
        for (String flagKey : barFlagsKeys) {
            try {
                out.add(BossBar.Flag.valueOf(flagKey));
            }
            catch (final IllegalArgumentException e) {
                logger.warning("§f[§6Config§f] [§6BossBarParser§f] §c\u041d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442 BossBar.Flag §6%s".formatted(flagKey) + " §f | \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u0438\u0437 §6net.kyori.adventure.bossbar.BossBar.Flag §f| \u043f\u0443\u0442\u044c:§6%s".formatted(section.getCurrentPath()));
            }
        }
        return out;
    }
    
    @Generated
    private PaperBossBarParser() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
