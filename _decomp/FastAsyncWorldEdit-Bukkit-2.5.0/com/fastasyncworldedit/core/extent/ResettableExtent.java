// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent;

import java.lang.reflect.Field;
import com.fastasyncworldedit.core.util.ReflectionUtils;
import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import com.fastasyncworldedit.core.util.ExtentTraverser;
import com.sk89q.worldedit.world.World;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.Extent;
import java.io.Serializable;
import com.sk89q.worldedit.extent.AbstractDelegateExtent;

public class ResettableExtent extends AbstractDelegateExtent implements Serializable
{
    public ResettableExtent(final Extent parent) {
        super(parent);
    }
    
    public final void init(final BlockVector3 pos) {
        final Extent extent = this.getExtent();
        if (extent instanceof ResettableExtent && extent != this) {
            ((ResettableExtent)extent).init(pos);
        }
        this.setOrigin(pos);
    }
    
    protected void setOrigin(final BlockVector3 pos) {
    }
    
    public ResettableExtent setExtent(final Extent extent) {
        Preconditions.checkNotNull((Object)extent);
        final Extent next = this.getExtent();
        if (!(next instanceof NullExtent) && !(next instanceof World) && next instanceof ResettableExtent) {
            ((ResettableExtent)next).setExtent(extent);
        }
        else {
            new ExtentTraverser<Extent>(this).setNext(extent);
        }
        return this;
    }
    
    private void writeObject(final ObjectOutputStream stream) throws IOException {
        stream.defaultWriteObject();
        final Extent extent = this.getExtent();
        final boolean next = extent instanceof ResettableExtent;
        stream.writeBoolean(next);
        if (next) {
            stream.writeObject(extent);
        }
    }
    
    private void readObject(final ObjectInputStream stream) throws IOException, ClassNotFoundException {
        stream.defaultReadObject();
        if (stream.readBoolean()) {
            try {
                final Field field = AbstractDelegateExtent.class.getDeclaredField("extent");
                ReflectionUtils.setFailsafeFieldValue(field, this, stream.readObject());
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
        }
    }
}
