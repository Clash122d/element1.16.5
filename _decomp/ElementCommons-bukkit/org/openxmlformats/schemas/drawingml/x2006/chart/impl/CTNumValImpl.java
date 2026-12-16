// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumVal;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumValImpl extends XmlComplexContentImpl implements CTNumVal
{
    private static final long serialVersionUID = 1L;
    private static final QName V$0;
    private static final QName IDX$2;
    private static final QName FORMATCODE$4;
    
    public CTNumValImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTNumValImpl.V$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTNumValImpl.V$0, 0);
            return target;
        }
    }
    
    @Override
    public void setV(final String v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTNumValImpl.V$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTNumValImpl.V$0);
            }
            target.setStringValue(v);
        }
    }
    
    @Override
    public void xsetV(final STXstring v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTNumValImpl.V$0, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTNumValImpl.V$0);
            }
            target.set(v);
        }
    }
    
    @Override
    public long getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumValImpl.IDX$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTNumValImpl.IDX$2);
            return target;
        }
    }
    
    @Override
    public void setIdx(final long idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumValImpl.IDX$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumValImpl.IDX$2);
            }
            target.setLongValue(idx);
        }
    }
    
    @Override
    public void xsetIdx(final XmlUnsignedInt idx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTNumValImpl.IDX$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTNumValImpl.IDX$2);
            }
            target.set(idx);
        }
    }
    
    @Override
    public String getFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumValImpl.FORMATCODE$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTNumValImpl.FORMATCODE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNumValImpl.FORMATCODE$4) != null;
        }
    }
    
    @Override
    public void setFormatCode(final String formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumValImpl.FORMATCODE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumValImpl.FORMATCODE$4);
            }
            target.setStringValue(formatCode);
        }
    }
    
    @Override
    public void xsetFormatCode(final STXstring formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTNumValImpl.FORMATCODE$4);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTNumValImpl.FORMATCODE$4);
            }
            target.set(formatCode);
        }
    }
    
    @Override
    public void unsetFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNumValImpl.FORMATCODE$4);
        }
    }
    
    static {
        V$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "v");
        IDX$2 = new QName("", "idx");
        FORMATCODE$4 = new QName("", "formatCode");
    }
}
