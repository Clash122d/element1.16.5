// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class JavaTypeResolver$$Lambda$0 implements Function0
{
    private final JavaTypeResolver arg$0;
    private final TypeParameterDescriptor arg$1;
    private final JavaTypeAttributes arg$2;
    private final TypeConstructor arg$3;
    private final JavaClassifierType arg$4;
    
    public JavaTypeResolver$$Lambda$0(final JavaTypeResolver arg$0, final TypeParameterDescriptor arg$2, final JavaTypeAttributes arg$3, final TypeConstructor arg$4, final JavaClassifierType arg$5) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
        this.arg$3 = arg$4;
        this.arg$4 = arg$5;
    }
    
    @Override
    public Object invoke() {
        return computeRawTypeArguments$lambda$4$lambda$3(this.arg$0, this.arg$1, this.arg$2, this.arg$3, this.arg$4);
    }
}
