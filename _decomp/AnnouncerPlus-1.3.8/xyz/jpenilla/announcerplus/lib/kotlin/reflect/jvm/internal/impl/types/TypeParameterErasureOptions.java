// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

public final class TypeParameterErasureOptions
{
    private final boolean leaveNonTypeParameterTypes;
    private final boolean intersectUpperBounds;
    
    public TypeParameterErasureOptions(final boolean leaveNonTypeParameterTypes, final boolean intersectUpperBounds) {
        this.leaveNonTypeParameterTypes = leaveNonTypeParameterTypes;
        this.intersectUpperBounds = intersectUpperBounds;
    }
    
    public final boolean getLeaveNonTypeParameterTypes() {
        return this.leaveNonTypeParameterTypes;
    }
    
    public final boolean getIntersectUpperBounds() {
        return this.intersectUpperBounds;
    }
}
