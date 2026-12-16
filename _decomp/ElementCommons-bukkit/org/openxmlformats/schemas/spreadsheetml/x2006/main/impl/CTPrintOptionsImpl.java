// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPrintOptions;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPrintOptionsImpl extends XmlComplexContentImpl implements CTPrintOptions
{
    private static final long serialVersionUID = 1L;
    private static final QName HORIZONTALCENTERED$0;
    private static final QName VERTICALCENTERED$2;
    private static final QName HEADINGS$4;
    private static final QName GRIDLINES$6;
    private static final QName GRIDLINESSET$8;
    
    public CTPrintOptionsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getHorizontalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHorizontalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHorizontalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPrintOptionsImpl.HORIZONTALCENTERED$0) != null;
        }
    }
    
    @Override
    public void setHorizontalCentered(final boolean horizontalCentered) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            }
            target.setBooleanValue(horizontalCentered);
        }
    }
    
    @Override
    public void xsetHorizontalCentered(final XmlBoolean horizontalCentered) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
            }
            target.set(horizontalCentered);
        }
    }
    
    @Override
    public void unsetHorizontalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPrintOptionsImpl.HORIZONTALCENTERED$0);
        }
    }
    
    @Override
    public boolean getVerticalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.VERTICALCENTERED$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPrintOptionsImpl.VERTICALCENTERED$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetVerticalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.VERTICALCENTERED$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPrintOptionsImpl.VERTICALCENTERED$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVerticalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPrintOptionsImpl.VERTICALCENTERED$2) != null;
        }
    }
    
    @Override
    public void setVerticalCentered(final boolean verticalCentered) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.VERTICALCENTERED$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPrintOptionsImpl.VERTICALCENTERED$2);
            }
            target.setBooleanValue(verticalCentered);
        }
    }
    
    @Override
    public void xsetVerticalCentered(final XmlBoolean verticalCentered) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.VERTICALCENTERED$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPrintOptionsImpl.VERTICALCENTERED$2);
            }
            target.set(verticalCentered);
        }
    }
    
    @Override
    public void unsetVerticalCentered() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPrintOptionsImpl.VERTICALCENTERED$2);
        }
    }
    
    @Override
    public boolean getHeadings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.HEADINGS$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPrintOptionsImpl.HEADINGS$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHeadings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.HEADINGS$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPrintOptionsImpl.HEADINGS$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHeadings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPrintOptionsImpl.HEADINGS$4) != null;
        }
    }
    
    @Override
    public void setHeadings(final boolean headings) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.HEADINGS$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPrintOptionsImpl.HEADINGS$4);
            }
            target.setBooleanValue(headings);
        }
    }
    
    @Override
    public void xsetHeadings(final XmlBoolean headings) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.HEADINGS$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPrintOptionsImpl.HEADINGS$4);
            }
            target.set(headings);
        }
    }
    
    @Override
    public void unsetHeadings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPrintOptionsImpl.HEADINGS$4);
        }
    }
    
    @Override
    public boolean getGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINES$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPrintOptionsImpl.GRIDLINES$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINES$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPrintOptionsImpl.GRIDLINES$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINES$6) != null;
        }
    }
    
    @Override
    public void setGridLines(final boolean gridLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINES$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPrintOptionsImpl.GRIDLINES$6);
            }
            target.setBooleanValue(gridLines);
        }
    }
    
    @Override
    public void xsetGridLines(final XmlBoolean gridLines) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINES$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPrintOptionsImpl.GRIDLINES$6);
            }
            target.set(gridLines);
        }
    }
    
    @Override
    public void unsetGridLines() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPrintOptionsImpl.GRIDLINES$6);
        }
    }
    
    @Override
    public boolean getGridLinesSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINESSET$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPrintOptionsImpl.GRIDLINESSET$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetGridLinesSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINESSET$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPrintOptionsImpl.GRIDLINESSET$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGridLinesSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINESSET$8) != null;
        }
    }
    
    @Override
    public void setGridLinesSet(final boolean gridLinesSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINESSET$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPrintOptionsImpl.GRIDLINESSET$8);
            }
            target.setBooleanValue(gridLinesSet);
        }
    }
    
    @Override
    public void xsetGridLinesSet(final XmlBoolean gridLinesSet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPrintOptionsImpl.GRIDLINESSET$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPrintOptionsImpl.GRIDLINESSET$8);
            }
            target.set(gridLinesSet);
        }
    }
    
    @Override
    public void unsetGridLinesSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPrintOptionsImpl.GRIDLINESSET$8);
        }
    }
    
    static {
        HORIZONTALCENTERED$0 = new QName("", "horizontalCentered");
        VERTICALCENTERED$2 = new QName("", "verticalCentered");
        HEADINGS$4 = new QName("", "headings");
        GRIDLINES$6 = new QName("", "gridLines");
        GRIDLINESSET$8 = new QName("", "gridLinesSet");
    }
}
