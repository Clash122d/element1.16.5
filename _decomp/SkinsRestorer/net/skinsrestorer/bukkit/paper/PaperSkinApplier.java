// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.bukkit.paper;

import com.destroystokyo.paper.profile.PlayerProfile;
import com.destroystokyo.paper.profile.ProfileProperty;
import net.skinsrestorer.api.property.SkinProperty;
import org.bukkit.entity.Player;

public class PaperSkinApplier
{
    public static void applySkin(final Player player, final SkinProperty property) {
        final PlayerProfile profile = player.getPlayerProfile();
        profile.getProperties().removeIf(profileProperty -> profileProperty.getName().equals("textures"));
        profile.getProperties().add(new ProfileProperty("textures", property.getValue(), property.getSignature()));
        player.setPlayerProfile(profile);
    }
    
    public static boolean hasProfileMethod() {
        try {
            Player.class.getMethod("setPlayerProfile", PlayerProfile.class);
            return true;
        }
        catch (final ReflectiveOperationException e) {
            return false;
        }
    }
}
