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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColImpl extends XmlComplexContentImpl implements CTCol
{
    private static final long serialVersionUID = 1L;
    private static final QName MIN$0;
    private static final QName MAX$2;
    private static final QName WIDTH$4;
    private static final QName STYLE$6;
    private static final QName HIDDEN$8;
    private static final QName BESTFIT$10;
    private static final QName CUSTOMWIDTH$12;
    private static final QName PHONETIC$14;
    private static final QName OUTLINELEVEL$16;
    private static final QName COLLAPSED$18;
    
    public CTColImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.MIN$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColImpl.MIN$0);
            return target;
        }
    }
    
    @Override
    public void setMin(final long min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.MIN$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.MIN$0);
            }
            target.setLongValue(min);
        }
    }
    
    @Override
    public void xsetMin(final XmlUnsignedInt min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColImpl.MIN$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTColImpl.MIN$0);
            }
            target.set(min);
        }
    }
    
    @Override
    public long getMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.MAX$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColImpl.MAX$2);
            return target;
        }
    }
    
    @Override
    public void setMax(final long max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.MAX$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.MAX$2);
            }
            target.setLongValue(max);
        }
    }
    
    @Override
    public void xsetMax(final XmlUnsignedInt max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColImpl.MAX$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTColImpl.MAX$2);
            }
            target.set(max);
        }
    }
    
    @Override
    public double getWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.WIDTH$4);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTColImpl.WIDTH$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.WIDTH$4) != null;
        }
    }
    
    @Override
    public void setWidth(final double width) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.WIDTH$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.WIDTH$4);
            }
            target.setDoubleValue(width);
        }
    }
    
    @Override
    public void xsetWidth(final XmlDouble width) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTColImpl.WIDTH$4);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTColImpl.WIDTH$4);
            }
            target.set(width);
        }
    }
    
    @Override
    public void unsetWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.WIDTH$4);
        }
    }
    
    @Override
    public long getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.STYLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColImpl.STYLE$6);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColImpl.STYLE$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTColImpl.STYLE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.STYLE$6) != null;
        }
    }
    
    @Override
    public void setStyle(final long style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.STYLE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.STYLE$6);
            }
            target.setLongValue(style);
        }
    }
    
    @Override
    public void xsetStyle(final XmlUnsignedInt style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColImpl.STYLE$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTColImpl.STYLE$6);
            }
            target.set(style);
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.STYLE$6);
        }
    }
    
    @Override
    public boolean getHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.HIDDEN$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColImpl.HIDDEN$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.HIDDEN$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTColImpl.HIDDEN$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.HIDDEN$8) != null;
        }
    }
    
    @Override
    public void setHidden(final boolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.HIDDEN$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.HIDDEN$8);
            }
            target.setBooleanValue(hidden);
        }
    }
    
    @Override
    public void xsetHidden(final XmlBoolean hidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.HIDDEN$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTColImpl.HIDDEN$8);
            }
            target.set(hidden);
        }
    }
    
    @Override
    public void unsetHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.HIDDEN$8);
        }
    }
    
    @Override
    public boolean getBestFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.BESTFIT$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColImpl.BESTFIT$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBestFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.BESTFIT$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTColImpl.BESTFIT$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBestFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.BESTFIT$10) != null;
        }
    }
    
    @Override
    public void setBestFit(final boolean bestFit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.BESTFIT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.BESTFIT$10);
            }
            target.setBooleanValue(bestFit);
        }
    }
    
    @Override
    public void xsetBestFit(final XmlBoolean bestFit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.BESTFIT$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTColImpl.BESTFIT$10);
            }
            target.set(bestFit);
        }
    }
    
    @Override
    public void unsetBestFit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.BESTFIT$10);
        }
    }
    
    @Override
    public boolean getCustomWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.CUSTOMWIDTH$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColImpl.CUSTOMWIDTH$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCustomWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.CUSTOMWIDTH$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTColImpl.CUSTOMWIDTH$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustomWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.CUSTOMWIDTH$12) != null;
        }
    }
    
    @Override
    public void setCustomWidth(final boolean customWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.CUSTOMWIDTH$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.CUSTOMWIDTH$12);
            }
            target.setBooleanValue(customWidth);
        }
    }
    
    @Override
    public void xsetCustomWidth(final XmlBoolean customWidth) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.CUSTOMWIDTH$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTColImpl.CUSTOMWIDTH$12);
            }
            target.set(customWidth);
        }
    }
    
    @Override
    public void unsetCustomWidth() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.CUSTOMWIDTH$12);
        }
    }
    
    @Override
    public boolean getPhonetic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.PHONETIC$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColImpl.PHONETIC$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPhonetic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.PHONETIC$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTColImpl.PHONETIC$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPhonetic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.PHONETIC$14) != null;
        }
    }
    
    @Override
    public void setPhonetic(final boolean phonetic) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.PHONETIC$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.PHONETIC$14);
            }
            target.setBooleanValue(phonetic);
        }
    }
    
    @Override
    public void xsetPhonetic(final XmlBoolean phonetic) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.PHONETIC$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTColImpl.PHONETIC$14);
            }
            target.set(phonetic);
        }
    }
    
    @Override
    public void unsetPhonetic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.PHONETIC$14);
        }
    }
    
    @Override
    public short getOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.OUTLINELEVEL$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColImpl.OUTLINELEVEL$16);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTColImpl.OUTLINELEVEL$16);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTColImpl.OUTLINELEVEL$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.OUTLINELEVEL$16) != null;
        }
    }
    
    @Override
    public void setOutlineLevel(final short outlineLevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.OUTLINELEVEL$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.OUTLINELEVEL$16);
            }
            target.setShortValue(outlineLevel);
        }
    }
    
    @Override
    public void xsetOutlineLevel(final XmlUnsignedByte outlineLevel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTColImpl.OUTLINELEVEL$16);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTColImpl.OUTLINELEVEL$16);
            }
            target.set(outlineLevel);
        }
    }
    
    @Override
    public void unsetOutlineLevel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.OUTLINELEVEL$16);
        }
    }
    
    @Override
    public boolean getCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.COLLAPSED$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColImpl.COLLAPSED$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.COLLAPSED$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTColImpl.COLLAPSED$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColImpl.COLLAPSED$18) != null;
        }
    }
    
    @Override
    public void setCollapsed(final boolean collapsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColImpl.COLLAPSED$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColImpl.COLLAPSED$18);
            }
            target.setBooleanValue(collapsed);
        }
    }
    
    @Override
    public void xsetCollapsed(final XmlBoolean collapsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColImpl.COLLAPSED$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTColImpl.COLLAPSED$18);
            }
            target.set(collapsed);
        }
    }
    
    @Override
    public void unsetCollapsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColImpl.COLLAPSED$18);
        }
    }
    
    static {
        MIN$0 = new QName("", "min");
        MAX$2 = new QName("", "max");
        WIDTH$4 = new QName("", "width");
        STYLE$6 = new QName("", "style");
        HIDDEN$8 = new QName("", "hidden");
        BESTFIT$10 = new QName("", "bestFit");
        CUSTOMWIDTH$12 = new QName("", "customWidth");
        PHONETIC$14 = new QName("", "phonetic");
        OUTLINELEVEL$16 = new QName("", "outlineLevel");
        COLLAPSED$18 = new QName("", "collapsed");
    }
}
