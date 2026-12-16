// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STPositiveCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPositiveSize2DImpl extends XmlComplexContentImpl implements CTPositiveSize2D
{
    private static final long serialVersionUID = 1L;
    private static final QName CX$0;
    private static final QName CY$2;
    
    public CTPositiveSize2DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getCx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CX$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetCx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CX$0);
            return target;
        }
    }
    
    @Override
    public void setCx(final long cx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CX$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPositiveSize2DImpl.CX$0);
            }
            target.setLongValue(cx);
        }
    }
    
    @Override
    public void xsetCx(final STPositiveCoordinate cx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CX$0);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTPositiveSize2DImpl.CX$0);
            }
            target.set(cx);
        }
    }
    
    @Override
    public long getCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CY$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STPositiveCoordinate xgetCy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CY$2);
            return target;
        }
    }
    
    @Override
    public void setCy(final long cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CY$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPositiveSize2DImpl.CY$2);
            }
            target.setLongValue(cy);
        }
    }
    
    @Override
    public void xsetCy(final STPositiveCoordinate cy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPositiveCoordinate target = null;
            target = (STPositiveCoordinate)this.get_store().find_attribute_user(CTPositiveSize2DImpl.CY$2);
            if (target == null) {
                target = (STPositiveCoordinate)this.get_store().add_attribute_user(CTPositiveSize2DImpl.CY$2);
            }
            target.set(cy);
        }
    }
    
    static {
        CX$0 = new QName("", "cx");
        CY$2 = new QName("", "cy");
    }
}
