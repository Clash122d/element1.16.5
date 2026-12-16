// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.codec.language;

import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.EncoderException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.StringEncoder;

public abstract class AbstractCaverphone implements StringEncoder
{
    @Override
    public Object encode(final Object source) throws EncoderException {
        if (!(source instanceof String)) {
            throw new EncoderException("Parameter supplied to Caverphone encode is not of type java.lang.String");
        }
        return this.encode((String)source);
    }
    
    public boolean isEncodeEqual(final String str1, final String str2) throws EncoderException {
        return this.encode(str1).equals(this.encode(str2));
    }
}
