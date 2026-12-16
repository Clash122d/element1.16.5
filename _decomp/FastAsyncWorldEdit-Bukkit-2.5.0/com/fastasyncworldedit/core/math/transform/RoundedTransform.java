// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.math.transform;

import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.transform.Transform;

record RoundedTransform(Transform transform) implements Transform {
    @Override
    public boolean isIdentity() {
        return this.transform.isIdentity();
    }
    
    @Override
    public Vector3 apply(final Vector3 input) {
        final Vector3 val = this.transform.apply(input);
        return val.round();
    }
    
    @Override
    public RoundedTransform inverse() {
        return new RoundedTransform(this.transform.inverse());
    }
    
    @Override
    public RoundedTransform combine(final Transform other) {
        return new RoundedTransform(this.transform.combine(other));
    }
    
    public Transform getTransform() {
        return this.transform;
    }
}
