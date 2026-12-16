// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.io.input;

import java.io.IOException;
import java.io.InputStream;

public class MarkShieldInputStream extends ProxyInputStream
{
    public MarkShieldInputStream(final InputStream in) {
        super(in);
    }
    
    @Override
    public void mark(final int readlimit) {
    }
    
    @Override
    public boolean markSupported() {
        return false;
    }
    
    @Override
    public void reset() throws IOException {
        throw UnsupportedOperationExceptions.reset();
    }
}
