// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.nio.charset.Charset;
import java.io.File;

public class FilePart extends FileLikePart
{
    private final File file;
    
    public FilePart(final String name, final File file) {
        this(name, file, null);
    }
    
    public FilePart(final String name, final File file, final String contentType) {
        this(name, file, contentType, null);
    }
    
    public FilePart(final String name, final File file, final String contentType, final Charset charset) {
        this(name, file, contentType, charset, null);
    }
    
    public FilePart(final String name, final File file, final String contentType, final Charset charset, final String fileName) {
        this(name, file, contentType, charset, fileName, null);
    }
    
    public FilePart(final String name, final File file, final String contentType, final Charset charset, final String fileName, final String contentId) {
        this(name, file, contentType, charset, fileName, contentId, null);
    }
    
    public FilePart(final String name, final File file, final String contentType, final Charset charset, final String fileName, final String contentId, final String transferEncoding) {
        super(name, contentType, charset, (fileName != null) ? fileName : file.getName(), contentId, transferEncoding);
        if (!Assertions.assertNotNull(file, "file").isFile()) {
            throw new IllegalArgumentException("File is not a normal file " + file.getAbsolutePath());
        }
        if (!file.canRead()) {
            throw new IllegalArgumentException("File is not readable " + file.getAbsolutePath());
        }
        this.file = file;
    }
    
    public File getFile() {
        return this.file;
    }
}
