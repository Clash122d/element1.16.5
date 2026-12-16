// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class PackageFragmentProviderImpl$$Lambda$0 implements Function1
{
    public static final PackageFragmentProviderImpl$$Lambda$0 INSTANCE;
    
    public PackageFragmentProviderImpl$$Lambda$0() {
    }
    
    static {
        INSTANCE = new PackageFragmentProviderImpl$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return getSubPackagesOf$lambda$3((PackageFragmentDescriptor)o);
    }
}
