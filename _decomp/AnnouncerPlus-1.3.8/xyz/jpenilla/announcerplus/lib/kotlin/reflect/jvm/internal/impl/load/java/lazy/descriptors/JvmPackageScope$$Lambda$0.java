// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class JvmPackageScope$$Lambda$0 implements Function0
{
    private final JvmPackageScope arg$0;
    
    public JvmPackageScope$$Lambda$0(final JvmPackageScope arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return kotlinScopes_delegate$lambda$1(this.arg$0);
    }
}
