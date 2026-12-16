// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellType;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STCellRef;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellFormula;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCell;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCellImpl extends XmlComplexContentImpl implements CTCell
{
    private static final long serialVersionUID = 1L;
    private static final QName F$0;
    private static final QName V$2;
    private static final QName IS$4;
    private static final QName EXTLST$6;
    private static final QName R$8;
    private static final QName S$10;
    private static final QName T$12;
    private static final QName CM$14;
    private static final QName VM$16;
    private static final QName PH$18;
    
    public CTCellImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCellFormula getF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellFormula target = null;
            target = (CTCellFormula)this.get_store().find_element_user(CTCellImpl.F$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCellImpl.F$0) != 0;
        }
    }
    
    @Override
    public void setF(final CTCellFormula f) {
        this.generatedSetterHelperImpl(f, CTCellImpl.F$0, 0, (short)1);
    }
    
    @Override
    public CTCellFormula addNewF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCellFormula target = null;
            target = (CTCellFormula)this.get_store().add_element_user(CTCellImpl.F$0);
            return target;
        }
    }
    
    @Override
    public void unsetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCellImpl.F$0, 0);
        }
    }
    
    @Override
    public String getV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTCellImpl.V$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTCellImpl.V$2, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCellImpl.V$2) != 0;
        }
    }
    
    @Override
    public void setV(final String v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTCellImpl.V$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTCellImpl.V$2);
            }
            target.setStringValue(v);
        }
    }
    
    @Override
    public void xsetV(final STXstring v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTCellImpl.V$2, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTCellImpl.V$2);
            }
            target.set(v);
        }
    }
    
    @Override
    public void unsetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCellImpl.V$2, 0);
        }
    }
    
    @Override
    public CTRst getIs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRst target = null;
            target = (CTRst)this.get_store().find_element_user(CTCellImpl.IS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCellImpl.IS$4) != 0;
        }
    }
    
    @Override
    public void setIs(final CTRst is) {
        this.generatedSetterHelperImpl(is, CTCellImpl.IS$4, 0, (short)1);
    }
    
    @Override
    public CTRst addNewIs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRst target = null;
            target = (CTRst)this.get_store().add_element_user(CTCellImpl.IS$4);
            return target;
        }
    }
    
    @Override
    public void unsetIs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCellImpl.IS$4, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCellImpl.EXTLST$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCellImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCellImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCellImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCellImpl.EXTLST$6, 0);
        }
    }
    
    @Override
    public String getR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.R$8);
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
            target = (STCellRef)this.get_store().find_attribute_user(CTCellImpl.R$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellImpl.R$8) != null;
        }
    }
    
    @Override
    public void setR(final String r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.R$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellImpl.R$8);
            }
            target.setStringValue(r);
        }
    }
    
    @Override
    public void xsetR(final STCellRef r) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellRef target = null;
            target = (STCellRef)this.get_store().find_attribute_user(CTCellImpl.R$8);
            if (target == null) {
                target = (STCellRef)this.get_store().add_attribute_user(CTCellImpl.R$8);
            }
            target.set(r);
        }
    }
    
    @Override
    public void unsetR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellImpl.R$8);
        }
    }
    
    @Override
    public long getS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.S$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellImpl.S$10);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellImpl.S$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTCellImpl.S$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellImpl.S$10) != null;
        }
    }
    
    @Override
    public void setS(final long s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.S$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellImpl.S$10);
            }
            target.setLongValue(s);
        }
    }
    
    @Override
    public void xsetS(final XmlUnsignedInt s) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellImpl.S$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCellImpl.S$10);
            }
            target.set(s);
        }
    }
    
    @Override
    public void unsetS() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellImpl.S$10);
        }
    }
    
    @Override
    public STCellType.Enum getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.T$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellImpl.T$12);
            }
            if (target == null) {
                return null;
            }
            return (STCellType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STCellType xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellType target = null;
            target = (STCellType)this.get_store().find_attribute_user(CTCellImpl.T$12);
            if (target == null) {
                target = (STCellType)this.get_default_attribute_value(CTCellImpl.T$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellImpl.T$12) != null;
        }
    }
    
    @Override
    public void setT(final STCellType.Enum t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.T$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellImpl.T$12);
            }
            target.setEnumValue(t);
        }
    }
    
    @Override
    public void xsetT(final STCellType t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCellType target = null;
            target = (STCellType)this.get_store().find_attribute_user(CTCellImpl.T$12);
            if (target == null) {
                target = (STCellType)this.get_store().add_attribute_user(CTCellImpl.T$12);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellImpl.T$12);
        }
    }
    
    @Override
    public long getCm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.CM$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellImpl.CM$14);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellImpl.CM$14);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTCellImpl.CM$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellImpl.CM$14) != null;
        }
    }
    
    @Override
    public void setCm(final long cm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.CM$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellImpl.CM$14);
            }
            target.setLongValue(cm);
        }
    }
    
    @Override
    public void xsetCm(final XmlUnsignedInt cm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellImpl.CM$14);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCellImpl.CM$14);
            }
            target.set(cm);
        }
    }
    
    @Override
    public void unsetCm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellImpl.CM$14);
        }
    }
    
    @Override
    public long getVm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.VM$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellImpl.VM$16);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetVm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellImpl.VM$16);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTCellImpl.VM$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellImpl.VM$16) != null;
        }
    }
    
    @Override
    public void setVm(final long vm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.VM$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellImpl.VM$16);
            }
            target.setLongValue(vm);
        }
    }
    
    @Override
    public void xsetVm(final XmlUnsignedInt vm) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellImpl.VM$16);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCellImpl.VM$16);
            }
            target.set(vm);
        }
    }
    
    @Override
    public void unsetVm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellImpl.VM$16);
        }
    }
    
    @Override
    public boolean getPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.PH$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCellImpl.PH$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellImpl.PH$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTCellImpl.PH$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellImpl.PH$18) != null;
        }
    }
    
    @Override
    public void setPh(final boolean ph) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellImpl.PH$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellImpl.PH$18);
            }
            target.setBooleanValue(ph);
        }
    }
    
    @Override
    public void xsetPh(final XmlBoolean ph) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTCellImpl.PH$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTCellImpl.PH$18);
            }
            target.set(ph);
        }
    }
    
    @Override
    public void unsetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellImpl.PH$18);
        }
    }
    
    static {
        F$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "f");
        V$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "v");
        IS$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "is");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        R$8 = new QName("", "r");
        S$10 = new QName("", "s");
        T$12 = new QName("", "t");
        CM$14 = new QName("", "cm");
        VM$16 = new QName("", "vm");
        PH$18 = new QName("", "ph");
    }
}
