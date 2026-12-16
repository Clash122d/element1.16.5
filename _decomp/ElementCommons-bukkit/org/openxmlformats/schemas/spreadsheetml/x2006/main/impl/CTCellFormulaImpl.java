// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellFormulaType;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellFormula;
import org.apache.xmlbeans.impl.values.JavaStringHolderEx;

public class CTCellFormulaImpl extends JavaStringHolderEx implements CTCellFormula
{
    private static final long serialVersionUID = 1L;
    private static final QName T$0;
    private static final QName ACA$2;
    private static final QName REF$4;
    private static final QName DT2D$6;
    private static final QName DTR$8;
    private static final QName DEL1$10;
    private static final QName DEL2$12;
    private static final QName R1$14;
    private static final QName R2$16;
    private static final QName CA$18;
    private static final QName SI$20;
    private static final QName BX$22;
    
    public CTCellFormulaImpl(final SchemaType sType) {
        super(sType, true);
    }
    
    protected CTCellFormulaImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
    
    @Override
    public STCellFormulaType.Enum getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.T$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.T$0);
            }
            if (target == null) {
                return null;
            }
            return (STCellFormulaType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCellFormulaType xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellFormulaType target = null;
            target = (STCellFormulaType)this.get_store().find_attribute_user(CTCellFormulaImpl.T$0);
            if (target == null) {
                target = (STCellFormulaType)this.get_default_attribute_value(CTCellFormulaImpl.T$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.T$0) != null;
        }
    }
    
    @Override
    public void setT(final STCellFormulaType.Enum t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.T$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.T$0);
            }
            target.setEnumValue(t);
        }
    }
    
    @Override
    public void xsetT(final STCellFormulaType t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellFormulaType target = null;
            target = (STCellFormulaType)this.get_store().find_attribute_user(CTCellFormulaImpl.T$0);
            if (target == null) {
                target = (STCellFormulaType)this.get_store().add_attribute_user(CTCellFormulaImpl.T$0);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.T$0);
        }
    }
    
    @Override
    public boolean getAca() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.ACA$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.ACA$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAca() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.ACA$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellFormulaImpl.ACA$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAca() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.ACA$2) != null;
        }
    }
    
    @Override
    public void setAca(final boolean aca) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.ACA$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.ACA$2);
            }
            target.setBooleanValue(aca);
        }
    }
    
    @Override
    public void xsetAca(final XmlBoolean aca) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.ACA$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellFormulaImpl.ACA$2);
            }
            target.set(aca);
        }
    }
    
    @Override
    public void unsetAca() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.ACA$2);
        }
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.REF$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTCellFormulaImpl.REF$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.REF$4) != null;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.REF$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.REF$4);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTCellFormulaImpl.REF$4);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTCellFormulaImpl.REF$4);
            }
            target.set(ref);
        }
    }
    
    @Override
    public void unsetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.REF$4);
        }
    }
    
    @Override
    public boolean getDt2D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DT2D$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.DT2D$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDt2D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DT2D$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellFormulaImpl.DT2D$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDt2D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.DT2D$6) != null;
        }
    }
    
    @Override
    public void setDt2D(final boolean dt2D) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DT2D$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.DT2D$6);
            }
            target.setBooleanValue(dt2D);
        }
    }
    
    @Override
    public void xsetDt2D(final XmlBoolean dt2D) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DT2D$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellFormulaImpl.DT2D$6);
            }
            target.set(dt2D);
        }
    }
    
    @Override
    public void unsetDt2D() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.DT2D$6);
        }
    }
    
    @Override
    public boolean getDtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DTR$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.DTR$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DTR$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellFormulaImpl.DTR$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.DTR$8) != null;
        }
    }
    
    @Override
    public void setDtr(final boolean dtr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DTR$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.DTR$8);
            }
            target.setBooleanValue(dtr);
        }
    }
    
    @Override
    public void xsetDtr(final XmlBoolean dtr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DTR$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellFormulaImpl.DTR$8);
            }
            target.set(dtr);
        }
    }
    
    @Override
    public void unsetDtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.DTR$8);
        }
    }
    
    @Override
    public boolean getDel1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL1$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.DEL1$10);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDel1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL1$10);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellFormulaImpl.DEL1$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDel1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.DEL1$10) != null;
        }
    }
    
    @Override
    public void setDel1(final boolean del1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL1$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.DEL1$10);
            }
            target.setBooleanValue(del1);
        }
    }
    
    @Override
    public void xsetDel1(final XmlBoolean del1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL1$10);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellFormulaImpl.DEL1$10);
            }
            target.set(del1);
        }
    }
    
    @Override
    public void unsetDel1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.DEL1$10);
        }
    }
    
    @Override
    public boolean getDel2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL2$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.DEL2$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDel2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL2$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellFormulaImpl.DEL2$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDel2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.DEL2$12) != null;
        }
    }
    
    @Override
    public void setDel2(final boolean del2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL2$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.DEL2$12);
            }
            target.setBooleanValue(del2);
        }
    }
    
    @Override
    public void xsetDel2(final XmlBoolean del2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.DEL2$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellFormulaImpl.DEL2$12);
            }
            target.set(del2);
        }
    }
    
    @Override
    public void unsetDel2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.DEL2$12);
        }
    }
    
    @Override
    public String getR1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.R1$14);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetR1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCellFormulaImpl.R1$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetR1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.R1$14) != null;
        }
    }
    
    @Override
    public void setR1(final String r1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.R1$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.R1$14);
            }
            target.setStringValue(r1);
        }
    }
    
    @Override
    public void xsetR1(final STCellRef r1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCellFormulaImpl.R1$14);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTCellFormulaImpl.R1$14);
            }
            target.set(r1);
        }
    }
    
    @Override
    public void unsetR1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.R1$14);
        }
    }
    
    @Override
    public String getR2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.R2$16);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STCellRef xgetR2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCellFormulaImpl.R2$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetR2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.R2$16) != null;
        }
    }
    
    @Override
    public void setR2(final String r2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.R2$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.R2$16);
            }
            target.setStringValue(r2);
        }
    }
    
    @Override
    public void xsetR2(final STCellRef r2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCellFormulaImpl.R2$16);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTCellFormulaImpl.R2$16);
            }
            target.set(r2);
        }
    }
    
    @Override
    public void unsetR2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.R2$16);
        }
    }
    
    @Override
    public boolean getCa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.CA$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.CA$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetCa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.CA$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellFormulaImpl.CA$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.CA$18) != null;
        }
    }
    
    @Override
    public void setCa(final boolean ca) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.CA$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.CA$18);
            }
            target.setBooleanValue(ca);
        }
    }
    
    @Override
    public void xsetCa(final XmlBoolean ca) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.CA$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellFormulaImpl.CA$18);
            }
            target.set(ca);
        }
    }
    
    @Override
    public void unsetCa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.CA$18);
        }
    }
    
    @Override
    public long getSi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.SI$20);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetSi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellFormulaImpl.SI$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetSi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.SI$20) != null;
        }
    }
    
    @Override
    public void setSi(final long si) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.SI$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.SI$20);
            }
            target.setLongValue(si);
        }
    }
    
    @Override
    public void xsetSi(final XmlUnsignedInt si) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellFormulaImpl.SI$20);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCellFormulaImpl.SI$20);
            }
            target.set(si);
        }
    }
    
    @Override
    public void unsetSi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.SI$20);
        }
    }
    
    @Override
    public boolean getBx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.BX$22);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellFormulaImpl.BX$22);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.BX$22);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellFormulaImpl.BX$22);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellFormulaImpl.BX$22) != null;
        }
    }
    
    @Override
    public void setBx(final boolean bx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellFormulaImpl.BX$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellFormulaImpl.BX$22);
            }
            target.setBooleanValue(bx);
        }
    }
    
    @Override
    public void xsetBx(final XmlBoolean bx) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellFormulaImpl.BX$22);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellFormulaImpl.BX$22);
            }
            target.set(bx);
        }
    }
    
    @Override
    public void unsetBx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellFormulaImpl.BX$22);
        }
    }
    
    static {
        T$0 = new QName("", "t");
        ACA$2 = new QName("", "aca");
        REF$4 = new QName("", "ref");
        DT2D$6 = new QName("", "dt2D");
        DTR$8 = new QName("", "dtr");
        DEL1$10 = new QName("", "del1");
        DEL2$12 = new QName("", "del2");
        R1$14 = new QName("", "r1");
        R2$16 = new QName("", "r2");
        CA$18 = new QName("", "ca");
        SI$20 = new QName("", "si");
        BX$22 = new QName("", "bx");
    }
}
