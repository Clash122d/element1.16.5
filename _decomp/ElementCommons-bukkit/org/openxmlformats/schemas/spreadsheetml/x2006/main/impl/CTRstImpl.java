// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPhoneticPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPhoneticRun;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRElt;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRst;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRstImpl extends XmlComplexContentImpl implements CTRst
{
    private static final long serialVersionUID = 1L;
    private static final QName T$0;
    private static final QName R$2;
    private static final QName RPH$4;
    private static final QName PHONETICPR$6;
    
    public CTRstImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTRstImpl.T$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTRstImpl.T$0, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRstImpl.T$0) != 0;
        }
    }
    
    @Override
    public void setT(final String t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTRstImpl.T$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTRstImpl.T$0);
            }
            target.setStringValue(t);
        }
    }
    
    @Override
    public void xsetT(final STXstring t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTRstImpl.T$0, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTRstImpl.T$0);
            }
            target.set(t);
        }
    }
    
    @Override
    public void unsetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRstImpl.T$0, 0);
        }
    }
    
    @Override
    public List<CTRElt> getRList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RList extends AbstractList<CTRElt>
            {
                @Override
                public CTRElt get(final int i) {
                    return CTRstImpl.this.getRArray(i);
                }
                
                @Override
                public CTRElt set(final int i, final CTRElt o) {
                    final CTRElt old = CTRstImpl.this.getRArray(i);
                    CTRstImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRElt o) {
                    CTRstImpl.this.insertNewR(i).set(o);
                }
                
                @Override
                public CTRElt remove(final int i) {
                    final CTRElt old = CTRstImpl.this.getRArray(i);
                    CTRstImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRstImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTRElt[] getRArray() {
        return this.getXmlObjectArray(CTRstImpl.R$2, new CTRElt[0]);
    }
    
    @Override
    public CTRElt getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRElt target = null;
            target = (CTRElt)this.get_store().find_element_user(CTRstImpl.R$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRstImpl.R$2);
        }
    }
    
    @Override
    public void setRArray(final CTRElt[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper(rArray, CTRstImpl.R$2);
    }
    
    @Override
    public void setRArray(final int i, final CTRElt r) {
        this.generatedSetterHelperImpl(r, CTRstImpl.R$2, i, (short)2);
    }
    
    @Override
    public CTRElt insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRElt target = null;
            target = (CTRElt)this.get_store().insert_element_user(CTRstImpl.R$2, i);
            return target;
        }
    }
    
    @Override
    public CTRElt addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRElt target = null;
            target = (CTRElt)this.get_store().add_element_user(CTRstImpl.R$2);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRstImpl.R$2, i);
        }
    }
    
    @Override
    public List<CTPhoneticRun> getRPhList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RPhList extends AbstractList<CTPhoneticRun>
            {
                @Override
                public CTPhoneticRun get(final int i) {
                    return CTRstImpl.this.getRPhArray(i);
                }
                
                @Override
                public CTPhoneticRun set(final int i, final CTPhoneticRun o) {
                    final CTPhoneticRun old = CTRstImpl.this.getRPhArray(i);
                    CTRstImpl.this.setRPhArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPhoneticRun o) {
                    CTRstImpl.this.insertNewRPh(i).set((XmlObject)o);
                }
                
                @Override
                public CTPhoneticRun remove(final int i) {
                    final CTPhoneticRun old = CTRstImpl.this.getRPhArray(i);
                    CTRstImpl.this.removeRPh(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRstImpl.this.sizeOfRPhArray();
                }
            }
            return new RPhList();
        }
    }
    
    @Override
    public CTPhoneticRun[] getRPhArray() {
        return this.getXmlObjectArray(CTRstImpl.RPH$4, new CTPhoneticRun[0]);
    }
    
    @Override
    public CTPhoneticRun getRPhArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhoneticRun target = null;
            target = (CTPhoneticRun)this.get_store().find_element_user(CTRstImpl.RPH$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRPhArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRstImpl.RPH$4);
        }
    }
    
    @Override
    public void setRPhArray(final CTPhoneticRun[] rPhArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])rPhArray, CTRstImpl.RPH$4);
    }
    
    @Override
    public void setRPhArray(final int i, final CTPhoneticRun rPh) {
        this.generatedSetterHelperImpl((XmlObject)rPh, CTRstImpl.RPH$4, i, (short)2);
    }
    
    @Override
    public CTPhoneticRun insertNewRPh(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhoneticRun target = null;
            target = (CTPhoneticRun)this.get_store().insert_element_user(CTRstImpl.RPH$4, i);
            return target;
        }
    }
    
    @Override
    public CTPhoneticRun addNewRPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhoneticRun target = null;
            target = (CTPhoneticRun)this.get_store().add_element_user(CTRstImpl.RPH$4);
            return target;
        }
    }
    
    @Override
    public void removeRPh(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRstImpl.RPH$4, i);
        }
    }
    
    @Override
    public CTPhoneticPr getPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhoneticPr target = null;
            target = (CTPhoneticPr)this.get_store().find_element_user(CTRstImpl.PHONETICPR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRstImpl.PHONETICPR$6) != 0;
        }
    }
    
    @Override
    public void setPhoneticPr(final CTPhoneticPr phoneticPr) {
        this.generatedSetterHelperImpl(phoneticPr, CTRstImpl.PHONETICPR$6, 0, (short)1);
    }
    
    @Override
    public CTPhoneticPr addNewPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPhoneticPr target = null;
            target = (CTPhoneticPr)this.get_store().add_element_user(CTRstImpl.PHONETICPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetPhoneticPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRstImpl.PHONETICPR$6, 0);
        }
    }
    
    static {
        T$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "t");
        R$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "r");
        RPH$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rPh");
        PHONETICPR$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "phoneticPr");
    }
}
