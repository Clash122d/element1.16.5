// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXf;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCellStyleXfs;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCellStyleXfsImpl extends XmlComplexContentImpl implements CTCellStyleXfs
{
    private static final long serialVersionUID = 1L;
    private static final QName XF$0;
    private static final QName COUNT$2;
    
    public CTCellStyleXfsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTXf> getXfList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class XfList extends AbstractList<CTXf>
            {
                @Override
                public CTXf get(final int i) {
                    return CTCellStyleXfsImpl.this.getXfArray(i);
                }
                
                @Override
                public CTXf set(final int i, final CTXf o) {
                    final CTXf old = CTCellStyleXfsImpl.this.getXfArray(i);
                    CTCellStyleXfsImpl.this.setXfArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTXf o) {
                    CTCellStyleXfsImpl.this.insertNewXf(i).set(o);
                }
                
                @Override
                public CTXf remove(final int i) {
                    final CTXf old = CTCellStyleXfsImpl.this.getXfArray(i);
                    CTCellStyleXfsImpl.this.removeXf(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCellStyleXfsImpl.this.sizeOfXfArray();
                }
            }
            return new XfList();
        }
    }
    
    @Override
    public CTXf[] getXfArray() {
        return this.getXmlObjectArray(CTCellStyleXfsImpl.XF$0, new CTXf[0]);
    }
    
    @Override
    public CTXf getXfArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXf target = null;
            target = (CTXf)this.get_store().find_element_user(CTCellStyleXfsImpl.XF$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfXfArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCellStyleXfsImpl.XF$0);
        }
    }
    
    @Override
    public void setXfArray(final CTXf[] xfArray) {
        this.check_orphaned();
        this.arraySetterHelper(xfArray, CTCellStyleXfsImpl.XF$0);
    }
    
    @Override
    public void setXfArray(final int i, final CTXf xf) {
        this.generatedSetterHelperImpl(xf, CTCellStyleXfsImpl.XF$0, i, (short)2);
    }
    
    @Override
    public CTXf insertNewXf(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXf target = null;
            target = (CTXf)this.get_store().insert_element_user(CTCellStyleXfsImpl.XF$0, i);
            return target;
        }
    }
    
    @Override
    public CTXf addNewXf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTXf target = null;
            target = (CTXf)this.get_store().add_element_user(CTCellStyleXfsImpl.XF$0);
            return target;
        }
    }
    
    @Override
    public void removeXf(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCellStyleXfsImpl.XF$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellStyleXfsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellStyleXfsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTCellStyleXfsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTCellStyleXfsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTCellStyleXfsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTCellStyleXfsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTCellStyleXfsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTCellStyleXfsImpl.COUNT$2);
        }
    }
    
    static {
        XF$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "xf");
        COUNT$2 = new QName("", "count");
    }
}
