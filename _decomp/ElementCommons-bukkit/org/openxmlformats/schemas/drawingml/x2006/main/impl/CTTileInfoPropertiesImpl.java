// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STRectAlignment;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.drawingml.x2006.main.STTileFlipMode;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTileInfoProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTileInfoPropertiesImpl extends XmlComplexContentImpl implements CTTileInfoProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName TX$0;
    private static final QName TY$2;
    private static final QName SX$4;
    private static final QName SY$6;
    private static final QName FLIP$8;
    private static final QName ALGN$10;
    
    public CTTileInfoPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public Object getTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TX$0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TX$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TX$0) != null;
        }
    }
    
    @Override
    public void setTx(final Object tx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TX$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.TX$0);
            }
            target.setObjectValue(tx);
        }
    }
    
    @Override
    public void xsetTx(final STCoordinate tx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TX$0);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.TX$0);
            }
            target.set(tx);
        }
    }
    
    @Override
    public void unsetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTileInfoPropertiesImpl.TX$0);
        }
    }
    
    @Override
    public Object getTy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TY$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetTy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TY$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetTy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TY$2) != null;
        }
    }
    
    @Override
    public void setTy(final Object ty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TY$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.TY$2);
            }
            target.setObjectValue(ty);
        }
    }
    
    @Override
    public void xsetTy(final STCoordinate ty) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.TY$2);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.TY$2);
            }
            target.set(ty);
        }
    }
    
    @Override
    public void unsetTy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTileInfoPropertiesImpl.TY$2);
        }
    }
    
    @Override
    public Object getSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SX$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SX$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SX$4) != null;
        }
    }
    
    @Override
    public void setSx(final Object sx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SX$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.SX$4);
            }
            target.setObjectValue(sx);
        }
    }
    
    @Override
    public void xsetSx(final STPercentage sx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SX$4);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.SX$4);
            }
            target.set(sx);
        }
    }
    
    @Override
    public void unsetSx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTileInfoPropertiesImpl.SX$4);
        }
    }
    
    @Override
    public Object getSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SY$6);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STPercentage xgetSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SY$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SY$6) != null;
        }
    }
    
    @Override
    public void setSy(final Object sy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SY$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.SY$6);
            }
            target.setObjectValue(sy);
        }
    }
    
    @Override
    public void xsetSy(final STPercentage sy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPercentage target = null;
            target = (STPercentage)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.SY$6);
            if (target == null) {
                target = (STPercentage)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.SY$6);
            }
            target.set(sy);
        }
    }
    
    @Override
    public void unsetSy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTileInfoPropertiesImpl.SY$6);
        }
    }
    
    @Override
    public STTileFlipMode.Enum getFlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTileInfoPropertiesImpl.FLIP$8);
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
            target = (STTileFlipMode)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (STTileFlipMode)this.get_default_attribute_value(CTTileInfoPropertiesImpl.FLIP$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.FLIP$8) != null;
        }
    }
    
    @Override
    public void setFlip(final STTileFlipMode.Enum flip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.FLIP$8);
            }
            target.setEnumValue(flip);
        }
    }
    
    @Override
    public void xsetFlip(final STTileFlipMode flip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTileFlipMode target = null;
            target = (STTileFlipMode)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.FLIP$8);
            if (target == null) {
                target = (STTileFlipMode)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.FLIP$8);
            }
            target.set(flip);
        }
    }
    
    @Override
    public void unsetFlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTileInfoPropertiesImpl.FLIP$8);
        }
    }
    
    @Override
    public STRectAlignment.Enum getAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.ALGN$10);
            if (target == null) {
                return null;
            }
            return (STRectAlignment.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STRectAlignment xgetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRectAlignment target = null;
            target = (STRectAlignment)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.ALGN$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.ALGN$10) != null;
        }
    }
    
    @Override
    public void setAlgn(final STRectAlignment.Enum algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.ALGN$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.ALGN$10);
            }
            target.setEnumValue(algn);
        }
    }
    
    @Override
    public void xsetAlgn(final STRectAlignment algn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRectAlignment target = null;
            target = (STRectAlignment)this.get_store().find_attribute_user(CTTileInfoPropertiesImpl.ALGN$10);
            if (target == null) {
                target = (STRectAlignment)this.get_store().add_attribute_user(CTTileInfoPropertiesImpl.ALGN$10);
            }
            target.set(algn);
        }
    }
    
    @Override
    public void unsetAlgn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTileInfoPropertiesImpl.ALGN$10);
        }
    }
    
    static {
        TX$0 = new QName("", "tx");
        TY$2 = new QName("", "ty");
        SX$4 = new QName("", "sx");
        SY$6 = new QName("", "sy");
        FLIP$8 = new QName("", "flip");
        ALGN$10 = new QName("", "algn");
    }
}
