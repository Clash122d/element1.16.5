// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesMasterIdListEntry;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNotesMasterIdListEntryImpl extends XmlComplexContentImpl implements CTNotesMasterIdListEntry
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName ID$2;
    
    public CTNotesMasterIdListEntryImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTNotesMasterIdListEntryImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTNotesMasterIdListEntryImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTNotesMasterIdListEntryImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTNotesMasterIdListEntryImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTNotesMasterIdListEntryImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNotesMasterIdListEntryImpl.ID$2);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTNotesMasterIdListEntryImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNotesMasterIdListEntryImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNotesMasterIdListEntryImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTNotesMasterIdListEntryImpl.ID$2);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTNotesMasterIdListEntryImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        ID$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
