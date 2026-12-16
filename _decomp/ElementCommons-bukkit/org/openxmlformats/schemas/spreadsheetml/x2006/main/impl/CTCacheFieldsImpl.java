// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCacheField;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCacheFields;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCacheFieldsImpl extends XmlComplexContentImpl implements CTCacheFields
{
    private static final long serialVersionUID = 1L;
    private static final QName CACHEFIELD$0;
    private static final QName COUNT$2;
    
    public CTCacheFieldsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCacheField> getCacheFieldList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CacheFieldList extends AbstractList<CTCacheField>
            {
                @Override
                public CTCacheField get(final int i) {
                    return CTCacheFieldsImpl.this.getCacheFieldArray(i);
                }
                
                @Override
                public CTCacheField set(final int i, final CTCacheField o) {
                    final CTCacheField old = CTCacheFieldsImpl.this.getCacheFieldArray(i);
                    CTCacheFieldsImpl.this.setCacheFieldArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCacheField o) {
                    CTCacheFieldsImpl.this.insertNewCacheField(i).set(o);
                }
                
                @Override
                public CTCacheField remove(final int i) {
                    final CTCacheField old = CTCacheFieldsImpl.this.getCacheFieldArray(i);
                    CTCacheFieldsImpl.this.removeCacheField(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCacheFieldsImpl.this.sizeOfCacheFieldArray();
                }
            }
            return new CacheFieldList();
        }
    }
    
    @Override
    public CTCacheField[] getCacheFieldArray() {
        return this.getXmlObjectArray(CTCacheFieldsImpl.CACHEFIELD$0, new CTCacheField[0]);
    }
    
    @Override
    public CTCacheField getCacheFieldArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheField target = null;
            target = (CTCacheField)this.get_store().find_element_user(CTCacheFieldsImpl.CACHEFIELD$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCacheFieldArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCacheFieldsImpl.CACHEFIELD$0);
        }
    }
    
    @Override
    public void setCacheFieldArray(final CTCacheField[] cacheFieldArray) {
        this.check_orphaned();
        this.arraySetterHelper(cacheFieldArray, CTCacheFieldsImpl.CACHEFIELD$0);
    }
    
    @Override
    public void setCacheFieldArray(final int i, final CTCacheField cacheField) {
        this.generatedSetterHelperImpl(cacheField, CTCacheFieldsImpl.CACHEFIELD$0, i, (short)2);
    }
    
    @Override
    public CTCacheField insertNewCacheField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheField target = null;
            target = (CTCacheField)this.get_store().insert_element_user(CTCacheFieldsImpl.CACHEFIELD$0, i);
            return target;
        }
    }
    
    @Override
    public CTCacheField addNewCacheField() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCacheField target = null;
            target = (CTCacheField)this.get_store().add_element_user(CTCacheFieldsImpl.CACHEFIELD$0);
            return target;
        }
    }
    
    @Override
    public void removeCacheField(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCacheFieldsImpl.CACHEFIELD$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheFieldsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCacheFieldsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCacheFieldsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCacheFieldsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCacheFieldsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCacheFieldsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCacheFieldsImpl.COUNT$2);
        }
    }
    
    static {
        CACHEFIELD$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "cacheField");
        COUNT$2 = new QName("", "count");
    }
}
