// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.STPerspective;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPerspective;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPerspectiveImpl extends XmlComplexContentImpl implements CTPerspective
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    
    public CTPerspectiveImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public short getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPerspectiveImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPerspectiveImpl.VAL$0);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public STPerspective xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPerspective target = null;
            target = (STPerspective)this.get_store().find_attribute_user(CTPerspectiveImpl.VAL$0);
            if (target == null) {
                target = (STPerspective)this.get_default_attribute_value(CTPerspectiveImpl.VAL$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPerspectiveImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final short val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPerspectiveImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPerspectiveImpl.VAL$0);
            }
            target.setShortValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STPerspective val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPerspective target = null;
            target = (STPerspective)this.get_store().find_attribute_user(CTPerspectiveImpl.VAL$0);
            if (target == null) {
                target = (STPerspective)this.get_store().add_attribute_user(CTPerspectiveImpl.VAL$0);
            }
            target.set((XmlObject)val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPerspectiveImpl.VAL$0);
        }
    }
    
    static {
        VAL$0 = new QName("", "val");
    }
}
