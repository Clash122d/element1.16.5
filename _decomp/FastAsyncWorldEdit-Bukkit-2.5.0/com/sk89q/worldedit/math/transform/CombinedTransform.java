// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.transform;

import java.util.List;
import java.util.ArrayList;
import com.sk89q.worldedit.math.Vector3;
import java.util.Collection;
import java.util.Arrays;
import com.google.common.base.Preconditions;

public class CombinedTransform implements Transform
{
    private final Transform[] transforms;
    
    public CombinedTransform(final Transform... transforms) {
        Preconditions.checkNotNull((Object)transforms);
        this.transforms = Arrays.copyOf(transforms, transforms.length);
    }
    
    public CombinedTransform(final Collection<Transform> transforms) {
        this((Transform[])transforms.toArray(new Transform[((Collection)Preconditions.checkNotNull((Object)transforms)).size()]));
    }
    
    @Override
    public boolean isIdentity() {
        for (final Transform transform : this.transforms) {
            if (!transform.isIdentity()) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public Vector3 apply(Vector3 vector) {
        for (final Transform transform : this.transforms) {
            vector = transform.apply(vector);
        }
        return vector;
    }
    
    @Override
    public Transform inverse() {
        final List<Transform> list = new ArrayList<Transform>();
        for (int i = this.transforms.length - 1; i >= 0; --i) {
            list.add(this.transforms[i].inverse());
        }
        return new CombinedTransform(list);
    }
    
    @Override
    public Transform combine(final Transform other) {
        Preconditions.checkNotNull((Object)other);
        if (other instanceof final CombinedTransform combinedOther) {
            final Transform[] newTransforms = new Transform[this.transforms.length + combinedOther.transforms.length];
            System.arraycopy(this.transforms, 0, newTransforms, 0, this.transforms.length);
            System.arraycopy(combinedOther.transforms, 0, newTransforms, this.transforms.length, combinedOther.transforms.length);
            return new CombinedTransform(newTransforms);
        }
        return new CombinedTransform(new Transform[] { this, other });
    }
}
