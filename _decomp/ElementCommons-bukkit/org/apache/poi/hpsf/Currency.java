// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hpsf;

import org.apache.poi.util.LittleEndianByteArrayInputStream;
import org.apache.poi.util.Internal;

@Internal
public class Currency
{
    private static final int SIZE = 8;
    private final byte[] _value;
    
    public Currency() {
        this._value = new byte[8];
    }
    
    public void read(final LittleEndianByteArrayInputStream lei) {
        lei.readFully(this._value);
    }
}
