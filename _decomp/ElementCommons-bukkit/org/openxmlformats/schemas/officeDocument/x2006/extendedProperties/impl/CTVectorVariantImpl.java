// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.docPropsVTypes.CTVector;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTVectorVariant;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTVectorVariantImpl extends XmlComplexContentImpl implements CTVectorVariant
{
    private static final long serialVersionUID = 1L;
    private static final QName VECTOR$0;
    
    public CTVectorVariantImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTVector getVector() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVector target = null;
            target = (CTVector)this.get_store().find_element_user(CTVectorVariantImpl.VECTOR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setVector(final CTVector vector) {
        this.generatedSetterHelperImpl(vector, CTVectorVariantImpl.VECTOR$0, 0, (short)1);
    }
    
    @Override
    public CTVector addNewVector() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVector target = null;
            target = (CTVector)this.get_store().add_element_user(CTVectorVariantImpl.VECTOR$0);
            return target;
        }
    }
    
    static {
        VECTOR$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "vector");
    }
}
