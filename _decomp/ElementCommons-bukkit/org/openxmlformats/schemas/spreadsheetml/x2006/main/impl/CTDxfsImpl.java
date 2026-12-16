// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxf;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDxfs;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDxfsImpl extends XmlComplexContentImpl implements CTDxfs
{
    private static final long serialVersionUID = 1L;
    private static final QName DXF$0;
    private static final QName COUNT$2;
    
    public CTDxfsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTDxf> getDxfList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DxfList extends AbstractList<CTDxf>
            {
                @Override
                public CTDxf get(final int i) {
                    return CTDxfsImpl.this.getDxfArray(i);
                }
                
                @Override
                public CTDxf set(final int i, final CTDxf o) {
                    final CTDxf old = CTDxfsImpl.this.getDxfArray(i);
                    CTDxfsImpl.this.setDxfArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDxf o) {
                    CTDxfsImpl.this.insertNewDxf(i).set(o);
                }
                
                @Override
                public CTDxf remove(final int i) {
                    final CTDxf old = CTDxfsImpl.this.getDxfArray(i);
                    CTDxfsImpl.this.removeDxf(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDxfsImpl.this.sizeOfDxfArray();
                }
            }
            return new DxfList();
        }
    }
    
    @Override
    public CTDxf[] getDxfArray() {
        return this.getXmlObjectArray(CTDxfsImpl.DXF$0, new CTDxf[0]);
    }
    
    @Override
    public CTDxf getDxfArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDxf target = null;
            target = (CTDxf)this.get_store().find_element_user(CTDxfsImpl.DXF$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDxfArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDxfsImpl.DXF$0);
        }
    }
    
    @Override
    public void setDxfArray(final CTDxf[] dxfArray) {
        this.check_orphaned();
        this.arraySetterHelper(dxfArray, CTDxfsImpl.DXF$0);
    }
    
    @Override
    public void setDxfArray(final int i, final CTDxf dxf) {
        this.generatedSetterHelperImpl(dxf, CTDxfsImpl.DXF$0, i, (short)2);
    }
    
    @Override
    public CTDxf insertNewDxf(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDxf target = null;
            target = (CTDxf)this.get_store().insert_element_user(CTDxfsImpl.DXF$0, i);
            return target;
        }
    }
    
    @Override
    public CTDxf addNewDxf() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDxf target = null;
            target = (CTDxf)this.get_store().add_element_user(CTDxfsImpl.DXF$0);
            return target;
        }
    }
    
    @Override
    public void removeDxf(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDxfsImpl.DXF$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDxfsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDxfsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTDxfsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTDxfsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTDxfsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTDxfsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTDxfsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTDxfsImpl.COUNT$2);
        }
    }
    
    static {
        DXF$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "dxf");
        COUNT$2 = new QName("", "count");
    }
}
