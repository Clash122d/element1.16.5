// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRecord;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotCacheRecords;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotCacheRecordsImpl extends XmlComplexContentImpl implements CTPivotCacheRecords
{
    private static final long serialVersionUID = 1L;
    private static final QName R$0;
    private static final QName EXTLST$2;
    private static final QName COUNT$4;
    
    public CTPivotCacheRecordsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTRecord> getRList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RList extends AbstractList<CTRecord>
            {
                @Override
                public CTRecord get(final int i) {
                    return CTPivotCacheRecordsImpl.this.getRArray(i);
                }
                
                @Override
                public CTRecord set(final int i, final CTRecord o) {
                    final CTRecord old = CTPivotCacheRecordsImpl.this.getRArray(i);
                    CTPivotCacheRecordsImpl.this.setRArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRecord o) {
                    CTPivotCacheRecordsImpl.this.insertNewR(i).set((XmlObject)o);
                }
                
                @Override
                public CTRecord remove(final int i) {
                    final CTRecord old = CTPivotCacheRecordsImpl.this.getRArray(i);
                    CTPivotCacheRecordsImpl.this.removeR(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPivotCacheRecordsImpl.this.sizeOfRArray();
                }
            }
            return new RList();
        }
    }
    
    @Override
    public CTRecord[] getRArray() {
        return this.getXmlObjectArray(CTPivotCacheRecordsImpl.R$0, new CTRecord[0]);
    }
    
    @Override
    public CTRecord getRArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRecord target = null;
            target = (CTRecord)this.get_store().find_element_user(CTPivotCacheRecordsImpl.R$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotCacheRecordsImpl.R$0);
        }
    }
    
    @Override
    public void setRArray(final CTRecord[] rArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])rArray, CTPivotCacheRecordsImpl.R$0);
    }
    
    @Override
    public void setRArray(final int i, final CTRecord r) {
        this.generatedSetterHelperImpl((XmlObject)r, CTPivotCacheRecordsImpl.R$0, i, (short)2);
    }
    
    @Override
    public CTRecord insertNewR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRecord target = null;
            target = (CTRecord)this.get_store().insert_element_user(CTPivotCacheRecordsImpl.R$0, i);
            return target;
        }
    }
    
    @Override
    public CTRecord addNewR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRecord target = null;
            target = (CTRecord)this.get_store().add_element_user(CTPivotCacheRecordsImpl.R$0);
            return target;
        }
    }
    
    @Override
    public void removeR(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheRecordsImpl.R$0, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTPivotCacheRecordsImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTPivotCacheRecordsImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTPivotCacheRecordsImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTPivotCacheRecordsImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotCacheRecordsImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheRecordsImpl.COUNT$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheRecordsImpl.COUNT$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotCacheRecordsImpl.COUNT$4) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheRecordsImpl.COUNT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheRecordsImpl.COUNT$4);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheRecordsImpl.COUNT$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotCacheRecordsImpl.COUNT$4);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotCacheRecordsImpl.COUNT$4);
        }
    }
    
    static {
        R$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "r");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        COUNT$4 = new QName("", "count");
    }
}
