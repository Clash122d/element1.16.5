// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class KDeclarationContainerImpl$$Lambda$2 implements Function1
{
    public static final KDeclarationContainerImpl$$Lambda$2 INSTANCE;
    
    public KDeclarationContainerImpl$$Lambda$2() {
    }
    
    static {
        INSTANCE = new KDeclarationContainerImpl$$Lambda$2();
    }
    
    @Override
    public Object invoke(final Object o) {
        return findPropertyDescriptor$lambda$5((PropertyDescriptor)o);
    }
}
