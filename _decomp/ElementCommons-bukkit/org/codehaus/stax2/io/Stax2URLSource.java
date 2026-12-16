// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.io;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;

public class Stax2URLSource extends Stax2ReferentialSource
{
    final URL mURL;
    
    public Stax2URLSource(final URL url) {
        this.mURL = url;
    }
    
    @Override
    public URL getReference() {
        return this.mURL;
    }
    
    @Override
    public Reader constructReader() throws IOException {
        final String enc = this.getEncoding();
        if (enc != null && enc.length() > 0) {
            return new InputStreamReader(this.constructInputStream(), enc);
        }
        return new InputStreamReader(this.constructInputStream());
    }
    
    @Override
    public InputStream constructInputStream() throws IOException {
        if ("file".equals(this.mURL.getProtocol())) {
            return new FileInputStream(this.mURL.getPath());
        }
        return this.mURL.openStream();
    }
}
