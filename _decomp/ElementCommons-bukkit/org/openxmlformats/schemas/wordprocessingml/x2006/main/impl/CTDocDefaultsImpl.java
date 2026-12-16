// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrDefault;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPrDefault;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocDefaults;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDocDefaultsImpl extends XmlComplexContentImpl implements CTDocDefaults
{
    private static final long serialVersionUID = 1L;
    private static final QName RPRDEFAULT$0;
    private static final QName PPRDEFAULT$2;
    
    public CTDocDefaultsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRPrDefault getRPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPrDefault target = null;
            target = (CTRPrDefault)this.get_store().find_element_user(CTDocDefaultsImpl.RPRDEFAULT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDocDefaultsImpl.RPRDEFAULT$0) != 0;
        }
    }
    
    @Override
    public void setRPrDefault(final CTRPrDefault rPrDefault) {
        this.generatedSetterHelperImpl(rPrDefault, CTDocDefaultsImpl.RPRDEFAULT$0, 0, (short)1);
    }
    
    @Override
    public CTRPrDefault addNewRPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPrDefault target = null;
            target = (CTRPrDefault)this.get_store().add_element_user(CTDocDefaultsImpl.RPRDEFAULT$0);
            return target;
        }
    }
    
    @Override
    public void unsetRPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDocDefaultsImpl.RPRDEFAULT$0, 0);
        }
    }
    
    @Override
    public CTPPrDefault getPPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrDefault target = null;
            target = (CTPPrDefault)this.get_store().find_element_user(CTDocDefaultsImpl.PPRDEFAULT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDocDefaultsImpl.PPRDEFAULT$2) != 0;
        }
    }
    
    @Override
    public void setPPrDefault(final CTPPrDefault pPrDefault) {
        this.generatedSetterHelperImpl(pPrDefault, CTDocDefaultsImpl.PPRDEFAULT$2, 0, (short)1);
    }
    
    @Override
    public CTPPrDefault addNewPPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrDefault target = null;
            target = (CTPPrDefault)this.get_store().add_element_user(CTDocDefaultsImpl.PPRDEFAULT$2);
            return target;
        }
    }
    
    @Override
    public void unsetPPrDefault() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDocDefaultsImpl.PPRDEFAULT$2, 0);
        }
    }
    
    static {
        RPRDEFAULT$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPrDefault");
        PPRDEFAULT$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pPrDefault");
    }
}
