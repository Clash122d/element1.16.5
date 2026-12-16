// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import org.apache.xmlgraphics.ps.dsc.DSCCommentFactory;
import java.io.IOException;
import org.apache.xmlgraphics.ps.DSCConstants;
import org.apache.xmlgraphics.ps.PSGenerator;

public class DSCAtend extends AbstractDSCComment
{
    private String name;
    
    public DSCAtend(final String name) {
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public boolean hasValues() {
        return false;
    }
    
    @Override
    public boolean isAtend() {
        return true;
    }
    
    @Override
    public void parseValue(final String value) {
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeDSCComment(this.getName(), DSCConstants.ATEND);
    }
    
    public DSCComment createDSCCommentFromAtend() {
        return DSCCommentFactory.createDSCCommentFor(this.getName());
    }
}
