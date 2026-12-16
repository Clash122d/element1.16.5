// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.hash;

import java.nio.charset.Charset;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.Immutable;

@Immutable
@ElementTypesAreNonnullByDefault
public interface HashFunction
{
    Hasher newHasher();
    
    Hasher newHasher(final int expectedInputSize);
    
    HashCode hashInt(final int input);
    
    HashCode hashLong(final long input);
    
    HashCode hashBytes(final byte[] input);
    
    HashCode hashBytes(final byte[] input, final int off, final int len);
    
    HashCode hashBytes(final ByteBuffer input);
    
    HashCode hashUnencodedChars(final CharSequence input);
    
    HashCode hashString(final CharSequence input, final Charset charset);
    
     <T> HashCode hashObject(@ParametricNullness final T instance, final Funnel<? super T> funnel);
    
    int bits();
}
