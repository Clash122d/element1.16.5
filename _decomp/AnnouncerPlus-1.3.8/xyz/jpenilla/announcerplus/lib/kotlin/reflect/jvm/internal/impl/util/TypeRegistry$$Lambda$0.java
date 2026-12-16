// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeRegistry$$Lambda$0 implements Function1
{
    private final TypeRegistry arg$0;
    
    public TypeRegistry$$Lambda$0(final TypeRegistry arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return getId$lambda$0(this.arg$0, (String)o);
    }
}
