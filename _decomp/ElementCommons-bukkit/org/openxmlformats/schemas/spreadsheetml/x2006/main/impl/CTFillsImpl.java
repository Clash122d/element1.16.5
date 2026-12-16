// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFill;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFills;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFillsImpl extends XmlComplexContentImpl implements CTFills
{
    private static final long serialVersionUID = 1L;
    private static final QName FILL$0;
    private static final QName COUNT$2;
    
    public CTFillsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFill> getFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FillList extends AbstractList<CTFill>
            {
                @Override
                public CTFill get(final int i) {
                    return CTFillsImpl.this.getFillArray(i);
                }
                
                @Override
                public CTFill set(final int i, final CTFill o) {
                    final CTFill old = CTFillsImpl.this.getFillArray(i);
                    CTFillsImpl.this.setFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFill o) {
                    CTFillsImpl.this.insertNewFill(i).set(o);
                }
                
                @Override
                public CTFill remove(final int i) {
                    final CTFill old = CTFillsImpl.this.getFillArray(i);
                    CTFillsImpl.this.removeFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFillsImpl.this.sizeOfFillArray();
                }
            }
            return new FillList();
        }
    }
    
    @Override
    public CTFill[] getFillArray() {
        return this.getXmlObjectArray(CTFillsImpl.FILL$0, new CTFill[0]);
    }
    
    @Override
    public CTFill getFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().find_element_user(CTFillsImpl.FILL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFillsImpl.FILL$0);
        }
    }
    
    @Override
    public void setFillArray(final CTFill[] fillArray) {
        this.check_orphaned();
        this.arraySetterHelper(fillArray, CTFillsImpl.FILL$0);
    }
    
    @Override
    public void setFillArray(final int i, final CTFill fill) {
        this.generatedSetterHelperImpl(fill, CTFillsImpl.FILL$0, i, (short)2);
    }
    
    @Override
    public CTFill insertNewFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().insert_element_user(CTFillsImpl.FILL$0, i);
            return target;
        }
    }
    
    @Override
    public CTFill addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().add_element_user(CTFillsImpl.FILL$0);
            return target;
        }
    }
    
    @Override
    public void removeFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFillsImpl.FILL$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTFillsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTFillsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTFillsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTFillsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTFillsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTFillsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTFillsImpl.COUNT$2);
        }
    }
    
    static {
        FILL$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "fill");
        COUNT$2 = new QName("", "count");
    }
}
