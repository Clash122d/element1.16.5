// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrGeneral;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPrDefault;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPPrDefaultImpl extends XmlComplexContentImpl implements CTPPrDefault
{
    private static final long serialVersionUID = 1L;
    private static final QName PPR$0;
    
    public CTPPrDefaultImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPPrGeneral getPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrGeneral target = null;
            target = (CTPPrGeneral)this.get_store().find_element_user(CTPPrDefaultImpl.PPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPPrDefaultImpl.PPR$0) != 0;
        }
    }
    
    @Override
    public void setPPr(final CTPPrGeneral pPr) {
        this.generatedSetterHelperImpl(pPr, CTPPrDefaultImpl.PPR$0, 0, (short)1);
    }
    
    @Override
    public CTPPrGeneral addNewPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPPrGeneral target = null;
            target = (CTPPrGeneral)this.get_store().add_element_user(CTPPrDefaultImpl.PPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetPPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPPrDefaultImpl.PPR$0, 0);
        }
    }
    
    static {
        PPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pPr");
    }
}
