// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part;

import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.FileLikePart;

public abstract class FileLikeMultipartPart<T extends FileLikePart> extends MultipartPart<T>
{
    private static final byte[] FILE_NAME_BYTES;
    
    FileLikeMultipartPart(final T part, final byte[] boundary) {
        super(part, boundary);
    }
    
    @Override
    protected void visitDispositionHeader(final PartVisitor visitor) {
        super.visitDispositionHeader(visitor);
        if (this.part.getFileName() != null) {
            visitor.withBytes(FileLikeMultipartPart.FILE_NAME_BYTES);
            visitor.withByte((byte)34);
            visitor.withBytes(this.part.getFileName().getBytes((this.part.getCharset() != null) ? this.part.getCharset() : StandardCharsets.UTF_8));
            visitor.withByte((byte)34);
        }
    }
    
    static {
        FILE_NAME_BYTES = "; filename=".getBytes(StandardCharsets.US_ASCII);
    }
}
