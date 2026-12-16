// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

class DescriptorUtilsKt$$Lambda$2 implements Neighbors
{
    private final boolean arg$0;
    
    public DescriptorUtilsKt$$Lambda$2(final boolean arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Iterable getNeighbors(final Object o) {
        return firstOverridden$lambda$10(this.arg$0, (CallableMemberDescriptor)o);
    }
}
