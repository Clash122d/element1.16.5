// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CmAuthorLstDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CmAuthorLstDocumentImpl extends XmlComplexContentImpl implements CmAuthorLstDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName CMAUTHORLST$0;
    
    public CmAuthorLstDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCommentAuthorList getCmAuthorLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentAuthorList target = null;
            target = (CTCommentAuthorList)this.get_store().find_element_user(CmAuthorLstDocumentImpl.CMAUTHORLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCmAuthorLst(final CTCommentAuthorList cmAuthorLst) {
        this.generatedSetterHelperImpl(cmAuthorLst, CmAuthorLstDocumentImpl.CMAUTHORLST$0, 0, (short)1);
    }
    
    @Override
    public CTCommentAuthorList addNewCmAuthorLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCommentAuthorList target = null;
            target = (CTCommentAuthorList)this.get_store().add_element_user(CmAuthorLstDocumentImpl.CMAUTHORLST$0);
            return target;
        }
    }
    
    static {
        CMAUTHORLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cmAuthorLst");
    }
}
