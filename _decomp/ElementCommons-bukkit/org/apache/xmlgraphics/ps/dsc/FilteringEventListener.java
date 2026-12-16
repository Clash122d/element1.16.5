// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import java.io.IOException;
import org.apache.xmlgraphics.ps.dsc.events.DSCEvent;

public class FilteringEventListener implements DSCListener
{
    private DSCFilter filter;
    
    public FilteringEventListener(final DSCFilter filter) {
        this.filter = filter;
    }
    
    @Override
    public void processEvent(final DSCEvent event, final DSCParser parser) throws IOException, DSCException {
        if (!this.filter.accept(event)) {
            parser.next();
        }
    }
}
