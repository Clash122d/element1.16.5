// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import java.io.InputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.javax.activation.MimetypesFileTypeMap;

public abstract class FileLikePart extends PartBase
{
    private static final MimetypesFileTypeMap MIME_TYPES_FILE_TYPE_MAP;
    private String fileName;
    
    public FileLikePart(final String name, final String contentType, final Charset charset, final String fileName, final String contentId, final String transferEncoding) {
        super(name, computeContentType(contentType, fileName), charset, contentId, transferEncoding);
        this.fileName = fileName;
    }
    
    private static String computeContentType(final String contentType, final String fileName) {
        return (contentType != null) ? contentType : FileLikePart.MIME_TYPES_FILE_TYPE_MAP.getContentType(MiscUtils.withDefault(fileName, ""));
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    @Override
    public String toString() {
        return super.toString() + " filename=" + this.fileName;
    }
    
    static {
        try (final InputStream is = FileLikePart.class.getResourceAsStream("ahc-mime.types")) {
            MIME_TYPES_FILE_TYPE_MAP = new MimetypesFileTypeMap(is);
        }
        catch (final IOException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
