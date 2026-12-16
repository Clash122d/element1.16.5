// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.loader;

import java.io.FileNotFoundException;
import javax.xml.transform.Source;

public interface ImageSessionContext
{
    ImageContext getParentContext();
    
    float getTargetResolution();
    
    Source newSource(final String p0);
    
    Source getSource(final String p0);
    
    Source needSource(final String p0) throws FileNotFoundException;
    
    void returnSource(final String p0, final Source p1);
}
