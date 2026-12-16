// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox;

import java.awt.geom.GeneralPath;
import java.util.List;
import org.apache.fontbox.util.BoundingBox;
import java.io.IOException;

public interface FontBoxFont
{
    String getName() throws IOException;
    
    BoundingBox getFontBBox() throws IOException;
    
    List<Number> getFontMatrix() throws IOException;
    
    GeneralPath getPath(final String p0) throws IOException;
    
    float getWidth(final String p0) throws IOException;
    
    boolean hasGlyph(final String p0) throws IOException;
}
