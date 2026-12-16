// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPrChange;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;

public class CTTcPrImpl extends CTTcPrInnerImpl implements CTTcPr
{
    private static final long serialVersionUID = 1L;
    private static final QName TCPRCHANGE$0;
    
    public CTTcPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTcPrChange getTcPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcPrChange target = null;
            target = (CTTcPrChange)this.get_store().find_element_user(CTTcPrImpl.TCPRCHANGE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTcPrImpl.TCPRCHANGE$0) != 0;
        }
    }
    
    @Override
    public void setTcPrChange(final CTTcPrChange tcPrChange) {
        this.generatedSetterHelperImpl((XmlObject)tcPrChange, CTTcPrImpl.TCPRCHANGE$0, 0, (short)1);
    }
    
    @Override
    public CTTcPrChange addNewTcPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTcPrChange target = null;
            target = (CTTcPrChange)this.get_store().add_element_user(CTTcPrImpl.TCPRCHANGE$0);
            return target;
        }
    }
    
    @Override
    public void unsetTcPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTcPrImpl.TCPRCHANGE$0, 0);
        }
    }
    
    static {
        TCPRCHANGE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcPrChange");
    }
}
