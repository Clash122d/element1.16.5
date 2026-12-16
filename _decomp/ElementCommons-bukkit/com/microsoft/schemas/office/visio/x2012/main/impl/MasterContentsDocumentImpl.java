// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.PageContentsType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.MasterContentsDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class MasterContentsDocumentImpl extends XmlComplexContentImpl implements MasterContentsDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName MASTERCONTENTS$0;
    
    public MasterContentsDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public PageContentsType getMasterContents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageContentsType target = null;
            target = (PageContentsType)this.get_store().find_element_user(MasterContentsDocumentImpl.MASTERCONTENTS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setMasterContents(final PageContentsType masterContents) {
        this.generatedSetterHelperImpl(masterContents, MasterContentsDocumentImpl.MASTERCONTENTS$0, 0, (short)1);
    }
    
    @Override
    public PageContentsType addNewMasterContents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageContentsType target = null;
            target = (PageContentsType)this.get_store().add_element_user(MasterContentsDocumentImpl.MASTERCONTENTS$0);
            return target;
        }
    }
    
    static {
        MASTERCONTENTS$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "MasterContents");
    }
}
