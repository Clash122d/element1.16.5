// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.config;

import net.skinsrestorer.shadow.configme.properties.PropertyInitializer;
import net.skinsrestorer.shadow.configme.configurationdata.CommentsConfiguration;
import net.skinsrestorer.shadow.configme.Comment;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.configme.SettingsHolder;

public class ServerConfig implements SettingsHolder
{
    @Comment({ "Disabling this will stop SkinsRestorer from changing skins when a player loads a server resource pack.", "When a player loads a server resource pack, their skin is reset. By default, SkinsRestorer reapplies the skin when the player reports that the resource pack has been loaded or an error has occurred." })
    public static final Property<Boolean> RESOURCE_PACK_FIX;
    @Comment({ "Dismounts a mounted (on a horse, or sitting) player when their skin is updated, preventing players from becoming desynced.", "File override = ./plugins/SkinsRestorer/disableDismountPlayer.txt" })
    public static final Property<Boolean> DISMOUNT_PLAYER_ON_UPDATE;
    @Comment({ "Remounts a player that was dismounted after a skin update (above option must be true).", "Disabling this is only recommended if you use plugins that allow you ride other players, or use sit. Otherwise you could get errors or players could be kicked for flying.", "File override = ./plugins/SkinsRestorer/disableRemountPlayer.txt" })
    public static final Property<Boolean> REMOUNT_PLAYER_ON_UPDATE;
    @Comment({ "Dismounts all passengers mounting a player (such as plugins that let you ride another player), preventing those players from becoming desynced.", "File override = ./plugins/SkinsRestorer/enableDismountEntities.txt" })
    public static final Property<Boolean> DISMOUNT_PASSENGERS_ON_UPDATE;
    
    @Override
    public void registerComments(final CommentsConfiguration conf) {
        conf.setComment("server", "\n", "\n##########", "\n# Server #", "\n##########", "\n", "Change server specific settings here.");
    }
    
    static {
        RESOURCE_PACK_FIX = PropertyInitializer.newProperty("server.resourcePackFix", true);
        DISMOUNT_PLAYER_ON_UPDATE = PropertyInitializer.newProperty("server.dismountPlayerOnSkinUpdate", true);
        REMOUNT_PLAYER_ON_UPDATE = PropertyInitializer.newProperty("server.remountPlayerOnSkinUpdate", true);
        DISMOUNT_PASSENGERS_ON_UPDATE = PropertyInitializer.newProperty("server.dismountPassengersOnSkinUpdate", false);
    }
}
