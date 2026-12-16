// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrRef;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTx;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTxImpl extends XmlComplexContentImpl implements CTTx
{
    private static final long serialVersionUID = 1L;
    private static final QName STRREF$0;
    private static final QName RICH$2;
    
    public CTTxImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTStrRef getStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrRef target = null;
            target = (CTStrRef)this.get_store().find_element_user(CTTxImpl.STRREF$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTxImpl.STRREF$0) != 0;
        }
    }
    
    @Override
    public void setStrRef(final CTStrRef strRef) {
        this.generatedSetterHelperImpl(strRef, CTTxImpl.STRREF$0, 0, (short)1);
    }
    
    @Override
    public CTStrRef addNewStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrRef target = null;
            target = (CTStrRef)this.get_store().add_element_user(CTTxImpl.STRREF$0);
            return target;
        }
    }
    
    @Override
    public void unsetStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxImpl.STRREF$0, 0);
        }
    }
    
    @Override
    public CTTextBody getRich() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTTxImpl.RICH$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRich() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTxImpl.RICH$2) != 0;
        }
    }
    
    @Override
    public void setRich(final CTTextBody rich) {
        this.generatedSetterHelperImpl(rich, CTTxImpl.RICH$2, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewRich() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTTxImpl.RICH$2);
            return target;
        }
    }
    
    @Override
    public void unsetRich() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTxImpl.RICH$2, 0);
        }
    }
    
    static {
        STRREF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "strRef");
        RICH$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "rich");
    }
}
