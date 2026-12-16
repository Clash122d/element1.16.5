// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;

public interface DSCComment extends DSCEvent
{
    String getName();
    
    void parseValue(final String p0);
    
    boolean hasValues();
    
    boolean isAtend();
    
    void generate(final PSGenerator p0) throws IOException;
}
