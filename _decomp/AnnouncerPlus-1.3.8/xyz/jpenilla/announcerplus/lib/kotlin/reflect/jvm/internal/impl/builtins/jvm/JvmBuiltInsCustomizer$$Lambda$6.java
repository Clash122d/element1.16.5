// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.utils.DFS;

class JvmBuiltInsCustomizer$$Lambda$6 implements Neighbors
{
    public static final JvmBuiltInsCustomizer$$Lambda$6 INSTANCE;
    
    public JvmBuiltInsCustomizer$$Lambda$6() {
    }
    
    static {
        INSTANCE = new JvmBuiltInsCustomizer$$Lambda$6();
    }
    
    @Override
    public Iterable getNeighbors(final Object o) {
        return isMutabilityViolation$lambda$13((CallableMemberDescriptor)o);
    }
}
