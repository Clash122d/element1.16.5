// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCommentList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTAuthors;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComments;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommentsImpl extends XmlComplexContentImpl implements CTComments
{
    private static final long serialVersionUID = 1L;
    private static final QName AUTHORS$0;
    private static final QName COMMENTLIST$2;
    private static final QName EXTLST$4;
    
    public CTCommentsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTAuthors getAuthors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAuthors target = null;
            target = (CTAuthors)this.get_store().find_element_user(CTCommentsImpl.AUTHORS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setAuthors(final CTAuthors authors) {
        this.generatedSetterHelperImpl(authors, CTCommentsImpl.AUTHORS$0, 0, (short)1);
    }
    
    @Override
    public CTAuthors addNewAuthors() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAuthors target = null;
            target = (CTAuthors)this.get_store().add_element_user(CTCommentsImpl.AUTHORS$0);
            return target;
        }
    }
    
    @Override
    public CTCommentList getCommentList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentList target = null;
            target = (CTCommentList)this.get_store().find_element_user(CTCommentsImpl.COMMENTLIST$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCommentList(final CTCommentList commentList) {
        this.generatedSetterHelperImpl(commentList, CTCommentsImpl.COMMENTLIST$2, 0, (short)1);
    }
    
    @Override
    public CTCommentList addNewCommentList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentList target = null;
            target = (CTCommentList)this.get_store().add_element_user(CTCommentsImpl.COMMENTLIST$2);
            return target;
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCommentsImpl.EXTLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommentsImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCommentsImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCommentsImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommentsImpl.EXTLST$4, 0);
        }
    }
    
    static {
        AUTHORS$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "authors");
        COMMENTLIST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "commentList");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
