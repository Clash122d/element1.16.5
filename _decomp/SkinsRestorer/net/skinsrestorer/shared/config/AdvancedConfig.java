// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import net.skinsrestorer.shadow.configme.Comment;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class AdvancedConfig implements SettingsHolder
{
    @Comment({ "<!! Warning !!>", "Enabling this will stop SkinsRestorer to change skins on join.", "Handy for when you want run /skin apply to apply skin after texturepack popup" })
    public static final Property<Boolean> DISABLE_ON_JOIN_SKINS;
    @Comment({ "<!! Warning !!>", "This enables the PaperMC join event integration that allows instant skins on join.", "It is recommended over the fallback listener because it is smoother and should not lag the server.", "It also fixes all resource pack skin apply issues.", "If your players are experiencing extremely long loading screens, try disabling this." })
    public static final Property<Boolean> ENABLE_PAPER_JOIN_LISTENER;
    @Comment({ "<!! Warning !!>", "This enables the PaperMC async tab event integration that allows async command tab completions.", "It is recommended over the bukkit command system as tab completions will not lag the server using it.", "Only disable this if you're overriding a SkinsRestorer command like /skin with a different plugin." })
    public static final Property<Boolean> ENABLE_PAPER_ASYNC_TAB_LISTENER;
    @Comment({ "<!! Warning !!>", "When enabled if a skin gets applied on the proxy, the new texture will be forwarded to the backend as well.", "This is optional sometimes as the backend may pick up the new one of the proxy.", "It is recommended though to **KEEP THIS ON** because it keeps the backend data in sync.", "This feature is required for solutions like RedisBungee and also fixes bugs in some cases." })
    public static final Property<Boolean> FORWARD_TEXTURES;
    @Comment({ "<!! Warning !!>", "When enabled SkinsRestorer will not try to connect to any web server, which means the follow things won't work:", "Getting new skins from Mojang, looking up uuids of players, skin url, update checking and more.", "SkinsRestorer will only be able to access already downloaded skins.", "This is useful for servers that are not connected to the internet or have a firewall blocking connections." })
    public static final Property<Boolean> NO_CONNECTIONS;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("advanced", "\n", "\n###############", "\n# Danger Zone #", "\n###############", "\n", "ABSOLUTELY DO NOT CHANGE SETTINGS HERE IF YOU DO NOT KNOW WHAT YOU DO!");
    }
    
    static {
        DISABLE_ON_JOIN_SKINS = PropertyInitializer.newProperty("advanced.disableOnJoinSkins", false);
        ENABLE_PAPER_JOIN_LISTENER = PropertyInitializer.newProperty("advanced.enablePaperJoinListener", true);
        ENABLE_PAPER_ASYNC_TAB_LISTENER = PropertyInitializer.newProperty("advanced.enablePaperAsyncTabListener", true);
        FORWARD_TEXTURES = PropertyInitializer.newProperty("advanced.forwardTextures", true);
        NO_CONNECTIONS = PropertyInitializer.newProperty("advanced.noConnections", false);
    }
}
