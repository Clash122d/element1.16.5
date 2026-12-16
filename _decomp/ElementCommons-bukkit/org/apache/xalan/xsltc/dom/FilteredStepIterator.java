// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.dom;

import org.apache.xml.dtm.DTMAxisIterator;

public final class FilteredStepIterator extends StepIterator
{
    private Filter _filter;
    
    public FilteredStepIterator(final DTMAxisIterator source, final DTMAxisIterator iterator, final Filter filter) {
        super(source, iterator);
        this._filter = filter;
    }
    
    public int next() {
        int node;
        while ((node = super.next()) != -1) {
            if (this._filter.test(node)) {
                return this.returnNode(node);
            }
        }
        return node;
    }
}
