// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.internal.io.parallelgzip;

import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;

public class ParallelGZIPInputStream extends GZIPInputStream
{
    public ParallelGZIPInputStream(final InputStream in, final int size) throws IOException {
        super(in, size);
    }
    
    public ParallelGZIPInputStream(final InputStream in) throws IOException {
        super(in);
    }
}
