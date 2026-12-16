// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import java.io.IOException;
import org.apache.xmlgraphics.ps.dsc.events.DSCEvent;

public interface NestedDocumentHandler
{
    void handle(final DSCEvent p0, final DSCParser p1) throws IOException, DSCException;
}
