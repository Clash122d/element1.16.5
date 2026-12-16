// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.jvm.functions.Function0;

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
