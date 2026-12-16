// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTField;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRowFields;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRowFieldsImpl extends XmlComplexContentImpl implements CTRowFields
{
    private static final long serialVersionUID = 1L;
    private static final QName FIELD$0;
    private static final QName COUNT$2;
    
    public CTRowFieldsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTField> getFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FieldList extends AbstractList<CTField>
            {
                @Override
                public CTField get(final int i) {
                    return CTRowFieldsImpl.this.getFieldArray(i);
                }
                
                @Override
                public CTField set(final int i, final CTField o) {
                    final CTField old = CTRowFieldsImpl.this.getFieldArray(i);
                    CTRowFieldsImpl.this.setFieldArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTField o) {
                    CTRowFieldsImpl.this.insertNewField(i).set(o);
                }
                
                @Override
                public CTField remove(final int i) {
                    final CTField old = CTRowFieldsImpl.this.getFieldArray(i);
                    CTRowFieldsImpl.this.removeField(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRowFieldsImpl.this.sizeOfFieldArray();
                }
            }
            return new FieldList();
        }
    }
    
    @Override
    public CTField[] getFieldArray() {
        return this.getXmlObjectArray(CTRowFieldsImpl.FIELD$0, new CTField[0]);
    }
    
    @Override
    public CTField getFieldArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTField target = null;
            target = (CTField)this.get_store().find_element_user(CTRowFieldsImpl.FIELD$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFieldArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRowFieldsImpl.FIELD$0);
        }
    }
    
    @Override
    public void setFieldArray(final CTField[] fieldArray) {
        this.check_orphaned();
        this.arraySetterHelper(fieldArray, CTRowFieldsImpl.FIELD$0);
    }
    
    @Override
    public void setFieldArray(final int i, final CTField field) {
        this.generatedSetterHelperImpl(field, CTRowFieldsImpl.FIELD$0, i, (short)2);
    }
    
    @Override
    public CTField insertNewField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTField target = null;
            target = (CTField)this.get_store().insert_element_user(CTRowFieldsImpl.FIELD$0, i);
            return target;
        }
    }
    
    @Override
    public CTField addNewField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTField target = null;
            target = (CTField)this.get_store().add_element_user(CTRowFieldsImpl.FIELD$0);
            return target;
        }
    }
    
    @Override
    public void removeField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRowFieldsImpl.FIELD$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowFieldsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRowFieldsImpl.COUNT$2);
            }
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTRowFieldsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTRowFieldsImpl.COUNT$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRowFieldsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRowFieldsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRowFieldsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTRowFieldsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTRowFieldsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRowFieldsImpl.COUNT$2);
        }
    }
    
    static {
        FIELD$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "field");
        COUNT$2 = new QName("", "count");
    }
}
