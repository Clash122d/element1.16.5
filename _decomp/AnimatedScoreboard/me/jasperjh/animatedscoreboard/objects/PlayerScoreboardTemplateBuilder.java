// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import java.util.Iterator;
import java.util.List;
import me.jasperjh.animatedscoreboard.config.PluginConfig;
import me.jasperjh.animatedscoreboard.enums.WorldOption;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;

public class PlayerScoreboardTemplateBuilder
{
    private String key;
    private AnimatedScoreboard plugin;
    
    public void build() {
        final PluginConfig configFile = this.plugin.getConfigFile();
        for (final WorldOption option : WorldOption.values()) {
            if (option.getKeyWord().equalsIgnoreCase(this.key)) {
                if (configFile.get("worlds." + this.key) instanceof String && !configFile.isList("worlds." + this.key)) {
                    this.build(option, configFile.getString("worlds." + this.key).replace(".yml", ""));
                }
                else if (configFile.isList("worlds." + this.key)) {
                    this.build(option, configFile.getStringList("worlds." + this.key));
                }
                return;
            }
        }
        if (configFile.get("worlds." + this.key) instanceof String && !configFile.isList("worlds." + this.key)) {
            this.build(this.key, configFile.getString("worlds." + this.key).replace(".yml", ""));
        }
        else if (configFile.isList("worlds." + this.key)) {
            this.build(this.key, configFile.getStringList("worlds." + this.key));
        }
    }
    
    private void build(final WorldOption option, final String file) {
        this.plugin.getScoreboardHandler().addTemplate(option, file);
    }
    
    private void build(final WorldOption option, final List<String> files) {
        for (final String file : files) {
            this.build(option, file);
        }
    }
    
    private void build(final String key, final String file) {
        this.plugin.getScoreboardHandler().addTemplate(key, file);
    }
    
    private void build(final String key, final List<String> files) {
        for (final String file : files) {
            this.build(key, file);
        }
    }
    
    public PlayerScoreboardTemplateBuilder(final String key, final AnimatedScoreboard plugin) {
        this.key = key;
        this.plugin = plugin;
    }
}
