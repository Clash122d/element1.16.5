// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.functions.Function0;

class LazyPackageViewDescriptorImpl$$Lambda$0 implements Function0
{
    private final LazyPackageViewDescriptorImpl arg$0;
    
    public LazyPackageViewDescriptorImpl$$Lambda$0(final LazyPackageViewDescriptorImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return fragments_delegate$lambda$0(this.arg$0);
    }
}
