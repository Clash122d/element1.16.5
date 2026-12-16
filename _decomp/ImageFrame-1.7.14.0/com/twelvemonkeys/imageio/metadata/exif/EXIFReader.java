// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.exif;

import java.io.IOException;
import com.twelvemonkeys.imageio.metadata.Directory;
import javax.imageio.stream.ImageInputStream;
import com.twelvemonkeys.imageio.metadata.tiff.TIFFReader;
import com.twelvemonkeys.imageio.metadata.MetadataReader;

@Deprecated
public final class EXIFReader extends MetadataReader
{
    private final TIFFReader delegate;
    
    public EXIFReader() {
        this.delegate = new TIFFReader();
    }
    
    @Override
    public Directory read(final ImageInputStream imageInputStream) throws IOException {
        return this.delegate.read(imageInputStream);
    }
}
