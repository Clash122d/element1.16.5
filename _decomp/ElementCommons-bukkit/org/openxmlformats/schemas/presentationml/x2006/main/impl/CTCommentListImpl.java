// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTComment;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommentListImpl extends XmlComplexContentImpl implements CTCommentList
{
    private static final long serialVersionUID = 1L;
    private static final QName CM$0;
    
    public CTCommentListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTComment> getCmList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CmList extends AbstractList<CTComment>
            {
                @Override
                public CTComment get(final int i) {
                    return CTCommentListImpl.this.getCmArray(i);
                }
                
                @Override
                public CTComment set(final int i, final CTComment o) {
                    final CTComment old = CTCommentListImpl.this.getCmArray(i);
                    CTCommentListImpl.this.setCmArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTComment o) {
                    CTCommentListImpl.this.insertNewCm(i).set(o);
                }
                
                @Override
                public CTComment remove(final int i) {
                    final CTComment old = CTCommentListImpl.this.getCmArray(i);
                    CTCommentListImpl.this.removeCm(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCommentListImpl.this.sizeOfCmArray();
                }
            }
            return new CmList();
        }
    }
    
    @Override
    public CTComment[] getCmArray() {
        return this.getXmlObjectArray(CTCommentListImpl.CM$0, new CTComment[0]);
    }
    
    @Override
    public CTComment getCmArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComment target = null;
            target = (CTComment)this.get_store().find_element_user(CTCommentListImpl.CM$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCmArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommentListImpl.CM$0);
        }
    }
    
    @Override
    public void setCmArray(final CTComment[] cmArray) {
        this.check_orphaned();
        this.arraySetterHelper(cmArray, CTCommentListImpl.CM$0);
    }
    
    @Override
    public void setCmArray(final int i, final CTComment cm) {
        this.generatedSetterHelperImpl(cm, CTCommentListImpl.CM$0, i, (short)2);
    }
    
    @Override
    public CTComment insertNewCm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComment target = null;
            target = (CTComment)this.get_store().insert_element_user(CTCommentListImpl.CM$0, i);
            return target;
        }
    }
    
    @Override
    public CTComment addNewCm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComment target = null;
            target = (CTComment)this.get_store().add_element_user(CTCommentListImpl.CM$0);
            return target;
        }
    }
    
    @Override
    public void removeCm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommentListImpl.CM$0, i);
        }
    }
    
    static {
        CM$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cm");
    }
}
