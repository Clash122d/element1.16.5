// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTItem;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTItems;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTItemsImpl extends XmlComplexContentImpl implements CTItems
{
    private static final long serialVersionUID = 1L;
    private static final QName ITEM$0;
    private static final QName COUNT$2;
    
    public CTItemsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTItem> getItemList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ItemList extends AbstractList<CTItem>
            {
                @Override
                public CTItem get(final int i) {
                    return CTItemsImpl.this.getItemArray(i);
                }
                
                @Override
                public CTItem set(final int i, final CTItem o) {
                    final CTItem old = CTItemsImpl.this.getItemArray(i);
                    CTItemsImpl.this.setItemArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTItem o) {
                    CTItemsImpl.this.insertNewItem(i).set(o);
                }
                
                @Override
                public CTItem remove(final int i) {
                    final CTItem old = CTItemsImpl.this.getItemArray(i);
                    CTItemsImpl.this.removeItem(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTItemsImpl.this.sizeOfItemArray();
                }
            }
            return new ItemList();
        }
    }
    
    @Override
    public CTItem[] getItemArray() {
        return this.getXmlObjectArray(CTItemsImpl.ITEM$0, new CTItem[0]);
    }
    
    @Override
    public CTItem getItemArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTItem target = null;
            target = (CTItem)this.get_store().find_element_user(CTItemsImpl.ITEM$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfItemArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTItemsImpl.ITEM$0);
        }
    }
    
    @Override
    public void setItemArray(final CTItem[] itemArray) {
        this.check_orphaned();
        this.arraySetterHelper(itemArray, CTItemsImpl.ITEM$0);
    }
    
    @Override
    public void setItemArray(final int i, final CTItem item) {
        this.generatedSetterHelperImpl(item, CTItemsImpl.ITEM$0, i, (short)2);
    }
    
    @Override
    public CTItem insertNewItem(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTItem target = null;
            target = (CTItem)this.get_store().insert_element_user(CTItemsImpl.ITEM$0, i);
            return target;
        }
    }
    
    @Override
    public CTItem addNewItem() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTItem target = null;
            target = (CTItem)this.get_store().add_element_user(CTItemsImpl.ITEM$0);
            return target;
        }
    }
    
    @Override
    public void removeItem(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTItemsImpl.ITEM$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTItemsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTItemsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTItemsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTItemsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTItemsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTItemsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTItemsImpl.COUNT$2);
        }
    }
    
    static {
        ITEM$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "item");
        COUNT$2 = new QName("", "count");
    }
}
