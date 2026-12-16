// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.font;

import java.io.IOException;
import java.awt.geom.GeneralPath;

public interface PDVectorFont
{
    GeneralPath getPath(final int p0) throws IOException;
    
    boolean hasGlyph(final int p0) throws IOException;
}
