// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import java.util.List;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class GUIConfig implements SettingsHolder
{
    public static final Property<Boolean> CUSTOM_GUI_ENABLED;
    public static final Property<Boolean> CUSTOM_GUI_ONLY;
    public static final Property<List<String>> CUSTOM_GUI_SKINS;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("customGUI", "\n", "Custom skins for the /skins GUI.", "This setting will allow custom skins to be shown in the GUI.", "customGUI.showOnlyCustomGUI will allow only custom skins from customGUI.list to show up in the GUI.");
    }
    
    static {
        CUSTOM_GUI_ENABLED = PropertyInitializer.newProperty("customGUI.enabled", true);
        CUSTOM_GUI_ONLY = PropertyInitializer.newProperty("customGUI.showOnlyCustomGUI", false);
        CUSTOM_GUI_SKINS = PropertyInitializer.newListProperty("customGUI.list", "xknat", "pistonmaster");
    }
}
