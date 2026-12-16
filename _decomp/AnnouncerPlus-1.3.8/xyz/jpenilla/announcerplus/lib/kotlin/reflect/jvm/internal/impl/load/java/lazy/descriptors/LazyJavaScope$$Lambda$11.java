// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Ref;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class LazyJavaScope$$Lambda$11 implements Function0
{
    private final LazyJavaScope arg$0;
    private final JavaField arg$1;
    private final Ref.ObjectRef arg$2;
    
    public LazyJavaScope$$Lambda$11(final LazyJavaScope arg$0, final JavaField arg$2, final Ref.ObjectRef arg$3) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
    }
    
    @Override
    public Object invoke() {
        return resolveProperty$lambda$16$lambda$15(this.arg$0, this.arg$1, this.arg$2);
    }
}
