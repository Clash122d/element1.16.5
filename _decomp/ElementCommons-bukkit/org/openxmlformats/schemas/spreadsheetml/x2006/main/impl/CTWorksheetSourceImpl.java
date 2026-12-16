// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheetSource;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTWorksheetSourceImpl extends XmlComplexContentImpl implements CTWorksheetSource
{
    private static final long serialVersionUID = 1L;
    private static final QName REF$0;
    private static final QName NAME$2;
    private static final QName SHEET$4;
    private static final QName ID$6;
    
    public CTWorksheetSourceImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.REF$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTWorksheetSourceImpl.REF$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorksheetSourceImpl.REF$0) != null;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.REF$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorksheetSourceImpl.REF$0);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTWorksheetSourceImpl.REF$0);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTWorksheetSourceImpl.REF$0);
            }
            target.set(ref);
        }
    }
    
    @Override
    public void unsetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorksheetSourceImpl.REF$0);
        }
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.NAME$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorksheetSourceImpl.NAME$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorksheetSourceImpl.NAME$2) != null;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.NAME$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorksheetSourceImpl.NAME$2);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STXstring name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorksheetSourceImpl.NAME$2);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTWorksheetSourceImpl.NAME$2);
            }
            target.set(name);
        }
    }
    
    @Override
    public void unsetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorksheetSourceImpl.NAME$2);
        }
    }
    
    @Override
    public String getSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.SHEET$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorksheetSourceImpl.SHEET$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorksheetSourceImpl.SHEET$4) != null;
        }
    }
    
    @Override
    public void setSheet(final String sheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.SHEET$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorksheetSourceImpl.SHEET$4);
            }
            target.setStringValue(sheet);
        }
    }
    
    @Override
    public void xsetSheet(final STXstring sheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTWorksheetSourceImpl.SHEET$4);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTWorksheetSourceImpl.SHEET$4);
            }
            target.set(sheet);
        }
    }
    
    @Override
    public void unsetSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorksheetSourceImpl.SHEET$4);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.ID$6);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTWorksheetSourceImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTWorksheetSourceImpl.ID$6) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTWorksheetSourceImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTWorksheetSourceImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTWorksheetSourceImpl.ID$6);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTWorksheetSourceImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTWorksheetSourceImpl.ID$6);
        }
    }
    
    static {
        REF$0 = new QName("", "ref");
        NAME$2 = new QName("", "name");
        SHEET$4 = new QName("", "sheet");
        ID$6 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
