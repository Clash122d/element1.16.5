// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class ModuleDescriptorImpl$$Lambda$1 implements Function0
{
    private final ModuleDescriptorImpl arg$0;
    
    public ModuleDescriptorImpl$$Lambda$1(final ModuleDescriptorImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return packageFragmentProviderForWholeModuleWithDependencies_delegate$lambda$10(this.arg$0);
    }
}
