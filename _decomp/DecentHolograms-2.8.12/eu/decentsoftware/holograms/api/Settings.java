// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api;

import com.google.common.collect.ImmutableMap;
import lombok.Generated;
import java.util.Iterator;
import org.bukkit.configuration.ConfigurationSection;
import java.util.HashMap;
import eu.decentsoftware.holograms.api.utils.config.CFG;
import java.util.Map;
import eu.decentsoftware.holograms.api.utils.config.Key;
import eu.decentsoftware.holograms.api.utils.config.FileConfig;

public final class Settings
{
    private static final DecentHolograms DECENT_HOLOGRAMS;
    private static final FileConfig CONFIG;
    @Key("update-checker")
    public static boolean CHECK_FOR_UPDATES;
    @Key(value = "click-cooldown", min = 1.0, max = 300.0)
    public static int CLICK_COOLDOWN;
    @Key("defaults.text")
    public static String DEFAULT_TEXT;
    @Key("defaults.down-origin")
    public static boolean DEFAULT_DOWN_ORIGIN;
    @Key(value = "defaults.height.text", min = 0.0, max = 2.5)
    public static double DEFAULT_HEIGHT_TEXT;
    @Key(value = "defaults.height.icon", min = 0.0, max = 2.5)
    public static double DEFAULT_HEIGHT_ICON;
    @Key(value = "defaults.height.head", min = 0.0, max = 2.5)
    public static double DEFAULT_HEIGHT_HEAD;
    @Key(value = "defaults.height.smallhead", min = 0.0, max = 2.5)
    public static double DEFAULT_HEIGHT_SMALLHEAD;
    @Key(value = "defaults.display-range", min = 1.0, max = 48.0)
    public static int DEFAULT_DISPLAY_RANGE;
    @Key(value = "defaults.update-range", min = 1.0, max = 48.0)
    public static int DEFAULT_UPDATE_RANGE;
    @Key(value = "defaults.update-interval", min = 1.0, max = 1200.0)
    public static int DEFAULT_UPDATE_INTERVAL;
    @Key(value = "defaults.lru-cache-size", min = 5.0, max = 10000.0)
    public static int DEFAULT_LRU_CACHE_SIZE;
    @Key("allow-placeholders-inside-animations")
    public static boolean ALLOW_PLACEHOLDERS_INSIDE_ANIMATIONS;
    @Key("update-visibility-on-teleport")
    public static boolean UPDATE_VISIBILITY_ON_TELEPORT;
    @Key("holograms-eye-level-positioning")
    public static boolean HOLOGRAMS_EYE_LEVEL_POSITIONING;
    public static Map<String, String> CUSTOM_REPLACEMENTS;
    
    public static void reload() {
        Settings.CONFIG.reload();
        CFG.load(Settings.DECENT_HOLOGRAMS.getPlugin(), Settings.class, Settings.CONFIG.getFile());
        final ConfigurationSection customReplacementsSection = Settings.CONFIG.getConfigurationSection("custom-replacements");
        if (customReplacementsSection != null) {
            final Map<String, String> replacements = new HashMap<String, String>();
            for (final String key : customReplacementsSection.getKeys(false)) {
                if (!customReplacementsSection.isString(key)) {
                    continue;
                }
                replacements.put(key, customReplacementsSection.getString(key));
            }
            Settings.CUSTOM_REPLACEMENTS = replacements;
        }
    }
    
    public static FileConfig getConfig() {
        return Settings.CONFIG;
    }
    
    @Generated
    private Settings() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        DECENT_HOLOGRAMS = DecentHologramsAPI.get();
        CONFIG = new FileConfig(Settings.DECENT_HOLOGRAMS.getPlugin(), "config.yml");
        Settings.CHECK_FOR_UPDATES = true;
        Settings.CLICK_COOLDOWN = 1;
        Settings.DEFAULT_TEXT = "Blank Line";
        Settings.DEFAULT_DOWN_ORIGIN = false;
        Settings.DEFAULT_HEIGHT_TEXT = 0.3;
        Settings.DEFAULT_HEIGHT_ICON = 0.6;
        Settings.DEFAULT_HEIGHT_HEAD = 0.75;
        Settings.DEFAULT_HEIGHT_SMALLHEAD = 0.6;
        Settings.DEFAULT_DISPLAY_RANGE = 48;
        Settings.DEFAULT_UPDATE_RANGE = 48;
        Settings.DEFAULT_UPDATE_INTERVAL = 20;
        Settings.DEFAULT_LRU_CACHE_SIZE = 500;
        Settings.ALLOW_PLACEHOLDERS_INSIDE_ANIMATIONS = false;
        Settings.UPDATE_VISIBILITY_ON_TELEPORT = false;
        Settings.HOLOGRAMS_EYE_LEVEL_POSITIONING = false;
        Settings.CUSTOM_REPLACEMENTS = (Map<String, String>)ImmutableMap.builder().put((Object)"[x]", (Object)"\u2588").put((Object)"[X]", (Object)"\u2588").put((Object)"[/]", (Object)"\u258c").put((Object)"[,]", (Object)"\u2591").put((Object)"[,,]", (Object)"\u2592").put((Object)"[,,,]", (Object)"\u2593").put((Object)"[p]", (Object)"\u2022").put((Object)"[P]", (Object)"\u2022").put((Object)"[|]", (Object)"\u23b9").build();
    }
}
