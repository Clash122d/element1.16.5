// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class TypeDeserializer$$Lambda$0 implements Function1
{
    private final TypeDeserializer arg$0;
    
    public TypeDeserializer$$Lambda$0(final TypeDeserializer arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke(final Object o) {
        return classifierDescriptors$lambda$0(this.arg$0, ((Number)o).intValue());
    }
}
