// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.compress.utils;

import java.io.IOException;
import java.io.OutputStream;
import java.io.FilterOutputStream;

public class FlushShieldFilterOutputStream extends FilterOutputStream
{
    public FlushShieldFilterOutputStream(final OutputStream out) {
        super(out);
    }
    
    @Override
    public void flush() throws IOException {
    }
}
