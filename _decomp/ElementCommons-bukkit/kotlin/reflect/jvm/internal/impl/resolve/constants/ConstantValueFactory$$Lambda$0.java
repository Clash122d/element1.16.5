// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.jvm.functions.Function1;

class ConstantValueFactory$$Lambda$0 implements Function1
{
    private final PrimitiveType arg$0;
    
    public ConstantValueFactory$$Lambda$0(final PrimitiveType arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return createArrayValue$lambda$0(this.arg$0, (ModuleDescriptor)o);
    }
}
