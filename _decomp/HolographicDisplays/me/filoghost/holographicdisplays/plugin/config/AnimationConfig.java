// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.config;

import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.exception.ConfigValueException;
import me.filoghost.holographicdisplays.plugin.lib.fcommons.config.ConfigSection;
import java.util.List;

public class AnimationConfig
{
    private final double intervalSeconds;
    private final List<String> frames;
    
    public AnimationConfig(final ConfigSection configSection) throws ConfigValueException {
        this.intervalSeconds = configSection.getRequiredDouble("interval-seconds");
        this.frames = configSection.getRequiredStringList("animation-frames");
    }
    
    public int getIntervalTicks() {
        return Math.max((int)(this.intervalSeconds * 20.0), 1);
    }
    
    public List<String> getFrames() {
        return this.frames;
    }
}
