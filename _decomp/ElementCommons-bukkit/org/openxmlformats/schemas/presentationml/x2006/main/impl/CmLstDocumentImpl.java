// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CmLstDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CmLstDocumentImpl extends XmlComplexContentImpl implements CmLstDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName CMLST$0;
    
    public CmLstDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCommentList getCmLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentList target = null;
            target = (CTCommentList)this.get_store().find_element_user(CmLstDocumentImpl.CMLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCmLst(final CTCommentList cmLst) {
        this.generatedSetterHelperImpl(cmLst, CmLstDocumentImpl.CMLST$0, 0, (short)1);
    }
    
    @Override
    public CTCommentList addNewCmLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentList target = null;
            target = (CTCommentList)this.get_store().add_element_user(CmLstDocumentImpl.CMLST$0);
            return target;
        }
    }
    
    static {
        CMLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cmLst");
    }
}
