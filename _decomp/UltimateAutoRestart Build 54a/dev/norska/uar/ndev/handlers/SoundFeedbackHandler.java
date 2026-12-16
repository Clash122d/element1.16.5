// 
// Decompiled by Procyon v0.6.0
// 

package dev.norska.uar.ndev.handlers;

import org.bukkit.Sound;
import dev.norska.uar.ndev.objects.SoundObject;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import dev.norska.uar.UltimateAutoRestart;

public class SoundFeedbackHandler
{
    public void playSound(final UltimateAutoRestart main, final CommandSender cms, final String sound) {
        try {
            if (cms instanceof Player) {
                final Player p = (Player)cms;
                if (main.getNHandler().getCacheHandler().getSoundMap().get(sound).getEnabled()) {
                    p.playSound(p.getLocation(), Sound.valueOf(main.getNHandler().getCacheHandler().getSoundMap().get(sound).getName()), main.getNHandler().getCacheHandler().getSoundMap().get(sound).getVolume(), main.getNHandler().getCacheHandler().getSoundMap().get(sound).getPitch());
                }
            }
        }
        catch (final Exception ex) {
            main.getNHandler().getMessageFeedbackHandler().sendConsoleMessage("ERROR_SOUND", main.prefix, sound.toUpperCase());
        }
    }
}
