// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.jvm.functions.Function1;

class AnnotationUtilKt$$Lambda$0 implements Function1
{
    private final KotlinBuiltIns arg$0;
    
    public AnnotationUtilKt$$Lambda$0(final KotlinBuiltIns arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return createDeprecatedAnnotation$lambda$0(this.arg$0, (ModuleDescriptor)o);
    }
}
