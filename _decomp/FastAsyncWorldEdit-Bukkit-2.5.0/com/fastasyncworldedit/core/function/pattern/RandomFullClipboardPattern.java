// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.math.transform.AffineTransform;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.List;
import com.sk89q.worldedit.function.pattern.AbstractPattern;

public class RandomFullClipboardPattern extends AbstractPattern
{
    private final List<ClipboardHolder> clipboards;
    private final boolean randomRotate;
    private final boolean randomFlip;
    private final Vector3 flipVector;
    
    public RandomFullClipboardPattern(final List<ClipboardHolder> clipboards, final boolean randomRotate, final boolean randomFlip) {
        this.flipVector = Vector3.at(1.0, 0.0, 0.0).multiply(-2.0).add(1.0, 1.0, 1.0);
        Preconditions.checkNotNull((Object)clipboards);
        this.clipboards = clipboards;
        this.randomRotate = randomRotate;
        this.randomFlip = randomFlip;
    }
    
    @Override
    public boolean apply(final Extent extent, final BlockVector3 get, final BlockVector3 set) throws WorldEditException {
        final ClipboardHolder holder = this.clipboards.get(ThreadLocalRandom.current().nextInt(this.clipboards.size()));
        AffineTransform transform = new AffineTransform();
        if (this.randomRotate) {
            transform = transform.rotateY(ThreadLocalRandom.current().nextInt(4) * 90);
        }
        if (this.randomFlip && ThreadLocalRandom.current().nextBoolean()) {
            transform = transform.scale(this.flipVector);
        }
        if (!transform.isIdentity()) {
            holder.setTransform(transform.combine(holder.getTransform()));
        }
        final Clipboard clipboard = holder.getClipboard();
        final Transform newTransform = holder.getTransform();
        if (newTransform.isIdentity()) {
            clipboard.paste(extent, set, false);
        }
        else {
            clipboard.paste(extent, set, false, newTransform);
        }
        return true;
    }
    
    @Override
    public BaseBlock applyBlock(final BlockVector3 position) {
        throw new IllegalStateException("Incorrect use. This pattern can only be applied to an extent!");
    }
}
