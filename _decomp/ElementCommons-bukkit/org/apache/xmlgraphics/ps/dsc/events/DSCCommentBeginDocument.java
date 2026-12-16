// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import java.util.ArrayList;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.Iterator;
import java.util.List;
import org.apache.xmlgraphics.ps.PSResource;

public class DSCCommentBeginDocument extends AbstractDSCComment
{
    private PSResource resource;
    private Float version;
    private String type;
    
    public DSCCommentBeginDocument() {
    }
    
    public DSCCommentBeginDocument(final PSResource resource) {
        this.resource = resource;
        if (resource != null && !"file".equals(resource.getType())) {
            throw new IllegalArgumentException("Resource must be of type 'file'");
        }
    }
    
    public DSCCommentBeginDocument(final PSResource resource, final Float version, final String type) {
        this(resource);
        this.version = version;
        this.type = type;
    }
    
    public Float getVersion() {
        return this.version;
    }
    
    public String getType() {
        return this.type;
    }
    
    @Override
    public String getName() {
        return "BeginDocument";
    }
    
    public PSResource getResource() {
        return this.resource;
    }
    
    @Override
    public boolean hasValues() {
        return true;
    }
    
    @Override
    public void parseValue(final String value) {
        final List params = this.splitParams(value);
        final Iterator iter = params.iterator();
        final String name = iter.next();
        this.resource = new PSResource("file", name);
        if (iter.hasNext()) {
            this.version = Float.valueOf(iter.next().toString());
            this.type = null;
            if (iter.hasNext()) {
                this.type = iter.next();
            }
        }
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        final List params = new ArrayList();
        params.add(this.getResource().getName());
        if (this.getVersion() != null) {
            params.add(this.getVersion());
            if (this.getType() != null) {
                params.add(this.getType());
            }
        }
        gen.writeDSCComment(this.getName(), params.toArray());
    }
}
