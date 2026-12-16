// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.Iterator;
import java.util.List;

public class DSCCommentTitle extends AbstractDSCComment
{
    private String title;
    
    public DSCCommentTitle() {
    }
    
    public DSCCommentTitle(final String title) {
        this.title = title;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    @Override
    public String getName() {
        return "Title";
    }
    
    @Override
    public boolean hasValues() {
        return true;
    }
    
    @Override
    public void parseValue(final String value) {
        final List params = this.splitParams(value);
        final Iterator iter = params.iterator();
        this.title = iter.next();
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeDSCComment(this.getName(), this.getTitle());
    }
}
