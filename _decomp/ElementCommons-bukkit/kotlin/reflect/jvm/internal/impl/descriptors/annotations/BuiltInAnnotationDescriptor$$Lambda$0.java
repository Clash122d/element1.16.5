// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.jvm.functions.Function0;

class BuiltInAnnotationDescriptor$$Lambda$0 implements Function0
{
    private final BuiltInAnnotationDescriptor arg$0;
    
    public BuiltInAnnotationDescriptor$$Lambda$0(final BuiltInAnnotationDescriptor arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return type_delegate$lambda$0(this.arg$0);
    }
}
