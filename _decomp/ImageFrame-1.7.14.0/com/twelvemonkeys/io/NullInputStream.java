// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.IOException;
import java.io.InputStream;

public class NullInputStream extends InputStream
{
    @Override
    public int read() throws IOException {
        return -1;
    }
    
    @Override
    public int available() throws IOException {
        return 0;
    }
    
    @Override
    public long skip(final long n) throws IOException {
        return 0L;
    }
}
