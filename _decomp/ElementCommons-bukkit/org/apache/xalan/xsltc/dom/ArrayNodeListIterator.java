// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.xsltc.dom;

import org.apache.xml.dtm.DTMAxisIterator;

public class ArrayNodeListIterator implements DTMAxisIterator
{
    private int _pos;
    private int _mark;
    private int[] _nodes;
    private static final int[] EMPTY;
    
    public ArrayNodeListIterator(final int[] nodes) {
        this._pos = 0;
        this._mark = 0;
        this._nodes = nodes;
    }
    
    public int next() {
        return (this._pos < this._nodes.length) ? this._nodes[this._pos++] : -1;
    }
    
    public DTMAxisIterator reset() {
        this._pos = 0;
        return this;
    }
    
    public int getLast() {
        return this._nodes.length;
    }
    
    public int getPosition() {
        return this._pos;
    }
    
    public void setMark() {
        this._mark = this._pos;
    }
    
    public void gotoMark() {
        this._pos = this._mark;
    }
    
    public DTMAxisIterator setStartNode(final int node) {
        if (node == -1) {
            this._nodes = ArrayNodeListIterator.EMPTY;
        }
        return this;
    }
    
    public int getStartNode() {
        return -1;
    }
    
    public boolean isReverse() {
        return false;
    }
    
    public DTMAxisIterator cloneIterator() {
        return new ArrayNodeListIterator(this._nodes);
    }
    
    public void setRestartable(final boolean isRestartable) {
    }
    
    public int getNodeByPosition(final int position) {
        return this._nodes[position - 1];
    }
    
    static {
        EMPTY = new int[0];
    }
}
