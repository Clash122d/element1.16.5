// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STSourceType;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTConsolidation;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTWorksheetSource;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCacheSource;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCacheSourceImpl extends XmlComplexContentImpl implements CTCacheSource
{
    private static final long serialVersionUID = 1L;
    private static final QName WORKSHEETSOURCE$0;
    private static final QName CONSOLIDATION$2;
    private static final QName EXTLST$4;
    private static final QName TYPE$6;
    private static final QName CONNECTIONID$8;
    
    public CTCacheSourceImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTWorksheetSource getWorksheetSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorksheetSource target = null;
            target = (CTWorksheetSource)this.get_store().find_element_user(CTCacheSourceImpl.WORKSHEETSOURCE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWorksheetSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCacheSourceImpl.WORKSHEETSOURCE$0) != 0;
        }
    }
    
    @Override
    public void setWorksheetSource(final CTWorksheetSource worksheetSource) {
        this.generatedSetterHelperImpl(worksheetSource, CTCacheSourceImpl.WORKSHEETSOURCE$0, 0, (short)1);
    }
    
    @Override
    public CTWorksheetSource addNewWorksheetSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWorksheetSource target = null;
            target = (CTWorksheetSource)this.get_store().add_element_user(CTCacheSourceImpl.WORKSHEETSOURCE$0);
            return target;
        }
    }
    
    @Override
    public void unsetWorksheetSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheSourceImpl.WORKSHEETSOURCE$0, 0);
        }
    }
    
    @Override
    public CTConsolidation getConsolidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConsolidation target = null;
            target = (CTConsolidation)this.get_store().find_element_user(CTCacheSourceImpl.CONSOLIDATION$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetConsolidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCacheSourceImpl.CONSOLIDATION$2) != 0;
        }
    }
    
    @Override
    public void setConsolidation(final CTConsolidation consolidation) {
        this.generatedSetterHelperImpl((XmlObject)consolidation, CTCacheSourceImpl.CONSOLIDATION$2, 0, (short)1);
    }
    
    @Override
    public CTConsolidation addNewConsolidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConsolidation target = null;
            target = (CTConsolidation)this.get_store().add_element_user(CTCacheSourceImpl.CONSOLIDATION$2);
            return target;
        }
    }
    
    @Override
    public void unsetConsolidation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheSourceImpl.CONSOLIDATION$2, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCacheSourceImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTCacheSourceImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCacheSourceImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCacheSourceImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheSourceImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public STSourceType.Enum getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheSourceImpl.TYPE$6);
            if (target == null) {
                return null;
            }
            return (STSourceType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STSourceType xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSourceType target = null;
            target = (STSourceType)this.get_store().find_attribute_user(CTCacheSourceImpl.TYPE$6);
            return target;
        }
    }
    
    @Override
    public void setType(final STSourceType.Enum type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheSourceImpl.TYPE$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheSourceImpl.TYPE$6);
            }
            target.setEnumValue(type);
        }
    }
    
    @Override
    public void xsetType(final STSourceType type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STSourceType target = null;
            target = (STSourceType)this.get_store().find_attribute_user(CTCacheSourceImpl.TYPE$6);
            if (target == null) {
                target = (STSourceType)this.get_store().add_attribute_user(CTCacheSourceImpl.TYPE$6);
            }
            target.set(type);
        }
    }
    
    @Override
    public long getConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheSourceImpl.CONNECTIONID$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTCacheSourceImpl.CONNECTIONID$8);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheSourceImpl.CONNECTIONID$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTCacheSourceImpl.CONNECTIONID$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheSourceImpl.CONNECTIONID$8) != null;
        }
    }
    
    @Override
    public void setConnectionId(final long connectionId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheSourceImpl.CONNECTIONID$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheSourceImpl.CONNECTIONID$8);
            }
            target.setLongValue(connectionId);
        }
    }
    
    @Override
    public void xsetConnectionId(final XmlUnsignedInt connectionId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheSourceImpl.CONNECTIONID$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCacheSourceImpl.CONNECTIONID$8);
            }
            target.set(connectionId);
        }
    }
    
    @Override
    public void unsetConnectionId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheSourceImpl.CONNECTIONID$8);
        }
    }
    
    static {
        WORKSHEETSOURCE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "worksheetSource");
        CONSOLIDATION$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "consolidation");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        TYPE$6 = new QName("", "type");
        CONNECTIONID$8 = new QName("", "connectionId");
    }
}
