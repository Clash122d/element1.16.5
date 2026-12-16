// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthor;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommentAuthorListImpl extends XmlComplexContentImpl implements CTCommentAuthorList
{
    private static final long serialVersionUID = 1L;
    private static final QName CMAUTHOR$0;
    
    public CTCommentAuthorListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCommentAuthor> getCmAuthorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CmAuthorList extends AbstractList<CTCommentAuthor>
            {
                @Override
                public CTCommentAuthor get(final int i) {
                    return CTCommentAuthorListImpl.this.getCmAuthorArray(i);
                }
                
                @Override
                public CTCommentAuthor set(final int i, final CTCommentAuthor o) {
                    final CTCommentAuthor old = CTCommentAuthorListImpl.this.getCmAuthorArray(i);
                    CTCommentAuthorListImpl.this.setCmAuthorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCommentAuthor o) {
                    CTCommentAuthorListImpl.this.insertNewCmAuthor(i).set(o);
                }
                
                @Override
                public CTCommentAuthor remove(final int i) {
                    final CTCommentAuthor old = CTCommentAuthorListImpl.this.getCmAuthorArray(i);
                    CTCommentAuthorListImpl.this.removeCmAuthor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCommentAuthorListImpl.this.sizeOfCmAuthorArray();
                }
            }
            return new CmAuthorList();
        }
    }
    
    @Override
    public CTCommentAuthor[] getCmAuthorArray() {
        return this.getXmlObjectArray(CTCommentAuthorListImpl.CMAUTHOR$0, new CTCommentAuthor[0]);
    }
    
    @Override
    public CTCommentAuthor getCmAuthorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentAuthor target = null;
            target = (CTCommentAuthor)this.get_store().find_element_user(CTCommentAuthorListImpl.CMAUTHOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCmAuthorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommentAuthorListImpl.CMAUTHOR$0);
        }
    }
    
    @Override
    public void setCmAuthorArray(final CTCommentAuthor[] cmAuthorArray) {
        this.check_orphaned();
        this.arraySetterHelper(cmAuthorArray, CTCommentAuthorListImpl.CMAUTHOR$0);
    }
    
    @Override
    public void setCmAuthorArray(final int i, final CTCommentAuthor cmAuthor) {
        this.generatedSetterHelperImpl(cmAuthor, CTCommentAuthorListImpl.CMAUTHOR$0, i, (short)2);
    }
    
    @Override
    public CTCommentAuthor insertNewCmAuthor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentAuthor target = null;
            target = (CTCommentAuthor)this.get_store().insert_element_user(CTCommentAuthorListImpl.CMAUTHOR$0, i);
            return target;
        }
    }
    
    @Override
    public CTCommentAuthor addNewCmAuthor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentAuthor target = null;
            target = (CTCommentAuthor)this.get_store().add_element_user(CTCommentAuthorListImpl.CMAUTHOR$0);
            return target;
        }
    }
    
    @Override
    public void removeCmAuthor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommentAuthorListImpl.CMAUTHOR$0, i);
        }
    }
    
    static {
        CMAUTHOR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cmAuthor");
    }
}
