// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.util;

import java.io.File;
import java.io.IOException;
import java.awt.Graphics2D;
import org.apache.poi.util.Internal;
import java.io.Closeable;

@Internal
interface OutputFormat extends Closeable
{
    Graphics2D addSlide(final double p0, final double p1) throws IOException;
    
    void writeSlide(final MFProxy p0, final File p1) throws IOException;
    
    default void writeDocument(final MFProxy proxy, final File outFile) throws IOException {
    }
}
