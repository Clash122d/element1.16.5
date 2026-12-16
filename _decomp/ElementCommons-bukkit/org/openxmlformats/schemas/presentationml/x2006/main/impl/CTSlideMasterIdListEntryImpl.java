// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.presentationml.x2006.main.STSlideMasterId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMasterIdListEntry;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideMasterIdListEntryImpl extends XmlComplexContentImpl implements CTSlideMasterIdListEntry
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName ID$2;
    private static final QName ID2$4;
    
    public CTSlideMasterIdListEntryImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSlideMasterIdListEntryImpl.EXTLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterIdListEntryImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTSlideMasterIdListEntryImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSlideMasterIdListEntryImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterIdListEntryImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public long getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STSlideMasterId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideMasterId target = null;
            target = (STSlideMasterId)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID$2) != null;
        }
    }
    
    @Override
    public void setId(final long id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideMasterIdListEntryImpl.ID$2);
            }
            target.setLongValue(id);
        }
    }
    
    @Override
    public void xsetId(final STSlideMasterId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSlideMasterId target = null;
            target = (STSlideMasterId)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID$2);
            if (target == null) {
                target = (STSlideMasterId)this.get_store().add_attribute_user(CTSlideMasterIdListEntryImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSlideMasterIdListEntryImpl.ID$2);
        }
    }
    
    @Override
    public String getId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID2$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID2$4);
            return target;
        }
    }
    
    @Override
    public void setId2(final String id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID2$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSlideMasterIdListEntryImpl.ID2$4);
            }
            target.setStringValue(id2);
        }
    }
    
    @Override
    public void xsetId2(final STRelationshipId id2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTSlideMasterIdListEntryImpl.ID2$4);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTSlideMasterIdListEntryImpl.ID2$4);
            }
            target.set(id2);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        ID$2 = new QName("", "id");
        ID2$4 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
