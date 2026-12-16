// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class RawSubstitution$$Lambda$0 implements Function1
{
    private final ClassDescriptor arg$0;
    private final RawSubstitution arg$1;
    private final SimpleType arg$2;
    private final JavaTypeAttributes arg$3;
    
    public RawSubstitution$$Lambda$0(final ClassDescriptor arg$0, final RawSubstitution arg$2, final SimpleType arg$3, final JavaTypeAttributes arg$4) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
        this.arg$3 = arg$4;
    }
    
    @Override
    public Object invoke(final Object o) {
        return eraseInflexibleBasedOnClassDescriptor$lambda$2(this.arg$0, this.arg$1, this.arg$2, this.arg$3, (KotlinTypeRefiner)o);
    }
}
