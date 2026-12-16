// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.storage;

import java.io.IOException;
import java.io.OutputStream;

public interface BlockWritable
{
    void writeBlocks(final OutputStream p0) throws IOException;
}
