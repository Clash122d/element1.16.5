// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

import java.io.IOException;
import javax.imageio.stream.ImageInputStream;

public abstract class MetadataReader
{
    public abstract Directory read(final ImageInputStream p0) throws IOException;
}
