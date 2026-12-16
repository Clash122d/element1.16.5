// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc.events;

import java.util.HashSet;
import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.Iterator;
import java.util.List;
import org.apache.xmlgraphics.ps.PSProcSet;
import java.util.Collections;
import org.apache.xmlgraphics.ps.PSResource;
import java.util.TreeSet;
import java.util.Collection;
import java.util.Set;

public abstract class AbstractResourcesDSCComment extends AbstractDSCComment
{
    private Set resources;
    static final Set RESOURCE_TYPES;
    
    public AbstractResourcesDSCComment() {
    }
    
    public AbstractResourcesDSCComment(final Collection resources) {
        this.addResources(resources);
    }
    
    @Override
    public boolean hasValues() {
        return true;
    }
    
    private void prepareResourceSet() {
        if (this.resources == null) {
            this.resources = new TreeSet();
        }
    }
    
    public void addResource(final PSResource res) {
        this.prepareResourceSet();
        this.resources.add(res);
    }
    
    public void addResources(final Collection resources) {
        if (resources != null) {
            this.prepareResourceSet();
            this.resources.addAll(resources);
        }
    }
    
    public Set getResources() {
        return Collections.unmodifiableSet((Set<?>)this.resources);
    }
    
    @Override
    public void parseValue(final String value) {
        final List params = this.splitParams(value);
        String currentResourceType = null;
        final Iterator iter = params.iterator();
        while (iter.hasNext()) {
            final String name = iter.next();
            if (AbstractResourcesDSCComment.RESOURCE_TYPES.contains(name)) {
                currentResourceType = name;
            }
            if (currentResourceType == null) {
                throw new IllegalArgumentException("<resources> must begin with a resource type. Found: " + name);
            }
            if ("font".equals(currentResourceType)) {
                final String fontname = iter.next();
                this.addResource(new PSResource(name, fontname));
            }
            else if ("form".equals(currentResourceType)) {
                final String formname = iter.next();
                this.addResource(new PSResource(name, formname));
            }
            else if ("procset".equals(currentResourceType)) {
                final String procname = iter.next();
                final String version = iter.next();
                final String revision = iter.next();
                this.addResource(new PSProcSet(procname, Float.parseFloat(version), Integer.parseInt(revision)));
            }
            else {
                if (!"file".equals(currentResourceType)) {
                    throw new IllegalArgumentException("Invalid resource type: " + currentResourceType);
                }
                final String filename = iter.next();
                this.addResource(new PSResource(name, filename));
            }
        }
    }
    
    @Override
    public void generate(final PSGenerator gen) throws IOException {
        if (this.resources == null || this.resources.size() == 0) {
            return;
        }
        final StringBuffer sb = new StringBuffer();
        sb.append("%%").append(this.getName()).append(": ");
        boolean first = true;
        for (final Object resource : this.resources) {
            if (!first) {
                gen.writeln(sb.toString());
                sb.setLength(0);
                sb.append("%%+ ");
            }
            final PSResource res = (PSResource)resource;
            sb.append(res.getResourceSpecification());
            first = false;
        }
        gen.writeln(sb.toString());
    }
    
    static {
        (RESOURCE_TYPES = new HashSet()).add("font");
        AbstractResourcesDSCComment.RESOURCE_TYPES.add("procset");
        AbstractResourcesDSCComment.RESOURCE_TYPES.add("file");
        AbstractResourcesDSCComment.RESOURCE_TYPES.add("pattern");
        AbstractResourcesDSCComment.RESOURCE_TYPES.add("form");
        AbstractResourcesDSCComment.RESOURCE_TYPES.add("encoding");
    }
}
