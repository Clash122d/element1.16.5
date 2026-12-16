// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import org.apache.xmlgraphics.ps.dsc.events.DSCComment;
import java.io.IOException;

public interface DSCHandler
{
    void startDocument(final String p0) throws IOException;
    
    void endDocument() throws IOException;
    
    void handleDSCComment(final DSCComment p0) throws IOException;
    
    void line(final String p0) throws IOException;
    
    void comment(final String p0) throws IOException;
}
