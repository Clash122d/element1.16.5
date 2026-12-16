// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.util;

import java.util.HashMap;
import java.util.Iterator;
import org.bukkit.plugin.Plugin;
import me.simplicitee.project.addons.ProjectAddons;
import org.bukkit.scheduler.BukkitRunnable;
import java.util.Collection;
import java.util.Queue;
import java.util.LinkedList;
import org.bukkit.Particle;
import org.bukkit.Material;
import org.bukkit.block.Block;
import java.util.Map;

public class AnimatedBlock
{
    private static final Map<Block, AnimatedBlock> INSTANCES;
    private final Block block;
    private final Material original;
    private final Particle effect;
    private final LinkedList<AnimationStep> animation;
    private final boolean cycle;
    private final boolean revert;
    private final Queue<Runnable> destroyTasks;
    private boolean destroyed;
    private long prevTime;
    
    AnimatedBlock(final Block block, final Queue<AnimationStep> animation, final boolean cycle, final boolean revert, final Queue<Runnable> revertTasks, final Particle effect) {
        this.destroyed = false;
        this.block = block;
        this.original = block.getType();
        this.effect = effect;
        this.animation = new LinkedList<AnimationStep>(animation);
        this.destroyTasks = new LinkedList<Runnable>(revertTasks);
        this.cycle = cycle;
        this.revert = revert;
        this.block.setType(animation.peek().getBlockData(), false);
        this.prevTime = System.currentTimeMillis();
        AnimatedBlock.INSTANCES.put(block, this);
        new BukkitRunnable() {
            public void run() {
                if (this.isCancelled()) {
                    return;
                }
                if (!AnimatedBlock.this.checkStep()) {
                    this.cancel();
                }
            }
        }.runTaskTimer((Plugin)ProjectAddons.instance, 0L, 1L);
    }
    
    public static void destroyAll() {
        for (final AnimatedBlock anim : AnimatedBlock.INSTANCES.values()) {
            if (anim.revert) {
                anim.block.setType(anim.original, true);
            }
            anim.animation.clear();
            anim.destroyed = true;
            while (!anim.destroyTasks.isEmpty()) {
                anim.destroyTasks.poll().run();
            }
        }
        AnimatedBlock.INSTANCES.clear();
    }
    
    private boolean checkStep() {
        if (this.destroyed) {
            return false;
        }
        final AnimationStep step = this.animation.peek();
        if (this.effect != null && Math.random() > 0.5) {
            this.block.getWorld().spawnParticle(this.effect, this.block.getLocation().add(0.5, 1.0, 0.5), 1, 0.4, 0.0, 0.4);
        }
        if (this.prevTime + step.getDuration() <= System.currentTimeMillis()) {
            this.prevTime = System.currentTimeMillis();
            this.animation.poll();
            if (this.cycle) {
                this.animation.add(step);
            }
            else if (this.animation.isEmpty()) {
                this.destroy();
                return false;
            }
            this.block.setType(this.animation.peek().getBlockData(), false);
        }
        return true;
    }
    
    public Block getBlock() {
        if (this.destroyed) {
            return null;
        }
        return this.block;
    }
    
    public AnimationStep getCurrentStep() {
        if (this.destroyed) {
            return null;
        }
        return this.animation.peek();
    }
    
    public boolean isCycling() {
        return !this.destroyed && this.cycle;
    }
    
    public void destroy() {
        if (this.destroyed) {
            return;
        }
        if (this.revert) {
            this.block.setType(this.original, true);
        }
        this.animation.clear();
        this.destroyed = true;
        AnimatedBlock.INSTANCES.remove(this.block);
        while (!this.destroyTasks.isEmpty()) {
            this.destroyTasks.poll().run();
        }
    }
    
    static {
        INSTANCES = new HashMap<Block, AnimatedBlock>();
    }
    
    public static class AnimationStep
    {
        private final Material data;
        private final long duration;
        
        public AnimationStep(final Material data, final long duration) {
            this.data = data;
            this.duration = duration;
        }
        
        public Material getBlockData() {
            return this.data;
        }
        
        public long getDuration() {
            return this.duration;
        }
    }
}
