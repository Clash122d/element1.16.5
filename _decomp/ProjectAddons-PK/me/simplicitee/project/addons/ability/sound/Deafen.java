// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import org.bukkit.Location;
import org.bukkit.Note;
import org.bukkit.Instrument;
import org.bukkit.util.Vector;
import org.bukkit.entity.Entity;
import com.projectkorra.projectkorra.ability.Ability;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.attribute.Attribute;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class Deafen extends SoundAbility implements AddonAbility
{
    @Attribute("Duration")
    private long duration;
    @Attribute("Cooldown")
    private long cooldown;
    private Player target;
    
    public Deafen(final Player player) {
        super(player);
        final Entity e = GeneralMethods.getTargetedEntity(player, 10.0);
        if (e instanceof final Player targetPlayer) {
            this.target = targetPlayer;
            this.duration = ProjectAddons.instance.getConfig().getLong("Abilities.Air.Deafen.Duration");
            this.cooldown = ProjectAddons.instance.getConfig().getLong("Abilities.Air.Deafen.Cooldown");
            this.bPlayer.addCooldown((Ability)this);
            this.start();
        }
    }
    
    public void progress() {
        if (!this.player.isOnline() || this.player.isDead()) {
            this.remove();
            return;
        }
        if (this.getStartTime() + this.duration < System.currentTimeMillis()) {
            this.remove();
            return;
        }
        if (!this.player.isSneaking()) {
            this.remove();
            return;
        }
        final Entity e = GeneralMethods.getTargetedEntity(this.player, 10.0);
        if (e == null || e.getEntityId() != this.target.getEntityId()) {
            this.remove();
            return;
        }
        for (int i = 0; i < 2; ++i) {
            this.target.playNote(this.target.getEyeLocation().add(new Vector(Math.random(), Math.random(), Math.random())), Instrument.BASS_GUITAR, Note.sharp(i, Note.Tone.F));
            this.target.playNote(this.target.getEyeLocation().add(new Vector(Math.random(), Math.random(), Math.random())), Instrument.PIANO, Note.sharp(i, Note.Tone.F));
            this.target.playNote(this.target.getEyeLocation().add(new Vector(Math.random(), Math.random(), Math.random())), Instrument.FLUTE, Note.sharp(i, Note.Tone.F));
        }
    }
    
    public boolean isSneakAbility() {
        return false;
    }
    
    public boolean isHarmlessAbility() {
        return false;
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public String getName() {
        return "Deafen";
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void load() {
    }
    
    public void stop() {
    }
    
    public String getAuthor() {
        return "Simplicitee";
    }
    
    public String getVersion() {
        return ProjectAddons.instance.version();
    }
    
    public String getDescription() {
        return "Temporarily cause another player to go deaf by cancelling the sound waves around them!";
    }
    
    public String getInstructions() {
        return "Sneak while looking at a player";
    }
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.Deafen.Enabled");
    }
}
