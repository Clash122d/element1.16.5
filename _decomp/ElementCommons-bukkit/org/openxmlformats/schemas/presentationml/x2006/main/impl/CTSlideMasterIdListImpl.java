// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMasterIdListEntry;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideMasterIdList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideMasterIdListImpl extends XmlComplexContentImpl implements CTSlideMasterIdList
{
    private static final long serialVersionUID = 1L;
    private static final QName SLDMASTERID$0;
    
    public CTSlideMasterIdListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTSlideMasterIdListEntry> getSldMasterIdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SldMasterIdList extends AbstractList<CTSlideMasterIdListEntry>
            {
                @Override
                public CTSlideMasterIdListEntry get(final int i) {
                    return CTSlideMasterIdListImpl.this.getSldMasterIdArray(i);
                }
                
                @Override
                public CTSlideMasterIdListEntry set(final int i, final CTSlideMasterIdListEntry o) {
                    final CTSlideMasterIdListEntry old = CTSlideMasterIdListImpl.this.getSldMasterIdArray(i);
                    CTSlideMasterIdListImpl.this.setSldMasterIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSlideMasterIdListEntry o) {
                    CTSlideMasterIdListImpl.this.insertNewSldMasterId(i).set(o);
                }
                
                @Override
                public CTSlideMasterIdListEntry remove(final int i) {
                    final CTSlideMasterIdListEntry old = CTSlideMasterIdListImpl.this.getSldMasterIdArray(i);
                    CTSlideMasterIdListImpl.this.removeSldMasterId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSlideMasterIdListImpl.this.sizeOfSldMasterIdArray();
                }
            }
            return new SldMasterIdList();
        }
    }
    
    @Override
    public CTSlideMasterIdListEntry[] getSldMasterIdArray() {
        return this.getXmlObjectArray(CTSlideMasterIdListImpl.SLDMASTERID$0, new CTSlideMasterIdListEntry[0]);
    }
    
    @Override
    public CTSlideMasterIdListEntry getSldMasterIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMasterIdListEntry target = null;
            target = (CTSlideMasterIdListEntry)this.get_store().find_element_user(CTSlideMasterIdListImpl.SLDMASTERID$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSldMasterIdArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideMasterIdListImpl.SLDMASTERID$0);
        }
    }
    
    @Override
    public void setSldMasterIdArray(final CTSlideMasterIdListEntry[] sldMasterIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(sldMasterIdArray, CTSlideMasterIdListImpl.SLDMASTERID$0);
    }
    
    @Override
    public void setSldMasterIdArray(final int i, final CTSlideMasterIdListEntry sldMasterId) {
        this.generatedSetterHelperImpl(sldMasterId, CTSlideMasterIdListImpl.SLDMASTERID$0, i, (short)2);
    }
    
    @Override
    public CTSlideMasterIdListEntry insertNewSldMasterId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMasterIdListEntry target = null;
            target = (CTSlideMasterIdListEntry)this.get_store().insert_element_user(CTSlideMasterIdListImpl.SLDMASTERID$0, i);
            return target;
        }
    }
    
    @Override
    public CTSlideMasterIdListEntry addNewSldMasterId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideMasterIdListEntry target = null;
            target = (CTSlideMasterIdListEntry)this.get_store().add_element_user(CTSlideMasterIdListImpl.SLDMASTERID$0);
            return target;
        }
    }
    
    @Override
    public void removeSldMasterId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideMasterIdListImpl.SLDMASTERID$0, i);
        }
    }
    
    static {
        SLDMASTERID$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldMasterId");
    }
}
