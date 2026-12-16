// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DFS;

class JvmBuiltInsCustomizer$$Lambda$8 implements Neighbors
{
    private final JvmBuiltInsCustomizer arg$0;
    
    public JvmBuiltInsCustomizer$$Lambda$8(final JvmBuiltInsCustomizer arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Iterable getNeighbors(final Object o) {
        return getJdkMethodStatus$lambda$16(this.arg$0, (ClassDescriptor)o);
    }
}
