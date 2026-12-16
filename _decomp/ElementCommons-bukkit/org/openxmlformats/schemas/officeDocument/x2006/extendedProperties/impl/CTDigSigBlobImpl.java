// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBase64Binary;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.officeDocument.x2006.extendedProperties.CTDigSigBlob;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDigSigBlobImpl extends XmlComplexContentImpl implements CTDigSigBlob
{
    private static final long serialVersionUID = 1L;
    private static final QName BLOB$0;
    
    public CTDigSigBlobImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public byte[] getBlob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDigSigBlobImpl.BLOB$0, 0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetBlob() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTDigSigBlobImpl.BLOB$0, 0);
            return target;
        }
    }
    
    @Override
    public void setBlob(final byte[] blob) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTDigSigBlobImpl.BLOB$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTDigSigBlobImpl.BLOB$0);
            }
            target.setByteArrayValue(blob);
        }
    }
    
    @Override
    public void xsetBlob(final XmlBase64Binary blob) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_element_user(CTDigSigBlobImpl.BLOB$0, 0);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_element_user(CTDigSigBlobImpl.BLOB$0);
            }
            target.set(blob);
        }
    }
    
    static {
        BLOB$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/docPropsVTypes", "blob");
    }
}
