// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComment;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCommentList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCommentListImpl extends XmlComplexContentImpl implements CTCommentList
{
    private static final long serialVersionUID = 1L;
    private static final QName COMMENT$0;
    
    public CTCommentListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTComment> getCommentList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CommentList extends AbstractList<CTComment>
            {
                @Override
                public CTComment get(final int i) {
                    return CTCommentListImpl.this.getCommentArray(i);
                }
                
                @Override
                public CTComment set(final int i, final CTComment o) {
                    final CTComment old = CTCommentListImpl.this.getCommentArray(i);
                    CTCommentListImpl.this.setCommentArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTComment o) {
                    CTCommentListImpl.this.insertNewComment(i).set(o);
                }
                
                @Override
                public CTComment remove(final int i) {
                    final CTComment old = CTCommentListImpl.this.getCommentArray(i);
                    CTCommentListImpl.this.removeComment(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCommentListImpl.this.sizeOfCommentArray();
                }
            }
            return new CommentList();
        }
    }
    
    @Override
    public CTComment[] getCommentArray() {
        return this.getXmlObjectArray(CTCommentListImpl.COMMENT$0, new CTComment[0]);
    }
    
    @Override
    public CTComment getCommentArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComment target = null;
            target = (CTComment)this.get_store().find_element_user(CTCommentListImpl.COMMENT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCommentArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCommentListImpl.COMMENT$0);
        }
    }
    
    @Override
    public void setCommentArray(final CTComment[] commentArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentArray, CTCommentListImpl.COMMENT$0);
    }
    
    @Override
    public void setCommentArray(final int i, final CTComment comment) {
        this.generatedSetterHelperImpl(comment, CTCommentListImpl.COMMENT$0, i, (short)2);
    }
    
    @Override
    public CTComment insertNewComment(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComment target = null;
            target = (CTComment)this.get_store().insert_element_user(CTCommentListImpl.COMMENT$0, i);
            return target;
        }
    }
    
    @Override
    public CTComment addNewComment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComment target = null;
            target = (CTComment)this.get_store().add_element_user(CTCommentListImpl.COMMENT$0);
            return target;
        }
    }
    
    @Override
    public void removeComment(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCommentListImpl.COMMENT$0, i);
        }
    }
    
    static {
        COMMENT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "comment");
    }
}
