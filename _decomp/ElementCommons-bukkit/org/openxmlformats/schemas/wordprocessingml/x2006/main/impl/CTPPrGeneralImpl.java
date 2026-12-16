// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrChange;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrGeneral;

public class CTPPrGeneralImpl extends CTPPrBaseImpl implements CTPPrGeneral
{
    private static final long serialVersionUID = 1L;
    private static final QName PPRCHANGE$0;
    
    public CTPPrGeneralImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPPrChange getPPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrChange target = null;
            target = (CTPPrChange)this.get_store().find_element_user(CTPPrGeneralImpl.PPRCHANGE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrGeneralImpl.PPRCHANGE$0) != 0;
        }
    }
    
    @Override
    public void setPPrChange(final CTPPrChange pPrChange) {
        this.generatedSetterHelperImpl((XmlObject)pPrChange, CTPPrGeneralImpl.PPRCHANGE$0, 0, (short)1);
    }
    
    @Override
    public CTPPrChange addNewPPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrChange target = null;
            target = (CTPPrChange)this.get_store().add_element_user(CTPPrGeneralImpl.PPRCHANGE$0);
            return target;
        }
    }
    
    @Override
    public void unsetPPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrGeneralImpl.PPRCHANGE$0, 0);
        }
    }
    
    static {
        PPRCHANGE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pPrChange");
    }
}
