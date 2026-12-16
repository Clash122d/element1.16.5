// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons;

import com.projectkorra.projectkorra.GeneralMethods;
import org.bukkit.Location;

public class CustomMethods
{
    private final ProjectAddons plugin;
    private final String[] lightning;
    
    public CustomMethods(final ProjectAddons plugin) {
        this.lightning = new String[] { "e6efef", "03d2d2", "33e6ff", "03d2d2", "03d2d2", "33e6ff", "03d2d2", "33e6ff", "33e6ff" };
        this.plugin = plugin;
    }
    
    public ProjectAddons getPlugin() {
        return this.plugin;
    }
    
    public void playLightningParticles(final Location loc, final int amount, final double xOff, final double yOff, final double zOff) {
        final int i = (int)Math.floor(Math.random() * (this.lightning.length - 1));
        GeneralMethods.displayColoredParticle(loc, this.lightning[i], (float)xOff, (float)yOff, (float)zOff);
    }
    
    public double clamp(final double min, final double max, final double value) {
        if (min > value) {
            return min;
        }
        return Math.min(max, value);
    }
}
