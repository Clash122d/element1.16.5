// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.properties.types.PropertyType;
import net.skinsrestorer.shadow.configme.properties.TypeBasedProperty;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import net.skinsrestorer.shadow.configme.Comment;
import java.util.Locale;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class MessageConfig implements SettingsHolder
{
    @Comment({ "A locale code for the locale you want to use by default for messages and commands.", "Has to be a string separated by an underscore." })
    public static final Property<Locale> LOCALE;
    @Comment({ "A locale code for the messages and commands sent to the console.", "This is useful if you want to use a different locale for the console than for players.", "We recommend keeping this at the default value because we mostly only provide support in English.", "Has to be a string separated by an underscore." })
    public static final Property<Locale> CONSOLE_LOCALE;
    @Comment({ "Disable the message prefix in SkinsRestorer messages." })
    public static final Property<Boolean> DISABLE_PREFIX;
    @Comment({ "Every message sent by the plugin will use the players client locale if a translation is available.", "If disabled, the config locale will be used instead." })
    public static final Property<Boolean> PER_ISSUER_LOCALE;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("messages", "\n", "\n##########", "\n# Locale #", "\n##########", "\n", "Translation & message options here", "To learn more about translations and how to make custom translations, visit: https://skinsrestorer.net/docs/configuration/locale-translations");
    }
    
    static {
        LOCALE = new TypeBasedProperty<Locale>("messages.locale", Locale.ENGLISH, LocaleProperty.instance());
        CONSOLE_LOCALE = new TypeBasedProperty<Locale>("messages.consoleLocale", Locale.ENGLISH, LocaleProperty.instance());
        DISABLE_PREFIX = PropertyInitializer.newProperty("messages.disablePrefix", false);
        PER_ISSUER_LOCALE = PropertyInitializer.newProperty("messages.perIssuerLocale", true);
    }
}
