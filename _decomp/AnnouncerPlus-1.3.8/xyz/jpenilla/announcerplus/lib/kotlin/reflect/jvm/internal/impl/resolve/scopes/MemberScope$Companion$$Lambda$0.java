// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class MemberScope$Companion$$Lambda$0 implements Function1
{
    public static final MemberScope$Companion$$Lambda$0 INSTANCE;
    
    public MemberScope$Companion$$Lambda$0() {
    }
    
    static {
        INSTANCE = new MemberScope$Companion$$Lambda$0();
    }
    
    @Override
    public Object invoke(final Object o) {
        return ALL_NAME_FILTER$lambda$0((Name)o);
    }
}
