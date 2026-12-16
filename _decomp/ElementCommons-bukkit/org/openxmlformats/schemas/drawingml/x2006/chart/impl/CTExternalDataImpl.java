// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExternalData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExternalDataImpl extends XmlComplexContentImpl implements CTExternalData
{
    private static final long serialVersionUID = 1L;
    private static final QName AUTOUPDATE$0;
    private static final QName ID$2;
    
    public CTExternalDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTBoolean getAutoUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTExternalDataImpl.AUTOUPDATE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAutoUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalDataImpl.AUTOUPDATE$0) != 0;
        }
    }
    
    @Override
    public void setAutoUpdate(final CTBoolean autoUpdate) {
        this.generatedSetterHelperImpl(autoUpdate, CTExternalDataImpl.AUTOUPDATE$0, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewAutoUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTExternalDataImpl.AUTOUPDATE$0);
            return target;
        }
    }
    
    @Override
    public void unsetAutoUpdate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalDataImpl.AUTOUPDATE$0, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDataImpl.ID$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTExternalDataImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalDataImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTExternalDataImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTExternalDataImpl.ID$2);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTExternalDataImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    static {
        AUTOUPDATE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "autoUpdate");
        ID$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
