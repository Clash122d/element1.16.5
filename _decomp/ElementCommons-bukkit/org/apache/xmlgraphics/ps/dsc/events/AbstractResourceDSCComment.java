// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.Iterator;
import java.util.List;
import org.apache.xmlgraphics.ps.PSProcSet;
import org.apache.xmlgraphics.ps.PSResource;

public abstract class AbstractResourceDSCComment extends AbstractDSCComment
{
    private PSResource resource;
    
    public AbstractResourceDSCComment() {
    }
    
    public AbstractResourceDSCComment(final PSResource resource) {
        this.resource = resource;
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
        if ("font".equals(name)) {
            final String fontname = iter.next();
            this.resource = new PSResource(name, fontname);
        }
        else if ("procset".equals(name)) {
            final String procname = iter.next();
            final String version = iter.next();
            final String revision = iter.next();
            this.resource = new PSProcSet(procname, Float.parseFloat(version), Integer.parseInt(revision));
        }
        else if ("file".equals(name)) {
            final String filename = iter.next();
            this.resource = new PSResource(name, filename);
        }
        else if ("form".equals(name)) {
            final String formname = iter.next();
            this.resource = new PSResource(name, formname);
        }
        else if ("pattern".equals(name)) {
            final String patternname = iter.next();
            this.resource = new PSResource(name, patternname);
        }
        else {
            if (!"encoding".equals(name)) {
                throw new IllegalArgumentException("Invalid resource type: " + name);
            }
            final String encodingname = iter.next();
            this.resource = new PSResource(name, encodingname);
        }
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        gen.writeDSCComment(this.getName(), this.getResource());
    }
}
