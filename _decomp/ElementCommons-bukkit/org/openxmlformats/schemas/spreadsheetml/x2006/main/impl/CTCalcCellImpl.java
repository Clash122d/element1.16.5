// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcCell;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCalcCellImpl extends XmlComplexContentImpl implements CTCalcCell
{
    private static final long serialVersionUID = 1L;
    private static final QName R$0;
    private static final QName REF$2;
    private static final QName I$4;
    private static final QName S$6;
    private static final QName L$8;
    private static final QName T$10;
    private static final QName A$12;
    
    public CTCalcCellImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.R$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCalcCellImpl.R$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcCellImpl.R$0) != null;
        }
    }
    
    @Override
    public void setR(final String r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.R$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcCellImpl.R$0);
            }
            target.setStringValue(r);
        }
    }
    
    @Override
    public void xsetR(final STCellRef r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCalcCellImpl.R$0);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTCalcCellImpl.R$0);
            }
            target.set(r);
        }
    }
    
    @Override
    public void unsetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcCellImpl.R$0);
        }
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.REF$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCalcCellImpl.REF$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcCellImpl.REF$2) != null;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.REF$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcCellImpl.REF$2);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STCellRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCalcCellImpl.REF$2);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTCalcCellImpl.REF$2);
            }
            target.set(ref);
        }
    }
    
    @Override
    public void unsetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcCellImpl.REF$2);
        }
    }
    
    @Override
    public int getI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.I$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcCellImpl.I$4);
            }
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCalcCellImpl.I$4);
            if (target == null) {
                target = (XmlInt)this.get_default_attribute_value(CTCalcCellImpl.I$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcCellImpl.I$4) != null;
        }
    }
    
    @Override
    public void setI(final int iValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.I$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcCellImpl.I$4);
            }
            target.setIntValue(iValue);
        }
    }
    
    @Override
    public void xsetI(final XmlInt iValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(CTCalcCellImpl.I$4);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(CTCalcCellImpl.I$4);
            }
            target.set(iValue);
        }
    }
    
    @Override
    public void unsetI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcCellImpl.I$4);
        }
    }
    
    @Override
    public boolean getS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.S$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcCellImpl.S$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.S$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcCellImpl.S$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcCellImpl.S$6) != null;
        }
    }
    
    @Override
    public void setS(final boolean s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.S$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcCellImpl.S$6);
            }
            target.setBooleanValue(s);
        }
    }
    
    @Override
    public void xsetS(final XmlBoolean s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.S$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcCellImpl.S$6);
            }
            target.set(s);
        }
    }
    
    @Override
    public void unsetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcCellImpl.S$6);
        }
    }
    
    @Override
    public boolean getL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.L$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcCellImpl.L$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.L$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcCellImpl.L$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcCellImpl.L$8) != null;
        }
    }
    
    @Override
    public void setL(final boolean l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.L$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcCellImpl.L$8);
            }
            target.setBooleanValue(l);
        }
    }
    
    @Override
    public void xsetL(final XmlBoolean l) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.L$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcCellImpl.L$8);
            }
            target.set(l);
        }
    }
    
    @Override
    public void unsetL() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcCellImpl.L$8);
        }
    }
    
    @Override
    public boolean getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.T$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcCellImpl.T$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.T$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcCellImpl.T$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcCellImpl.T$10) != null;
        }
    }
    
    @Override
    public void setT(final boolean t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.T$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcCellImpl.T$10);
            }
            target.setBooleanValue(t);
        }
    }
    
    @Override
    public void xsetT(final XmlBoolean t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.T$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcCellImpl.T$10);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcCellImpl.T$10);
        }
    }
    
    @Override
    public boolean getA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.A$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCalcCellImpl.A$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.A$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCalcCellImpl.A$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCalcCellImpl.A$12) != null;
        }
    }
    
    @Override
    public void setA(final boolean a) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCalcCellImpl.A$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCalcCellImpl.A$12);
            }
            target.setBooleanValue(a);
        }
    }
    
    @Override
    public void xsetA(final XmlBoolean a) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCalcCellImpl.A$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCalcCellImpl.A$12);
            }
            target.set(a);
        }
    }
    
    @Override
    public void unsetA() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCalcCellImpl.A$12);
        }
    }
    
    static {
        R$0 = new QName("", "r");
        REF$2 = new QName("", "ref");
        I$4 = new QName("", "i");
        S$6 = new QName("", "s");
        L$8 = new QName("", "l");
        T$10 = new QName("", "t");
        A$12 = new QName("", "a");
    }
}
