// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.hooks.placeholders;

import me.jasperjh.animatedscoreboard.config.PluginConfig;
import java.util.Iterator;
import java.util.HashMap;
import me.jasperjh.animatedscoreboard.objects.ScoreboardPlayer;
import org.bukkit.OfflinePlayer;
import java.util.Map;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import org.bukkit.Bukkit;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.hooks.PluginHook;

public class PlaceholderAPIHook extends PluginHook
{
    private PAPIExpansion expansion;
    
    public PlaceholderAPIHook(final AnimatedScoreboard plugin) {
        super(plugin);
    }
    
    @Override
    public String getName() {
        return "PlaceholderAPI (ASB placeholders)";
    }
    
    @Override
    public boolean canEnable() {
        return Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
    }
    
    @Override
    public void enable() {
        (this.expansion = new PAPIExpansion()).register();
    }
    
    @Override
    public void reload() {
        this.expansion.reload();
    }
    
    private final class PAPIExpansion extends PlaceholderExpansion
    {
        private String noScoreboard;
        private String scoreboardEnabled;
        private String scoreboardDisabled;
        private Map<String, String> scoreboardNames;
        
        public boolean persist() {
            return true;
        }
        
        public boolean canRegister() {
            return true;
        }
        
        public String getAuthor() {
            return "JasperJH";
        }
        
        public String getIdentifier() {
            return "animatedscoreboard";
        }
        
        public String getVersion() {
            return "0.0.1";
        }
        
        public String onRequest(final OfflinePlayer p, final String identifier) {
            switch (identifier) {
                case "enabled": {
                    return PlaceholderAPIHook.this.plugin.getScoreboardHandler().hasScoreboardEnabled(p.getUniqueId()) ? this.scoreboardEnabled : this.scoreboardDisabled;
                }
                case "scoreboard": {
                    final ScoreboardPlayer scoreboardPlayer = PlaceholderAPIHook.this.plugin.getScoreboardHandler().getPlayer(p.getUniqueId());
                    if (scoreboardPlayer == null || !scoreboardPlayer.isScoreboardEnabled() || !scoreboardPlayer.hasScoreboard()) {
                        return this.noScoreboard;
                    }
                    final String name = scoreboardPlayer.getScoreboard().getName();
                    return this.scoreboardNames.getOrDefault(name, name.replace('_', ' '));
                }
                default: {
                    return null;
                }
            }
        }
        
        private Map<String, Object> getDefaults() {
            final Map<String, Object> defaults = new HashMap<String, Object>();
            defaults.put("scoreboard.none-active", "&7None");
            defaults.put("scoreboard.enabled", "&aEnabled");
            defaults.put("scoreboard.disabled", "&cDisabled");
            for (final String name : PlaceholderAPIHook.this.plugin.getScoreboardHandler().getScoreboardNames()) {
                defaults.put("scoreboard.names." + name, name.replace('_', ' '));
            }
            return defaults;
        }
        
        public boolean register() {
            this.reload();
            return super.register();
        }
        
        private void reload() {
            final PluginConfig config = new PluginConfig(PlaceholderAPIHook.this.plugin, "placeholders");
            final Map<String, Object> defaults = this.getDefaults();
            for (final Map.Entry<String, Object> entry : defaults.entrySet()) {
                if (!config.contains(entry.getKey())) {
                    config.set(entry.getKey(), entry.getValue());
                }
            }
            this.noScoreboard = config.getString("scoreboard.none-active", "&7None");
            this.scoreboardEnabled = config.getString("scoreboard.enabled", "&aEnabled");
            this.scoreboardDisabled = config.getString("scoreboard.disabled", "&cDisabled");
            this.scoreboardNames = new HashMap<String, String>();
            for (final String name : PlaceholderAPIHook.this.plugin.getScoreboardHandler().getScoreboardNames()) {
                this.scoreboardNames.put(name, config.getString("scoreboard.names." + name, name.replace('_', ' ')));
            }
            config.saveConfig();
        }
    }
}
