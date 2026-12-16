// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.extractor;

import java.io.IOException;
import java.io.Closeable;

public interface POITextExtractor extends Closeable
{
    String getText();
    
    POITextExtractor getMetadataTextExtractor();
    
    void setCloseFilesystem(final boolean p0);
    
    boolean isCloseFilesystem();
    
    Closeable getFilesystem();
    
    default void close() throws IOException {
        final Closeable fs = this.getFilesystem();
        if (this.isCloseFilesystem() && fs != null) {
            fs.close();
        }
    }
    
    Object getDocument();
}
