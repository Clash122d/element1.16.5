// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import net.skinsrestorer.shadow.configme.Comment;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class DevConfig implements SettingsHolder
{
    @Comment({ "Enable to start receiving debug messages about api requests & more." })
    public static final Property<Boolean> DEBUG;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("dev", "\n", "Updater Settings", "<!! Warning !!>", "Using outdated version void's support, compatibility & stability.", "\n", "To block all types of automatic updates (which can risk keeping an exploit):", "Create a file called 'noupdate.txt' in the plugin directory (./plugins/SkinsRestorer/ )", "\n", "\n################", "\n# DEV's corner #", "\n################", "\n", "Enable these on the dev's request");
    }
    
    static {
        DEBUG = PropertyInitializer.newProperty("dev.debug", false);
    }
}
