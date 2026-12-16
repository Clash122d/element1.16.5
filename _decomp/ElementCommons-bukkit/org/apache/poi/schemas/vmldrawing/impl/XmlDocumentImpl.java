// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.schemas.vmldrawing.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.poi.schemas.vmldrawing.CTXML;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.apache.poi.schemas.vmldrawing.XmlDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class XmlDocumentImpl extends XmlComplexContentImpl implements XmlDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName XML$0;
    
    public XmlDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTXML getXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXML target = null;
            target = (CTXML)this.get_store().find_element_user(XmlDocumentImpl.XML$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setXml(final CTXML xml) {
        this.generatedSetterHelperImpl(xml, XmlDocumentImpl.XML$0, 0, (short)1);
    }
    
    @Override
    public CTXML addNewXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXML target = null;
            target = (CTXML)this.get_store().add_element_user(XmlDocumentImpl.XML$0);
            return target;
        }
    }
    
    static {
        XML$0 = new QName("urn:schemas-poi-apache-org:vmldrawing", "xml");
    }
}
