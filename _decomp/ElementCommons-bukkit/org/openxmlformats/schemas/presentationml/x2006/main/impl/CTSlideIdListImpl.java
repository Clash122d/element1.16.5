// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdListEntry;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSlideIdListImpl extends XmlComplexContentImpl implements CTSlideIdList
{
    private static final long serialVersionUID = 1L;
    private static final QName SLDID$0;
    
    public CTSlideIdListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTSlideIdListEntry> getSldIdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SldIdList extends AbstractList<CTSlideIdListEntry>
            {
                @Override
                public CTSlideIdListEntry get(final int i) {
                    return CTSlideIdListImpl.this.getSldIdArray(i);
                }
                
                @Override
                public CTSlideIdListEntry set(final int i, final CTSlideIdListEntry o) {
                    final CTSlideIdListEntry old = CTSlideIdListImpl.this.getSldIdArray(i);
                    CTSlideIdListImpl.this.setSldIdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSlideIdListEntry o) {
                    CTSlideIdListImpl.this.insertNewSldId(i).set(o);
                }
                
                @Override
                public CTSlideIdListEntry remove(final int i) {
                    final CTSlideIdListEntry old = CTSlideIdListImpl.this.getSldIdArray(i);
                    CTSlideIdListImpl.this.removeSldId(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSlideIdListImpl.this.sizeOfSldIdArray();
                }
            }
            return new SldIdList();
        }
    }
    
    @Override
    public CTSlideIdListEntry[] getSldIdArray() {
        return this.getXmlObjectArray(CTSlideIdListImpl.SLDID$0, new CTSlideIdListEntry[0]);
    }
    
    @Override
    public CTSlideIdListEntry getSldIdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideIdListEntry target = null;
            target = (CTSlideIdListEntry)this.get_store().find_element_user(CTSlideIdListImpl.SLDID$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSldIdArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSlideIdListImpl.SLDID$0);
        }
    }
    
    @Override
    public void setSldIdArray(final CTSlideIdListEntry[] sldIdArray) {
        this.check_orphaned();
        this.arraySetterHelper(sldIdArray, CTSlideIdListImpl.SLDID$0);
    }
    
    @Override
    public void setSldIdArray(final int i, final CTSlideIdListEntry sldId) {
        this.generatedSetterHelperImpl(sldId, CTSlideIdListImpl.SLDID$0, i, (short)2);
    }
    
    @Override
    public CTSlideIdListEntry insertNewSldId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideIdListEntry target = null;
            target = (CTSlideIdListEntry)this.get_store().insert_element_user(CTSlideIdListImpl.SLDID$0, i);
            return target;
        }
    }
    
    @Override
    public CTSlideIdListEntry addNewSldId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSlideIdListEntry target = null;
            target = (CTSlideIdListEntry)this.get_store().add_element_user(CTSlideIdListImpl.SLDID$0);
            return target;
        }
    }
    
    @Override
    public void removeSldId(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSlideIdListImpl.SLDID$0, i);
        }
    }
    
    static {
        SLDID$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldId");
    }
}
