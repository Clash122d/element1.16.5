// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.animation;

import org.bukkit.Bukkit;
import ru.cwcode.cwutils.animation.timingFunction.TimingFunctions;
import ru.cwcode.cwutils.animation.timingFunction.TimingFunction;
import java.time.Duration;

public class AnimationProperties
{
    final double start;
    final double end;
    final Duration duration;
    long frames;
    long currentFrame;
    double step;
    double frameDelay;
    boolean animationEnded;
    TimingFunction timingFunction;
    boolean reversed;
    
    public AnimationProperties(final double start, final double end, final Duration duration) {
        this.currentFrame = -1L;
        this.animationEnded = false;
        this.timingFunction = TimingFunctions.linear;
        this.reversed = false;
        this.start = start;
        this.end = end;
        this.duration = duration;
        this.setFrames(duration.toMillis() / 50L);
        if (start > end) {
            this.reversed();
        }
    }
    
    public AnimationProperties setFrames(final long frames) {
        this.frames = frames;
        this.step = Math.abs((this.end - this.start) / frames);
        this.frameDelay = this.duration.toMillis() / (double)frames;
        return this;
    }
    
    public AnimationProperties reversed() {
        this.reversed = true;
        return this;
    }
    
    public AnimationProperties setTimingFunction(final TimingFunction timingFunction) {
        this.timingFunction = timingFunction;
        return this;
    }
    
    public void reset() {
        this.currentFrame = -1L;
        this.animationEnded = false;
    }
    
    public boolean hasNextFrame() {
        return !this.animationEnded;
    }
    
    public double nextFrame() {
        ++this.currentFrame;
        this.animationEnded = (this.currentFrame == this.frames);
        return this.getValue();
    }
    
    public double getValue() {
        return this.start + (this.reversed ? (1.0 - this.calculateValue()) : this.calculateValue());
    }
    
    public double frameDelay() {
        return this.frameDelay * this.currentFrame;
    }
    
    public long frameDelayInTicks() {
        return (long)(this.frameDelay / 50.0 * this.currentFrame);
    }
    
    public long lastFrameDelayInTicks() {
        return (long)(this.frameDelay / 50.0 * this.frames);
    }
    
    public void debug() {
        Bukkit.broadcastMessage("frame: " + this.currentFrame + ", frames: " + this.frames + ", value: " + this.getValue() + ", step: " + this.step + ", delay: " + this.frameDelay());
    }
    
    private double calculateValue() {
        return this.frames * this.timingFunction.transform(this.currentFrame / (double)this.frames) * this.step;
    }
}
