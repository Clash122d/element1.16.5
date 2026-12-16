// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.PropertiesDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class PropertiesDocumentImpl extends XmlComplexContentImpl implements PropertiesDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName PROPERTIES$0;
    
    public PropertiesDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTProperties getProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProperties target = null;
            target = (CTProperties)this.get_store().find_element_user(PropertiesDocumentImpl.PROPERTIES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setProperties(final CTProperties properties) {
        this.generatedSetterHelperImpl(properties, PropertiesDocumentImpl.PROPERTIES$0, 0, (short)1);
    }
    
    @Override
    public CTProperties addNewProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTProperties target = null;
            target = (CTProperties)this.get_store().add_element_user(PropertiesDocumentImpl.PROPERTIES$0);
            return target;
        }
    }
    
    static {
        PROPERTIES$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/extended-properties", "Properties");
    }
}
