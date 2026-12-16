// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps.dsc;

import org.apache.xmlgraphics.ps.dsc.events.DSCCommentDocumentSuppliedResources;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentDocumentNeededResources;
import org.apache.xmlgraphics.ps.dsc.events.DSCCommentPageResources;
import java.io.IOException;
import org.apache.xmlgraphics.ps.PSGenerator;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import org.apache.xmlgraphics.ps.PSResource;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

public class ResourceTracker
{
    private Set documentSuppliedResources;
    private Set documentNeededResources;
    private Set usedResources;
    private Set pageResources;
    private Map resourceUsageCounts;
    
    public Set getDocumentSuppliedResources() {
        if (this.documentSuppliedResources != null) {
            return Collections.unmodifiableSet((Set<?>)this.documentSuppliedResources);
        }
        return Collections.EMPTY_SET;
    }
    
    public Set getDocumentNeededResources() {
        if (this.documentNeededResources != null) {
            return Collections.unmodifiableSet((Set<?>)this.documentNeededResources);
        }
        return Collections.EMPTY_SET;
    }
    
    public void notifyStartNewPage() {
        if (this.pageResources != null) {
            this.pageResources.clear();
        }
    }
    
    public void registerSuppliedResource(final PSResource res) {
        if (this.documentSuppliedResources == null) {
            this.documentSuppliedResources = new HashSet();
        }
        this.documentSuppliedResources.add(res);
        if (this.documentNeededResources != null) {
            this.documentNeededResources.remove(res);
        }
    }
    
    public void registerNeededResource(final PSResource res) {
        if (this.documentSuppliedResources == null || !this.documentSuppliedResources.contains(res)) {
            if (this.documentNeededResources == null) {
                this.documentNeededResources = new HashSet();
            }
            this.documentNeededResources.add(res);
        }
    }
    
    private void preparePageResources() {
        if (this.pageResources == null) {
            this.pageResources = new HashSet();
        }
    }
    
    private void prepareUsageCounts() {
        if (this.resourceUsageCounts == null) {
            this.resourceUsageCounts = new HashMap();
        }
    }
    
    public void notifyResourceUsageOnPage(final PSResource res) {
        this.preparePageResources();
        this.pageResources.add(res);
        this.prepareUsageCounts();
        final Counter counter = this.resourceUsageCounts.get(res);
        if (counter == null) {
            this.resourceUsageCounts.put(res, new Counter());
        }
        else {
            counter.inc();
        }
    }
    
    public void notifyResourceUsageOnPage(final Collection resources) {
        this.preparePageResources();
        for (final Object resource : resources) {
            final PSResource res = (PSResource)resource;
            this.notifyResourceUsageOnPage(res);
        }
    }
    
    public boolean isResourceSupplied(final PSResource res) {
        return this.documentSuppliedResources != null && this.documentSuppliedResources.contains(res);
    }
    
    public void writeResources(final boolean pageLevel, final PSGenerator gen) throws IOException {
        if (pageLevel) {
            this.writePageResources(gen);
        }
        else {
            this.writeDocumentResources(gen);
        }
    }
    
    public void writePageResources(final PSGenerator gen) throws IOException {
        new DSCCommentPageResources(this.pageResources).generate(gen);
        if (this.usedResources == null) {
            this.usedResources = new HashSet();
        }
        this.usedResources.addAll(this.pageResources);
    }
    
    public void writeDocumentResources(final PSGenerator gen) throws IOException {
        if (this.usedResources != null) {
            for (final Object usedResource : this.usedResources) {
                final PSResource res = (PSResource)usedResource;
                if (this.documentSuppliedResources == null || !this.documentSuppliedResources.contains(res)) {
                    this.registerNeededResource(res);
                }
            }
        }
        new DSCCommentDocumentNeededResources(this.documentNeededResources).generate(gen);
        new DSCCommentDocumentSuppliedResources(this.documentSuppliedResources).generate(gen);
    }
    
    public void declareInlined(final PSResource res) {
        if (this.documentNeededResources != null) {
            this.documentNeededResources.remove(res);
        }
        if (this.documentSuppliedResources != null) {
            this.documentSuppliedResources.remove(res);
        }
        if (this.pageResources != null) {
            this.pageResources.remove(res);
        }
        if (this.usedResources != null) {
            this.usedResources.remove(res);
        }
    }
    
    public long getUsageCount(final PSResource res) {
        final Counter counter = this.resourceUsageCounts.get(res);
        return (counter != null) ? counter.getCount() : 0L;
    }
    
    private static class Counter
    {
        private long count;
        
        private Counter() {
            this.count = 1L;
        }
        
        public void inc() {
            ++this.count;
        }
        
        public long getCount() {
            return this.count;
        }
        
        @Override
        public String toString() {
            return Long.toString(this.count);
        }
    }
}
