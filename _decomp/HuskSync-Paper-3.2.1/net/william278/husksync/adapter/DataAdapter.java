// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.adapter;

import java.nio.charset.StandardCharsets;
import net.william278.husksync.libraries.annotations.NotNull;

public interface DataAdapter
{
    @NotNull
    default <A extends Adaptable> String toString(@NotNull final A data) throws AdaptionException {
        return new String(this.toBytes(data), StandardCharsets.UTF_8);
    }
    
     <A extends Adaptable> byte[] toBytes(@NotNull final A p0) throws AdaptionException;
    
    @NotNull
     <A extends Adaptable> A fromJson(@NotNull final String p0, @NotNull final Class<A> p1) throws AdaptionException;
    
    @NotNull
     <A extends Adaptable> String toJson(@NotNull final A p0) throws AdaptionException;
    
     <A extends Adaptable> A fromBytes(@NotNull final byte[] p0, @NotNull final Class<A> p1) throws AdaptionException;
    
    @NotNull
    String bytesToString(final byte[] p0);
    
    public static final class AdaptionException extends IllegalStateException
    {
        static final String FORMAT = "An exception occurred when adapting serialized/deserialized data: %s";
        
        public AdaptionException(@NotNull final String message, @NotNull final Throwable cause) {
            super(String.format("An exception occurred when adapting serialized/deserialized data: %s", message), cause);
        }
        
        public AdaptionException(@NotNull final String message) {
            super(String.format("An exception occurred when adapting serialized/deserialized data: %s", message));
        }
    }
}
