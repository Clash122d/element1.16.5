// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Sounds;

import net.Zrips.CMILib.CMILib;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.bukkit.Location;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.Sound;
import java.util.HashMap;

public class CMISound
{
    private static HashMap<String, Sound> soundsByname;
    private String rawName;
    private Sound sound;
    private float pitch;
    private float volume;
    private boolean enabled;
    
    public CMISound(final String name) {
        this(name, 1.0f, 1.0f);
    }
    
    public CMISound(String name, float volume, float pitch) {
        this.rawName = null;
        this.sound = null;
        this.pitch = 1.0f;
        this.volume = 1.0f;
        this.enabled = true;
        if (name == null || name.isEmpty()) {
            return;
        }
        if (name.contains(":")) {
            final String[] split = name.split(":");
            name = split[0];
            if (split.length > 1) {
                try {
                    volume = Float.parseFloat(split[1]);
                }
                catch (final Exception ex) {}
            }
            if (split.length > 2) {
                try {
                    pitch = Float.parseFloat(split[2]);
                }
                catch (final Exception ex2) {}
            }
        }
        this.volume = volume;
        this.pitch = pitch;
        name = name.toLowerCase().replace("_", "");
        this.rawName = name;
        if (CMISound.soundsByname.isEmpty()) {
            for (final Sound one : Sound.values()) {
                CMISound.soundsByname.put(one.name().toLowerCase().replace("_", ""), one);
            }
        }
        this.sound = CMISound.soundsByname.get(name);
        if (this.sound == null) {
            for (final Map.Entry<String, Sound> one2 : CMISound.soundsByname.entrySet()) {
                if (one2.getKey().contains(name)) {
                    this.sound = one2.getValue();
                }
            }
        }
        if (this.sound != null) {
            this.rawName = this.sound.toString();
        }
    }
    
    public Sound getSound() {
        return this.sound;
    }
    
    public CMISound setSound(final Sound sound) {
        this.sound = sound;
        return this;
    }
    
    public CMISound play(final Location loc) {
        if (!this.enabled) {
            return this;
        }
        if (this.sound == null) {
            return this;
        }
        CMIScheduler.runTask(() -> loc.getWorld().playSound(loc, this.sound, this.volume, this.pitch));
        return this;
    }
    
    public CMISound play(final Player player) {
        if (!this.enabled) {
            return this;
        }
        if (this.sound == null) {
            return this;
        }
        if (player == null) {
            return this;
        }
        CMILib.getInstance().getReflectionManager().playSound(player, player.getLocation(), this.sound, this.volume, this.pitch);
        return this;
    }
    
    public float getPitch() {
        return this.pitch;
    }
    
    public CMISound setPitch(final float pitch) {
        this.pitch = pitch;
        return this;
    }
    
    public float getVolume() {
        return this.volume;
    }
    
    public CMISound setVolume(final float volume) {
        this.volume = volume;
        return this;
    }
    
    public String getRawName() {
        return this.rawName;
    }
    
    @Override
    public String toString() {
        return (this.sound == null) ? "Unknown" : (this.sound.toString() + ":" + fmt(this.volume) + ":" + fmt(this.pitch));
    }
    
    private static String fmt(final float d) {
        return String.format("%s", d);
    }
    
    public boolean isEnabled() {
        return this.enabled;
    }
    
    public void setEnabled(final boolean enabled) {
        this.enabled = enabled;
    }
    
    static {
        CMISound.soundsByname = new HashMap<String, Sound>();
    }
}
