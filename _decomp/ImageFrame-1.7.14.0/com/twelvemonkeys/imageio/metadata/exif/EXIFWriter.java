// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata.exif;

import com.twelvemonkeys.imageio.metadata.Entry;
import java.util.Collection;
import java.io.IOException;
import javax.imageio.stream.ImageOutputStream;
import com.twelvemonkeys.imageio.metadata.Directory;
import com.twelvemonkeys.imageio.metadata.tiff.TIFFWriter;
import com.twelvemonkeys.imageio.metadata.MetadataWriter;

@Deprecated
public final class EXIFWriter extends MetadataWriter
{
    private final TIFFWriter delegate;
    
    public EXIFWriter() {
        this.delegate = new TIFFWriter();
    }
    
    @Override
    public boolean write(final Directory directory, final ImageOutputStream imageOutputStream) throws IOException {
        return this.delegate.write(directory, imageOutputStream);
    }
    
    public boolean write(final Collection<Entry> collection, final ImageOutputStream imageOutputStream) throws IOException {
        return this.delegate.write(collection, imageOutputStream);
    }
}
