// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.DSCConstants;
import org.apache.xmlgraphics.ps.PSGenerator;

public class DSCCommentPages extends AbstractDSCComment
{
    private int pageCount;
    
    public DSCCommentPages() {
        this.pageCount = -1;
    }
    
    public DSCCommentPages(final int pageCount) {
        this.pageCount = -1;
        this.pageCount = pageCount;
    }
    
    public int getPageCount() {
        return this.pageCount;
    }
    
    public void setPageCount(final int count) {
        this.pageCount = count;
    }
    
    @Override
    public String getName() {
        return "Pages";
    }
    
    @Override
    public boolean hasValues() {
        return true;
    }
    
    @Override
    public void parseValue(final String value) {
        this.pageCount = Integer.parseInt(value);
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        if (this.getPageCount() > 0) {
            gen.writeDSCComment(this.getName(), this.getPageCount());
        }
        else {
            gen.writeDSCComment(this.getName(), DSCConstants.ATEND);
        }
    }
}
