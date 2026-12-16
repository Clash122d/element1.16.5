// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader.impl;

import java.io.IOException;
import java.util.Arrays;
import javax.imageio.stream.ImageInputStream;
import org.apache.xmlgraphics.image.loader.spi.ImagePreloader;

public abstract class AbstractImagePreloader implements ImagePreloader
{
    protected byte[] getHeader(final ImageInputStream in, final int size) throws IOException {
        final byte[] header = new byte[size];
        final long startPos = in.getStreamPosition();
        final int read = in.read(header);
        if (read < size) {
            Arrays.fill(header, (byte)0);
        }
        in.seek(startPos);
        return header;
    }
    
    @Override
    public int getPriority() {
        return 1000;
    }
}
