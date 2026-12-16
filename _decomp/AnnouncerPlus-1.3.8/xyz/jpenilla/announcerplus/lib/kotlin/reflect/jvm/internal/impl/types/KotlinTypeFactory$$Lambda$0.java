// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class KotlinTypeFactory$$Lambda$0 implements Function1
{
    private final TypeConstructor arg$0;
    private final List arg$1;
    private final TypeAttributes arg$2;
    private final boolean arg$3;
    
    public KotlinTypeFactory$$Lambda$0(final TypeConstructor arg$0, final List arg$2, final TypeAttributes arg$3, final boolean arg$4) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
        this.arg$3 = arg$4;
    }
    
    @Override
    public Object invoke(final Object o) {
        return simpleType$lambda$1(this.arg$0, this.arg$1, this.arg$2, this.arg$3, (KotlinTypeRefiner)o);
    }
}
