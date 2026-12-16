// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class KDeclarationContainerImpl$$Lambda$3 implements Function1
{
    public static final KDeclarationContainerImpl$$Lambda$3 INSTANCE;
    
    public KDeclarationContainerImpl$$Lambda$3() {
    }
    
    static {
        INSTANCE = new KDeclarationContainerImpl$$Lambda$3();
    }
    
    @Override
    public Object invoke(final Object o) {
        return findFunctionDescriptor$lambda$9((FunctionDescriptor)o);
    }
}
