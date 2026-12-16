// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBreak;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBreakImpl extends XmlComplexContentImpl implements CTBreak
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName MIN$2;
    private static final QName MAX$4;
    private static final QName MAN$6;
    private static final QName PT$8;
    
    public CTBreakImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBreakImpl.ID$0);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBreakImpl.ID$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTBreakImpl.ID$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBreakImpl.ID$0) != null;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBreakImpl.ID$0);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlUnsignedInt id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBreakImpl.ID$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBreakImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBreakImpl.ID$0);
        }
    }
    
    @Override
    public long getMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.MIN$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBreakImpl.MIN$2);
            }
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBreakImpl.MIN$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTBreakImpl.MIN$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBreakImpl.MIN$2) != null;
        }
    }
    
    @Override
    public void setMin(final long min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.MIN$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBreakImpl.MIN$2);
            }
            target.setLongValue(min);
        }
    }
    
    @Override
    public void xsetMin(final XmlUnsignedInt min) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBreakImpl.MIN$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBreakImpl.MIN$2);
            }
            target.set(min);
        }
    }
    
    @Override
    public void unsetMin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBreakImpl.MIN$2);
        }
    }
    
    @Override
    public long getMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.MAX$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBreakImpl.MAX$4);
            }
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBreakImpl.MAX$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTBreakImpl.MAX$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBreakImpl.MAX$4) != null;
        }
    }
    
    @Override
    public void setMax(final long max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.MAX$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBreakImpl.MAX$4);
            }
            target.setLongValue(max);
        }
    }
    
    @Override
    public void xsetMax(final XmlUnsignedInt max) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBreakImpl.MAX$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBreakImpl.MAX$4);
            }
            target.set(max);
        }
    }
    
    @Override
    public void unsetMax() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBreakImpl.MAX$4);
        }
    }
    
    @Override
    public boolean getMan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.MAN$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBreakImpl.MAN$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetMan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBreakImpl.MAN$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBreakImpl.MAN$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBreakImpl.MAN$6) != null;
        }
    }
    
    @Override
    public void setMan(final boolean man) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.MAN$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBreakImpl.MAN$6);
            }
            target.setBooleanValue(man);
        }
    }
    
    @Override
    public void xsetMan(final XmlBoolean man) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBreakImpl.MAN$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBreakImpl.MAN$6);
            }
            target.set(man);
        }
    }
    
    @Override
    public void unsetMan() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBreakImpl.MAN$6);
        }
    }
    
    @Override
    public boolean getPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.PT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTBreakImpl.PT$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBreakImpl.PT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTBreakImpl.PT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBreakImpl.PT$8) != null;
        }
    }
    
    @Override
    public void setPt(final boolean pt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBreakImpl.PT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBreakImpl.PT$8);
            }
            target.setBooleanValue(pt);
        }
    }
    
    @Override
    public void xsetPt(final XmlBoolean pt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTBreakImpl.PT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTBreakImpl.PT$8);
            }
            target.set(pt);
        }
    }
    
    @Override
    public void unsetPt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBreakImpl.PT$8);
        }
    }
    
    static {
        ID$0 = new QName("", "id");
        MIN$2 = new QName("", "min");
        MAX$4 = new QName("", "max");
        MAN$6 = new QName("", "man");
        PT$8 = new QName("", "pt");
    }
}
