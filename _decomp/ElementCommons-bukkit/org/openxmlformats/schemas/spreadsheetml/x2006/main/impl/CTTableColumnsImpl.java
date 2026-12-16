// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumn;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumns;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableColumnsImpl extends XmlComplexContentImpl implements CTTableColumns
{
    private static final long serialVersionUID = 1L;
    private static final QName TABLECOLUMN$0;
    private static final QName COUNT$2;
    
    public CTTableColumnsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTableColumn> getTableColumnList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TableColumnList extends AbstractList<CTTableColumn>
            {
                @Override
                public CTTableColumn get(final int i) {
                    return CTTableColumnsImpl.this.getTableColumnArray(i);
                }
                
                @Override
                public CTTableColumn set(final int i, final CTTableColumn o) {
                    final CTTableColumn old = CTTableColumnsImpl.this.getTableColumnArray(i);
                    CTTableColumnsImpl.this.setTableColumnArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTableColumn o) {
                    CTTableColumnsImpl.this.insertNewTableColumn(i).set(o);
                }
                
                @Override
                public CTTableColumn remove(final int i) {
                    final CTTableColumn old = CTTableColumnsImpl.this.getTableColumnArray(i);
                    CTTableColumnsImpl.this.removeTableColumn(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTableColumnsImpl.this.sizeOfTableColumnArray();
                }
            }
            return new TableColumnList();
        }
    }
    
    @Override
    public CTTableColumn[] getTableColumnArray() {
        return this.getXmlObjectArray(CTTableColumnsImpl.TABLECOLUMN$0, new CTTableColumn[0]);
    }
    
    @Override
    public CTTableColumn getTableColumnArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableColumn target = null;
            target = (CTTableColumn)this.get_store().find_element_user(CTTableColumnsImpl.TABLECOLUMN$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTableColumnArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableColumnsImpl.TABLECOLUMN$0);
        }
    }
    
    @Override
    public void setTableColumnArray(final CTTableColumn[] tableColumnArray) {
        this.check_orphaned();
        this.arraySetterHelper(tableColumnArray, CTTableColumnsImpl.TABLECOLUMN$0);
    }
    
    @Override
    public void setTableColumnArray(final int i, final CTTableColumn tableColumn) {
        this.generatedSetterHelperImpl(tableColumn, CTTableColumnsImpl.TABLECOLUMN$0, i, (short)2);
    }
    
    @Override
    public CTTableColumn insertNewTableColumn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableColumn target = null;
            target = (CTTableColumn)this.get_store().insert_element_user(CTTableColumnsImpl.TABLECOLUMN$0, i);
            return target;
        }
    }
    
    @Override
    public CTTableColumn addNewTableColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableColumn target = null;
            target = (CTTableColumn)this.get_store().add_element_user(CTTableColumnsImpl.TABLECOLUMN$0);
            return target;
        }
    }
    
    @Override
    public void removeTableColumn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableColumnsImpl.TABLECOLUMN$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableColumnsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTableColumnsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableColumnsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableColumnsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTTableColumnsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTTableColumnsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTableColumnsImpl.COUNT$2);
        }
    }
    
    static {
        TABLECOLUMN$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "tableColumn");
        COUNT$2 = new QName("", "count");
    }
}
