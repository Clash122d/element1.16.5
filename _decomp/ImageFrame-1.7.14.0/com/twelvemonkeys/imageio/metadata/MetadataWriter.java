// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

import java.io.IOException;
import javax.imageio.stream.ImageOutputStream;

public abstract class MetadataWriter
{
    public abstract boolean write(final Directory p0, final ImageOutputStream p1) throws IOException;
}
