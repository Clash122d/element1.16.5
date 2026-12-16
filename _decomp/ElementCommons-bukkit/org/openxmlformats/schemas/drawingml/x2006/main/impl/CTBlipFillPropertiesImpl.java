// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTStretchInfoProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTileInfoProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRelativeRect;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlip;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBlipFillPropertiesImpl extends XmlComplexContentImpl implements CTBlipFillProperties
{
    private static final long serialVersionUID = 1L;
    private static final QName BLIP$0;
    private static final QName SRCRECT$2;
    private static final QName TILE$4;
    private static final QName STRETCH$6;
    private static final QName DPI$8;
    private static final QName ROTWITHSHAPE$10;
    
    public CTBlipFillPropertiesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBlip getBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlip target = null;
            target = (CTBlip)this.get_store().find_element_user(CTBlipFillPropertiesImpl.BLIP$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipFillPropertiesImpl.BLIP$0) != 0;
        }
    }
    
    @Override
    public void setBlip(final CTBlip blip) {
        this.generatedSetterHelperImpl(blip, CTBlipFillPropertiesImpl.BLIP$0, 0, (short)1);
    }
    
    @Override
    public CTBlip addNewBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlip target = null;
            target = (CTBlip)this.get_store().add_element_user(CTBlipFillPropertiesImpl.BLIP$0);
            return target;
        }
    }
    
    @Override
    public void unsetBlip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipFillPropertiesImpl.BLIP$0, 0);
        }
    }
    
    @Override
    public CTRelativeRect getSrcRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeRect target = null;
            target = (CTRelativeRect)this.get_store().find_element_user(CTBlipFillPropertiesImpl.SRCRECT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSrcRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipFillPropertiesImpl.SRCRECT$2) != 0;
        }
    }
    
    @Override
    public void setSrcRect(final CTRelativeRect srcRect) {
        this.generatedSetterHelperImpl(srcRect, CTBlipFillPropertiesImpl.SRCRECT$2, 0, (short)1);
    }
    
    @Override
    public CTRelativeRect addNewSrcRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRelativeRect target = null;
            target = (CTRelativeRect)this.get_store().add_element_user(CTBlipFillPropertiesImpl.SRCRECT$2);
            return target;
        }
    }
    
    @Override
    public void unsetSrcRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipFillPropertiesImpl.SRCRECT$2, 0);
        }
    }
    
    @Override
    public CTTileInfoProperties getTile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTileInfoProperties target = null;
            target = (CTTileInfoProperties)this.get_store().find_element_user(CTBlipFillPropertiesImpl.TILE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipFillPropertiesImpl.TILE$4) != 0;
        }
    }
    
    @Override
    public void setTile(final CTTileInfoProperties tile) {
        this.generatedSetterHelperImpl(tile, CTBlipFillPropertiesImpl.TILE$4, 0, (short)1);
    }
    
    @Override
    public CTTileInfoProperties addNewTile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTileInfoProperties target = null;
            target = (CTTileInfoProperties)this.get_store().add_element_user(CTBlipFillPropertiesImpl.TILE$4);
            return target;
        }
    }
    
    @Override
    public void unsetTile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipFillPropertiesImpl.TILE$4, 0);
        }
    }
    
    @Override
    public CTStretchInfoProperties getStretch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStretchInfoProperties target = null;
            target = (CTStretchInfoProperties)this.get_store().find_element_user(CTBlipFillPropertiesImpl.STRETCH$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStretch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBlipFillPropertiesImpl.STRETCH$6) != 0;
        }
    }
    
    @Override
    public void setStretch(final CTStretchInfoProperties stretch) {
        this.generatedSetterHelperImpl(stretch, CTBlipFillPropertiesImpl.STRETCH$6, 0, (short)1);
    }
    
    @Override
    public CTStretchInfoProperties addNewStretch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStretchInfoProperties target = null;
            target = (CTStretchInfoProperties)this.get_store().add_element_user(CTBlipFillPropertiesImpl.STRETCH$6);
            return target;
        }
    }
    
    @Override
    public void unsetStretch() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBlipFillPropertiesImpl.STRETCH$6, 0);
        }
    }
    
    @Override
    public long getDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.DPI$8);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.DPI$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.DPI$8) != null;
        }
    }
    
    @Override
    public void setDpi(final long dpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.DPI$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBlipFillPropertiesImpl.DPI$8);
            }
            target.setLongValue(dpi);
        }
    }
    
    @Override
    public void xsetDpi(final XmlUnsignedInt dpi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.DPI$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBlipFillPropertiesImpl.DPI$8);
            }
            target.set(dpi);
        }
    }
    
    @Override
    public void unsetDpi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBlipFillPropertiesImpl.DPI$8);
        }
    }
    
    @Override
    public boolean getRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10) != null;
        }
    }
    
    @Override
    public void setRotWithShape(final boolean rotWithShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10);
            }
            target.setBooleanValue(rotWithShape);
        }
    }
    
    @Override
    public void xsetRotWithShape(final XmlBoolean rotWithShape) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10);
            }
            target.set(rotWithShape);
        }
    }
    
    @Override
    public void unsetRotWithShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBlipFillPropertiesImpl.ROTWITHSHAPE$10);
        }
    }
    
    static {
        BLIP$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "blip");
        SRCRECT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "srcRect");
        TILE$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tile");
        STRETCH$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "stretch");
        DPI$8 = new QName("", "dpi");
        ROTWITHSHAPE$10 = new QName("", "rotWithShape");
    }
}
