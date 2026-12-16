// 
// Decompiled by Procyon v0.6.0
// 

package me.simplicitee.project.addons.util;

import org.bukkit.Material;
import java.util.LinkedList;
import org.bukkit.Particle;
import java.util.Queue;
import org.bukkit.block.Block;

public class AnimationBuilder
{
    private final Block block;
    private final Queue<AnimatedBlock.AnimationStep> steps;
    private final Queue<Runnable> tasks;
    private boolean cycle;
    private boolean revert;
    private Particle effect;
    
    public AnimationBuilder(final Block block) {
        this.block = block;
        this.steps = new LinkedList<AnimatedBlock.AnimationStep>();
        this.tasks = new LinkedList<Runnable>();
        this.cycle = false;
        this.revert = true;
        this.effect = null;
    }
    
    public AnimationBuilder addDestroyTask(final Runnable runnable) {
        this.tasks.add(runnable);
        return this;
    }
    
    public AnimationBuilder addStep(final Material data, final long duration) {
        this.steps.add(new AnimatedBlock.AnimationStep(data, duration));
        return this;
    }
    
    public AnimationBuilder doesCycle(final boolean cycle) {
        this.cycle = cycle;
        return this;
    }
    
    public AnimationBuilder doesRevert(final boolean revert) {
        this.revert = revert;
        return this;
    }
    
    public AnimationBuilder effect(final Particle effect) {
        this.effect = effect;
        return this;
    }
    
    public AnimatedBlock start() {
        return new AnimatedBlock(this.block, this.steps, this.cycle, this.revert, this.tasks, this.effect);
    }
}
