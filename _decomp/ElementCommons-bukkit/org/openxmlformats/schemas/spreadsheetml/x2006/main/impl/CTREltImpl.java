// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRPrElt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRElt;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTREltImpl extends XmlComplexContentImpl implements CTRElt
{
    private static final long serialVersionUID = 1L;
    private static final QName RPR$0;
    private static final QName T$2;
    
    public CTREltImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRPrElt getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPrElt target = null;
            target = (CTRPrElt)this.get_store().find_element_user(CTREltImpl.RPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTREltImpl.RPR$0) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTRPrElt rPr) {
        this.generatedSetterHelperImpl(rPr, CTREltImpl.RPR$0, 0, (short)1);
    }
    
    @Override
    public CTRPrElt addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPrElt target = null;
            target = (CTRPrElt)this.get_store().add_element_user(CTREltImpl.RPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTREltImpl.RPR$0, 0);
        }
    }
    
    @Override
    public String getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTREltImpl.T$2, 0);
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
            target = (STXstring)this.get_store().find_element_user(CTREltImpl.T$2, 0);
            return target;
        }
    }
    
    @Override
    public void setT(final String t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTREltImpl.T$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTREltImpl.T$2);
            }
            target.setStringValue(t);
        }
    }
    
    @Override
    public void xsetT(final STXstring t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTREltImpl.T$2, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTREltImpl.T$2);
            }
            target.set(t);
        }
    }
    
    static {
        RPR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rPr");
        T$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "t");
    }
}
