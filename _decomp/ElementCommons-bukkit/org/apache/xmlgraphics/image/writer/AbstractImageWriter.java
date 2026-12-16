// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.writer;

import java.io.IOException;
import java.io.OutputStream;

public abstract class AbstractImageWriter implements ImageWriter
{
    @Override
    public MultiImageWriter createMultiImageWriter(final OutputStream out) throws IOException {
        throw new UnsupportedOperationException("This ImageWriter does not support writing multiple images to a single image file.");
    }
    
    @Override
    public boolean isFunctional() {
        return true;
    }
    
    @Override
    public boolean supportsMultiImageWriter() {
        return false;
    }
}
