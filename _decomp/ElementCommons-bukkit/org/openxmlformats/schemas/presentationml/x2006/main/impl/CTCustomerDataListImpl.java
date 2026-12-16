// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTTagsData;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCustomerData;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCustomerDataList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCustomerDataListImpl extends XmlComplexContentImpl implements CTCustomerDataList
{
    private static final long serialVersionUID = 1L;
    private static final QName CUSTDATA$0;
    private static final QName TAGS$2;
    
    public CTCustomerDataListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCustomerData> getCustDataList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CustDataList extends AbstractList<CTCustomerData>
            {
                @Override
                public CTCustomerData get(final int i) {
                    return CTCustomerDataListImpl.this.getCustDataArray(i);
                }
                
                @Override
                public CTCustomerData set(final int i, final CTCustomerData o) {
                    final CTCustomerData old = CTCustomerDataListImpl.this.getCustDataArray(i);
                    CTCustomerDataListImpl.this.setCustDataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCustomerData o) {
                    CTCustomerDataListImpl.this.insertNewCustData(i).set((XmlObject)o);
                }
                
                @Override
                public CTCustomerData remove(final int i) {
                    final CTCustomerData old = CTCustomerDataListImpl.this.getCustDataArray(i);
                    CTCustomerDataListImpl.this.removeCustData(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCustomerDataListImpl.this.sizeOfCustDataArray();
                }
            }
            return new CustDataList();
        }
    }
    
    @Override
    public CTCustomerData[] getCustDataArray() {
        return this.getXmlObjectArray(CTCustomerDataListImpl.CUSTDATA$0, new CTCustomerData[0]);
    }
    
    @Override
    public CTCustomerData getCustDataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerData target = null;
            target = (CTCustomerData)this.get_store().find_element_user(CTCustomerDataListImpl.CUSTDATA$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCustDataArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCustomerDataListImpl.CUSTDATA$0);
        }
    }
    
    @Override
    public void setCustDataArray(final CTCustomerData[] custDataArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])custDataArray, CTCustomerDataListImpl.CUSTDATA$0);
    }
    
    @Override
    public void setCustDataArray(final int i, final CTCustomerData custData) {
        this.generatedSetterHelperImpl((XmlObject)custData, CTCustomerDataListImpl.CUSTDATA$0, i, (short)2);
    }
    
    @Override
    public CTCustomerData insertNewCustData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerData target = null;
            target = (CTCustomerData)this.get_store().insert_element_user(CTCustomerDataListImpl.CUSTDATA$0, i);
            return target;
        }
    }
    
    @Override
    public CTCustomerData addNewCustData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerData target = null;
            target = (CTCustomerData)this.get_store().add_element_user(CTCustomerDataListImpl.CUSTDATA$0);
            return target;
        }
    }
    
    @Override
    public void removeCustData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCustomerDataListImpl.CUSTDATA$0, i);
        }
    }
    
    @Override
    public CTTagsData getTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTagsData target = null;
            target = (CTTagsData)this.get_store().find_element_user(CTCustomerDataListImpl.TAGS$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCustomerDataListImpl.TAGS$2) != 0;
        }
    }
    
    @Override
    public void setTags(final CTTagsData tags) {
        this.generatedSetterHelperImpl(tags, CTCustomerDataListImpl.TAGS$2, 0, (short)1);
    }
    
    @Override
    public CTTagsData addNewTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTagsData target = null;
            target = (CTTagsData)this.get_store().add_element_user(CTCustomerDataListImpl.TAGS$2);
            return target;
        }
    }
    
    @Override
    public void unsetTags() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCustomerDataListImpl.TAGS$2, 0);
        }
    }
    
    static {
        CUSTDATA$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "custData");
        TAGS$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "tags");
    }
}
