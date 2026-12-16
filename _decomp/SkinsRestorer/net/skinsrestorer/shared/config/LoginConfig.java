// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.Comment;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class LoginConfig implements SettingsHolder
{
    @Comment({ "Stops the process of setting a skin if the LoginEvent was canceled by an AntiBot plugin.", "[?] Unsure? leave this true for better performance." })
    public static final Property<Boolean> NO_SKIN_IF_LOGIN_CANCELED;
    @Comment({ "This will make SkinsRestorer always apply the skin even if the player joins as premium on an online mode server." })
    public static final Property<Boolean> ALWAYS_APPLY_PREMIUM;
    
    static {
        NO_SKIN_IF_LOGIN_CANCELED = PropertyInitializer.newProperty("login.noSkinIfLoginCanceled", true);
        ALWAYS_APPLY_PREMIUM = PropertyInitializer.newProperty("login.alwaysApplyPremium", false);
    }
}
