// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class DeserializedMemberScope$OptimizedImplementation$$Lambda$2 implements Function1
{
    private final DeserializedMemberScope.OptimizedImplementation arg$0;
    
    public DeserializedMemberScope$OptimizedImplementation$$Lambda$2(final DeserializedMemberScope.OptimizedImplementation arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return typeAliasByName$lambda$7(this.arg$0, (Name)o);
    }
}
