// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public interface FlexibleTypeDeserializer
{
    @NotNull
    KotlinType create(@NotNull final ProtoBuf.Type p0, @NotNull final String p1, @NotNull final SimpleType p2, @NotNull final SimpleType p3);
    
    public static final class ThrowException implements FlexibleTypeDeserializer
    {
        @NotNull
        public static final ThrowException INSTANCE;
        
        private ThrowException() {
        }
        
        @NotNull
        @Override
        public KotlinType create(@NotNull final ProtoBuf.Type proto, @NotNull final String flexibleId, @NotNull final SimpleType lowerBound, @NotNull final SimpleType upperBound) {
            Intrinsics.checkNotNullParameter(proto, "proto");
            Intrinsics.checkNotNullParameter(flexibleId, "flexibleId");
            Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
            Intrinsics.checkNotNullParameter(upperBound, "upperBound");
            throw new IllegalArgumentException("This method should not be used.");
        }
        
        static {
            INSTANCE = new ThrowException();
        }
    }
}
