// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetFormatPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetFormatPrImpl extends XmlComplexContentImpl implements CTSheetFormatPr
{
    private static final long serialVersionUID = 1L;
    private static final QName BASECOLWIDTH$0;
    private static final QName DEFAULTCOLWIDTH$2;
    private static final QName DEFAULTROWHEIGHT$4;
    private static final QName CUSTOMHEIGHT$6;
    private static final QName ZEROHEIGHT$8;
    private static final QName THICKTOP$10;
    private static final QName THICKBOTTOM$12;
    private static final QName OUTLINELEVELROW$14;
    private static final QName OUTLINELEVELCOL$16;
    
    public CTSheetFormatPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getBaseColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetBaseColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBaseColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.BASECOLWIDTH$0) != null;
        }
    }
    
    @Override
    public void setBaseColWidth(final long baseColWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            }
            target.setLongValue(baseColWidth);
        }
    }
    
    @Override
    public void xsetBaseColWidth(final XmlUnsignedInt baseColWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTSheetFormatPrImpl.BASECOLWIDTH$0);
            }
            target.set(baseColWidth);
        }
    }
    
    @Override
    public void unsetBaseColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.BASECOLWIDTH$0);
        }
    }
    
    @Override
    public double getDefaultColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetDefaultColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetDefaultColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2) != null;
        }
    }
    
    @Override
    public void setDefaultColWidth(final double defaultColWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2);
            }
            target.setDoubleValue(defaultColWidth);
        }
    }
    
    @Override
    public void xsetDefaultColWidth(final XmlDouble defaultColWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2);
            }
            target.set(defaultColWidth);
        }
    }
    
    @Override
    public void unsetDefaultColWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.DEFAULTCOLWIDTH$2);
        }
    }
    
    @Override
    public double getDefaultRowHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTROWHEIGHT$4);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetDefaultRowHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTROWHEIGHT$4);
            return target;
        }
    }
    
    @Override
    public void setDefaultRowHeight(final double defaultRowHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTROWHEIGHT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.DEFAULTROWHEIGHT$4);
            }
            target.setDoubleValue(defaultRowHeight);
        }
    }
    
    @Override
    public void xsetDefaultRowHeight(final XmlDouble defaultRowHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTSheetFormatPrImpl.DEFAULTROWHEIGHT$4);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTSheetFormatPrImpl.DEFAULTROWHEIGHT$4);
            }
            target.set(defaultRowHeight);
        }
    }
    
    @Override
    public boolean getCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.CUSTOMHEIGHT$6) != null;
        }
    }
    
    @Override
    public void setCustomHeight(final boolean customHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            }
            target.setBooleanValue(customHeight);
        }
    }
    
    @Override
    public void xsetCustomHeight(final XmlBoolean customHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
            }
            target.set(customHeight);
        }
    }
    
    @Override
    public void unsetCustomHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.CUSTOMHEIGHT$6);
        }
    }
    
    @Override
    public boolean getZeroHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetZeroHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetZeroHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.ZEROHEIGHT$8) != null;
        }
    }
    
    @Override
    public void setZeroHeight(final boolean zeroHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            }
            target.setBooleanValue(zeroHeight);
        }
    }
    
    @Override
    public void xsetZeroHeight(final XmlBoolean zeroHeight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetFormatPrImpl.ZEROHEIGHT$8);
            }
            target.set(zeroHeight);
        }
    }
    
    @Override
    public void unsetZeroHeight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.ZEROHEIGHT$8);
        }
    }
    
    @Override
    public boolean getThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKTOP$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetFormatPrImpl.THICKTOP$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKTOP$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetFormatPrImpl.THICKTOP$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKTOP$10) != null;
        }
    }
    
    @Override
    public void setThickTop(final boolean thickTop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKTOP$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.THICKTOP$10);
            }
            target.setBooleanValue(thickTop);
        }
    }
    
    @Override
    public void xsetThickTop(final XmlBoolean thickTop) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKTOP$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetFormatPrImpl.THICKTOP$10);
            }
            target.set(thickTop);
        }
    }
    
    @Override
    public void unsetThickTop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.THICKTOP$10);
        }
    }
    
    @Override
    public boolean getThickBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKBOTTOM$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetFormatPrImpl.THICKBOTTOM$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetThickBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKBOTTOM$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTSheetFormatPrImpl.THICKBOTTOM$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetThickBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKBOTTOM$12) != null;
        }
    }
    
    @Override
    public void setThickBottom(final boolean thickBottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKBOTTOM$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.THICKBOTTOM$12);
            }
            target.setBooleanValue(thickBottom);
        }
    }
    
    @Override
    public void xsetThickBottom(final XmlBoolean thickBottom) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTSheetFormatPrImpl.THICKBOTTOM$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTSheetFormatPrImpl.THICKBOTTOM$12);
            }
            target.set(thickBottom);
        }
    }
    
    @Override
    public void unsetThickBottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.THICKBOTTOM$12);
        }
    }
    
    @Override
    public short getOutlineLevelRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetOutlineLevelRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutlineLevelRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELROW$14) != null;
        }
    }
    
    @Override
    public void setOutlineLevelRow(final short outlineLevelRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            }
            target.setShortValue(outlineLevelRow);
        }
    }
    
    @Override
    public void xsetOutlineLevelRow(final XmlUnsignedByte outlineLevelRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
            }
            target.set(outlineLevelRow);
        }
    }
    
    @Override
    public void unsetOutlineLevelRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.OUTLINELEVELROW$14);
        }
    }
    
    @Override
    public short getOutlineLevelCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetOutlineLevelCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutlineLevelCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELCOL$16) != null;
        }
    }
    
    @Override
    public void setOutlineLevelCol(final short outlineLevelCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            }
            target.setShortValue(outlineLevelCol);
        }
    }
    
    @Override
    public void xsetOutlineLevelCol(final XmlUnsignedByte outlineLevelCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
            }
            target.set(outlineLevelCol);
        }
    }
    
    @Override
    public void unsetOutlineLevelCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSheetFormatPrImpl.OUTLINELEVELCOL$16);
        }
    }
    
    static {
        BASECOLWIDTH$0 = new QName("", "baseColWidth");
        DEFAULTCOLWIDTH$2 = new QName("", "defaultColWidth");
        DEFAULTROWHEIGHT$4 = new QName("", "defaultRowHeight");
        CUSTOMHEIGHT$6 = new QName("", "customHeight");
        ZEROHEIGHT$8 = new QName("", "zeroHeight");
        THICKTOP$10 = new QName("", "thickTop");
        THICKBOTTOM$12 = new QName("", "thickBottom");
        OUTLINELEVELROW$14 = new QName("", "outlineLevelRow");
        OUTLINELEVELCOL$16 = new QName("", "outlineLevelCol");
    }
}
