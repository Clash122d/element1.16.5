// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.net.kyori.adventure.nbt.api;

import lonelibs.org.jetbrains.annotations.ApiStatus;
import lonelibs.net.kyori.adventure.util.Codec;
import lonelibs.org.jetbrains.annotations.NotNull;
import lonelibs.net.kyori.adventure.text.event.DataComponentValue;

public interface BinaryTagHolder extends DataComponentValue.TagSerializable
{
    @NotNull
    default <T, EX extends Exception> BinaryTagHolder encode(@NotNull final T nbt, @NotNull final Codec<? super T, String, ?, EX> codec) throws EX, Exception {
        return new BinaryTagHolderImpl(codec.encode(nbt));
    }
    
    @NotNull
    default BinaryTagHolder binaryTagHolder(@NotNull final String string) {
        return new BinaryTagHolderImpl(string);
    }
    
    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion = "5.0.0")
    @NotNull
    default BinaryTagHolder of(@NotNull final String string) {
        return new BinaryTagHolderImpl(string);
    }
    
    @NotNull
    String string();
    
    @NotNull
    default BinaryTagHolder asBinaryTag() {
        return this;
    }
    
    @NotNull
     <T, DX extends Exception> T get(@NotNull final Codec<T, String, DX, ?> codec) throws DX, Exception;
}
