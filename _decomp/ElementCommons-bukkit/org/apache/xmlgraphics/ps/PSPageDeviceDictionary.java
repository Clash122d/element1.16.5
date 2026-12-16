// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.ps;

import java.util.Iterator;
import java.util.Map;

public class PSPageDeviceDictionary extends PSDictionary
{
    private static final long serialVersionUID = 845943256485806509L;
    private boolean flushOnRetrieval;
    private PSDictionary unRetrievedContentDictionary;
    
    @Override
    public Object put(final Object key, final Object value) {
        final Object previousValue = super.put(key, value);
        if (this.flushOnRetrieval && (previousValue == null || !previousValue.equals(value))) {
            this.unRetrievedContentDictionary.put(key, value);
        }
        return previousValue;
    }
    
    @Override
    public void putAll(final Map m) {
        for (final Object x : m.entrySet()) {
            final Map.Entry e = (Map.Entry)x;
            this.put(e.getKey(), e.getValue());
        }
    }
    
    @Override
    public void clear() {
        super.clear();
        if (this.unRetrievedContentDictionary != null) {
            this.unRetrievedContentDictionary.clear();
        }
    }
    
    @Override
    public boolean isEmpty() {
        if (this.flushOnRetrieval) {
            return this.unRetrievedContentDictionary.isEmpty();
        }
        return super.isEmpty();
    }
    
    public void setFlushOnRetrieval(final boolean flushOnRetrieval) {
        this.flushOnRetrieval = flushOnRetrieval;
        if (flushOnRetrieval) {
            this.unRetrievedContentDictionary = new PSDictionary();
        }
    }
    
    public String getContent() {
        String content;
        if (this.flushOnRetrieval) {
            content = this.unRetrievedContentDictionary.toString();
            this.unRetrievedContentDictionary.clear();
        }
        else {
            content = super.toString();
        }
        return content;
    }
}
