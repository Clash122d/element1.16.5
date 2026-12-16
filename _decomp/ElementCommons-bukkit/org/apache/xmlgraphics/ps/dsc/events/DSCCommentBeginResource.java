// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import org.apache.xmlgraphics.ps.PSResource;

public class DSCCommentBeginResource extends AbstractResourceDSCComment
{
    private Integer min;
    private Integer max;
    
    public DSCCommentBeginResource() {
    }
    
    public DSCCommentBeginResource(final PSResource resource) {
        super(resource);
    }
    
    public DSCCommentBeginResource(final PSResource resource, final int min, final int max) {
        super(resource);
        this.min = min;
        this.max = max;
    }
    
    public Integer getMin() {
        return this.min;
    }
    
    public Integer getMax() {
        return this.max;
    }
    
    @Override
    public String getName() {
        return "BeginResource";
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        if (this.getMin() != null) {
            final Object[] params = { this.getResource(), this.getMin(), this.getMax() };
            gen.writeDSCComment(this.getName(), params);
        }
        else {
            super.generate(gen);
        }
    }
}
