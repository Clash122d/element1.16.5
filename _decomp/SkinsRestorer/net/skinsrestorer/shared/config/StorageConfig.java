// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.ListProperty;
import net.skinsrestorer.shared.utils.FluentList;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.shadow.configme.properties.convertresult.ConvertErrorRecorder;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import net.skinsrestorer.shadow.configme.Comment;
import java.util.List;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class StorageConfig implements SettingsHolder
{
    public static final Property<Boolean> DEFAULT_SKINS_ENABLED;
    public static final Property<Boolean> DEFAULT_SKINS_PREMIUM;
    public static final Property<List<String>> DEFAULT_SKINS;
    @Comment({ "<!! Warning !!>", "Enable this will require players to run \"/skin update\" to update their skin." })
    public static final Property<Boolean> DISALLOW_AUTO_UPDATE_SKIN;
    @Comment({ "Time that skins are stored in the database before we request again (in minutes).", "[?] A value of 0 will disable auto updating of skins and players will need to manual run /skin update.", "[!] Lowering this value will increase the amount of requests which could be a problem on large servers." })
    public static final Property<Integer> SKIN_EXPIRES_AFTER;
    @Comment({ "How long we should cache the UUIDs of players (in minutes)." })
    public static final Property<Integer> UUID_EXPIRES_AFTER;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("storage", "\n", "\n###########", "\n# Storage #", "\n###########", "\n", "Here you can design the plugin the way you want it.", "\n", "Enable or disable default skins", "applyForPremium: false will only put a skin on skinless/steve players.", "If there is more than one, the plugin will choose a random one.", "[?] Supports custom & url.png skins, read SkinFile Generator below. [?]");
    }
    
    static {
        DEFAULT_SKINS_ENABLED = PropertyInitializer.newProperty("storage.defaultSkins.enabled", false);
        DEFAULT_SKINS_PREMIUM = PropertyInitializer.newProperty("storage.defaultSkins.applyForPremium", false);
        DEFAULT_SKINS = new ListProperty("storage.defaultSkins.list", (PropertyType<Object>)new PropertyType<String>() {
            @Nullable
            @Override
            public String convert(@Nullable final Object object, @NotNull final ConvertErrorRecorder errorRecorder) {
                return (object == null) ? null : object.toString().replace(".skin", "");
            }
            
            @Nullable
            @Override
            public Object toExportValue(final String value) {
                return value;
            }
        }, (List<Object>)FluentList.of("xknat", "pistonmaster"));
        DISALLOW_AUTO_UPDATE_SKIN = PropertyInitializer.newProperty("storage.disallowAutoUpdateSkin", false);
        SKIN_EXPIRES_AFTER = PropertyInitializer.newProperty("storage.skinExpiresAfter", 15);
        UUID_EXPIRES_AFTER = PropertyInitializer.newProperty("storage.uuidExpiresAfter", 60);
    }
}
