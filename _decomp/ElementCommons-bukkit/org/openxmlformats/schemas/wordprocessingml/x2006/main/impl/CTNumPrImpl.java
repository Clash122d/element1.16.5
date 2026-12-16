// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChangeNumbering;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDecimalNumber;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumPrImpl extends XmlComplexContentImpl implements CTNumPr
{
    private static final long serialVersionUID = 1L;
    private static final QName ILVL$0;
    private static final QName NUMID$2;
    private static final QName NUMBERINGCHANGE$4;
    private static final QName INS$6;
    
    public CTNumPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDecimalNumber getIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTNumPrImpl.ILVL$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumPrImpl.ILVL$0) != 0;
        }
    }
    
    @Override
    public void setIlvl(final CTDecimalNumber ilvl) {
        this.generatedSetterHelperImpl(ilvl, CTNumPrImpl.ILVL$0, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTNumPrImpl.ILVL$0);
            return target;
        }
    }
    
    @Override
    public void unsetIlvl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumPrImpl.ILVL$0, 0);
        }
    }
    
    @Override
    public CTDecimalNumber getNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().find_element_user(CTNumPrImpl.NUMID$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumPrImpl.NUMID$2) != 0;
        }
    }
    
    @Override
    public void setNumId(final CTDecimalNumber numId) {
        this.generatedSetterHelperImpl(numId, CTNumPrImpl.NUMID$2, 0, (short)1);
    }
    
    @Override
    public CTDecimalNumber addNewNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDecimalNumber target = null;
            target = (CTDecimalNumber)this.get_store().add_element_user(CTNumPrImpl.NUMID$2);
            return target;
        }
    }
    
    @Override
    public void unsetNumId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumPrImpl.NUMID$2, 0);
        }
    }
    
    @Override
    public CTTrackChangeNumbering getNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChangeNumbering target = null;
            target = (CTTrackChangeNumbering)this.get_store().find_element_user(CTNumPrImpl.NUMBERINGCHANGE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumPrImpl.NUMBERINGCHANGE$4) != 0;
        }
    }
    
    @Override
    public void setNumberingChange(final CTTrackChangeNumbering numberingChange) {
        this.generatedSetterHelperImpl((XmlObject)numberingChange, CTNumPrImpl.NUMBERINGCHANGE$4, 0, (short)1);
    }
    
    @Override
    public CTTrackChangeNumbering addNewNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChangeNumbering target = null;
            target = (CTTrackChangeNumbering)this.get_store().add_element_user(CTNumPrImpl.NUMBERINGCHANGE$4);
            return target;
        }
    }
    
    @Override
    public void unsetNumberingChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumPrImpl.NUMBERINGCHANGE$4, 0);
        }
    }
    
    @Override
    public CTTrackChange getIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTNumPrImpl.INS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTNumPrImpl.INS$6) != 0;
        }
    }
    
    @Override
    public void setIns(final CTTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTNumPrImpl.INS$6, 0, (short)1);
    }
    
    @Override
    public CTTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTNumPrImpl.INS$6);
            return target;
        }
    }
    
    @Override
    public void unsetIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNumPrImpl.INS$6, 0);
        }
    }
    
    static {
        ILVL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ilvl");
        NUMID$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numId");
        NUMBERINGCHANGE$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "numberingChange");
        INS$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ins");
    }
}
