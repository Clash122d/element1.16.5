// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalSheetDataSet;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalDefinedNames;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalSheetNames;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalBook;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExternalBookImpl extends XmlComplexContentImpl implements CTExternalBook
{
    private static final long serialVersionUID = 1L;
    private static final QName SHEETNAMES$0;
    private static final QName DEFINEDNAMES$2;
    private static final QName SHEETDATASET$4;
    private static final QName ID$6;
    
    public CTExternalBookImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExternalSheetNames getSheetNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalSheetNames target = null;
            target = (CTExternalSheetNames)this.get_store().find_element_user(CTExternalBookImpl.SHEETNAMES$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalBookImpl.SHEETNAMES$0) != 0;
        }
    }
    
    @Override
    public void setSheetNames(final CTExternalSheetNames sheetNames) {
        this.generatedSetterHelperImpl(sheetNames, CTExternalBookImpl.SHEETNAMES$0, 0, (short)1);
    }
    
    @Override
    public CTExternalSheetNames addNewSheetNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalSheetNames target = null;
            target = (CTExternalSheetNames)this.get_store().add_element_user(CTExternalBookImpl.SHEETNAMES$0);
            return target;
        }
    }
    
    @Override
    public void unsetSheetNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalBookImpl.SHEETNAMES$0, 0);
        }
    }
    
    @Override
    public CTExternalDefinedNames getDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalDefinedNames target = null;
            target = (CTExternalDefinedNames)this.get_store().find_element_user(CTExternalBookImpl.DEFINEDNAMES$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalBookImpl.DEFINEDNAMES$2) != 0;
        }
    }
    
    @Override
    public void setDefinedNames(final CTExternalDefinedNames definedNames) {
        this.generatedSetterHelperImpl(definedNames, CTExternalBookImpl.DEFINEDNAMES$2, 0, (short)1);
    }
    
    @Override
    public CTExternalDefinedNames addNewDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalDefinedNames target = null;
            target = (CTExternalDefinedNames)this.get_store().add_element_user(CTExternalBookImpl.DEFINEDNAMES$2);
            return target;
        }
    }
    
    @Override
    public void unsetDefinedNames() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalBookImpl.DEFINEDNAMES$2, 0);
        }
    }
    
    @Override
    public CTExternalSheetDataSet getSheetDataSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalSheetDataSet target = null;
            target = (CTExternalSheetDataSet)this.get_store().find_element_user(CTExternalBookImpl.SHEETDATASET$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSheetDataSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalBookImpl.SHEETDATASET$4) != 0;
        }
    }
    
    @Override
    public void setSheetDataSet(final CTExternalSheetDataSet sheetDataSet) {
        this.generatedSetterHelperImpl((XmlObject)sheetDataSet, CTExternalBookImpl.SHEETDATASET$4, 0, (short)1);
    }
    
    @Override
    public CTExternalSheetDataSet addNewSheetDataSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalSheetDataSet target = null;
            target = (CTExternalSheetDataSet)this.get_store().add_element_user(CTExternalBookImpl.SHEETDATASET$4);
            return target;
        }
    }
    
    @Override
    public void unsetSheetDataSet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalBookImpl.SHEETDATASET$4, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalBookImpl.ID$6);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTExternalBookImpl.ID$6);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTExternalBookImpl.ID$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTExternalBookImpl.ID$6);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTExternalBookImpl.ID$6);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTExternalBookImpl.ID$6);
            }
            target.set(id);
        }
    }
    
    static {
        SHEETNAMES$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetNames");
        DEFINEDNAMES$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "definedNames");
        SHEETDATASET$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetDataSet");
        ID$6 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
