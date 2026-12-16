// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataField;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDataFields;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDataFieldsImpl extends XmlComplexContentImpl implements CTDataFields
{
    private static final long serialVersionUID = 1L;
    private static final QName DATAFIELD$0;
    private static final QName COUNT$2;
    
    public CTDataFieldsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTDataField> getDataFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DataFieldList extends AbstractList<CTDataField>
            {
                @Override
                public CTDataField get(final int i) {
                    return CTDataFieldsImpl.this.getDataFieldArray(i);
                }
                
                @Override
                public CTDataField set(final int i, final CTDataField o) {
                    final CTDataField old = CTDataFieldsImpl.this.getDataFieldArray(i);
                    CTDataFieldsImpl.this.setDataFieldArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDataField o) {
                    CTDataFieldsImpl.this.insertNewDataField(i).set(o);
                }
                
                @Override
                public CTDataField remove(final int i) {
                    final CTDataField old = CTDataFieldsImpl.this.getDataFieldArray(i);
                    CTDataFieldsImpl.this.removeDataField(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDataFieldsImpl.this.sizeOfDataFieldArray();
                }
            }
            return new DataFieldList();
        }
    }
    
    @Override
    public CTDataField[] getDataFieldArray() {
        return this.getXmlObjectArray(CTDataFieldsImpl.DATAFIELD$0, new CTDataField[0]);
    }
    
    @Override
    public CTDataField getDataFieldArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataField target = null;
            target = (CTDataField)this.get_store().find_element_user(CTDataFieldsImpl.DATAFIELD$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDataFieldArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDataFieldsImpl.DATAFIELD$0);
        }
    }
    
    @Override
    public void setDataFieldArray(final CTDataField[] dataFieldArray) {
        this.check_orphaned();
        this.arraySetterHelper(dataFieldArray, CTDataFieldsImpl.DATAFIELD$0);
    }
    
    @Override
    public void setDataFieldArray(final int i, final CTDataField dataField) {
        this.generatedSetterHelperImpl(dataField, CTDataFieldsImpl.DATAFIELD$0, i, (short)2);
    }
    
    @Override
    public CTDataField insertNewDataField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataField target = null;
            target = (CTDataField)this.get_store().insert_element_user(CTDataFieldsImpl.DATAFIELD$0, i);
            return target;
        }
    }
    
    @Override
    public CTDataField addNewDataField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDataField target = null;
            target = (CTDataField)this.get_store().add_element_user(CTDataFieldsImpl.DATAFIELD$0);
            return target;
        }
    }
    
    @Override
    public void removeDataField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDataFieldsImpl.DATAFIELD$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataFieldsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDataFieldsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDataFieldsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDataFieldsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDataFieldsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDataFieldsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDataFieldsImpl.COUNT$2);
        }
    }
    
    static {
        DATAFIELD$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dataField");
        COUNT$2 = new QName("", "count");
    }
}
