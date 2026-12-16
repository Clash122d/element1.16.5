// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STItemType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTItem;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTItemImpl extends XmlComplexContentImpl implements CTItem
{
    private static final long serialVersionUID = 1L;
    private static final QName N$0;
    private static final QName T$2;
    private static final QName H$4;
    private static final QName S$6;
    private static final QName SD$8;
    private static final QName F$10;
    private static final QName M$12;
    private static final QName C$14;
    private static final QName X$16;
    private static final QName D$18;
    private static final QName E$20;
    
    public CTItemImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.N$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTItemImpl.N$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.N$0) != null;
        }
    }
    
    @Override
    public void setN(final String n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.N$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.N$0);
            }
            target.setStringValue(n);
        }
    }
    
    @Override
    public void xsetN(final STXstring n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTItemImpl.N$0);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTItemImpl.N$0);
            }
            target.set(n);
        }
    }
    
    @Override
    public void unsetN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.N$0);
        }
    }
    
    @Override
    public STItemType.Enum getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.T$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.T$2);
            }
            if (target == null) {
                return null;
            }
            return (STItemType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STItemType xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STItemType target = null;
            target = (STItemType)this.get_store().find_attribute_user(CTItemImpl.T$2);
            if (target == null) {
                target = (STItemType)this.get_default_attribute_value(CTItemImpl.T$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.T$2) != null;
        }
    }
    
    @Override
    public void setT(final STItemType.Enum t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.T$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.T$2);
            }
            target.setEnumValue(t);
        }
    }
    
    @Override
    public void xsetT(final STItemType t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STItemType target = null;
            target = (STItemType)this.get_store().find_attribute_user(CTItemImpl.T$2);
            if (target == null) {
                target = (STItemType)this.get_store().add_attribute_user(CTItemImpl.T$2);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.T$2);
        }
    }
    
    @Override
    public boolean getH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.H$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.H$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.H$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.H$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.H$4) != null;
        }
    }
    
    @Override
    public void setH(final boolean h) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.H$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.H$4);
            }
            target.setBooleanValue(h);
        }
    }
    
    @Override
    public void xsetH(final XmlBoolean h) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.H$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.H$4);
            }
            target.set(h);
        }
    }
    
    @Override
    public void unsetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.H$4);
        }
    }
    
    @Override
    public boolean getS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.S$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.S$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.S$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.S$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.S$6) != null;
        }
    }
    
    @Override
    public void setS(final boolean s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.S$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.S$6);
            }
            target.setBooleanValue(s);
        }
    }
    
    @Override
    public void xsetS(final XmlBoolean s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.S$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.S$6);
            }
            target.set(s);
        }
    }
    
    @Override
    public void unsetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.S$6);
        }
    }
    
    @Override
    public boolean getSd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.SD$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.SD$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.SD$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.SD$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.SD$8) != null;
        }
    }
    
    @Override
    public void setSd(final boolean sd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.SD$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.SD$8);
            }
            target.setBooleanValue(sd);
        }
    }
    
    @Override
    public void xsetSd(final XmlBoolean sd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.SD$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.SD$8);
            }
            target.set(sd);
        }
    }
    
    @Override
    public void unsetSd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.SD$8);
        }
    }
    
    @Override
    public boolean getF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.F$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.F$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.F$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.F$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.F$10) != null;
        }
    }
    
    @Override
    public void setF(final boolean f) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.F$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.F$10);
            }
            target.setBooleanValue(f);
        }
    }
    
    @Override
    public void xsetF(final XmlBoolean f) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.F$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.F$10);
            }
            target.set(f);
        }
    }
    
    @Override
    public void unsetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.F$10);
        }
    }
    
    @Override
    public boolean getM() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.M$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.M$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetM() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.M$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.M$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetM() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.M$12) != null;
        }
    }
    
    @Override
    public void setM(final boolean m) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.M$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.M$12);
            }
            target.setBooleanValue(m);
        }
    }
    
    @Override
    public void xsetM(final XmlBoolean m) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.M$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.M$12);
            }
            target.set(m);
        }
    }
    
    @Override
    public void unsetM() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.M$12);
        }
    }
    
    @Override
    public boolean getC() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.C$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.C$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetC() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.C$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.C$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetC() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.C$14) != null;
        }
    }
    
    @Override
    public void setC(final boolean c) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.C$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.C$14);
            }
            target.setBooleanValue(c);
        }
    }
    
    @Override
    public void xsetC(final XmlBoolean c) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.C$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.C$14);
            }
            target.set(c);
        }
    }
    
    @Override
    public void unsetC() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.C$14);
        }
    }
    
    @Override
    public long getX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.X$16);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTItemImpl.X$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.X$16) != null;
        }
    }
    
    @Override
    public void setX(final long x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.X$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.X$16);
            }
            target.setLongValue(x);
        }
    }
    
    @Override
    public void xsetX(final XmlUnsignedInt x) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTItemImpl.X$16);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTItemImpl.X$16);
            }
            target.set(x);
        }
    }
    
    @Override
    public void unsetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.X$16);
        }
    }
    
    @Override
    public boolean getD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.D$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.D$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.D$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.D$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.D$18) != null;
        }
    }
    
    @Override
    public void setD(final boolean d) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.D$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.D$18);
            }
            target.setBooleanValue(d);
        }
    }
    
    @Override
    public void xsetD(final XmlBoolean d) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.D$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.D$18);
            }
            target.set(d);
        }
    }
    
    @Override
    public void unsetD() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.D$18);
        }
    }
    
    @Override
    public boolean getE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.E$20);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTItemImpl.E$20);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.E$20);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTItemImpl.E$20);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemImpl.E$20) != null;
        }
    }
    
    @Override
    public void setE(final boolean e) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemImpl.E$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemImpl.E$20);
            }
            target.setBooleanValue(e);
        }
    }
    
    @Override
    public void xsetE(final XmlBoolean e) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTItemImpl.E$20);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTItemImpl.E$20);
            }
            target.set(e);
        }
    }
    
    @Override
    public void unsetE() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemImpl.E$20);
        }
    }
    
    static {
        N$0 = new QName("", "n");
        T$2 = new QName("", "t");
        H$4 = new QName("", "h");
        S$6 = new QName("", "s");
        SD$8 = new QName("", "sd");
        F$10 = new QName("", "f");
        M$12 = new QName("", "m");
        C$14 = new QName("", "c");
        X$16 = new QName("", "x");
        D$18 = new QName("", "d");
        E$20 = new QName("", "e");
    }
}
