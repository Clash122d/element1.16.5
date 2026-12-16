// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.dom;

import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xalan.xsltc.DOM;

public final class UnionIterator extends MultiValuedNodeHeapIterator
{
    private final DOM _dom;
    
    public UnionIterator(final DOM dom) {
        this._dom = dom;
    }
    
    public UnionIterator addIterator(final DTMAxisIterator iterator) {
        this.addHeapNode(new LookAheadIterator(iterator));
        return this;
    }
    
    private final class LookAheadIterator extends HeapNode
    {
        public DTMAxisIterator iterator;
        
        public LookAheadIterator(final DTMAxisIterator iterator) {
            this.iterator = iterator;
        }
        
        public int step() {
            return this._node = this.iterator.next();
        }
        
        public HeapNode cloneHeapNode() {
            final LookAheadIterator clone = (LookAheadIterator)super.cloneHeapNode();
            clone.iterator = this.iterator.cloneIterator();
            return clone;
        }
        
        public void setMark() {
            super.setMark();
            this.iterator.setMark();
        }
        
        public void gotoMark() {
            super.gotoMark();
            this.iterator.gotoMark();
        }
        
        public boolean isLessThan(final HeapNode heapNode) {
            final LookAheadIterator comparand = (LookAheadIterator)heapNode;
            return UnionIterator.this._dom.lessThan(this._node, heapNode._node);
        }
        
        public HeapNode setStartNode(final int node) {
            this.iterator.setStartNode(node);
            return this;
        }
        
        public HeapNode reset() {
            this.iterator.reset();
            return this;
        }
    }
}
