// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.data;

import net.william278.husksync.libraries.annotations.NotNull;

public interface Serializer<T extends Data>
{
    T deserialize(@NotNull final String p0) throws DeserializationException;
    
    @NotNull
    String serialize(@NotNull final T p0) throws SerializationException;
    
    public static final class DeserializationException extends IllegalStateException
    {
        DeserializationException(@NotNull final String message, @NotNull final Throwable cause) {
            super(message, cause);
        }
    }
    
    public static final class SerializationException extends IllegalStateException
    {
        SerializationException(@NotNull final String message, @NotNull final Throwable cause) {
            super(message, cause);
        }
    }
}
