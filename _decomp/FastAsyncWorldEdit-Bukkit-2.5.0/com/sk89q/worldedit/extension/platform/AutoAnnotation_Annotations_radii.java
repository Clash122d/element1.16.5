// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import java.io.Serializable;
import com.sk89q.worldedit.internal.annotation.Radii;

final class AutoAnnotation_Annotations_radii implements Radii, Serializable
{
    private static final long serialVersionUID = -5526853588017907499L;
    private final int value;
    
    AutoAnnotation_Annotations_radii(final int value) {
        this.value = value;
    }
    
    @Override
    public Class<? extends Radii> annotationType() {
        return Radii.class;
    }
    
    @Override
    public int value() {
        return this.value;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("@com.sk89q.worldedit.internal.annotation.Radii(");
        sb.append(this.value);
        return sb.append(')').toString();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof final Radii that) {
            return this.value == that.value();
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return 0x4F9C270F ^ this.value;
    }
}
