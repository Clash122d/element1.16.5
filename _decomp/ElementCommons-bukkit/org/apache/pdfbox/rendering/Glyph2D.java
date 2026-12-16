// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.rendering;

import java.io.IOException;
import java.awt.geom.GeneralPath;

interface Glyph2D
{
    GeneralPath getPathForCharacterCode(final int p0) throws IOException;
    
    void dispose();
}
