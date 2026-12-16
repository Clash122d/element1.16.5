// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.Iterator;
import java.util.List;

public class DSCCommentPage extends AbstractDSCComment
{
    private String pageName;
    private int pagePosition;
    
    public DSCCommentPage() {
        this.pagePosition = -1;
    }
    
    public DSCCommentPage(final String pageName, final int pagePosition) {
        this.pagePosition = -1;
        this.setPageName(pageName);
        this.setPagePosition(pagePosition);
    }
    
    public DSCCommentPage(final int pagePosition) {
        this(Integer.toString(pagePosition), pagePosition);
    }
    
    public String getPageName() {
        return this.pageName;
    }
    
    public void setPageName(final String name) {
        this.pageName = name;
    }
    
    public int getPagePosition() {
        return this.pagePosition;
    }
    
    public void setPagePosition(final int position) {
        if (position <= 0) {
            throw new IllegalArgumentException("position must be 1 or above");
        }
        this.pagePosition = position;
    }
    
    @Override
    public String getName() {
        return "Page";
    }
    
    @Override
    public boolean hasValues() {
        return true;
    }
    
    @Override
    public void parseValue(final String value) {
        final List params = this.splitParams(value);
        final Iterator iter = params.iterator();
        this.pageName = iter.next();
        this.pagePosition = Integer.parseInt(iter.next());
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeDSCComment(this.getName(), new Object[] { this.getPageName(), this.getPagePosition() });
    }
}
