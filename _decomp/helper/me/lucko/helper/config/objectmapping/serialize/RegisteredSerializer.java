// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import com.google.common.reflect.TypeToken;
import java.util.function.Predicate;

final class RegisteredSerializer
{
    final Predicate<TypeToken<?>> predicate;
    final TypeSerializer<?> serializer;
    
    RegisteredSerializer(final TypeToken<?> type, final TypeSerializer<?> serializer) {
        this(new SuperTypePredicate(type), serializer);
    }
    
    RegisteredSerializer(final Predicate<TypeToken<?>> predicate, final TypeSerializer<?> serializer) {
        this.predicate = predicate;
        this.serializer = serializer;
    }
}
