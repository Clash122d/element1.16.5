// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.command;

import com.sk89q.worldedit.function.operation.ForwardExtentCopy;
import com.sk89q.worldedit.extent.transform.BlockTransformExtent;
import com.sk89q.worldedit.function.operation.Operation;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.transform.CombinedTransform;
import com.sk89q.worldedit.math.transform.AffineTransform;
import com.sk89q.worldedit.regions.Region;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.math.transform.Transform;
import com.sk89q.worldedit.extent.clipboard.Clipboard;

public class FlattenedClipboardTransform
{
    private final Clipboard original;
    private final Transform transform;
    
    private FlattenedClipboardTransform(final Clipboard original, final Transform transform) {
        Preconditions.checkNotNull((Object)original);
        Preconditions.checkNotNull((Object)transform);
        this.original = original;
        this.transform = transform;
    }
    
    public Region getTransformedRegion() {
        final Region region = this.original.getRegion();
        final Vector3 minimum = region.getMinimumPoint().toVector3();
        final Vector3 maximum = region.getMaximumPoint().toVector3();
        final Transform transformAround = new CombinedTransform(new Transform[] { new AffineTransform().translate(this.original.getOrigin().multiply(-1)), this.transform, new AffineTransform().translate(this.original.getOrigin()) });
        final Vector3[] corners = { minimum, maximum, minimum.withX(maximum.getX()), minimum.withY(maximum.getY()), minimum.withZ(maximum.getZ()), maximum.withX(minimum.getX()), maximum.withY(minimum.getY()), maximum.withZ(minimum.getZ()) };
        for (int i = 0; i < corners.length; ++i) {
            corners[i] = transformAround.apply(corners[i]);
        }
        Vector3 newMinimum = corners[0];
        Vector3 newMaximum = corners[0];
        for (int j = 1; j < corners.length; ++j) {
            newMinimum = newMinimum.getMinimum(corners[j]);
            newMaximum = newMaximum.getMaximum(corners[j]);
        }
        newMinimum = newMinimum.floor();
        newMaximum = newMaximum.ceil();
        return new CuboidRegion(newMinimum.toBlockPoint(), newMaximum.toBlockPoint());
    }
    
    public Operation copyTo(final Extent target) {
        Extent extent = this.original;
        if (this.transform != null && !this.transform.isIdentity()) {
            extent = new BlockTransformExtent(this.original, this.transform);
        }
        final ForwardExtentCopy copy = new ForwardExtentCopy(extent, this.original.getRegion(), this.original.getOrigin(), target, this.original.getOrigin());
        copy.setTransform(this.transform);
        if (this.original.hasBiomes()) {
            copy.setCopyingBiomes(true);
        }
        return copy;
    }
    
    public static FlattenedClipboardTransform transform(final Clipboard original, final Transform transform) {
        return new FlattenedClipboardTransform(original, transform);
    }
}
