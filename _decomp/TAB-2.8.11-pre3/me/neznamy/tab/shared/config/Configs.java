// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.config;

import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.io.File;
import java.util.List;
import me.neznamy.tab.shared.TAB;

public class Configs
{
    private TAB tab;
    public ConfigurationFile config;
    public boolean collisionRule;
    public List<String> revertedCollision;
    public List<String> removeStrings;
    public ConfigurationFile animation;
    public ConfigurationFile bossbar;
    public boolean BossBarEnabled;
    public ConfigurationFile translation;
    public String reloadFailed;
    public ConfigurationFile premiumconfig;
    public ConfigurationFile playerdata;
    
    public Configs(final TAB tab) {
        this.reloadFailed = "&4Failed to reload, file %file% has broken syntax. Check console for more info.";
        this.tab = tab;
    }
    
    public void loadFiles() throws Exception {
        final ClassLoader loader = Configs.class.getClassLoader();
        this.removeAdvancedConfig();
        this.loadConfig();
        this.animation = new YamlConfigurationFile(loader.getResourceAsStream("animations.yml"), new File(this.tab.getPlatform().getDataFolder(), "animations.yml"));
        this.loadBossbar();
        this.translation = new YamlConfigurationFile(loader.getResourceAsStream("translation.yml"), new File(this.tab.getPlatform().getDataFolder(), "translation.yml"));
        this.reloadFailed = this.translation.getString("reload-failed", "&4Failed to reload, file %file% has broken syntax. Check console for more info.");
        if (this.tab.isPremium()) {
            this.premiumconfig = new YamlConfigurationFile(loader.getResourceAsStream("premiumconfig.yml"), new File(this.tab.getPlatform().getDataFolder(), "premiumconfig.yml"));
            this.tab.getPlatform().convertConfig(this.premiumconfig);
        }
    }
    
    private void removeAdvancedConfig() {
        final File f = new File(this.tab.getPlatform().getDataFolder(), "advancedconfig.yml");
        if (f.exists()) {
            final List<String> fileLines = this.readAllLines(f);
            final File config = new File(this.tab.getPlatform().getDataFolder(), "config.yml");
            for (final String line : fileLines) {
                if (!line.startsWith("#")) {
                    this.write(config, line);
                }
            }
            f.delete();
        }
    }
    
    public void loadConfig() throws Exception {
        final String source = this.tab.getPlatform().getSeparatorType().equals("world") ? "bukkitconfig.yml" : "bungeeconfig.yml";
        this.config = new YamlConfigurationFile(Configs.class.getClassLoader().getResourceAsStream(source), new File(this.tab.getPlatform().getDataFolder(), "config.yml"), Arrays.asList("# Detailed explanation of all options available at https://github.com/NEZNAMY/TAB/wiki/config.yml", ""));
        this.tab.getPlatform().convertConfig(this.config);
        this.collisionRule = this.config.getBoolean("enable-collision", true);
        this.removeStrings = new ArrayList<String>();
        for (final String s : this.config.getStringList("placeholders.remove-strings", Arrays.asList("[] ", "< > "))) {
            this.removeStrings.add(s.replace('&', '§'));
        }
        this.revertedCollision = this.config.getStringList("revert-collision-rule-in-" + this.tab.getPlatform().getSeparatorType() + "s", Arrays.asList("reverted" + this.tab.getPlatform().getSeparatorType()));
        this.tab.debugMode = (boolean)this.getSecretOption("debug", false);
        final Set<Object> groups = this.config.getConfigurationSection("Groups").keySet();
        if (groups.size() < 2) {
            return;
        }
        final Map<Object, Object> sharedProperties = new HashMap<Object, Object>(this.config.getConfigurationSection("Groups." + groups.toArray()[0]));
        for (final Object groupSettings : this.config.getConfigurationSection("Groups").values()) {
            final Map<String, Object> group = (Map<String, Object>)groupSettings;
            if (group == null) {
                continue;
            }
            for (final Map.Entry<Object, Object> sharedProperty : new HashSet(sharedProperties.entrySet())) {
                final String property = sharedProperty.getKey().toString();
                if (!group.containsKey(property) || !String.valueOf(group.get(property)).equals(sharedProperty.getValue())) {
                    sharedProperties.remove(property);
                }
            }
        }
        for (final Object property2 : sharedProperties.keySet()) {
            this.tab.print('9', "Hint: All of your groups have the same value of \"&d" + property2 + "&9\" set. Delete it from all groups and add it only to _OTHER_ for cleaner and smaller config.");
        }
    }
    
    public void loadBossbar() throws Exception {
        this.bossbar = new YamlConfigurationFile(Configs.class.getClassLoader().getResourceAsStream("bossbar.yml"), new File(this.tab.getPlatform().getDataFolder(), "bossbar.yml"));
        this.tab.getPlatform().convertConfig(this.bossbar);
        if (this.bossbar.hasConfigOption("enabled")) {
            this.tab.getErrorManager().startupWarn("You are using old bossbar config, please make a backup of the file and delete it to get new file.");
            this.BossBarEnabled = false;
            return;
        }
        this.BossBarEnabled = this.bossbar.getBoolean("bossbar-enabled", false);
    }
    
    public Object getSecretOption(final String path, final Object defaultValue) {
        if (this.config == null) {
            return defaultValue;
        }
        final Object value = this.config.getObject(path);
        return (value == null) ? defaultValue : value;
    }
    
    public List<String> getPlayerData(final String key) {
        if (this.playerdata == null) {
            final File file = new File(this.tab.getPlatform().getDataFolder(), "playerdata.yml");
            try {
                if (!file.exists()) {
                    file.createNewFile();
                }
                this.playerdata = new YamlConfigurationFile(null, file);
            }
            catch (final Exception e) {
                this.tab.getErrorManager().criticalError("Failed to load playerdata.yml", e);
                return new ArrayList<String>();
            }
        }
        return this.playerdata.getStringList(key, new ArrayList<String>());
    }
    
    public String getWorldGroupOf(final String world) {
        final Map<String, Object> worlds = this.config.getConfigurationSection("per-" + this.tab.getPlatform().getSeparatorType() + "-settings");
        if (worlds.isEmpty()) {
            return world;
        }
        for (final String worldGroup : worlds.keySet()) {
            for (final String localWorld : worldGroup.split((String)this.getSecretOption("multi-world-separator", "-"))) {
                if (localWorld.equalsIgnoreCase(world)) {
                    return worldGroup;
                }
            }
        }
        return world;
    }
    
    public List<String> readAllLines(final File file) {
        final List<String> list = new ArrayList<String>();
        try {
            final BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                list.add(line);
            }
            br.close();
        }
        catch (final Exception ex) {
            this.tab.getErrorManager().criticalError("Failed to read file " + file, ex);
        }
        return list;
    }
    
    public void write(final File f, final String line) {
        try {
            final BufferedWriter buf = new BufferedWriter(new FileWriter(f, true));
            buf.write(line + System.getProperty("line.separator"));
            buf.close();
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
    }
}
