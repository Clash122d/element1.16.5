// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTComments;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CommentsDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CommentsDocumentImpl extends XmlComplexContentImpl implements CommentsDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName COMMENTS$0;
    
    public CommentsDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTComments getComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComments target = null;
            target = (CTComments)this.get_store().find_element_user(CommentsDocumentImpl.COMMENTS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setComments(final CTComments comments) {
        this.generatedSetterHelperImpl(comments, CommentsDocumentImpl.COMMENTS$0, 0, (short)1);
    }
    
    @Override
    public CTComments addNewComments() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTComments target = null;
            target = (CTComments)this.get_store().add_element_user(CommentsDocumentImpl.COMMENTS$0);
            return target;
        }
    }
    
    static {
        COMMENTS$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "comments");
    }
}
