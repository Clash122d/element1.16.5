// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature.impl;

import org.openxmlformats.schemas.xpackage.x2006.digitalSignature.STValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.xpackage.x2006.digitalSignature.STFormat;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.xpackage.x2006.digitalSignature.CTSignatureTime;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSignatureTimeImpl extends XmlComplexContentImpl implements CTSignatureTime
{
    private static final long serialVersionUID = 1L;
    private static final QName FORMAT$0;
    private static final QName VALUE$2;
    
    public CTSignatureTimeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureTimeImpl.FORMAT$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STFormat xgetFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormat target = null;
            target = (STFormat)this.get_store().find_element_user(CTSignatureTimeImpl.FORMAT$0, 0);
            return target;
        }
    }
    
    @Override
    public void setFormat(final String format) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureTimeImpl.FORMAT$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureTimeImpl.FORMAT$0);
            }
            target.setStringValue(format);
        }
    }
    
    @Override
    public void xsetFormat(final STFormat format) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STFormat target = null;
            target = (STFormat)this.get_store().find_element_user(CTSignatureTimeImpl.FORMAT$0, 0);
            if (target == null) {
                target = (STFormat)this.get_store().add_element_user(CTSignatureTimeImpl.FORMAT$0);
            }
            target.set(format);
        }
    }
    
    @Override
    public String getValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureTimeImpl.VALUE$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STValue xgetValue() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STValue target = null;
            target = (STValue)this.get_store().find_element_user(CTSignatureTimeImpl.VALUE$2, 0);
            return target;
        }
    }
    
    @Override
    public void setValue(final String value) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSignatureTimeImpl.VALUE$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSignatureTimeImpl.VALUE$2);
            }
            target.setStringValue(value);
        }
    }
    
    @Override
    public void xsetValue(final STValue value) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STValue target = null;
            target = (STValue)this.get_store().find_element_user(CTSignatureTimeImpl.VALUE$2, 0);
            if (target == null) {
                target = (STValue)this.get_store().add_element_user(CTSignatureTimeImpl.VALUE$2);
            }
            target.set(value);
        }
    }
    
    static {
        FORMAT$0 = new QName("http://schemas.openxmlformats.org/package/2006/digital-signature", "Format");
        VALUE$2 = new QName("http://schemas.openxmlformats.org/package/2006/digital-signature", "Value");
    }
}
