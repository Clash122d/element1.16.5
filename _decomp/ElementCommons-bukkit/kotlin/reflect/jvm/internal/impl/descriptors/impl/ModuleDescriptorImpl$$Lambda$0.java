// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.jvm.functions.Function1;

class ModuleDescriptorImpl$$Lambda$0 implements Function1
{
    private final ModuleDescriptorImpl arg$0;
    
    public ModuleDescriptorImpl$$Lambda$0(final ModuleDescriptorImpl arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return packages$lambda$0(this.arg$0, (FqName)o);
    }
}
