// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.animation;

import org.bukkit.plugin.Plugin;
import de.Keyle.MyPet.MyPetApi;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import de.Keyle.MyPet.api.util.location.LocationHolder;

public abstract class Animation
{
    int taskID;
    protected int framesPerTick;
    protected int frame;
    protected int length;
    protected int loops;
    protected int tickRate;
    protected LocationHolder locationHolder;
    
    public Animation(final int length, final LocationHolder locationHolder) {
        this.taskID = -1;
        this.framesPerTick = 1;
        this.frame = 0;
        this.loops = 0;
        this.tickRate = 1;
        this.length = length;
        this.locationHolder = locationHolder;
    }
    
    public abstract void tick(final int p0, final Location p1);
    
    public void reset() {
        this.frame = 0;
    }
    
    public int getFramesPerTick() {
        return this.framesPerTick;
    }
    
    public void setFramesPerTick(final int framesPerTick) {
        this.framesPerTick = Math.max(1, framesPerTick);
    }
    
    public void once() {
        if (!this.running()) {
            this.taskID = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)MyPetApi.getPlugin(), () -> {
                if (this.locationHolder.isValid()) {
                    int i = 0;
                    while (i < this.framesPerTick) {
                        this.tick(this.frame, this.locationHolder.getLocation());
                        if (++this.frame >= this.length) {
                            this.stop();
                            break;
                        }
                        else {
                            ++i;
                        }
                    }
                }
                else {
                    this.stop();
                }
            }, 0L, (long)this.tickRate);
        }
    }
    
    public void stop() {
        if (this.taskID != -1) {
            Bukkit.getScheduler().cancelTask(this.taskID);
            this.taskID = -1;
            this.onStop();
        }
    }
    
    public boolean running() {
        return this.taskID != -1;
    }
    
    public void loop() {
        if (!this.running()) {
            this.taskID = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)MyPetApi.getPlugin(), () -> {
                if (this.locationHolder.isValid()) {
                    int i = 0;
                    while (i < this.framesPerTick) {
                        this.tick(this.frame, this.locationHolder.getLocation());
                        if (++this.frame >= this.length) {
                            this.reset();
                            break;
                        }
                        else {
                            ++i;
                        }
                    }
                }
                else {
                    this.stop();
                }
            }, 0L, (long)this.tickRate);
        }
    }
    
    public void loop(final int quantity) {
        if (!this.running()) {
            this.loops = quantity;
            this.taskID = Bukkit.getScheduler().scheduleSyncRepeatingTask((Plugin)MyPetApi.getPlugin(), () -> {
                if (this.locationHolder.isValid()) {
                    int i = 0;
                    while (i < this.framesPerTick) {
                        this.tick(this.frame, this.locationHolder.getLocation());
                        if (++this.frame >= this.length) {
                            final int loops = this.loops - 1;
                            if ((this.loops = loops) > 0) {
                                this.reset();
                                break;
                            }
                            else {
                                this.stop();
                                break;
                            }
                        }
                        else {
                            ++i;
                        }
                    }
                }
                else {
                    this.stop();
                }
            }, 0L, (long)this.tickRate);
        }
    }
    
    public void onStop() {
    }
}
