// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class LazyJavaScope$$Lambda$0 implements Function0
{
    private final LazyJavaScope arg$0;
    
    public LazyJavaScope$$Lambda$0(final LazyJavaScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return allDescriptors$lambda$0(this.arg$0);
    }
}
