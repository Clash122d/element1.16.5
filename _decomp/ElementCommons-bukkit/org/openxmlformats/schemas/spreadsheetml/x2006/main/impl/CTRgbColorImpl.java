// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnsignedIntHex;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRgbColor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRgbColorImpl extends XmlComplexContentImpl implements CTRgbColor
{
    private static final long serialVersionUID = 1L;
    private static final QName RGB$0;
    
    public CTRgbColorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public byte[] getRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRgbColorImpl.RGB$0);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUnsignedIntHex xgetRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedIntHex target = null;
            target = (STUnsignedIntHex)this.get_store().find_attribute_user(CTRgbColorImpl.RGB$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRgbColorImpl.RGB$0) != null;
        }
    }
    
    @Override
    public void setRgb(final byte[] rgb) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRgbColorImpl.RGB$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRgbColorImpl.RGB$0);
            }
            target.setByteArrayValue(rgb);
        }
    }
    
    @Override
    public void xsetRgb(final STUnsignedIntHex rgb) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedIntHex target = null;
            target = (STUnsignedIntHex)this.get_store().find_attribute_user(CTRgbColorImpl.RGB$0);
            if (target == null) {
                target = (STUnsignedIntHex)this.get_store().add_attribute_user(CTRgbColorImpl.RGB$0);
            }
            target.set(rgb);
        }
    }
    
    @Override
    public void unsetRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRgbColorImpl.RGB$0);
        }
    }
    
    static {
        RGB$0 = new QName("", "rgb");
    }
}
