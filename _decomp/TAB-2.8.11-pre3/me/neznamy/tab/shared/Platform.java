// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared;

import me.neznamy.tab.shared.features.layout.Layout;
import me.neznamy.tab.shared.features.UpdateChecker;
import me.neznamy.tab.shared.features.PluginInfo;
import me.neznamy.tab.shared.features.GroupRefresher;
import me.neznamy.tab.shared.features.AlignedSuffix;
import me.neznamy.tab.shared.features.Playerlist;
import me.neznamy.tab.shared.features.TabObjective;
import me.neznamy.tab.shared.features.GhostPlayerFix;
import me.neznamy.tab.shared.features.scoreboard.ScoreboardManager;
import me.neznamy.tab.shared.features.BelowName;
import me.neznamy.tab.shared.features.SpectatorFix;
import me.neznamy.tab.shared.features.interfaces.Feature;
import me.neznamy.tab.shared.features.HeaderFooter;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;
import me.neznamy.tab.shared.placeholders.PlayerPlaceholder;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import me.neznamy.tab.shared.placeholders.Placeholder;
import me.neznamy.tab.api.TabPlayer;
import java.io.File;
import me.neznamy.tab.shared.config.ConfigurationFile;
import me.neznamy.tab.shared.permission.PermissionPlugin;

public interface Platform
{
    PermissionPlugin detectPermissionPlugin();
    
    void loadFeatures() throws Exception;
    
    void sendConsoleMessage(final String p0, final boolean p1);
    
    void registerUnknownPlaceholder(final String p0);
    
    void convertConfig(final ConfigurationFile p0);
    
    String getServerVersion();
    
    String getSeparatorType();
    
    File getDataFolder();
    
    void callLoadEvent();
    
    int getMaxPlayers();
    
    default void removeOld(final ConfigurationFile config, final String oldKey) {
        if (config.hasConfigOption(oldKey)) {
            config.set(oldKey, null);
            TAB.getInstance().print('2', "Removed old " + config.getName() + " option " + oldKey);
        }
    }
    
    default void rename(final ConfigurationFile config, final String oldName, final String newName) {
        if (config.hasConfigOption(oldName)) {
            final Object value = config.getObject(oldName);
            config.set(oldName, null);
            config.set(newName, value);
            TAB.getInstance().print('2', "Renamed config option " + oldName + " to " + newName);
        }
    }
    
    default String replaceAllPlaceholders(final String string, final TabPlayer player) {
        if (string == null) {
            return null;
        }
        String replaced = string;
        for (final Placeholder p : TAB.getInstance().getPlaceholderManager().getAllPlaceholders()) {
            if (replaced.contains(p.getIdentifier())) {
                if (p instanceof ServerPlaceholder) {
                    ((ServerPlaceholder)p).update();
                }
                if (p instanceof PlayerPlaceholder) {
                    ((PlayerPlaceholder)p).update(player);
                }
                replaced = p.set(replaced, player);
            }
        }
        return replaced;
    }
    
    default void convertPremiumConfig(final ConfigurationFile config) {
        this.removeOld(config, "scoreboard.refresh-interval-ticks");
        if (!config.hasConfigOption("placeholder-output-replacements")) {
            final Map<String, Map<String, String>> replacements = new HashMap<String, Map<String, String>>();
            final Map<String, String> essVanished = new HashMap<String, String>();
            essVanished.put("Yes", "&7| Vanished");
            essVanished.put("No", "");
            replacements.put("%essentials_vanished%", essVanished);
            final Map<String, String> tps = new HashMap<String, String>();
            tps.put("20", "&aPerfect");
            replacements.put("%tps%", tps);
            config.set("placeholder-output-replacements", replacements);
            TAB.getInstance().print('2', "Added new missing \"placeholder-output-replacements\" premiumconfig.yml section.");
        }
        boolean scoreboardsConverted = false;
        for (final Object scoreboard : config.getConfigurationSection("scoreboards").keySet()) {
            final Boolean permReq = config.getBoolean("scoreboards." + scoreboard + ".permission-required");
            if (permReq != null) {
                if (permReq) {
                    config.set("scoreboards." + scoreboard + ".display-condition", "permission:tab.scoreboard." + scoreboard);
                }
                config.set("scoreboards." + scoreboard + ".permission-required", null);
                scoreboardsConverted = true;
            }
            final String childBoard = config.getString("scoreboards." + scoreboard + ".if-permission-missing");
            if (childBoard != null) {
                config.set("scoreboards." + scoreboard + ".if-permission-missing", null);
                config.set("scoreboards." + scoreboard + ".if-condition-not-met", childBoard);
                scoreboardsConverted = true;
            }
        }
        if (scoreboardsConverted) {
            TAB.getInstance().print('2', "Converted old premiumconfig.yml scoreboard display condition system to new one.");
        }
        this.removeOld(config, "scoreboard.refresh-interval-milliseconds");
        this.rename(config, "allign-tabsuffix-on-the-right", "align-tabsuffix-on-the-right");
    }
    
    default void convertUniversalOptions(final ConfigurationFile file) {
        if (file.getName().equals("config.yml")) {
            this.removeOld(file, "nametag-refresh-interval-milliseconds");
            this.removeOld(file, "tablist-refresh-interval-milliseconds");
            this.removeOld(file, "header-footer-refresh-interval-milliseconds");
            this.removeOld(file, "classic-vanilla-belowname.refresh-interval-milliseconds");
            this.rename(file, "belowname", "classic-vanilla-belowname");
            this.rename(file, "papi-placeholder-cooldowns", "placeholderapi-refresh-intervals");
            this.rename(file, "safe-team-register", "unregister-before-register");
            this.rename(file, "disable-features-in-worlds.tablist-objective", "disable-features-in-worlds.yellow-number");
            if (!file.hasConfigOption("placeholderapi-refresh-intervals")) {
                final Map<String, Object> map = new LinkedHashMap<String, Object>();
                map.put("default-refresh-interval", 100);
                final Map<String, Integer> server = new HashMap<String, Integer>();
                server.put("%server_uptime%", 1000);
                server.put("%server_tps_1_colored%", 1000);
                map.put("server", server);
                final Map<String, Integer> player = new HashMap<String, Integer>();
                player.put("%player_health%", 200);
                player.put("%player_ping%", 1000);
                player.put("%vault_prefix%", 1000);
                map.put("player", player);
                final Map<String, Integer> relational = new HashMap<String, Integer>();
                relational.put("%rel_factionsuuid_relation_color%", 500);
                map.put("relational", relational);
                file.set("placeholderapi-refresh-intervals", map);
                TAB.getInstance().print('2', "Added new missing \"placeholderapi-refresh-intervals\" config.yml section.");
            }
        }
        if (file.getName().equals("premiumconfig.yml")) {
            this.convertPremiumConfig(file);
        }
        if (file.getName().equals("bossbar.yml")) {
            this.removeOld(file, "refresh-interval-milliseconds");
        }
    }
    
    default void loadUniversalFeatures() {
        final TAB tab = TAB.getInstance();
        if (tab.getConfiguration().config.getBoolean("enable-header-footer", true)) {
            tab.getFeatureManager().registerFeature("headerfooter", new HeaderFooter(tab));
        }
        if (tab.getConfiguration().config.getBoolean("do-not-move-spectators", false)) {
            tab.getFeatureManager().registerFeature("spectatorfix", new SpectatorFix(tab));
        }
        if (tab.getConfiguration().config.getBoolean("classic-vanilla-belowname.enabled", true)) {
            tab.getFeatureManager().registerFeature("belowname", new BelowName(tab));
        }
        if (tab.getConfiguration().premiumconfig != null && tab.getConfiguration().premiumconfig.getBoolean("scoreboard.enabled", false)) {
            tab.getFeatureManager().registerFeature("scoreboard", new ScoreboardManager(tab));
        }
        if (tab.getConfiguration().getSecretOption("remove-ghost-players", false)) {
            tab.getFeatureManager().registerFeature("ghostplayerfix", new GhostPlayerFix(tab));
        }
        if (tab.getConfiguration().config.getString("yellow-number-in-tablist", "%ping%").length() > 0) {
            tab.getFeatureManager().registerFeature("tabobjective", new TabObjective(tab));
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 8 && tab.getConfiguration().config.getBoolean("change-tablist-prefix-suffix", true)) {
            final Playerlist playerlist = new Playerlist(tab);
            tab.getFeatureManager().registerFeature("playerlist", playerlist);
            if (tab.getConfiguration().premiumconfig != null && tab.getConfiguration().premiumconfig.getBoolean("align-tabsuffix-on-the-right", false)) {
                tab.getFeatureManager().registerFeature("alignedsuffix", new AlignedSuffix(playerlist, tab));
            }
        }
        tab.getFeatureManager().registerFeature("group", new GroupRefresher(tab));
        tab.getFeatureManager().registerFeature("info", new PluginInfo(tab));
        new UpdateChecker(tab);
        if (tab.getConfiguration().getSecretOption("layout", false)) {
            tab.getFeatureManager().registerFeature("layout", new Layout(tab));
        }
    }
}
