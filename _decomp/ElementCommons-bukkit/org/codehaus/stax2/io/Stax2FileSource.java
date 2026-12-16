// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.io;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URL;
import java.io.File;

public class Stax2FileSource extends Stax2ReferentialSource
{
    final File _file;
    
    public Stax2FileSource(final File f) {
        this._file = f;
    }
    
    @Override
    public URL getReference() {
        try {
            return this._file.toURL();
        }
        catch (final MalformedURLException e) {
            throw new IllegalArgumentException("(was " + e.getClass() + ") Could not convert File '" + this._file.getPath() + "' to URL: " + e);
        }
    }
    
    @Override
    public Reader constructReader() throws IOException {
        final String enc = this.getEncoding();
        if (enc != null && enc.length() > 0) {
            return new InputStreamReader(this.constructInputStream(), enc);
        }
        return new FileReader(this._file);
    }
    
    @Override
    public InputStream constructInputStream() throws IOException {
        return new FileInputStream(this._file);
    }
    
    public File getFile() {
        return this._file;
    }
}
