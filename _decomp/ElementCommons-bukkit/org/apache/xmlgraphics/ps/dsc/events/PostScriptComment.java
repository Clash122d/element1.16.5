// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;

public class PostScriptComment extends AbstractEvent
{
    private String comment;
    
    public PostScriptComment(final String comment) {
        if (comment != null && comment.startsWith("%")) {
            this.comment = comment.substring(1);
        }
        else {
            this.comment = comment;
        }
    }
    
    public String getComment() {
        return this.comment;
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.commentln("%" + this.getComment());
    }
    
    @Override
    public int getEventType() {
        return 2;
    }
    
    @Override
    public boolean isComment() {
        return true;
    }
}
