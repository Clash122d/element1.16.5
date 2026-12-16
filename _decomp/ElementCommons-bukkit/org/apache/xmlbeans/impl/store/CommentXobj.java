// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.store;

import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Comment;

class CommentXobj extends NodeXobj implements Comment
{
    CommentXobj(final Locale l) {
        super(l, 4, 8);
    }
    
    @Override
    Xobj newNode(final Locale l) {
        return new CommentXobj(l);
    }
    
    @Override
    public NodeList getChildNodes() {
        return DomImpl._emptyNodeList;
    }
    
    @Override
    public void appendData(final String arg) {
        DomImpl._characterData_appendData(this, arg);
    }
    
    @Override
    public void deleteData(final int offset, final int count) {
        DomImpl._characterData_deleteData(this, offset, count);
    }
    
    @Override
    public String getData() {
        return DomImpl._characterData_getData(this);
    }
    
    @Override
    public int getLength() {
        return DomImpl._characterData_getLength(this);
    }
    
    @Override
    public Node getFirstChild() {
        return null;
    }
    
    @Override
    public void insertData(final int offset, final String arg) {
        DomImpl._characterData_insertData(this, offset, arg);
    }
    
    @Override
    public void replaceData(final int offset, final int count, final String arg) {
        DomImpl._characterData_replaceData(this, offset, count, arg);
    }
    
    @Override
    public void setData(final String data) {
        DomImpl._characterData_setData(this, data);
    }
    
    @Override
    public String substringData(final int offset, final int count) {
        return DomImpl._characterData_substringData(this, offset, count);
    }
}
