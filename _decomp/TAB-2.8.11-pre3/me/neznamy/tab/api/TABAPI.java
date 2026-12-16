// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.api;

import java.util.HashMap;
import me.neznamy.tab.shared.features.bossbar.BossBarLine;
import me.neznamy.tab.api.bossbar.BossBar;
import me.neznamy.tab.api.bossbar.BarStyle;
import me.neznamy.tab.api.bossbar.BarColor;
import me.neznamy.tab.shared.permission.PermissionPlugin;
import java.util.Iterator;
import me.neznamy.tab.shared.features.scoreboard.ScoreboardManager;
import java.util.List;
import me.neznamy.tab.shared.placeholders.RelationalPlaceholder;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import me.neznamy.tab.shared.features.PlaceholderManager;
import me.neznamy.tab.shared.placeholders.PlayerPlaceholder;
import me.neznamy.tab.shared.TAB;
import java.util.UUID;
import me.neznamy.tab.shared.placeholders.Placeholder;
import java.util.Map;

public class TABAPI
{
    public static Map<String, Placeholder> APIPlaceholders;
    
    public static TabPlayer getPlayer(final UUID id) {
        return TAB.getInstance().getPlayer(id);
    }
    
    public static TabPlayer getPlayer(final String name) {
        return TAB.getInstance().getPlayer(name);
    }
    
    public static boolean isUnlimitedNameTagModeEnabled() {
        return TAB.getInstance().getFeatureManager().isFeatureEnabled("nametagx");
    }
    
    public static void enableUnlimitedNameTagModePermanently() {
        if (isUnlimitedNameTagModeEnabled()) {
            return;
        }
        TAB.getInstance().getConfiguration().config.set("change-nametag-prefix-suffix", true);
        TAB.getInstance().getConfiguration().config.set("unlimited-nametag-prefix-suffix-mode.enabled", true);
        TAB.getInstance().unload();
        TAB.getInstance().load();
    }
    
    public static void registerPlayerPlaceholder(final PlayerPlaceholder placeholder) {
        TABAPI.APIPlaceholders.put(placeholder.getIdentifier(), placeholder);
        final PlaceholderManager pl = TAB.getInstance().getPlaceholderManager();
        pl.registerPlaceholder(placeholder);
        pl.allUsedPlaceholderIdentifiers.add(placeholder.getIdentifier());
    }
    
    public static void registerServerPlaceholder(final ServerPlaceholder placeholder) {
        TABAPI.APIPlaceholders.put(placeholder.getIdentifier(), placeholder);
        final PlaceholderManager pl = TAB.getInstance().getPlaceholderManager();
        pl.registerPlaceholder(placeholder);
        pl.allUsedPlaceholderIdentifiers.add(placeholder.getIdentifier());
    }
    
    public static void registerRelationalPlaceholder(final RelationalPlaceholder placeholder) {
        TABAPI.APIPlaceholders.put(placeholder.getIdentifier(), placeholder);
        final PlaceholderManager pl = TAB.getInstance().getPlaceholderManager();
        pl.registerPlaceholder(placeholder);
        pl.allUsedPlaceholderIdentifiers.add(placeholder.getIdentifier());
    }
    
    @Deprecated
    public static Scoreboard createScoreboard(final String title, final List<String> lines) {
        return createScoreboard("Unnamed scoreboard", title, lines);
    }
    
    public static Scoreboard createScoreboard(final String name, final String title, final List<String> lines) {
        for (final String line : lines) {
            TAB.getInstance().getPlaceholderManager().checkForRegistration(line);
        }
        final ScoreboardManager sbm = (ScoreboardManager)TAB.getInstance().getFeatureManager().getFeature("scoreboard");
        if (sbm == null) {
            throw new IllegalStateException("Scoreboard feature is not enabled");
        }
        final Scoreboard sb = new me.neznamy.tab.shared.features.scoreboard.Scoreboard(sbm, name, title, lines);
        sbm.APIscoreboards.add(sb);
        return sb;
    }
    
    public static void registerAFKProvider(final AFKProvider afk) {
        TAB.getInstance().getPlaceholderManager().setAFKProvider(afk);
    }
    
    public static void registerPermissionPlugin(final PermissionPlugin permission) {
        TAB.getInstance().setPermissionPlugin(permission);
    }
    
    public static BossBar createBossBar(final String name, final String title, final float progress, final BarColor color, final BarStyle style) {
        return createBossBar(name, title, progress + "", color.toString(), style.toString());
    }
    
    public static BossBar createBossBar(final String name, final String title, final String progress, final String color, final String style) {
        final me.neznamy.tab.shared.features.bossbar.BossBar feature = (me.neznamy.tab.shared.features.bossbar.BossBar)TAB.getInstance().getFeatureManager().getFeature("bossbar");
        if (feature == null) {
            throw new IllegalStateException("Bossbar feature is not enabled");
        }
        final BossBar bar = new BossBarLine(TAB.getInstance(), name, null, color, style, title, progress);
        feature.lines.put(bar.getName(), (BossBarLine)bar);
        return bar;
    }
    
    public static Map<String, Placeholder> getAPIPlaceholders() {
        return TABAPI.APIPlaceholders;
    }
    
    static {
        TABAPI.APIPlaceholders = new HashMap<String, Placeholder>();
    }
}
