// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.jvm.functions.Function1;

class LazyJavaAnnotations$$Lambda$0 implements Function1
{
    private final LazyJavaAnnotations arg$0;
    
    public LazyJavaAnnotations$$Lambda$0(final LazyJavaAnnotations arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return annotationDescriptors$lambda$0(this.arg$0, (JavaAnnotation)o);
    }
}
