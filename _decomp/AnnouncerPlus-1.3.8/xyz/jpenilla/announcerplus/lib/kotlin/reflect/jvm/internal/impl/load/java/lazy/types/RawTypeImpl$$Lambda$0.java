// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class RawTypeImpl$$Lambda$0 implements Function1
{
    public static final RawTypeImpl$$Lambda$0 INSTANCE;
    
    public RawTypeImpl$$Lambda$0() {
    }
    
    static {
        INSTANCE = new RawTypeImpl$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return render$lambda$2((String)o);
    }
}
