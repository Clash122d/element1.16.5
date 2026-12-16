// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.nbt.api;

import net.kyori.adventure.util.Codec;

public interface BinaryTagHolder
{
    default <T, EX extends Exception> BinaryTagHolder encode(final T nbt, final Codec<? super T, String, ?, EX> codec) throws EX, Exception {
        return new BinaryTagHolderImpl(codec.encode(nbt));
    }
    
    default BinaryTagHolder of(final String string) {
        return new BinaryTagHolderImpl(string);
    }
    
    String string();
    
     <T, DX extends Exception> T get(final Codec<T, String, DX, ?> codec) throws DX, Exception;
}
