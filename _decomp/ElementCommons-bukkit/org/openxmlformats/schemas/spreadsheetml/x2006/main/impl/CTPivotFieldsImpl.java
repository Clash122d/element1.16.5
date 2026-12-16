// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotField;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotFields;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotFieldsImpl extends XmlComplexContentImpl implements CTPivotFields
{
    private static final long serialVersionUID = 1L;
    private static final QName PIVOTFIELD$0;
    private static final QName COUNT$2;
    
    public CTPivotFieldsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTPivotField> getPivotFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PivotFieldList extends AbstractList<CTPivotField>
            {
                @Override
                public CTPivotField get(final int i) {
                    return CTPivotFieldsImpl.this.getPivotFieldArray(i);
                }
                
                @Override
                public CTPivotField set(final int i, final CTPivotField o) {
                    final CTPivotField old = CTPivotFieldsImpl.this.getPivotFieldArray(i);
                    CTPivotFieldsImpl.this.setPivotFieldArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPivotField o) {
                    CTPivotFieldsImpl.this.insertNewPivotField(i).set(o);
                }
                
                @Override
                public CTPivotField remove(final int i) {
                    final CTPivotField old = CTPivotFieldsImpl.this.getPivotFieldArray(i);
                    CTPivotFieldsImpl.this.removePivotField(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTPivotFieldsImpl.this.sizeOfPivotFieldArray();
                }
            }
            return new PivotFieldList();
        }
    }
    
    @Override
    public CTPivotField[] getPivotFieldArray() {
        return this.getXmlObjectArray(CTPivotFieldsImpl.PIVOTFIELD$0, new CTPivotField[0]);
    }
    
    @Override
    public CTPivotField getPivotFieldArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotField target = null;
            target = (CTPivotField)this.get_store().find_element_user(CTPivotFieldsImpl.PIVOTFIELD$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPivotFieldArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPivotFieldsImpl.PIVOTFIELD$0);
        }
    }
    
    @Override
    public void setPivotFieldArray(final CTPivotField[] pivotFieldArray) {
        this.check_orphaned();
        this.arraySetterHelper(pivotFieldArray, CTPivotFieldsImpl.PIVOTFIELD$0);
    }
    
    @Override
    public void setPivotFieldArray(final int i, final CTPivotField pivotField) {
        this.generatedSetterHelperImpl(pivotField, CTPivotFieldsImpl.PIVOTFIELD$0, i, (short)2);
    }
    
    @Override
    public CTPivotField insertNewPivotField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotField target = null;
            target = (CTPivotField)this.get_store().insert_element_user(CTPivotFieldsImpl.PIVOTFIELD$0, i);
            return target;
        }
    }
    
    @Override
    public CTPivotField addNewPivotField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPivotField target = null;
            target = (CTPivotField)this.get_store().add_element_user(CTPivotFieldsImpl.PIVOTFIELD$0);
            return target;
        }
    }
    
    @Override
    public void removePivotField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPivotFieldsImpl.PIVOTFIELD$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotFieldsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPivotFieldsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotFieldsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotFieldsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotFieldsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotFieldsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPivotFieldsImpl.COUNT$2);
        }
    }
    
    static {
        PIVOTFIELD$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "pivotField");
        COUNT$2 = new QName("", "count");
    }
}
