// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.configuration.serialization;

import java.util.Map;
import java.util.Locale;
import blib.com.mojang.serialization.DataResult;
import blib.com.mojang.serialization.DynamicOps;
import org.by1337.blib.util.OldEnumFixer;
import blib.com.mojang.serialization.codecs.PrimitiveCodec;
import java.util.UUID;
import blib.com.mojang.serialization.Codec;

public class DefaultCodecs
{
    public static final Codec<UUID> UUID;
    
    public static <T> PrimitiveCodec<T> createAnyEnumCodec(final Class<T> type) {
        if (OldEnumFixer.isOldEnum(type)) {
            return (PrimitiveCodec<T>)createOldEnumCodec((Class<Object>)type);
        }
        if (type.isEnum()) {
            return (PrimitiveCodec<T>)createEnumCodec(type.asSubclass(Enum.class));
        }
        throw new IllegalArgumentException("Unknown enum type: " + String.valueOf(type));
    }
    
    public static <T extends Enum<T>> PrimitiveCodec<T> createEnumCodec(final Class<T> type) {
        if (OldEnumFixer.isOldEnum(type)) {
            return (PrimitiveCodec<T>)createOldEnumCodec((Class<Object>)type);
        }
        return new PrimitiveCodec<T>() {
            @Override
            public <T1> DataResult<T> read(final DynamicOps<T1> ops, final T1 t1) {
                return ops.getStringValue(t1).flatMap(s -> {
                    final Object val$type = type;
                    try {
                        return DataResult.success((Object)Enum.valueOf((Class<R>)type, s));
                    }
                    catch (final IllegalArgumentException e) {
                        try {
                            return DataResult.success((Object)Enum.valueOf((Class<R>)type, s.toUpperCase(Locale.ENGLISH)));
                        }
                        catch (final IllegalArgumentException e2) {
                            return DataResult.error(() -> "Unknown enum value: " + s);
                        }
                    }
                });
            }
            
            @Override
            public <T1> T1 write(final DynamicOps<T1> ops, final T t) {
                return ops.createString(t.name());
            }
        };
    }
    
    public static <T> PrimitiveCodec<T> createOldEnumCodec(final Class<T> type) {
        return new PrimitiveCodec<T>() {
            private final Map<String, T> nameToValue = OldEnumFixer.getNameToValueMap(type);
            private final Map<T, String> valueToName = OldEnumFixer.getValueToNameMap(type);
            
            @Override
            public <T1> DataResult<T> read(final DynamicOps<T1> ops, final T1 t1) {
                return ops.getStringValue(t1).flatMap(s -> {
                    if (this.nameToValue.containsKey(s)) {
                        return DataResult.success(this.nameToValue.get(s));
                    }
                    else {
                        final String s2 = s.toUpperCase(Locale.ENGLISH);
                        if (this.nameToValue.containsKey(s2)) {
                            return DataResult.success(this.nameToValue.get(s.toUpperCase(Locale.ENGLISH)));
                        }
                        else {
                            return (DataResult<T>)DataResult.error(() -> "Unknown enum value: " + s);
                        }
                    }
                });
            }
            
            @Override
            public <T1> T1 write(final DynamicOps<T1> ops, final T t) {
                return ops.createString(this.valueToName.getOrDefault(t, t.toString()));
            }
        };
    }
    
    static {
        UUID = new PrimitiveCodec<UUID>() {
            @Override
            public <T> DataResult<UUID> read(final DynamicOps<T> ops, final T t) {
                return ops.getStringValue(t).flatMap(s -> DataResult.success(java.util.UUID.fromString(s)));
            }
            
            @Override
            public <T> T write(final DynamicOps<T> ops, final UUID uuid) {
                return ops.createString(uuid.toString());
            }
        };
    }
}
