// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMapping;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEmptyElement;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTColorMappingOverride;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColorMappingOverrideImpl extends XmlComplexContentImpl implements CTColorMappingOverride
{
    private static final long serialVersionUID = 1L;
    private static final QName MASTERCLRMAPPING$0;
    private static final QName OVERRIDECLRMAPPING$2;
    
    public CTColorMappingOverrideImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTEmptyElement getMasterClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmptyElement target = null;
            target = (CTEmptyElement)this.get_store().find_element_user(CTColorMappingOverrideImpl.MASTERCLRMAPPING$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMasterClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTColorMappingOverrideImpl.MASTERCLRMAPPING$0) != 0;
        }
    }
    
    @Override
    public void setMasterClrMapping(final CTEmptyElement masterClrMapping) {
        this.generatedSetterHelperImpl(masterClrMapping, CTColorMappingOverrideImpl.MASTERCLRMAPPING$0, 0, (short)1);
    }
    
    @Override
    public CTEmptyElement addNewMasterClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmptyElement target = null;
            target = (CTEmptyElement)this.get_store().add_element_user(CTColorMappingOverrideImpl.MASTERCLRMAPPING$0);
            return target;
        }
    }
    
    @Override
    public void unsetMasterClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorMappingOverrideImpl.MASTERCLRMAPPING$0, 0);
        }
    }
    
    @Override
    public CTColorMapping getOverrideClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().find_element_user(CTColorMappingOverrideImpl.OVERRIDECLRMAPPING$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOverrideClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTColorMappingOverrideImpl.OVERRIDECLRMAPPING$2) != 0;
        }
    }
    
    @Override
    public void setOverrideClrMapping(final CTColorMapping overrideClrMapping) {
        this.generatedSetterHelperImpl(overrideClrMapping, CTColorMappingOverrideImpl.OVERRIDECLRMAPPING$2, 0, (short)1);
    }
    
    @Override
    public CTColorMapping addNewOverrideClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColorMapping target = null;
            target = (CTColorMapping)this.get_store().add_element_user(CTColorMappingOverrideImpl.OVERRIDECLRMAPPING$2);
            return target;
        }
    }
    
    @Override
    public void unsetOverrideClrMapping() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColorMappingOverrideImpl.OVERRIDECLRMAPPING$2, 0);
        }
    }
    
    static {
        MASTERCLRMAPPING$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "masterClrMapping");
        OVERRIDECLRMAPPING$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "overrideClrMapping");
    }
}
