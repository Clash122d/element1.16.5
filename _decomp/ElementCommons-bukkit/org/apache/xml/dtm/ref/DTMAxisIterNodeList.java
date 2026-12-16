// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.dtm.ref;

import org.w3c.dom.Node;
import org.apache.xml.utils.IntVector;
import org.apache.xml.dtm.DTMAxisIterator;
import org.apache.xml.dtm.DTM;

public class DTMAxisIterNodeList extends DTMNodeListBase
{
    private DTM m_dtm;
    private DTMAxisIterator m_iter;
    private IntVector m_cachedNodes;
    private int m_last;
    
    private DTMAxisIterNodeList() {
        this.m_last = -1;
    }
    
    public DTMAxisIterNodeList(final DTM dtm, final DTMAxisIterator dtmAxisIterator) {
        this.m_last = -1;
        if (dtmAxisIterator == null) {
            this.m_last = 0;
        }
        else {
            this.m_cachedNodes = new IntVector();
            this.m_dtm = dtm;
        }
        this.m_iter = dtmAxisIterator;
    }
    
    public DTMAxisIterator getDTMAxisIterator() {
        return this.m_iter;
    }
    
    public Node item(final int index) {
        if (this.m_iter != null) {
            int count = this.m_cachedNodes.size();
            if (count > index) {
                final int node = this.m_cachedNodes.elementAt(index);
                return this.m_dtm.getNode(node);
            }
            if (this.m_last == -1) {
                int node;
                while ((node = this.m_iter.next()) != -1 && count <= index) {
                    this.m_cachedNodes.addElement(node);
                    ++count;
                }
                if (node != -1) {
                    return this.m_dtm.getNode(node);
                }
                this.m_last = count;
            }
        }
        return null;
    }
    
    public int getLength() {
        if (this.m_last == -1) {
            int node;
            while ((node = this.m_iter.next()) != -1) {
                this.m_cachedNodes.addElement(node);
            }
            this.m_last = this.m_cachedNodes.size();
        }
        return this.m_last;
    }
}
