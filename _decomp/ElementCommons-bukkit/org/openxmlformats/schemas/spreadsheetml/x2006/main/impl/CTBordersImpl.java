// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorder;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBorders;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBordersImpl extends XmlComplexContentImpl implements CTBorders
{
    private static final long serialVersionUID = 1L;
    private static final QName BORDER$0;
    private static final QName COUNT$2;
    
    public CTBordersImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTBorder> getBorderList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BorderList extends AbstractList<CTBorder>
            {
                @Override
                public CTBorder get(final int i) {
                    return CTBordersImpl.this.getBorderArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTBordersImpl.this.getBorderArray(i);
                    CTBordersImpl.this.setBorderArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTBordersImpl.this.insertNewBorder(i).set(o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTBordersImpl.this.getBorderArray(i);
                    CTBordersImpl.this.removeBorder(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBordersImpl.this.sizeOfBorderArray();
                }
            }
            return new BorderList();
        }
    }
    
    @Override
    public CTBorder[] getBorderArray() {
        return this.getXmlObjectArray(CTBordersImpl.BORDER$0, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTBordersImpl.BORDER$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBorderArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBordersImpl.BORDER$0);
        }
    }
    
    @Override
    public void setBorderArray(final CTBorder[] borderArray) {
        this.check_orphaned();
        this.arraySetterHelper(borderArray, CTBordersImpl.BORDER$0);
    }
    
    @Override
    public void setBorderArray(final int i, final CTBorder border) {
        this.generatedSetterHelperImpl(border, CTBordersImpl.BORDER$0, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorder(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTBordersImpl.BORDER$0, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTBordersImpl.BORDER$0);
            return target;
        }
    }
    
    @Override
    public void removeBorder(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBordersImpl.BORDER$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBordersImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBordersImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTBordersImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTBordersImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTBordersImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTBordersImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTBordersImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTBordersImpl.COUNT$2);
        }
    }
    
    static {
        BORDER$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "border");
        COUNT$2 = new QName("", "count");
    }
}
