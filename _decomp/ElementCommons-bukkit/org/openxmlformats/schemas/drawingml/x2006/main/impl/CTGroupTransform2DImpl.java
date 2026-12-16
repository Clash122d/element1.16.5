// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.drawingml.x2006.main.STAngle;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupTransform2D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGroupTransform2DImpl extends XmlComplexContentImpl implements CTGroupTransform2D
{
    private static final long serialVersionUID = 1L;
    private static final QName OFF$0;
    private static final QName EXT$2;
    private static final QName CHOFF$4;
    private static final QName CHEXT$6;
    private static final QName ROT$8;
    private static final QName FLIPH$10;
    private static final QName FLIPV$12;
    
    public CTGroupTransform2DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPoint2D getOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().find_element_user(CTGroupTransform2DImpl.OFF$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupTransform2DImpl.OFF$0) != 0;
        }
    }
    
    @Override
    public void setOff(final CTPoint2D off) {
        this.generatedSetterHelperImpl(off, CTGroupTransform2DImpl.OFF$0, 0, (short)1);
    }
    
    @Override
    public CTPoint2D addNewOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().add_element_user(CTGroupTransform2DImpl.OFF$0);
            return target;
        }
    }
    
    @Override
    public void unsetOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupTransform2DImpl.OFF$0, 0);
        }
    }
    
    @Override
    public CTPositiveSize2D getExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().find_element_user(CTGroupTransform2DImpl.EXT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupTransform2DImpl.EXT$2) != 0;
        }
    }
    
    @Override
    public void setExt(final CTPositiveSize2D ext) {
        this.generatedSetterHelperImpl(ext, CTGroupTransform2DImpl.EXT$2, 0, (short)1);
    }
    
    @Override
    public CTPositiveSize2D addNewExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().add_element_user(CTGroupTransform2DImpl.EXT$2);
            return target;
        }
    }
    
    @Override
    public void unsetExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupTransform2DImpl.EXT$2, 0);
        }
    }
    
    @Override
    public CTPoint2D getChOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().find_element_user(CTGroupTransform2DImpl.CHOFF$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetChOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupTransform2DImpl.CHOFF$4) != 0;
        }
    }
    
    @Override
    public void setChOff(final CTPoint2D chOff) {
        this.generatedSetterHelperImpl(chOff, CTGroupTransform2DImpl.CHOFF$4, 0, (short)1);
    }
    
    @Override
    public CTPoint2D addNewChOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().add_element_user(CTGroupTransform2DImpl.CHOFF$4);
            return target;
        }
    }
    
    @Override
    public void unsetChOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupTransform2DImpl.CHOFF$4, 0);
        }
    }
    
    @Override
    public CTPositiveSize2D getChExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().find_element_user(CTGroupTransform2DImpl.CHEXT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetChExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupTransform2DImpl.CHEXT$6) != 0;
        }
    }
    
    @Override
    public void setChExt(final CTPositiveSize2D chExt) {
        this.generatedSetterHelperImpl(chExt, CTGroupTransform2DImpl.CHEXT$6, 0, (short)1);
    }
    
    @Override
    public CTPositiveSize2D addNewChExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().add_element_user(CTGroupTransform2DImpl.CHEXT$6);
            return target;
        }
    }
    
    @Override
    public void unsetChExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupTransform2DImpl.CHEXT$6, 0);
        }
    }
    
    @Override
    public int getRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupTransform2DImpl.ROT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGroupTransform2DImpl.ROT$8);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STAngle xgetRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAngle target = null;
            target = (STAngle)this.get_store().find_attribute_user(CTGroupTransform2DImpl.ROT$8);
            if (target == null) {
                target = (STAngle)this.get_default_attribute_value(CTGroupTransform2DImpl.ROT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupTransform2DImpl.ROT$8) != null;
        }
    }
    
    @Override
    public void setRot(final int rot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupTransform2DImpl.ROT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupTransform2DImpl.ROT$8);
            }
            target.setIntValue(rot);
        }
    }
    
    @Override
    public void xsetRot(final STAngle rot) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STAngle target = null;
            target = (STAngle)this.get_store().find_attribute_user(CTGroupTransform2DImpl.ROT$8);
            if (target == null) {
                target = (STAngle)this.get_store().add_attribute_user(CTGroupTransform2DImpl.ROT$8);
            }
            target.set(rot);
        }
    }
    
    @Override
    public void unsetRot() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupTransform2DImpl.ROT$8);
        }
    }
    
    @Override
    public boolean getFlipH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPH$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGroupTransform2DImpl.FLIPH$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFlipH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPH$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGroupTransform2DImpl.FLIPH$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFlipH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPH$10) != null;
        }
    }
    
    @Override
    public void setFlipH(final boolean flipH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPH$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupTransform2DImpl.FLIPH$10);
            }
            target.setBooleanValue(flipH);
        }
    }
    
    @Override
    public void xsetFlipH(final XmlBoolean flipH) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPH$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGroupTransform2DImpl.FLIPH$10);
            }
            target.set(flipH);
        }
    }
    
    @Override
    public void unsetFlipH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupTransform2DImpl.FLIPH$10);
        }
    }
    
    @Override
    public boolean getFlipV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPV$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGroupTransform2DImpl.FLIPV$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFlipV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPV$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTGroupTransform2DImpl.FLIPV$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFlipV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPV$12) != null;
        }
    }
    
    @Override
    public void setFlipV(final boolean flipV) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPV$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupTransform2DImpl.FLIPV$12);
            }
            target.setBooleanValue(flipV);
        }
    }
    
    @Override
    public void xsetFlipV(final XmlBoolean flipV) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGroupTransform2DImpl.FLIPV$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGroupTransform2DImpl.FLIPV$12);
            }
            target.set(flipV);
        }
    }
    
    @Override
    public void unsetFlipV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupTransform2DImpl.FLIPV$12);
        }
    }
    
    static {
        OFF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "off");
        EXT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ext");
        CHOFF$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "chOff");
        CHEXT$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "chExt");
        ROT$8 = new QName("", "rot");
        FLIPH$10 = new QName("", "flipH");
        FLIPV$12 = new QName("", "flipV");
    }
}
