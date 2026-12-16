// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class LazyPackageViewDescriptorImpl$$Lambda$2 implements Function0
{
    private final LazyPackageViewDescriptorImpl arg$0;
    
    public LazyPackageViewDescriptorImpl$$Lambda$2(final LazyPackageViewDescriptorImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return memberScope$lambda$3(this.arg$0);
    }
}
