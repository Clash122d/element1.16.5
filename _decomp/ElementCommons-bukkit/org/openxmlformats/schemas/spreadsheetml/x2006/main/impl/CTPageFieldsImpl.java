// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageField;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPageFields;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPageFieldsImpl extends XmlComplexContentImpl implements CTPageFields
{
    private static final long serialVersionUID = 1L;
    private static final QName PAGEFIELD$0;
    private static final QName COUNT$2;
    
    public CTPageFieldsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTPageField> getPageFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PageFieldList extends AbstractList<CTPageField>
            {
                @Override
                public CTPageField get(final int i) {
                    return CTPageFieldsImpl.this.getPageFieldArray(i);
                }
                
                @Override
                public CTPageField set(final int i, final CTPageField o) {
                    final CTPageField old = CTPageFieldsImpl.this.getPageFieldArray(i);
                    CTPageFieldsImpl.this.setPageFieldArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPageField o) {
                    CTPageFieldsImpl.this.insertNewPageField(i).set(o);
                }
                
                @Override
                public CTPageField remove(final int i) {
                    final CTPageField old = CTPageFieldsImpl.this.getPageFieldArray(i);
                    CTPageFieldsImpl.this.removePageField(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPageFieldsImpl.this.sizeOfPageFieldArray();
                }
            }
            return new PageFieldList();
        }
    }
    
    @Override
    public CTPageField[] getPageFieldArray() {
        return this.getXmlObjectArray(CTPageFieldsImpl.PAGEFIELD$0, new CTPageField[0]);
    }
    
    @Override
    public CTPageField getPageFieldArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageField target = null;
            target = (CTPageField)this.get_store().find_element_user(CTPageFieldsImpl.PAGEFIELD$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPageFieldArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPageFieldsImpl.PAGEFIELD$0);
        }
    }
    
    @Override
    public void setPageFieldArray(final CTPageField[] pageFieldArray) {
        this.check_orphaned();
        this.arraySetterHelper(pageFieldArray, CTPageFieldsImpl.PAGEFIELD$0);
    }
    
    @Override
    public void setPageFieldArray(final int i, final CTPageField pageField) {
        this.generatedSetterHelperImpl(pageField, CTPageFieldsImpl.PAGEFIELD$0, i, (short)2);
    }
    
    @Override
    public CTPageField insertNewPageField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageField target = null;
            target = (CTPageField)this.get_store().insert_element_user(CTPageFieldsImpl.PAGEFIELD$0, i);
            return target;
        }
    }
    
    @Override
    public CTPageField addNewPageField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageField target = null;
            target = (CTPageField)this.get_store().add_element_user(CTPageFieldsImpl.PAGEFIELD$0);
            return target;
        }
    }
    
    @Override
    public void removePageField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPageFieldsImpl.PAGEFIELD$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageFieldsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPageFieldsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPageFieldsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPageFieldsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPageFieldsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPageFieldsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPageFieldsImpl.COUNT$2);
        }
    }
    
    static {
        PAGEFIELD$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pageField");
        COUNT$2 = new QName("", "count");
    }
}
