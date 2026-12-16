// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.RelType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class RelTypeImpl extends XmlComplexContentImpl implements RelType
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    
    public RelTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RelTypeImpl.ID$0);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(RelTypeImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(RelTypeImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(RelTypeImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(RelTypeImpl.ID$0);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(RelTypeImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    static {
        ID$0 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
