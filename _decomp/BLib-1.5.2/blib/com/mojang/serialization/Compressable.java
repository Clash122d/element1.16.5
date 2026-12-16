// 
// Decompiled by Procyon v0.6.0
// 

package blib.com.mojang.serialization;

public interface Compressable extends Keyable
{
     <T> KeyCompressor<T> compressor(final DynamicOps<T> p0);
}
