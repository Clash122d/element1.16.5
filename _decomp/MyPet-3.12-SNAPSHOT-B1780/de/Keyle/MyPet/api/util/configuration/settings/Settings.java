// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.configuration.settings;

import java.util.Collections;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

public class Settings
{
    String name;
    Map<String, Setting> settingsMap;
    Set<Setting> settings;
    
    public Settings(final String flagName) {
        this.settingsMap = new HashMap<String, Setting>();
        this.settings = new HashSet<Setting>();
        this.name = flagName;
    }
    
    public void load(final String settingsString) {
        final String[] split;
        final String[] settingStrings = split = settingsString.split(":");
        for (final String settingString : split) {
            if (settingString.contains("=")) {
                final String[] keyValue = settingString.split("=", 2);
                final Setting setting = new Setting(keyValue[0], keyValue[1]);
                this.settingsMap.put(setting.key.toLowerCase(), setting);
                this.settings.add(setting);
            }
            else {
                final Setting setting2 = new Setting(settingString);
                this.settings.add(setting2);
            }
        }
    }
    
    public String getName() {
        return this.name;
    }
    
    public Map<String, Setting> map() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends Setting>)this.settingsMap);
    }
    
    public Set<Setting> all() {
        return Collections.unmodifiableSet((Set<? extends Setting>)this.settings);
    }
    
    @Override
    public String toString() {
        return "Settings{name='" + this.name + '\'' + ", settings=" + this.settings + '}';
    }
}
