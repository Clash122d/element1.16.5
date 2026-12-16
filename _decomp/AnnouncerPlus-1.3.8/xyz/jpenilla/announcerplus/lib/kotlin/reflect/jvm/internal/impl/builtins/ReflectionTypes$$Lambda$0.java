// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class ReflectionTypes$$Lambda$0 implements Function0
{
    private final ModuleDescriptor arg$0;
    
    public ReflectionTypes$$Lambda$0(final ModuleDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return kotlinReflectScope_delegate$lambda$0(this.arg$0);
    }
}
