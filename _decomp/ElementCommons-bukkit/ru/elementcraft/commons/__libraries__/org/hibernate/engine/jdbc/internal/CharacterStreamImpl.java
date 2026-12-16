// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.DataHelper;
import java.io.StringReader;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;

public class CharacterStreamImpl implements CharacterStream
{
    private final long length;
    private Reader reader;
    private String string;
    
    public CharacterStreamImpl(final String chars) {
        this.string = chars;
        this.length = chars.length();
    }
    
    public CharacterStreamImpl(final Reader reader, final long length) {
        this.reader = reader;
        this.length = length;
    }
    
    @Override
    public Reader asReader() {
        if (this.reader == null) {
            this.reader = new StringReader(this.string);
        }
        return this.reader;
    }
    
    @Override
    public String asString() {
        if (this.string == null) {
            this.string = DataHelper.extractString(this.reader);
        }
        return this.string;
    }
    
    @Override
    public long getLength() {
        return this.length;
    }
    
    @Override
    public void release() {
        if (this.reader == null) {
            return;
        }
        try {
            this.reader.close();
        }
        catch (final IOException ex) {}
    }
}
