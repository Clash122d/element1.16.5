// 
// Decompiled by Procyon v0.6.0
// 

package org.codehaus.stax2.io;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.FileWriter;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.io.File;

public class Stax2FileResult extends Stax2ReferentialResult
{
    final File mFile;
    
    public Stax2FileResult(final File f) {
        this.mFile = f;
    }
    
    @Override
    public Writer constructWriter() throws IOException {
        final String enc = this.getEncoding();
        if (enc != null && enc.length() > 0) {
            return new OutputStreamWriter(this.constructOutputStream(), enc);
        }
        return new FileWriter(this.mFile);
    }
    
    @Override
    public OutputStream constructOutputStream() throws IOException {
        return new FileOutputStream(this.mFile);
    }
    
    public File getFile() {
        return this.mFile;
    }
}
