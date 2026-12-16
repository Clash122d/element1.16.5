// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPaneState;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STPane;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPane;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPaneImpl extends XmlComplexContentImpl implements CTPane
{
    private static final long serialVersionUID = 1L;
    private static final QName XSPLIT$0;
    private static final QName YSPLIT$2;
    private static final QName TOPLEFTCELL$4;
    private static final QName ACTIVEPANE$6;
    private static final QName STATE$8;
    
    public CTPaneImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public double getXSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.XSPLIT$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPaneImpl.XSPLIT$0);
            }
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetXSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPaneImpl.XSPLIT$0);
            if (target == null) {
                target = (XmlDouble)this.get_default_attribute_value(CTPaneImpl.XSPLIT$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetXSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPaneImpl.XSPLIT$0) != null;
        }
    }
    
    @Override
    public void setXSplit(final double xSplit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.XSPLIT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPaneImpl.XSPLIT$0);
            }
            target.setDoubleValue(xSplit);
        }
    }
    
    @Override
    public void xsetXSplit(final XmlDouble xSplit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPaneImpl.XSPLIT$0);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPaneImpl.XSPLIT$0);
            }
            target.set(xSplit);
        }
    }
    
    @Override
    public void unsetXSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPaneImpl.XSPLIT$0);
        }
    }
    
    @Override
    public double getYSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.YSPLIT$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPaneImpl.YSPLIT$2);
            }
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetYSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPaneImpl.YSPLIT$2);
            if (target == null) {
                target = (XmlDouble)this.get_default_attribute_value(CTPaneImpl.YSPLIT$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetYSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPaneImpl.YSPLIT$2) != null;
        }
    }
    
    @Override
    public void setYSplit(final double ySplit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.YSPLIT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPaneImpl.YSPLIT$2);
            }
            target.setDoubleValue(ySplit);
        }
    }
    
    @Override
    public void xsetYSplit(final XmlDouble ySplit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPaneImpl.YSPLIT$2);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPaneImpl.YSPLIT$2);
            }
            target.set(ySplit);
        }
    }
    
    @Override
    public void unsetYSplit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPaneImpl.YSPLIT$2);
        }
    }
    
    @Override
    public String getTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.TOPLEFTCELL$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTPaneImpl.TOPLEFTCELL$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPaneImpl.TOPLEFTCELL$4) != null;
        }
    }
    
    @Override
    public void setTopLeftCell(final String topLeftCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.TOPLEFTCELL$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPaneImpl.TOPLEFTCELL$4);
            }
            target.setStringValue(topLeftCell);
        }
    }
    
    @Override
    public void xsetTopLeftCell(final STCellRef topLeftCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTPaneImpl.TOPLEFTCELL$4);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTPaneImpl.TOPLEFTCELL$4);
            }
            target.set(topLeftCell);
        }
    }
    
    @Override
    public void unsetTopLeftCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPaneImpl.TOPLEFTCELL$4);
        }
    }
    
    @Override
    public STPane.Enum getActivePane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.ACTIVEPANE$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPaneImpl.ACTIVEPANE$6);
            }
            if (target == null) {
                return null;
            }
            return (STPane.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPane xgetActivePane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPane target = null;
            target = (STPane)this.get_store().find_attribute_user(CTPaneImpl.ACTIVEPANE$6);
            if (target == null) {
                target = (STPane)this.get_default_attribute_value(CTPaneImpl.ACTIVEPANE$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetActivePane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPaneImpl.ACTIVEPANE$6) != null;
        }
    }
    
    @Override
    public void setActivePane(final STPane.Enum activePane) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.ACTIVEPANE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPaneImpl.ACTIVEPANE$6);
            }
            target.setEnumValue(activePane);
        }
    }
    
    @Override
    public void xsetActivePane(final STPane activePane) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPane target = null;
            target = (STPane)this.get_store().find_attribute_user(CTPaneImpl.ACTIVEPANE$6);
            if (target == null) {
                target = (STPane)this.get_store().add_attribute_user(CTPaneImpl.ACTIVEPANE$6);
            }
            target.set(activePane);
        }
    }
    
    @Override
    public void unsetActivePane() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPaneImpl.ACTIVEPANE$6);
        }
    }
    
    @Override
    public STPaneState.Enum getState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.STATE$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPaneImpl.STATE$8);
            }
            if (target == null) {
                return null;
            }
            return (STPaneState.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STPaneState xgetState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPaneState target = null;
            target = (STPaneState)this.get_store().find_attribute_user(CTPaneImpl.STATE$8);
            if (target == null) {
                target = (STPaneState)this.get_default_attribute_value(CTPaneImpl.STATE$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPaneImpl.STATE$8) != null;
        }
    }
    
    @Override
    public void setState(final STPaneState.Enum state) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPaneImpl.STATE$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPaneImpl.STATE$8);
            }
            target.setEnumValue(state);
        }
    }
    
    @Override
    public void xsetState(final STPaneState state) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STPaneState target = null;
            target = (STPaneState)this.get_store().find_attribute_user(CTPaneImpl.STATE$8);
            if (target == null) {
                target = (STPaneState)this.get_store().add_attribute_user(CTPaneImpl.STATE$8);
            }
            target.set(state);
        }
    }
    
    @Override
    public void unsetState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPaneImpl.STATE$8);
        }
    }
    
    static {
        XSPLIT$0 = new QName("", "xSplit");
        YSPLIT$2 = new QName("", "ySplit");
        TOPLEFTCELL$4 = new QName("", "topLeftCell");
        ACTIVEPANE$6 = new QName("", "activePane");
        STATE$8 = new QName("", "state");
    }
}
