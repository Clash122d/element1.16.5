// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.Comment;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class APIConfig implements SettingsHolder
{
    @Comment({ "Here you can fill in your APIKey for lower MineSkin request times.", "Key can be requested from https://mineskin.org/apikey", "[?] A key is not required, but recommended." })
    public static final Property<String> MINESKIN_API_KEY;
    
    static {
        MINESKIN_API_KEY = PropertyInitializer.newProperty("api.mineskinAPIKey", "key");
    }
}
