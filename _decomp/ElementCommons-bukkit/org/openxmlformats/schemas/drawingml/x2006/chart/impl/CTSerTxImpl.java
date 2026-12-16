// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrRef;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerTx;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSerTxImpl extends XmlComplexContentImpl implements CTSerTx
{
    private static final long serialVersionUID = 1L;
    private static final QName STRREF$0;
    private static final QName V$2;
    
    public CTSerTxImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTStrRef getStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrRef target = null;
            target = (CTStrRef)this.get_store().find_element_user(CTSerTxImpl.STRREF$0, 0);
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
            return this.get_store().count_elements(CTSerTxImpl.STRREF$0) != 0;
        }
    }
    
    @Override
    public void setStrRef(final CTStrRef strRef) {
        this.generatedSetterHelperImpl(strRef, CTSerTxImpl.STRREF$0, 0, (short)1);
    }
    
    @Override
    public CTStrRef addNewStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrRef target = null;
            target = (CTStrRef)this.get_store().add_element_user(CTSerTxImpl.STRREF$0);
            return target;
        }
    }
    
    @Override
    public void unsetStrRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSerTxImpl.STRREF$0, 0);
        }
    }
    
    @Override
    public String getV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSerTxImpl.V$2, 0);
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
            target = (STXstring)this.get_store().find_element_user(CTSerTxImpl.V$2, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSerTxImpl.V$2) != 0;
        }
    }
    
    @Override
    public void setV(final String v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTSerTxImpl.V$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTSerTxImpl.V$2);
            }
            target.setStringValue(v);
        }
    }
    
    @Override
    public void xsetV(final STXstring v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTSerTxImpl.V$2, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTSerTxImpl.V$2);
            }
            target.set(v);
        }
    }
    
    @Override
    public void unsetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSerTxImpl.V$2, 0);
        }
    }
    
    static {
        STRREF$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "strRef");
        V$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "v");
    }
}
