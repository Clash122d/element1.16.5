// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;

public class DSCCommentEndOfFile extends AbstractDSCComment
{
    @Override
    public String getName() {
        return "EOF";
    }
    
    @Override
    public boolean hasValues() {
        return false;
    }
    
    @Override
    public void parseValue(final String value) {
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeDSCComment(this.getName());
    }
    
    @Override
    public int getEventType() {
        return 4;
    }
}
