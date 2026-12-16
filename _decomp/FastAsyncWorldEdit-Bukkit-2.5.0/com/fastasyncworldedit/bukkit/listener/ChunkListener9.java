// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.listener;

import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import com.fastasyncworldedit.core.util.FaweTimer;
import org.bukkit.block.Block;
import com.fastasyncworldedit.core.Fawe;
import com.fastasyncworldedit.core.configuration.Settings;
import com.fastasyncworldedit.core.util.MathMan;
import org.bukkit.event.block.BlockPhysicsEvent;

@Deprecated(since = "2.0.0")
public class ChunkListener9 extends ChunkListener
{
    private Exception exception;
    private StackTraceElement[] elements;
    
    @Deprecated(since = "2.0.0")
    public ChunkListener9() {
    }
    
    @EventHandler(priority = EventPriority.LOWEST)
    @Override
    public void onPhysics(final BlockPhysicsEvent event) {
        if (ChunkListener9.physicsFreeze) {
            event.setCancelled(true);
            return;
        }
        if (this.physCancel) {
            final Block block = event.getBlock();
            final long pair = MathMan.pairInt(block.getX() >> 4, block.getZ() >> 4);
            if (this.physCancelPair == pair) {
                event.setCancelled(true);
                return;
            }
            if (this.badChunks.containsKey(pair)) {
                this.physCancelPair = pair;
                event.setCancelled(true);
                return;
            }
            if (System.currentTimeMillis() - this.physStart > Settings.settings().TICK_LIMITER.PHYSICS_MS) {
                this.physCancelPair = pair;
                event.setCancelled(true);
                return;
            }
        }
        final FaweTimer timer = Fawe.instance().getTimer();
        if (timer.getTick() != this.physTick) {
            this.physTick = timer.getTick();
            this.physStart = System.currentTimeMillis();
            this.physSkip = 0;
            this.physCancel = false;
            return;
        }
        if ((++this.physSkip & 0x3FF) == 0x0 && System.currentTimeMillis() - this.physStart > Settings.settings().TICK_LIMITER.PHYSICS_MS) {
            final Block block2 = event.getBlock();
            final int cx = block2.getX() >> 4;
            final int cz = block2.getZ() >> 4;
            this.physCancelPair = MathMan.pairInt(cx, cz);
            if (this.rateLimit <= 0) {
                this.rateLimit = 20;
                this.lastCancelPos = block2.getLocation();
            }
            this.cancelNearby(cx, cz);
            event.setCancelled(true);
            this.physCancel = true;
        }
    }
    
    private StackTraceElement[] getElements(final Exception ex) {
        if (this.elements == null || ex != this.exception) {
            this.exception = ex;
            this.elements = ex.getStackTrace();
        }
        return this.elements;
    }
    
    @Override
    protected int getDepth(final Exception ex) {
        return this.getElements(ex).length;
    }
    
    @Override
    protected StackTraceElement getElement(final Exception ex, final int i) {
        final StackTraceElement[] elems = this.getElements(ex);
        return (elems.length > i) ? elems[i] : null;
    }
}
