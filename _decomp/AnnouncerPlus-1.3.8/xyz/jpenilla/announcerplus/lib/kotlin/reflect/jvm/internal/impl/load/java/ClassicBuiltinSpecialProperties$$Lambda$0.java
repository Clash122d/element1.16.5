// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class ClassicBuiltinSpecialProperties$$Lambda$0 implements Function1
{
    public static final ClassicBuiltinSpecialProperties$$Lambda$0 INSTANCE;
    
    public ClassicBuiltinSpecialProperties$$Lambda$0() {
    }
    
    static {
        INSTANCE = new ClassicBuiltinSpecialProperties$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getBuiltinSpecialPropertyGetterName$lambda$1((CallableMemberDescriptor)o);
    }
}
