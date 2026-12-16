// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc;

import java.io.IOException;
import java.io.Reader;
import java.io.InputStream;

public class ReaderInputStream extends InputStream
{
    private final Reader reader;
    
    public ReaderInputStream(final Reader reader) {
        this.reader = reader;
    }
    
    @Override
    public int read() throws IOException {
        return this.reader.read();
    }
}
