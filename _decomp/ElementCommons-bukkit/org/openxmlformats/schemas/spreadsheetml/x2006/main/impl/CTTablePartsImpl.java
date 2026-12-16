// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTablePart;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableParts;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTablePartsImpl extends XmlComplexContentImpl implements CTTableParts
{
    private static final long serialVersionUID = 1L;
    private static final QName TABLEPART$0;
    private static final QName COUNT$2;
    
    public CTTablePartsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTablePart> getTablePartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TablePartList extends AbstractList<CTTablePart>
            {
                @Override
                public CTTablePart get(final int i) {
                    return CTTablePartsImpl.this.getTablePartArray(i);
                }
                
                @Override
                public CTTablePart set(final int i, final CTTablePart o) {
                    final CTTablePart old = CTTablePartsImpl.this.getTablePartArray(i);
                    CTTablePartsImpl.this.setTablePartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTablePart o) {
                    CTTablePartsImpl.this.insertNewTablePart(i).set(o);
                }
                
                @Override
                public CTTablePart remove(final int i) {
                    final CTTablePart old = CTTablePartsImpl.this.getTablePartArray(i);
                    CTTablePartsImpl.this.removeTablePart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTablePartsImpl.this.sizeOfTablePartArray();
                }
            }
            return new TablePartList();
        }
    }
    
    @Override
    public CTTablePart[] getTablePartArray() {
        return this.getXmlObjectArray(CTTablePartsImpl.TABLEPART$0, new CTTablePart[0]);
    }
    
    @Override
    public CTTablePart getTablePartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePart target = null;
            target = (CTTablePart)this.get_store().find_element_user(CTTablePartsImpl.TABLEPART$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTablePartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePartsImpl.TABLEPART$0);
        }
    }
    
    @Override
    public void setTablePartArray(final CTTablePart[] tablePartArray) {
        this.check_orphaned();
        this.arraySetterHelper(tablePartArray, CTTablePartsImpl.TABLEPART$0);
    }
    
    @Override
    public void setTablePartArray(final int i, final CTTablePart tablePart) {
        this.generatedSetterHelperImpl(tablePart, CTTablePartsImpl.TABLEPART$0, i, (short)2);
    }
    
    @Override
    public CTTablePart insertNewTablePart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePart target = null;
            target = (CTTablePart)this.get_store().insert_element_user(CTTablePartsImpl.TABLEPART$0, i);
            return target;
        }
    }
    
    @Override
    public CTTablePart addNewTablePart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTablePart target = null;
            target = (CTTablePart)this.get_store().add_element_user(CTTablePartsImpl.TABLEPART$0);
            return target;
        }
    }
    
    @Override
    public void removeTablePart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePartsImpl.TABLEPART$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePartsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTablePartsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTablePartsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTablePartsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTablePartsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTablePartsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTablePartsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTablePartsImpl.COUNT$2);
        }
    }
    
    static {
        TABLEPART$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tablePart");
        COUNT$2 = new QName("", "count");
    }
}
