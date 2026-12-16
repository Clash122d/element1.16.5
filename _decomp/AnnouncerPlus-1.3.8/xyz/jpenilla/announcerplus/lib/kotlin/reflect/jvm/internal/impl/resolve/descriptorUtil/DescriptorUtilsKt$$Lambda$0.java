// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DFS;

class DescriptorUtilsKt$$Lambda$0 implements Neighbors
{
    public static final DescriptorUtilsKt$$Lambda$0 INSTANCE;
    
    public DescriptorUtilsKt$$Lambda$0() {
    }
    
    static {
        INSTANCE = new DescriptorUtilsKt$$Lambda$0();
    }
    
    @Override
    public Iterable getNeighbors(final Object o) {
        return declaresOrInheritsDefaultValue$lambda$5((ValueParameterDescriptor)o);
    }
}
