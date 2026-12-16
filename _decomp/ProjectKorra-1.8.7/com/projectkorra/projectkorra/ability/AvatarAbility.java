// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.ability;

import com.projectkorra.projectkorra.Element;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.Sound;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public abstract class AvatarAbility extends ElementalAbility
{
    public AvatarAbility(final Player player) {
        super(player);
    }
    
    public static void playAvatarSound(final Location loc) {
        if (CoreAbility.getConfig().getBoolean("Abilities.Avatar.AvatarState.PlaySound")) {
            final float volume = (float)CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Sound.Volume");
            final float pitch = (float)CoreAbility.getConfig().getDouble("Abilities.Avatar.AvatarState.Sound.Pitch");
            Sound sound = Sound.BLOCK_ANVIL_LAND;
            try {
                sound = Sound.valueOf(CoreAbility.getConfig().getString("Abilities.Avatar.AvatarState.Sound.Sound"));
            }
            catch (final IllegalArgumentException exception) {
                ProjectKorra.log.warning("Your current value for 'Abilities.Avatar.AvatarState.Sound.Sound' is not valid.");
            }
            finally {
                loc.getWorld().playSound(loc, sound, volume, pitch);
            }
        }
    }
    
    @Override
    public boolean isIgniteAbility() {
        return false;
    }
    
    @Override
    public boolean isExplosiveAbility() {
        return false;
    }
    
    @Override
    public final Element getElement() {
        return Element.AVATAR;
    }
    
    public boolean requireAvatar() {
        return true;
    }
}
