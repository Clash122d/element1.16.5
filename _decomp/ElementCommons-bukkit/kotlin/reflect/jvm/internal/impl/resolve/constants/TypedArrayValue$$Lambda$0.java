// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.jvm.functions.Function1;

class TypedArrayValue$$Lambda$0 implements Function1
{
    private final KotlinType arg$0;
    
    public TypedArrayValue$$Lambda$0(final KotlinType arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return _init_$lambda$0(this.arg$0, (ModuleDescriptor)o);
    }
}
