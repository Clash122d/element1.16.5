// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import ru.elementcraft.commons.__libraries__.h2.util.Bits;
import java.text.CollationKey;
import java.util.Locale;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.text.Collator;

public class CharsetCollator extends Collator
{
    static final Comparator<byte[]> COMPARATOR;
    private final Charset charset;
    
    public CharsetCollator(final Charset charset) {
        this.charset = charset;
    }
    
    public Charset getCharset() {
        return this.charset;
    }
    
    @Override
    public int compare(final String s, final String s2) {
        return CharsetCollator.COMPARATOR.compare(this.toBytes(s), this.toBytes(s2));
    }
    
    byte[] toBytes(String upperCase) {
        if (this.getStrength() <= 1) {
            upperCase = upperCase.toUpperCase(Locale.ROOT);
        }
        return upperCase.getBytes(this.charset);
    }
    
    @Override
    public CollationKey getCollationKey(final String s) {
        return new CharsetCollationKey(s);
    }
    
    @Override
    public int hashCode() {
        return 255;
    }
    
    static {
        COMPARATOR = Bits::compareNotNullSigned;
    }
    
    private class CharsetCollationKey extends CollationKey
    {
        private final byte[] bytes;
        
        CharsetCollationKey(final String source) {
            super(source);
            this.bytes = CharsetCollator.this.toBytes(source);
        }
        
        @Override
        public int compareTo(final CollationKey collationKey) {
            return CharsetCollator.COMPARATOR.compare(this.bytes, collationKey.toByteArray());
        }
        
        @Override
        public byte[] toByteArray() {
            return this.bytes;
        }
    }
}
