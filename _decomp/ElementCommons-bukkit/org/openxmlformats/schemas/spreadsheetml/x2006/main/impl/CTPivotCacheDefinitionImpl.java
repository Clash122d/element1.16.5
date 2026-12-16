// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedByte;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlDateTime;
import java.util.Calendar;
import org.apache.xmlbeans.XmlDouble;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMeasureDimensionMaps;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMeasureGroups;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDimensions;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalculatedMembers;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalculatedItems;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTupleCache;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPCDKPIs;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCacheHierarchies;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCacheFields;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCacheSource;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotCacheDefinition;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotCacheDefinitionImpl extends XmlComplexContentImpl implements CTPivotCacheDefinition
{
    private static final long serialVersionUID = 1L;
    private static final QName CACHESOURCE$0;
    private static final QName CACHEFIELDS$2;
    private static final QName CACHEHIERARCHIES$4;
    private static final QName KPIS$6;
    private static final QName TUPLECACHE$8;
    private static final QName CALCULATEDITEMS$10;
    private static final QName CALCULATEDMEMBERS$12;
    private static final QName DIMENSIONS$14;
    private static final QName MEASUREGROUPS$16;
    private static final QName MAPS$18;
    private static final QName EXTLST$20;
    private static final QName ID$22;
    private static final QName INVALID$24;
    private static final QName SAVEDATA$26;
    private static final QName REFRESHONLOAD$28;
    private static final QName OPTIMIZEMEMORY$30;
    private static final QName ENABLEREFRESH$32;
    private static final QName REFRESHEDBY$34;
    private static final QName REFRESHEDDATE$36;
    private static final QName REFRESHEDDATEISO$38;
    private static final QName BACKGROUNDQUERY$40;
    private static final QName MISSINGITEMSLIMIT$42;
    private static final QName CREATEDVERSION$44;
    private static final QName REFRESHEDVERSION$46;
    private static final QName MINREFRESHABLEVERSION$48;
    private static final QName RECORDCOUNT$50;
    private static final QName UPGRADEONREFRESH$52;
    private static final QName TUPLECACHE2$54;
    private static final QName SUPPORTSUBQUERY$56;
    private static final QName SUPPORTADVANCEDDRILL$58;
    
    public CTPivotCacheDefinitionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTCacheSource getCacheSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheSource target = null;
            target = (CTCacheSource)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.CACHESOURCE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCacheSource(final CTCacheSource cacheSource) {
        this.generatedSetterHelperImpl(cacheSource, CTPivotCacheDefinitionImpl.CACHESOURCE$0, 0, (short)1);
    }
    
    @Override
    public CTCacheSource addNewCacheSource() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheSource target = null;
            target = (CTCacheSource)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.CACHESOURCE$0);
            return target;
        }
    }
    
    @Override
    public CTCacheFields getCacheFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheFields target = null;
            target = (CTCacheFields)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.CACHEFIELDS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCacheFields(final CTCacheFields cacheFields) {
        this.generatedSetterHelperImpl(cacheFields, CTPivotCacheDefinitionImpl.CACHEFIELDS$2, 0, (short)1);
    }
    
    @Override
    public CTCacheFields addNewCacheFields() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheFields target = null;
            target = (CTCacheFields)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.CACHEFIELDS$2);
            return target;
        }
    }
    
    @Override
    public CTCacheHierarchies getCacheHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheHierarchies target = null;
            target = (CTCacheHierarchies)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.CACHEHIERARCHIES$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCacheHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.CACHEHIERARCHIES$4) != 0;
        }
    }
    
    @Override
    public void setCacheHierarchies(final CTCacheHierarchies cacheHierarchies) {
        this.generatedSetterHelperImpl((XmlObject)cacheHierarchies, CTPivotCacheDefinitionImpl.CACHEHIERARCHIES$4, 0, (short)1);
    }
    
    @Override
    public CTCacheHierarchies addNewCacheHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheHierarchies target = null;
            target = (CTCacheHierarchies)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.CACHEHIERARCHIES$4);
            return target;
        }
    }
    
    @Override
    public void unsetCacheHierarchies() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.CACHEHIERARCHIES$4, 0);
        }
    }
    
    @Override
    public CTPCDKPIs getKpis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPCDKPIs target = null;
            target = (CTPCDKPIs)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.KPIS$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetKpis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.KPIS$6) != 0;
        }
    }
    
    @Override
    public void setKpis(final CTPCDKPIs kpis) {
        this.generatedSetterHelperImpl((XmlObject)kpis, CTPivotCacheDefinitionImpl.KPIS$6, 0, (short)1);
    }
    
    @Override
    public CTPCDKPIs addNewKpis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPCDKPIs target = null;
            target = (CTPCDKPIs)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.KPIS$6);
            return target;
        }
    }
    
    @Override
    public void unsetKpis() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.KPIS$6, 0);
        }
    }
    
    @Override
    public CTTupleCache getTupleCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTupleCache target = null;
            target = (CTTupleCache)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.TUPLECACHE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTupleCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.TUPLECACHE$8) != 0;
        }
    }
    
    @Override
    public void setTupleCache(final CTTupleCache tupleCache) {
        this.generatedSetterHelperImpl((XmlObject)tupleCache, CTPivotCacheDefinitionImpl.TUPLECACHE$8, 0, (short)1);
    }
    
    @Override
    public CTTupleCache addNewTupleCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTupleCache target = null;
            target = (CTTupleCache)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.TUPLECACHE$8);
            return target;
        }
    }
    
    @Override
    public void unsetTupleCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.TUPLECACHE$8, 0);
        }
    }
    
    @Override
    public CTCalculatedItems getCalculatedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalculatedItems target = null;
            target = (CTCalculatedItems)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.CALCULATEDITEMS$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalculatedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.CALCULATEDITEMS$10) != 0;
        }
    }
    
    @Override
    public void setCalculatedItems(final CTCalculatedItems calculatedItems) {
        this.generatedSetterHelperImpl((XmlObject)calculatedItems, CTPivotCacheDefinitionImpl.CALCULATEDITEMS$10, 0, (short)1);
    }
    
    @Override
    public CTCalculatedItems addNewCalculatedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalculatedItems target = null;
            target = (CTCalculatedItems)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.CALCULATEDITEMS$10);
            return target;
        }
    }
    
    @Override
    public void unsetCalculatedItems() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.CALCULATEDITEMS$10, 0);
        }
    }
    
    @Override
    public CTCalculatedMembers getCalculatedMembers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalculatedMembers target = null;
            target = (CTCalculatedMembers)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.CALCULATEDMEMBERS$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCalculatedMembers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.CALCULATEDMEMBERS$12) != 0;
        }
    }
    
    @Override
    public void setCalculatedMembers(final CTCalculatedMembers calculatedMembers) {
        this.generatedSetterHelperImpl((XmlObject)calculatedMembers, CTPivotCacheDefinitionImpl.CALCULATEDMEMBERS$12, 0, (short)1);
    }
    
    @Override
    public CTCalculatedMembers addNewCalculatedMembers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalculatedMembers target = null;
            target = (CTCalculatedMembers)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.CALCULATEDMEMBERS$12);
            return target;
        }
    }
    
    @Override
    public void unsetCalculatedMembers() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.CALCULATEDMEMBERS$12, 0);
        }
    }
    
    @Override
    public CTDimensions getDimensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDimensions target = null;
            target = (CTDimensions)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.DIMENSIONS$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDimensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.DIMENSIONS$14) != 0;
        }
    }
    
    @Override
    public void setDimensions(final CTDimensions dimensions) {
        this.generatedSetterHelperImpl((XmlObject)dimensions, CTPivotCacheDefinitionImpl.DIMENSIONS$14, 0, (short)1);
    }
    
    @Override
    public CTDimensions addNewDimensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDimensions target = null;
            target = (CTDimensions)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.DIMENSIONS$14);
            return target;
        }
    }
    
    @Override
    public void unsetDimensions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.DIMENSIONS$14, 0);
        }
    }
    
    @Override
    public CTMeasureGroups getMeasureGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMeasureGroups target = null;
            target = (CTMeasureGroups)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.MEASUREGROUPS$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMeasureGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.MEASUREGROUPS$16) != 0;
        }
    }
    
    @Override
    public void setMeasureGroups(final CTMeasureGroups measureGroups) {
        this.generatedSetterHelperImpl((XmlObject)measureGroups, CTPivotCacheDefinitionImpl.MEASUREGROUPS$16, 0, (short)1);
    }
    
    @Override
    public CTMeasureGroups addNewMeasureGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMeasureGroups target = null;
            target = (CTMeasureGroups)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.MEASUREGROUPS$16);
            return target;
        }
    }
    
    @Override
    public void unsetMeasureGroups() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.MEASUREGROUPS$16, 0);
        }
    }
    
    @Override
    public CTMeasureDimensionMaps getMaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMeasureDimensionMaps target = null;
            target = (CTMeasureDimensionMaps)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.MAPS$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.MAPS$18) != 0;
        }
    }
    
    @Override
    public void setMaps(final CTMeasureDimensionMaps maps) {
        this.generatedSetterHelperImpl((XmlObject)maps, CTPivotCacheDefinitionImpl.MAPS$18, 0, (short)1);
    }
    
    @Override
    public CTMeasureDimensionMaps addNewMaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMeasureDimensionMaps target = null;
            target = (CTMeasureDimensionMaps)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.MAPS$18);
            return target;
        }
    }
    
    @Override
    public void unsetMaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.MAPS$18, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPivotCacheDefinitionImpl.EXTLST$20, 0);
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
            return this.get_store().count_elements(CTPivotCacheDefinitionImpl.EXTLST$20) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTPivotCacheDefinitionImpl.EXTLST$20, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPivotCacheDefinitionImpl.EXTLST$20);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheDefinitionImpl.EXTLST$20, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ID$22);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ID$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ID$22) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ID$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.ID$22);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ID$22);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.ID$22);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.ID$22);
        }
    }
    
    @Override
    public boolean getInvalid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.INVALID$24);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.INVALID$24);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetInvalid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.INVALID$24);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.INVALID$24);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInvalid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.INVALID$24) != null;
        }
    }
    
    @Override
    public void setInvalid(final boolean invalid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.INVALID$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.INVALID$24);
            }
            target.setBooleanValue(invalid);
        }
    }
    
    @Override
    public void xsetInvalid(final XmlBoolean invalid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.INVALID$24);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.INVALID$24);
            }
            target.set(invalid);
        }
    }
    
    @Override
    public void unsetInvalid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.INVALID$24);
        }
    }
    
    @Override
    public boolean getSaveData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSaveData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSaveData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SAVEDATA$26) != null;
        }
    }
    
    @Override
    public void setSaveData(final boolean saveData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            }
            target.setBooleanValue(saveData);
        }
    }
    
    @Override
    public void xsetSaveData(final XmlBoolean saveData) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.SAVEDATA$26);
            }
            target.set(saveData);
        }
    }
    
    @Override
    public void unsetSaveData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.SAVEDATA$26);
        }
    }
    
    @Override
    public boolean getRefreshOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetRefreshOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRefreshOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28) != null;
        }
    }
    
    @Override
    public void setRefreshOnLoad(final boolean refreshOnLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            }
            target.setBooleanValue(refreshOnLoad);
        }
    }
    
    @Override
    public void xsetRefreshOnLoad(final XmlBoolean refreshOnLoad) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
            }
            target.set(refreshOnLoad);
        }
    }
    
    @Override
    public void unsetRefreshOnLoad() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.REFRESHONLOAD$28);
        }
    }
    
    @Override
    public boolean getOptimizeMemory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetOptimizeMemory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOptimizeMemory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30) != null;
        }
    }
    
    @Override
    public void setOptimizeMemory(final boolean optimizeMemory) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            }
            target.setBooleanValue(optimizeMemory);
        }
    }
    
    @Override
    public void xsetOptimizeMemory(final XmlBoolean optimizeMemory) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
            }
            target.set(optimizeMemory);
        }
    }
    
    @Override
    public void unsetOptimizeMemory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.OPTIMIZEMEMORY$30);
        }
    }
    
    @Override
    public boolean getEnableRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEnableRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEnableRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32) != null;
        }
    }
    
    @Override
    public void setEnableRefresh(final boolean enableRefresh) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            }
            target.setBooleanValue(enableRefresh);
        }
    }
    
    @Override
    public void xsetEnableRefresh(final XmlBoolean enableRefresh) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
            }
            target.set(enableRefresh);
        }
    }
    
    @Override
    public void unsetEnableRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.ENABLEREFRESH$32);
        }
    }
    
    @Override
    public String getRefreshedBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDBY$34);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetRefreshedBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDBY$34);
            return target;
        }
    }
    
    @Override
    public boolean isSetRefreshedBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDBY$34) != null;
        }
    }
    
    @Override
    public void setRefreshedBy(final String refreshedBy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDBY$34);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDBY$34);
            }
            target.setStringValue(refreshedBy);
        }
    }
    
    @Override
    public void xsetRefreshedBy(final STXstring refreshedBy) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDBY$34);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDBY$34);
            }
            target.set(refreshedBy);
        }
    }
    
    @Override
    public void unsetRefreshedBy() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.REFRESHEDBY$34);
        }
    }
    
    @Override
    public double getRefreshedDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36);
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetRefreshedDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36);
            return target;
        }
    }
    
    @Override
    public boolean isSetRefreshedDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36) != null;
        }
    }
    
    @Override
    public void setRefreshedDate(final double refreshedDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36);
            }
            target.setDoubleValue(refreshedDate);
        }
    }
    
    @Override
    public void xsetRefreshedDate(final XmlDouble refreshedDate) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36);
            }
            target.set(refreshedDate);
        }
    }
    
    @Override
    public void unsetRefreshedDate() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.REFRESHEDDATE$36);
        }
    }
    
    @Override
    public Calendar getRefreshedDateIso() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38);
            if (target == null) {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    @Override
    public XmlDateTime xgetRefreshedDateIso() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38);
            return target;
        }
    }
    
    @Override
    public boolean isSetRefreshedDateIso() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38) != null;
        }
    }
    
    @Override
    public void setRefreshedDateIso(final Calendar refreshedDateIso) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38);
            }
            target.setCalendarValue(refreshedDateIso);
        }
    }
    
    @Override
    public void xsetRefreshedDateIso(final XmlDateTime refreshedDateIso) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDateTime target = null;
            target = (XmlDateTime)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38);
            if (target == null) {
                target = (XmlDateTime)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38);
            }
            target.set(refreshedDateIso);
        }
    }
    
    @Override
    public void unsetRefreshedDateIso() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.REFRESHEDDATEISO$38);
        }
    }
    
    @Override
    public boolean getBackgroundQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetBackgroundQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBackgroundQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40) != null;
        }
    }
    
    @Override
    public void setBackgroundQuery(final boolean backgroundQuery) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            }
            target.setBooleanValue(backgroundQuery);
        }
    }
    
    @Override
    public void xsetBackgroundQuery(final XmlBoolean backgroundQuery) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
            }
            target.set(backgroundQuery);
        }
    }
    
    @Override
    public void unsetBackgroundQuery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.BACKGROUNDQUERY$40);
        }
    }
    
    @Override
    public long getMissingItemsLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetMissingItemsLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42);
            return target;
        }
    }
    
    @Override
    public boolean isSetMissingItemsLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42) != null;
        }
    }
    
    @Override
    public void setMissingItemsLimit(final long missingItemsLimit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42);
            }
            target.setLongValue(missingItemsLimit);
        }
    }
    
    @Override
    public void xsetMissingItemsLimit(final XmlUnsignedInt missingItemsLimit) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42);
            }
            target.set(missingItemsLimit);
        }
    }
    
    @Override
    public void unsetMissingItemsLimit() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.MISSINGITEMSLIMIT$42);
        }
    }
    
    @Override
    public short getCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.CREATEDVERSION$44) != null;
        }
    }
    
    @Override
    public void setCreatedVersion(final short createdVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            }
            target.setShortValue(createdVersion);
        }
    }
    
    @Override
    public void xsetCreatedVersion(final XmlUnsignedByte createdVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
            }
            target.set(createdVersion);
        }
    }
    
    @Override
    public void unsetCreatedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.CREATEDVERSION$44);
        }
    }
    
    @Override
    public short getRefreshedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetRefreshedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRefreshedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46) != null;
        }
    }
    
    @Override
    public void setRefreshedVersion(final short refreshedVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            }
            target.setShortValue(refreshedVersion);
        }
    }
    
    @Override
    public void xsetRefreshedVersion(final XmlUnsignedByte refreshedVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
            }
            target.set(refreshedVersion);
        }
    }
    
    @Override
    public void unsetRefreshedVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.REFRESHEDVERSION$46);
        }
    }
    
    @Override
    public short getMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            }
            if (target == null) {
                return 0;
            }
            return target.getShortValue();
        }
    }
    
    @Override
    public XmlUnsignedByte xgetMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48) != null;
        }
    }
    
    @Override
    public void setMinRefreshableVersion(final short minRefreshableVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            }
            target.setShortValue(minRefreshableVersion);
        }
    }
    
    @Override
    public void xsetMinRefreshableVersion(final XmlUnsignedByte minRefreshableVersion) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedByte target = null;
            target = (XmlUnsignedByte)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            if (target == null) {
                target = (XmlUnsignedByte)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
            }
            target.set(minRefreshableVersion);
        }
    }
    
    @Override
    public void unsetMinRefreshableVersion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.MINREFRESHABLEVERSION$48);
        }
    }
    
    @Override
    public long getRecordCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.RECORDCOUNT$50);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetRecordCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.RECORDCOUNT$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetRecordCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.RECORDCOUNT$50) != null;
        }
    }
    
    @Override
    public void setRecordCount(final long recordCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.RECORDCOUNT$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.RECORDCOUNT$50);
            }
            target.setLongValue(recordCount);
        }
    }
    
    @Override
    public void xsetRecordCount(final XmlUnsignedInt recordCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.RECORDCOUNT$50);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.RECORDCOUNT$50);
            }
            target.set(recordCount);
        }
    }
    
    @Override
    public void unsetRecordCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.RECORDCOUNT$50);
        }
    }
    
    @Override
    public boolean getUpgradeOnRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUpgradeOnRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUpgradeOnRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52) != null;
        }
    }
    
    @Override
    public void setUpgradeOnRefresh(final boolean upgradeOnRefresh) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            }
            target.setBooleanValue(upgradeOnRefresh);
        }
    }
    
    @Override
    public void xsetUpgradeOnRefresh(final XmlBoolean upgradeOnRefresh) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
            }
            target.set(upgradeOnRefresh);
        }
    }
    
    @Override
    public void unsetUpgradeOnRefresh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.UPGRADEONREFRESH$52);
        }
    }
    
    @Override
    public boolean getTupleCache2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetTupleCache2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTupleCache2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.TUPLECACHE2$54) != null;
        }
    }
    
    @Override
    public void setTupleCache2(final boolean tupleCache2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            }
            target.setBooleanValue(tupleCache2);
        }
    }
    
    @Override
    public void xsetTupleCache2(final XmlBoolean tupleCache2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
            }
            target.set(tupleCache2);
        }
    }
    
    @Override
    public void unsetTupleCache2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.TUPLECACHE2$54);
        }
    }
    
    @Override
    public boolean getSupportSubquery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSupportSubquery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSupportSubquery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56) != null;
        }
    }
    
    @Override
    public void setSupportSubquery(final boolean supportSubquery) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            }
            target.setBooleanValue(supportSubquery);
        }
    }
    
    @Override
    public void xsetSupportSubquery(final XmlBoolean supportSubquery) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
            }
            target.set(supportSubquery);
        }
    }
    
    @Override
    public void unsetSupportSubquery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.SUPPORTSUBQUERY$56);
        }
    }
    
    @Override
    public boolean getSupportAdvancedDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSupportAdvancedDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSupportAdvancedDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58) != null;
        }
    }
    
    @Override
    public void setSupportAdvancedDrill(final boolean supportAdvancedDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            }
            target.setBooleanValue(supportAdvancedDrill);
        }
    }
    
    @Override
    public void xsetSupportAdvancedDrill(final XmlBoolean supportAdvancedDrill) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
            }
            target.set(supportAdvancedDrill);
        }
    }
    
    @Override
    public void unsetSupportAdvancedDrill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheDefinitionImpl.SUPPORTADVANCEDDRILL$58);
        }
    }
    
    static {
        CACHESOURCE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cacheSource");
        CACHEFIELDS$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cacheFields");
        CACHEHIERARCHIES$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cacheHierarchies");
        KPIS$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "kpis");
        TUPLECACHE$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tupleCache");
        CALCULATEDITEMS$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "calculatedItems");
        CALCULATEDMEMBERS$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "calculatedMembers");
        DIMENSIONS$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dimensions");
        MEASUREGROUPS$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "measureGroups");
        MAPS$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "maps");
        EXTLST$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        ID$22 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
        INVALID$24 = new QName("", "invalid");
        SAVEDATA$26 = new QName("", "saveData");
        REFRESHONLOAD$28 = new QName("", "refreshOnLoad");
        OPTIMIZEMEMORY$30 = new QName("", "optimizeMemory");
        ENABLEREFRESH$32 = new QName("", "enableRefresh");
        REFRESHEDBY$34 = new QName("", "refreshedBy");
        REFRESHEDDATE$36 = new QName("", "refreshedDate");
        REFRESHEDDATEISO$38 = new QName("", "refreshedDateIso");
        BACKGROUNDQUERY$40 = new QName("", "backgroundQuery");
        MISSINGITEMSLIMIT$42 = new QName("", "missingItemsLimit");
        CREATEDVERSION$44 = new QName("", "createdVersion");
        REFRESHEDVERSION$46 = new QName("", "refreshedVersion");
        MINREFRESHABLEVERSION$48 = new QName("", "minRefreshableVersion");
        RECORDCOUNT$50 = new QName("", "recordCount");
        UPGRADEONREFRESH$52 = new QName("", "upgradeOnRefresh");
        TUPLECACHE2$54 = new QName("", "tupleCache");
        SUPPORTSUBQUERY$56 = new QName("", "supportSubquery");
        SUPPORTADVANCEDDRILL$58 = new QName("", "supportAdvancedDrill");
    }
}
