// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.STTileFlipMode;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRelativeRect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPathShadeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTLinearShadeProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientStopList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGradientFillProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGradientFillPropertiesImpl extends XmlComplexContentImpl implements CTGradientFillProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName GSLST$0;
    private static final QName LIN$2;
    private static final QName PATH$4;
    private static final QName TILERECT$6;
    private static final QName FLIP$8;
    private static final QName ROTWITHSHAPE$10;
    
    public CTGradientFillPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGradientStopList getGsLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientStopList target = null;
            target = (CTGradientStopList)this.get_store().find_element_user(CTGradientFillPropertiesImpl.GSLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGsLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGradientFillPropertiesImpl.GSLST$0) != 0;
        }
    }
    
    @Override
    public void setGsLst(final CTGradientStopList gsLst) {
        this.generatedSetterHelperImpl(gsLst, CTGradientFillPropertiesImpl.GSLST$0, 0, (short)1);
    }
    
    @Override
    public CTGradientStopList addNewGsLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGradientStopList target = null;
            target = (CTGradientStopList)this.get_store().add_element_user(CTGradientFillPropertiesImpl.GSLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetGsLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGradientFillPropertiesImpl.GSLST$0, 0);
        }
    }
    
    @Override
    public CTLinearShadeProperties getLin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLinearShadeProperties target = null;
            target = (CTLinearShadeProperties)this.get_store().find_element_user(CTGradientFillPropertiesImpl.LIN$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGradientFillPropertiesImpl.LIN$2) != 0;
        }
    }
    
    @Override
    public void setLin(final CTLinearShadeProperties lin) {
        this.generatedSetterHelperImpl(lin, CTGradientFillPropertiesImpl.LIN$2, 0, (short)1);
    }
    
    @Override
    public CTLinearShadeProperties addNewLin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLinearShadeProperties target = null;
            target = (CTLinearShadeProperties)this.get_store().add_element_user(CTGradientFillPropertiesImpl.LIN$2);
            return target;
        }
    }
    
    @Override
    public void unsetLin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGradientFillPropertiesImpl.LIN$2, 0);
        }
    }
    
    @Override
    public CTPathShadeProperties getPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPathShadeProperties target = null;
            target = (CTPathShadeProperties)this.get_store().find_element_user(CTGradientFillPropertiesImpl.PATH$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGradientFillPropertiesImpl.PATH$4) != 0;
        }
    }
    
    @Override
    public void setPath(final CTPathShadeProperties path) {
        this.generatedSetterHelperImpl(path, CTGradientFillPropertiesImpl.PATH$4, 0, (short)1);
    }
    
    @Override
    public CTPathShadeProperties addNewPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPathShadeProperties target = null;
            target = (CTPathShadeProperties)this.get_store().add_element_user(CTGradientFillPropertiesImpl.PATH$4);
            return target;
        }
    }
    
    @Override
    public void unsetPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGradientFillPropertiesImpl.PATH$4, 0);
        }
    }
    
    @Override
    public CTRelativeRect getTileRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeRect target = null;
            target = (CTRelativeRect)this.get_store().find_element_user(CTGradientFillPropertiesImpl.TILERECT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTileRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGradientFillPropertiesImpl.TILERECT$6) != 0;
        }
    }
    
    @Override
    public void setTileRect(final CTRelativeRect tileRect) {
        this.generatedSetterHelperImpl(tileRect, CTGradientFillPropertiesImpl.TILERECT$6, 0, (short)1);
    }
    
    @Override
    public CTRelativeRect addNewTileRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeRect target = null;
            target = (CTRelativeRect)this.get_store().add_element_user(CTGradientFillPropertiesImpl.TILERECT$6);
            return target;
        }
    }
    
    @Override
    public void unsetTileRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGradientFillPropertiesImpl.TILERECT$6, 0);
        }
    }
    
    @Override
    public STTileFlipMode.Enum getFlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGradientFillPropertiesImpl.FLIP$8);
            }
            if (target == null) {
                return null;
            }
            return (STTileFlipMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTileFlipMode xgetFlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTileFlipMode target = null;
            target = (STTileFlipMode)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (STTileFlipMode)this.get_default_attribute_value(CTGradientFillPropertiesImpl.FLIP$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.FLIP$8) != null;
        }
    }
    
    @Override
    public void setFlip(final STTileFlipMode.Enum flip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGradientFillPropertiesImpl.FLIP$8);
            }
            target.setEnumValue(flip);
        }
    }
    
    @Override
    public void xsetFlip(final STTileFlipMode flip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTileFlipMode target = null;
            target = (STTileFlipMode)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (STTileFlipMode)this.get_store().add_attribute_user(CTGradientFillPropertiesImpl.FLIP$8);
            }
            target.set(flip);
        }
    }
    
    @Override
    public void unsetFlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGradientFillPropertiesImpl.FLIP$8);
        }
    }
    
    @Override
    public boolean getRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10) != null;
        }
    }
    
    @Override
    public void setRotWithShape(final boolean rotWithShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10);
            }
            target.setBooleanValue(rotWithShape);
        }
    }
    
    @Override
    public void xsetRotWithShape(final XmlBoolean rotWithShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10);
            }
            target.set(rotWithShape);
        }
    }
    
    @Override
    public void unsetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGradientFillPropertiesImpl.ROTWITHSHAPE$10);
        }
    }
    
    static {
        GSLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gsLst");
        LIN$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lin");
        PATH$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "path");
        TILERECT$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tileRect");
        FLIP$8 = new QName("", "flip");
        ROTWITHSHAPE$10 = new QName("", "rotWithShape");
    }
}
