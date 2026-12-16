// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.util;

public interface Codec<D, E, DX extends Throwable, EX extends Throwable>
{
    default <D, E, DX extends Throwable, EX extends Throwable> Codec<D, E, DX, EX> of(final Decoder<D, E, DX> decoder, final Encoder<D, E, EX> encoder) {
        return new Codec<D, E, DX, EX>() {
            @Override
            public D decode(final E encoded) throws DX, Throwable {
                return decoder.decode(encoded);
            }
            
            @Override
            public E encode(final D decoded) throws EX, Throwable {
                return encoder.encode(decoded);
            }
        };
    }
    
    D decode(final E encoded) throws DX, Throwable;
    
    E encode(final D decoded) throws EX, Throwable;
    
    public interface Decoder<D, E, X extends Throwable>
    {
        D decode(final E encoded) throws X, Throwable;
    }
    
    public interface Encoder<D, E, X extends Throwable>
    {
        E encode(final D decoded) throws X, Throwable;
    }
}
