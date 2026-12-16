// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;

public class DSCHeaderComment extends AbstractEvent
{
    private String comment;
    
    public DSCHeaderComment(final String comment) {
        this.comment = comment;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public boolean isPSAdobe30() {
        return this.getComment().startsWith("%!PS-Adobe-3.0".substring(2));
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeln("%!" + this.getComment());
    }
    
    @Override
    public int getEventType() {
        return 0;
    }
    
    @Override
    public boolean isHeaderComment() {
        return true;
    }
}
