// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STConformanceClass;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBody;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocument1;

public class CTDocument1Impl extends CTDocumentBaseImpl implements CTDocument1
{
    private static final long serialVersionUID = 1L;
    private static final QName BODY$0;
    private static final QName CONFORMANCE$2;
    
    public CTDocument1Impl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBody getBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBody target = null;
            target = (CTBody)this.get_store().find_element_user(CTDocument1Impl.BODY$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDocument1Impl.BODY$0) != 0;
        }
    }
    
    @Override
    public void setBody(final CTBody body) {
        this.generatedSetterHelperImpl(body, CTDocument1Impl.BODY$0, 0, (short)1);
    }
    
    @Override
    public CTBody addNewBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBody target = null;
            target = (CTBody)this.get_store().add_element_user(CTDocument1Impl.BODY$0);
            return target;
        }
    }
    
    @Override
    public void unsetBody() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDocument1Impl.BODY$0, 0);
        }
    }
    
    @Override
    public STConformanceClass.Enum getConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocument1Impl.CONFORMANCE$2);
            if (target == null) {
                return null;
            }
            return (STConformanceClass.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STConformanceClass xgetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConformanceClass target = null;
            target = (STConformanceClass)this.get_store().find_attribute_user(CTDocument1Impl.CONFORMANCE$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDocument1Impl.CONFORMANCE$2) != null;
        }
    }
    
    @Override
    public void setConformance(final STConformanceClass.Enum conformance) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDocument1Impl.CONFORMANCE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDocument1Impl.CONFORMANCE$2);
            }
            target.setEnumValue((StringEnumAbstractBase)conformance);
        }
    }
    
    @Override
    public void xsetConformance(final STConformanceClass conformance) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConformanceClass target = null;
            target = (STConformanceClass)this.get_store().find_attribute_user(CTDocument1Impl.CONFORMANCE$2);
            if (target == null) {
                target = (STConformanceClass)this.get_store().add_attribute_user(CTDocument1Impl.CONFORMANCE$2);
            }
            target.set((XmlObject)conformance);
        }
    }
    
    @Override
    public void unsetConformance() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDocument1Impl.CONFORMANCE$2);
        }
    }
    
    static {
        BODY$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "body");
        CONFORMANCE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "conformance");
    }
}
