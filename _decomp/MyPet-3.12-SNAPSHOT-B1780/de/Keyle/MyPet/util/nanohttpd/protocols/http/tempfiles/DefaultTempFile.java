// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles;

import de.Keyle.MyPet.util.nanohttpd.protocols.http.NanoHTTPD;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.File;

public class DefaultTempFile implements ITempFile
{
    private final File file;
    private final OutputStream fstream;
    
    public DefaultTempFile(final File tempdir) throws IOException {
        this.file = File.createTempFile("NanoHTTPD-", "", tempdir);
        this.fstream = new FileOutputStream(this.file);
    }
    
    @Override
    public void delete() throws Exception {
        NanoHTTPD.safeClose(this.fstream);
        if (!this.file.delete()) {
            throw new Exception("could not delete temporary file: " + this.file.getAbsolutePath());
        }
    }
    
    @Override
    public String getName() {
        return this.file.getAbsolutePath();
    }
    
    @Override
    public OutputStream open() throws Exception {
        return this.fstream;
    }
}
