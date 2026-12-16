// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit;

import org.bukkit.plugin.Plugin;
import org.bukkit.event.Event;
import me.neznamy.tab.api.event.BukkitTABLoadEvent;
import java.util.Iterator;
import java.io.File;
import java.util.Map;
import java.util.Arrays;
import java.util.List;
import java.util.HashMap;
import me.neznamy.tab.shared.config.ConfigurationFile;
import me.clip.placeholderapi.PlaceholderAPI;
import me.neznamy.tab.shared.placeholders.RelationalPlaceholder;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.placeholders.PlayerPlaceholder;
import me.neznamy.tab.shared.placeholders.Placeholder;
import me.neznamy.tab.shared.placeholders.ServerPlaceholder;
import me.neznamy.tab.shared.features.PlaceholderManager;
import java.util.Collection;
import org.bukkit.entity.Player;
import me.neznamy.tab.platforms.bukkit.features.ExpansionDownloader;
import me.neznamy.tab.platforms.bukkit.features.TabExpansion;
import me.neznamy.tab.platforms.bukkit.features.PerWorldPlayerlist;
import me.neznamy.tab.platforms.bukkit.features.PetFix;
import me.neznamy.tab.platforms.bukkit.features.BossBar_legacy;
import me.neznamy.tab.shared.features.bossbar.BossBar;
import me.neznamy.tab.shared.features.NameTag16;
import me.neznamy.tab.platforms.bukkit.features.unlimitedtags.NameTagX;
import me.neznamy.tab.shared.features.interfaces.Feature;
import me.neznamy.tab.shared.ProtocolVersion;
import me.neznamy.tab.shared.placeholders.UniversalPlaceholderRegistry;
import me.neznamy.tab.shared.placeholders.PlaceholderRegistry;
import me.neznamy.tab.platforms.bukkit.placeholders.BukkitPlaceholderRegistry;
import java.util.HashSet;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.permission.None;
import me.neznamy.tab.platforms.bukkit.permission.Vault;
import net.milkbowl.vault.permission.Permission;
import me.neznamy.tab.shared.permission.UltraPermissions;
import me.neznamy.tab.shared.permission.LuckPerms;
import org.bukkit.Bukkit;
import me.neznamy.tab.shared.permission.PermissionPlugin;
import me.neznamy.tab.platforms.bukkit.nms.NMSStorage;
import org.bukkit.plugin.java.JavaPlugin;
import java.util.Set;
import me.neznamy.tab.shared.Platform;

public class BukkitPlatform implements Platform
{
    private Set<String> usedExpansions;
    private JavaPlugin plugin;
    private NMSStorage nms;
    
    public BukkitPlatform(final JavaPlugin plugin, final NMSStorage nms) {
        this.plugin = plugin;
        this.nms = nms;
    }
    
    @Override
    public PermissionPlugin detectPermissionPlugin() {
        if (Bukkit.getPluginManager().isPluginEnabled("LuckPerms")) {
            return new LuckPerms(Bukkit.getPluginManager().getPlugin("LuckPerms").getDescription().getVersion());
        }
        if (Bukkit.getPluginManager().isPluginEnabled("UltraPermissions")) {
            return new UltraPermissions(Bukkit.getPluginManager().getPlugin("UltraPermissions").getDescription().getVersion());
        }
        if (Bukkit.getPluginManager().isPluginEnabled("Vault")) {
            return new Vault((Permission)Bukkit.getServicesManager().getRegistration((Class)Permission.class).getProvider(), Bukkit.getPluginManager().getPlugin("Vault").getDescription().getVersion());
        }
        return new None();
    }
    
    @Override
    public void loadFeatures() throws Exception {
        final TAB tab = TAB.getInstance();
        this.usedExpansions = new HashSet<String>();
        tab.getPlaceholderManager().addRegistry(new BukkitPlaceholderRegistry(this.plugin));
        tab.getPlaceholderManager().addRegistry(new UniversalPlaceholderRegistry());
        tab.getPlaceholderManager().registerPlaceholders();
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 8) {
            tab.getFeatureManager().registerFeature("injection", new BukkitPipelineInjector(tab, this.nms));
        }
        if (tab.getConfiguration().config.getBoolean("change-nametag-prefix-suffix", true)) {
            if (tab.getConfiguration().config.getBoolean("unlimited-nametag-prefix-suffix-mode.enabled", false) && ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 8) {
                if (tab.getConfiguration().config.getBoolean("classic-vanilla-belowname.enabled", true)) {
                    tab.getErrorManager().startupWarn("Both unlimited nametag mode and belowname features are enabled, this will result in the worst combination: belowname objective not appearing on players, only NPCs. Check wiki for more info.");
                }
                tab.getFeatureManager().registerFeature("nametagx", new NameTagX(this.plugin, this.nms, tab));
            }
            else {
                tab.getFeatureManager().registerFeature("nametag16", new NameTag16(tab));
            }
        }
        this.loadUniversalFeatures();
        if (tab.getConfiguration().BossBarEnabled) {
            final BossBar bb = new BossBar(tab);
            tab.getFeatureManager().registerFeature("bossbar", bb);
            if (ProtocolVersion.SERVER_VERSION.getMinorVersion() < 9) {
                tab.getFeatureManager().registerFeature("bossbar1.8", new BossBar_legacy(bb, tab));
            }
        }
        if (ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 9 && tab.getConfiguration().config.getBoolean("fix-pet-names", false)) {
            tab.getFeatureManager().registerFeature("petfix", new PetFix(this.nms));
        }
        if (tab.getConfiguration().config.getBoolean("per-world-playerlist.enabled", false)) {
            tab.getFeatureManager().registerFeature("pwp", new PerWorldPlayerlist(this.plugin, tab));
        }
        if (Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            new TabExpansion(this.plugin);
            new ExpansionDownloader(this.plugin).download(this.usedExpansions);
        }
        for (final Player p : this.getOnlinePlayers()) {
            final BukkitTabPlayer t = new BukkitTabPlayer(p);
            tab.data.put(p.getUniqueId(), t);
        }
    }
    
    private Player[] getOnlinePlayers() throws Exception {
        final Object players = Bukkit.class.getMethod("getOnlinePlayers", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
        if (players instanceof Player[]) {
            return (Player[])players;
        }
        return ((Collection)players).toArray(new Player[0]);
    }
    
    @Override
    public void sendConsoleMessage(final String message, final boolean translateColors) {
        Bukkit.getConsoleSender().sendMessage(translateColors ? message.replace('&', '§') : message);
    }
    
    @Override
    public void registerUnknownPlaceholder(final String identifier) {
        if (identifier.contains("_")) {
            final PlaceholderManager pl = TAB.getInstance().getPlaceholderManager();
            if (identifier.startsWith("%rel_")) {
                this.registerRelationalPlaceholder(identifier, pl.getRelationalRefresh(identifier));
            }
            else {
                final String plugin = identifier.split("_")[0].substring(1).toLowerCase();
                if (plugin.equals("some")) {
                    return;
                }
                this.usedExpansions.add(plugin);
                if (pl.serverPlaceholderRefreshIntervals.containsKey(identifier)) {
                    this.registerServerPlaceholder(identifier, pl.serverPlaceholderRefreshIntervals.get(identifier));
                    return;
                }
                if (pl.playerPlaceholderRefreshIntervals.containsKey(identifier)) {
                    this.registerPlayerPlaceholder(identifier, pl.playerPlaceholderRefreshIntervals.get(identifier));
                    return;
                }
                this.registerPlayerPlaceholder(identifier, pl.defaultRefresh);
            }
        }
    }
    
    private void registerServerPlaceholder(final String identifier, final int refresh) {
        TAB.getInstance().getPlaceholderManager().registerPlaceholder(new ServerPlaceholder(identifier, refresh) {
            @Override
            public String get() {
                return BukkitPlatform.this.setPlaceholders(null, this.identifier);
            }
        });
    }
    
    private void registerPlayerPlaceholder(final String identifier, final int refresh) {
        TAB.getInstance().getPlaceholderManager().registerPlaceholder(new PlayerPlaceholder(identifier, refresh) {
            @Override
            public String get(final TabPlayer p) {
                return BukkitPlatform.this.setPlaceholders((Player)p.getPlayer(), this.identifier);
            }
        });
    }
    
    private void registerRelationalPlaceholder(final String identifier, final int refresh) {
        TAB.getInstance().getPlaceholderManager().registerPlaceholder(new RelationalPlaceholder(identifier, refresh) {
            @Override
            public String get(final TabPlayer viewer, final TabPlayer target) {
                if (!Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
                    return this.identifier;
                }
                try {
                    return PlaceholderAPI.setRelationalPlaceholders((Player)viewer.getPlayer(), (Player)target.getPlayer(), this.identifier);
                }
                catch (final Throwable t) {
                    TAB.getInstance().getErrorManager().printError("PlaceholderAPI v" + Bukkit.getPluginManager().getPlugin("PlaceholderAPI").getDescription().getVersion() + " generated an error when setting relational placeholder " + this.identifier + " for viewer " + viewer.getName() + " and target " + target.getName(), t, false, TAB.getInstance().getErrorManager().papiErrorLog);
                    return this.identifier;
                }
            }
        });
    }
    
    public String setPlaceholders(final Player player, final String placeholder) {
        if (!Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI")) {
            return placeholder;
        }
        try {
            return PlaceholderAPI.setPlaceholders(player, placeholder);
        }
        catch (final Throwable t) {
            final String playername = (player == null) ? "<null>" : player.getName();
            TAB.getInstance().getErrorManager().printError("PlaceholderAPI v" + Bukkit.getPluginManager().getPlugin("PlaceholderAPI").getDescription().getVersion() + " generated an error when setting placeholder " + placeholder + " for player " + playername, t, false, TAB.getInstance().getErrorManager().papiErrorLog);
            return "ERROR";
        }
    }
    
    @Override
    public void convertConfig(final ConfigurationFile config) {
        this.convertUniversalOptions(config);
        if (config.getName().equals("config.yml")) {
            this.removeOld(config, "nametag-refresh-interval-ticks");
            this.removeOld(config, "tablist-refresh-interval-ticks");
            this.removeOld(config, "header-footer-refresh-interval-ticks");
            this.removeOld(config, "belowname.refresh-interval-ticks");
            this.removeOld(config, "placeholders.deluxetag-yes");
            this.removeOld(config, "placeholders.deluxetag-no");
            this.removeOld(config, "placeholders.faction-yes");
            this.removeOld(config, "placeholders.faction-no");
            this.removeOld(config, "staff-groups");
            this.removeOld(config, "use-essentials-nickname");
            this.removeOld(config, "deluxetag-empty-value");
            this.removeOld(config, "factions-faction");
            this.removeOld(config, "factions-nofaction");
            this.removeOld(config, "date-format");
            this.removeOld(config, "time-format");
            this.removeOld(config, "relational-placeholders-refresh");
            this.removeOld(config, "bukkit-bridge-mode");
            if (config.hasConfigOption("tablist-objective")) {
                final String type = config.getString("tablist-objective");
                String value;
                if (type.equals("NONE")) {
                    value = "";
                }
                else if (type.equals("PING")) {
                    value = "%ping%";
                }
                else if (type.equals("HEARTS")) {
                    value = "%health%";
                }
                else {
                    value = config.getString("tablist-objective-custom-value");
                }
                config.set("tablist-objective", null);
                config.set("tablist-objective-custom-value", null);
                config.set("yellow-number-in-tablist", value);
                TAB.getInstance().print('2', "Converted old tablist-objective config option to new yellow-number-in-tablist");
            }
            if (config.getObject("per-world-playerlist") instanceof Boolean) {
                this.rename(config, "per-world-playerlist", "per-world-playerlist.enabled");
                this.rename(config, "allow-pwp-bypass-permission", "per-world-playerlist.allow-bypass-permission");
                this.rename(config, "ignore-pwp-in-worlds", "per-world-playerlist.ignore-effect-in-worlds");
                final Map<String, List<String>> sharedWorlds = new HashMap<String, List<String>>();
                sharedWorlds.put("lobby", Arrays.asList("lobby1", "lobby2"));
                sharedWorlds.put("minigames", Arrays.asList("paintball", "bedwars"));
                config.set("per-world-playerlist.shared-playerlist-world-groups", sharedWorlds);
                TAB.getInstance().print('2', "Converted old per-world-playerlist section to new one in advancedconfig.yml.");
            }
        }
    }
    
    @Override
    public String getServerVersion() {
        return Bukkit.getBukkitVersion().split("-")[0] + " (" + Bukkit.getServer().getClass().getPackage().getName().split("\\.")[3] + ")";
    }
    
    @Override
    public String getSeparatorType() {
        return "world";
    }
    
    @Override
    public File getDataFolder() {
        return this.plugin.getDataFolder();
    }
    
    @Override
    public String replaceAllPlaceholders(final String string, final TabPlayer sender) {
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
                    ((PlayerPlaceholder)p).update(sender);
                }
                replaced = p.set(replaced, sender);
            }
        }
        replaced = this.setPlaceholders((sender == null) ? null : ((Player)sender.getPlayer()), replaced);
        return replaced;
    }
    
    @Override
    public void callLoadEvent() {
        Bukkit.getScheduler().runTask((Plugin)this.plugin, () -> Bukkit.getPluginManager().callEvent((Event)new BukkitTABLoadEvent()));
    }
    
    @Override
    public int getMaxPlayers() {
        return Bukkit.getMaxPlayers();
    }
}
