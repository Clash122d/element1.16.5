// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n.implementations;

import org.slf4j.LoggerFactory;
import org.w3c.dom.Node;
import java.util.Iterator;
import org.w3c.dom.Attr;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;

public class NameSpaceSymbTable
{
    private static final Logger LOG;
    private static final String XMLNS = "xmlns";
    private static final SymbMap initialMap;
    private SymbMap symb;
    private final List<SymbMap> level;
    private boolean cloned;
    
    public NameSpaceSymbTable() {
        this.level = new ArrayList<SymbMap>();
        this.cloned = true;
        try {
            this.symb = NameSpaceSymbTable.initialMap.clone();
        }
        catch (final CloneNotSupportedException e) {
            NameSpaceSymbTable.LOG.error("Error cloning the initial map");
        }
    }
    
    public void getUnrenderedNodes(final Collection<Attr> result) {
        for (NameSpaceSymbEntry n : this.symb.entrySet()) {
            if (!n.rendered && n.n != null) {
                n = n.clone();
                this.needsClone();
                this.symb.put(n.prefix, n);
                n.lastrendered = n.uri;
                n.rendered = true;
                result.add(n.n);
            }
        }
    }
    
    public void outputNodePush() {
        this.push();
    }
    
    public void outputNodePop() {
        this.pop();
    }
    
    public void push() {
        this.level.add(null);
        this.cloned = false;
    }
    
    public void pop() {
        final int size = this.level.size() - 1;
        final Object ob = this.level.remove(size);
        if (ob != null) {
            this.symb = (SymbMap)ob;
            if (size == 0) {
                this.cloned = false;
            }
            else {
                this.cloned = (this.level.get(size - 1) != this.symb);
            }
        }
        else {
            this.cloned = false;
        }
    }
    
    final void needsClone() {
        if (!this.cloned) {
            this.level.set(this.level.size() - 1, this.symb);
            try {
                this.symb = this.symb.clone();
            }
            catch (final CloneNotSupportedException e) {
                NameSpaceSymbTable.LOG.error("Error cloning the symbol map");
            }
            this.cloned = true;
        }
    }
    
    public Attr getMapping(final String prefix) {
        NameSpaceSymbEntry entry = this.symb.get(prefix);
        if (entry == null) {
            return null;
        }
        if (entry.rendered) {
            return null;
        }
        entry = entry.clone();
        this.needsClone();
        this.symb.put(prefix, entry);
        entry.rendered = true;
        entry.lastrendered = entry.uri;
        return entry.n;
    }
    
    public Attr getMappingWithoutRendered(final String prefix) {
        final NameSpaceSymbEntry entry = this.symb.get(prefix);
        if (entry == null) {
            return null;
        }
        if (entry.rendered) {
            return null;
        }
        return entry.n;
    }
    
    public boolean addMapping(final String prefix, final String uri, final Attr n) {
        final NameSpaceSymbEntry ob = this.symb.get(prefix);
        if (ob != null && uri.equals(ob.uri)) {
            return false;
        }
        final NameSpaceSymbEntry ne = new NameSpaceSymbEntry(uri, n, false, prefix);
        this.needsClone();
        this.symb.put(prefix, ne);
        if (ob != null) {
            ne.lastrendered = ob.lastrendered;
            if (ob.lastrendered != null && ob.lastrendered.equals(uri)) {
                ne.rendered = true;
            }
        }
        return true;
    }
    
    public Node addMappingAndRender(final String prefix, final String uri, final Attr n) {
        NameSpaceSymbEntry ob = this.symb.get(prefix);
        if (ob != null && uri.equals(ob.uri)) {
            if (!ob.rendered) {
                ob = ob.clone();
                this.needsClone();
                this.symb.put(prefix, ob);
                ob.lastrendered = uri;
                ob.rendered = true;
                return ob.n;
            }
            return null;
        }
        else {
            final NameSpaceSymbEntry ne = new NameSpaceSymbEntry(uri, n, true, prefix);
            ne.lastrendered = uri;
            this.needsClone();
            this.symb.put(prefix, ne);
            if (ob != null && ob.lastrendered != null && ob.lastrendered.equals(uri)) {
                ne.rendered = true;
                return null;
            }
            return ne.n;
        }
    }
    
    public int getLevel() {
        return this.level.size();
    }
    
    public void removeMapping(final String prefix) {
        final NameSpaceSymbEntry ob = this.symb.get(prefix);
        if (ob != null) {
            this.needsClone();
            this.symb.put(prefix, null);
        }
    }
    
    public void removeMappingIfNotRender(final String prefix) {
        final NameSpaceSymbEntry ob = this.symb.get(prefix);
        if (ob != null && !ob.rendered) {
            this.needsClone();
            this.symb.put(prefix, null);
        }
    }
    
    public boolean removeMappingIfRender(final String prefix) {
        final NameSpaceSymbEntry ob = this.symb.get(prefix);
        if (ob != null && ob.rendered) {
            this.needsClone();
            this.symb.put(prefix, null);
        }
        return false;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)NameSpaceSymbTable.class);
        initialMap = new SymbMap();
        final NameSpaceSymbEntry ne = new NameSpaceSymbEntry("", null, true, "xmlns");
        ne.lastrendered = "";
        NameSpaceSymbTable.initialMap.put("xmlns", ne);
    }
}
