// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextCharacterProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRegularTextRun;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRegularTextRunImpl extends XmlComplexContentImpl implements CTRegularTextRun
{
    private static final long serialVersionUID = 1L;
    private static final QName RPR$0;
    private static final QName T$2;
    
    public CTRegularTextRunImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextCharacterProperties getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().find_element_user(CTRegularTextRunImpl.RPR$0, 0);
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
            return this.get_store().count_elements(CTRegularTextRunImpl.RPR$0) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTTextCharacterProperties rPr) {
        this.generatedSetterHelperImpl(rPr, CTRegularTextRunImpl.RPR$0, 0, (short)1);
    }
    
    @Override
    public CTTextCharacterProperties addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextCharacterProperties target = null;
            target = (CTTextCharacterProperties)this.get_store().add_element_user(CTRegularTextRunImpl.RPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRegularTextRunImpl.RPR$0, 0);
        }
    }
    
    @Override
    public String getT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTRegularTextRunImpl.T$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTRegularTextRunImpl.T$2, 0);
            return target;
        }
    }
    
    @Override
    public void setT(final String t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTRegularTextRunImpl.T$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTRegularTextRunImpl.T$2);
            }
            target.setStringValue(t);
        }
    }
    
    @Override
    public void xsetT(final XmlString t) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTRegularTextRunImpl.T$2, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTRegularTextRunImpl.T$2);
            }
            target.set(t);
        }
    }
    
    static {
        RPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "rPr");
        T$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "t");
    }
}
