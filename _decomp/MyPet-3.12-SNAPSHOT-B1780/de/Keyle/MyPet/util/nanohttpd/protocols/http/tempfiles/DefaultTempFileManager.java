// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles;

import java.util.Iterator;
import java.util.logging.Level;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.NanoHTTPD;
import java.util.ArrayList;
import java.util.List;
import java.io.File;

public class DefaultTempFileManager implements ITempFileManager
{
    private final File tmpdir;
    private final List<ITempFile> tempFiles;
    
    public DefaultTempFileManager() {
        this.tmpdir = new File(System.getProperty("java.io.tmpdir"));
        if (!this.tmpdir.exists()) {
            this.tmpdir.mkdirs();
        }
        this.tempFiles = new ArrayList<ITempFile>();
    }
    
    @Override
    public void clear() {
        for (final ITempFile file : this.tempFiles) {
            try {
                file.delete();
            }
            catch (final Exception ignored) {
                NanoHTTPD.LOG.log(Level.WARNING, "could not delete file ", ignored);
            }
        }
        this.tempFiles.clear();
    }
    
    @Override
    public ITempFile createTempFile(final String filename_hint) throws Exception {
        final DefaultTempFile tempFile = new DefaultTempFile(this.tmpdir);
        this.tempFiles.add(tempFile);
        return tempFile;
    }
}
