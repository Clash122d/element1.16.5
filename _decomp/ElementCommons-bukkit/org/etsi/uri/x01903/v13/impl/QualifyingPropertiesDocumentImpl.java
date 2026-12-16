// 
// Decompiled by Procyon v0.6.0
// 

package org.etsi.uri.x01903.v13.impl;

import org.apache.xmlbeans.XmlObject;
import org.etsi.uri.x01903.v13.QualifyingPropertiesType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.etsi.uri.x01903.v13.QualifyingPropertiesDocument;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class QualifyingPropertiesDocumentImpl extends XmlComplexContentImpl implements QualifyingPropertiesDocument
{
    private static final long serialVersionUID = 1L;
    private static final QName QUALIFYINGPROPERTIES$0;
    
    public QualifyingPropertiesDocumentImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public QualifyingPropertiesType getQualifyingProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            QualifyingPropertiesType target = null;
            target = (QualifyingPropertiesType)this.get_store().find_element_user(QualifyingPropertiesDocumentImpl.QUALIFYINGPROPERTIES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setQualifyingProperties(final QualifyingPropertiesType qualifyingProperties) {
        this.generatedSetterHelperImpl(qualifyingProperties, QualifyingPropertiesDocumentImpl.QUALIFYINGPROPERTIES$0, 0, (short)1);
    }
    
    @Override
    public QualifyingPropertiesType addNewQualifyingProperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            QualifyingPropertiesType target = null;
            target = (QualifyingPropertiesType)this.get_store().add_element_user(QualifyingPropertiesDocumentImpl.QUALIFYINGPROPERTIES$0);
            return target;
        }
    }
    
    static {
        QUALIFYINGPROPERTIES$0 = new QName("http://uri.etsi.org/01903/v1.3.2#", "QualifyingProperties");
    }
}
