// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.dom;

import org.apache.xalan.xsltc.runtime.BasisLibrary;
import org.apache.xml.dtm.DTMFilter;
import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xml.dtm.ref.DTMAxisIteratorBase;

public final class FilterIterator extends DTMAxisIteratorBase
{
    private DTMAxisIterator _source;
    private final DTMFilter _filter;
    private final boolean _isReverse;
    
    public FilterIterator(final DTMAxisIterator source, final DTMFilter filter) {
        this._source = source;
        this._filter = filter;
        this._isReverse = source.isReverse();
    }
    
    public boolean isReverse() {
        return this._isReverse;
    }
    
    public void setRestartable(final boolean isRestartable) {
        this._isRestartable = isRestartable;
        this._source.setRestartable(isRestartable);
    }
    
    public DTMAxisIterator cloneIterator() {
        try {
            final FilterIterator clone = (FilterIterator)super.clone();
            clone._source = this._source.cloneIterator();
            clone._isRestartable = false;
            return clone.reset();
        }
        catch (final CloneNotSupportedException e) {
            BasisLibrary.runTimeError("ITERATOR_CLONE_ERR", e.toString());
            return null;
        }
    }
    
    public DTMAxisIterator reset() {
        this._source.reset();
        return this.resetPosition();
    }
    
    public int next() {
        int node;
        while ((node = this._source.next()) != -1) {
            if (this._filter.acceptNode(node, -1) == 1) {
                return this.returnNode(node);
            }
        }
        return -1;
    }
    
    public DTMAxisIterator setStartNode(final int node) {
        if (this._isRestartable) {
            this._source.setStartNode(this._startNode = node);
            return this.resetPosition();
        }
        return this;
    }
    
    public void setMark() {
        this._source.setMark();
    }
    
    public void gotoMark() {
        this._source.gotoMark();
    }
}
