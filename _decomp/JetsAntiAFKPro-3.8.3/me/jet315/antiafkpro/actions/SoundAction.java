// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import org.bukkit.entity.Player;
import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.logging.Level;
import org.bukkit.Bukkit;
import org.bukkit.Sound;

public class SoundAction extends Action
{
    private Sound sound;
    private float volume;
    private float pitch;
    
    public SoundAction(final ActionType actionType, final String str) {
        super(actionType, str);
        try {
            String s = str;
            if (str.contains(":")) {
                final String[] split = str.split(":");
                if (split.length >= 2) {
                    s = split[0];
                    this.volume = Float.parseFloat(split[1]);
                    this.pitch = Float.parseFloat(split[2]);
                }
                else {
                    s = split[0];
                }
            }
            this.sound = Sound.valueOf(s);
        }
        catch (final IllegalArgumentException ex) {
            Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > INVALID SOUND SETTING: '" + str + "' Not found");
        }
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        final Player player = afkPlayer.getPlayer();
        if (this.sound != null) {
            player.playSound(player.getLocation(), this.sound, this.volume, this.pitch);
            return true;
        }
        Bukkit.getLogger().log(Level.INFO, "JetsAntiAFKPro > INVALID SOUND SETTING: '" + this.getActionArgument() + "' Not found");
        return false;
    }
}
