// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import org.apache.xmlgraphics.ps.dsc.DSCParserConstants;

public interface DSCEvent extends DSCParserConstants
{
    int getEventType();
    
    DSCComment asDSCComment();
    
    PostScriptLine asLine();
    
    boolean isDSCComment();
    
    boolean isComment();
    
    boolean isHeaderComment();
    
    boolean isLine();
    
    void generate(final PSGenerator p0) throws IOException;
}
