// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import java.util.function.BiConsumer;
import net.citizensnpcs.api.ai.tree.BehaviorGoalAdapter;

public abstract class BlockBreaker extends BehaviorGoalAdapter
{
    public static final BlockBreakerConfiguration EMPTY_CONFIG;
    
    static {
        EMPTY_CONFIG = new BlockBreakerConfiguration();
    }
    
    public static class BlockBreakerConfiguration
    {
        private BiConsumer<Block, ItemStack> blockBreaker;
        private Runnable callback;
        private ItemStack itemStack;
        private float modifier;
        private double radius;
        
        public BlockBreakerConfiguration() {
            this.blockBreaker = ((block, item) -> block.breakNaturally(item));
            this.modifier = 1.0f;
            this.radius = 0.0;
        }
        
        public BiConsumer<Block, ItemStack> blockBreaker() {
            return this.blockBreaker;
        }
        
        public void blockBreaker(final BiConsumer<Block, ItemStack> breaker) {
            this.blockBreaker = breaker;
        }
        
        public float blockStrengthModifier() {
            return this.modifier;
        }
        
        public BlockBreakerConfiguration blockStrengthModifier(final float modifier) {
            this.modifier = modifier;
            return this;
        }
        
        public Runnable callback() {
            return this.callback;
        }
        
        public BlockBreakerConfiguration callback(final Runnable callback) {
            this.callback = callback;
            return this;
        }
        
        public ItemStack item() {
            return this.itemStack;
        }
        
        public BlockBreakerConfiguration item(final ItemStack stack) {
            this.itemStack = stack;
            return this;
        }
        
        public double radius() {
            return this.radius;
        }
        
        public BlockBreakerConfiguration radius(final double radius) {
            this.radius = radius;
            return this;
        }
    }
}
