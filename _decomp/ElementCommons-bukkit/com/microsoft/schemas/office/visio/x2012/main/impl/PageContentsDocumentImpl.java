// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import com.microsoft.schemas.office.visio.x2012.main.PageContentsType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.PageContentsDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class PageContentsDocumentImpl extends XmlComplexContentImpl implements PageContentsDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName PAGECONTENTS$0;
    
    public PageContentsDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public PageContentsType getPageContents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageContentsType target = null;
            target = (PageContentsType)this.get_store().find_element_user(PageContentsDocumentImpl.PAGECONTENTS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPageContents(final PageContentsType pageContents) {
        this.generatedSetterHelperImpl(pageContents, PageContentsDocumentImpl.PAGECONTENTS$0, 0, (short)1);
    }
    
    @Override
    public PageContentsType addNewPageContents() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            PageContentsType target = null;
            target = (PageContentsType)this.get_store().add_element_user(PageContentsDocumentImpl.PAGECONTENTS$0);
            return target;
        }
    }
    
    static {
        PAGECONTENTS$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "PageContents");
    }
}
