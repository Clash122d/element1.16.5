// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.ability.sound;

import java.util.HashMap;
import org.bukkit.Location;
import me.simplicitee.project.addons.ProjectAddons;
import com.projectkorra.projectkorra.attribute.Attribute;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import java.util.Map;
import com.projectkorra.projectkorra.ability.AddonAbility;

public class VocalMimicry extends SoundAbility implements AddonAbility
{
    private static final Map<Player, Sound> SELECTED;
    @Attribute("Volume")
    private final float volume;
    @Attribute("Pitch")
    private final float pitch;
    private final Sound sound;
    
    public VocalMimicry(final Player player) {
        super(player);
        this.volume = (float)ProjectAddons.instance.getConfig().getDouble("Abilities.Air.VocalMimicry.Volume");
        this.pitch = (float)ProjectAddons.instance.getConfig().getDouble("Abilities.Air.VocalMimicry.Pitch");
        this.sound = VocalMimicry.SELECTED.getOrDefault(player, Sound.BLOCK_NOTE_BLOCK_BASS);
        this.start();
    }
    
    public static void selectSound(final Player player, final Sound sound) {
        VocalMimicry.SELECTED.put(player, sound);
    }
    
    public void progress() {
        this.player.getWorld().playSound(this.player.getEyeLocation().add(this.player.getEyeLocation().getDirection().normalize()), this.sound, this.volume, this.pitch);
        this.remove();
    }
    
    public boolean isSneakAbility() {
        return true;
    }
    
    public boolean isHarmlessAbility() {
        return true;
    }
    
    public long getCooldown() {
        return 0L;
    }
    
    public String getName() {
        return "VocalMimicry";
    }
    
    public Location getLocation() {
        return this.player.getEyeLocation();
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
    
    public boolean isEnabled() {
        return ProjectAddons.instance.getConfig().getBoolean("Abilities.Air.VocalMimicry.Enabled");
    }
    
    public String getDescription() {
        return "Manipulate the vibration of the air molecules exiting your mouth to mimic the sound of anything! To select what sound you want to make, type `@vocalsound <sound>` in chat.";
    }
    
    public String getInstructions() {
        return "sneak to shout";
    }
    
    static {
        SELECTED = new HashMap<Player, Sound>();
    }
}
