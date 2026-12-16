// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.generator;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.math.transform.AffineTransform;
import java.util.concurrent.ThreadLocalRandom;
import com.sk89q.worldedit.math.BlockVector3;
import java.util.Random;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.session.ClipboardHolder;
import java.util.List;
import com.sk89q.worldedit.extent.Extent;

public class SchemGen implements Resource
{
    private final Extent extent;
    private final List<ClipboardHolder> clipboards;
    private final boolean randomRotate;
    private final Mask mask;
    private final MutableBlockVector3 mutable;
    
    public SchemGen(final Mask mask, final Extent extent, final List<ClipboardHolder> clipboards, final boolean randomRotate) {
        this.mutable = new MutableBlockVector3();
        this.mask = mask;
        this.extent = extent;
        this.clipboards = clipboards;
        this.randomRotate = randomRotate;
    }
    
    @Override
    public boolean spawn(final Random random, final int x, final int z) throws WorldEditException {
        this.mutable.mutX(x);
        this.mutable.mutZ(z);
        final int y = this.extent.getNearestSurfaceTerrainBlock(x, z, this.mutable.getBlockY(), this.extent.getMinY(), this.extent.getMaxY(), Integer.MIN_VALUE, Integer.MAX_VALUE);
        if (y == Integer.MIN_VALUE || y == Integer.MAX_VALUE) {
            return false;
        }
        this.mutable.mutY(y);
        if (!this.mask.test(this.mutable)) {
            return false;
        }
        this.mutable.mutY(y + 1);
        final ClipboardHolder holder = this.clipboards.get(ThreadLocalRandom.current().nextInt(this.clipboards.size()));
        if (this.randomRotate) {
            holder.setTransform(new AffineTransform().rotateY(ThreadLocalRandom.current().nextInt(4) * 90));
        }
        final Clipboard clipboard = holder.getClipboard();
        final Transform transform = holder.getTransform();
        if (transform.isIdentity()) {
            clipboard.paste(this.extent, this.mutable, false);
        }
        else {
            clipboard.paste(this.extent, this.mutable, false, transform);
        }
        this.mutable.mutY(y);
        return true;
    }
}
