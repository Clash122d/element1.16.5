// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMergeCell;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTMergeCells;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTMergeCellsImpl extends XmlComplexContentImpl implements CTMergeCells
{
    private static final long serialVersionUID = 1L;
    private static final QName MERGECELL$0;
    private static final QName COUNT$2;
    
    public CTMergeCellsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTMergeCell> getMergeCellList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MergeCellList extends AbstractList<CTMergeCell>
            {
                @Override
                public CTMergeCell get(final int i) {
                    return CTMergeCellsImpl.this.getMergeCellArray(i);
                }
                
                @Override
                public CTMergeCell set(final int i, final CTMergeCell o) {
                    final CTMergeCell old = CTMergeCellsImpl.this.getMergeCellArray(i);
                    CTMergeCellsImpl.this.setMergeCellArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMergeCell o) {
                    CTMergeCellsImpl.this.insertNewMergeCell(i).set(o);
                }
                
                @Override
                public CTMergeCell remove(final int i) {
                    final CTMergeCell old = CTMergeCellsImpl.this.getMergeCellArray(i);
                    CTMergeCellsImpl.this.removeMergeCell(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTMergeCellsImpl.this.sizeOfMergeCellArray();
                }
            }
            return new MergeCellList();
        }
    }
    
    @Override
    public CTMergeCell[] getMergeCellArray() {
        return this.getXmlObjectArray(CTMergeCellsImpl.MERGECELL$0, new CTMergeCell[0]);
    }
    
    @Override
    public CTMergeCell getMergeCellArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMergeCell target = null;
            target = (CTMergeCell)this.get_store().find_element_user(CTMergeCellsImpl.MERGECELL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMergeCellArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTMergeCellsImpl.MERGECELL$0);
        }
    }
    
    @Override
    public void setMergeCellArray(final CTMergeCell[] mergeCellArray) {
        this.check_orphaned();
        this.arraySetterHelper(mergeCellArray, CTMergeCellsImpl.MERGECELL$0);
    }
    
    @Override
    public void setMergeCellArray(final int i, final CTMergeCell mergeCell) {
        this.generatedSetterHelperImpl(mergeCell, CTMergeCellsImpl.MERGECELL$0, i, (short)2);
    }
    
    @Override
    public CTMergeCell insertNewMergeCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMergeCell target = null;
            target = (CTMergeCell)this.get_store().insert_element_user(CTMergeCellsImpl.MERGECELL$0, i);
            return target;
        }
    }
    
    @Override
    public CTMergeCell addNewMergeCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMergeCell target = null;
            target = (CTMergeCell)this.get_store().add_element_user(CTMergeCellsImpl.MERGECELL$0);
            return target;
        }
    }
    
    @Override
    public void removeMergeCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTMergeCellsImpl.MERGECELL$0, i);
        }
    }
    
    @Override
    public long getCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMergeCellsImpl.COUNT$2);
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
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTMergeCellsImpl.COUNT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTMergeCellsImpl.COUNT$2) != null;
        }
    }
    
    @Override
    public void setCount(final long count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTMergeCellsImpl.COUNT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTMergeCellsImpl.COUNT$2);
            }
            target.setLongValue(count);
        }
    }
    
    @Override
    public void xsetCount(final XmlUnsignedInt count) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTMergeCellsImpl.COUNT$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTMergeCellsImpl.COUNT$2);
            }
            target.set(count);
        }
    }
    
    @Override
    public void unsetCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTMergeCellsImpl.COUNT$2);
        }
    }
    
    static {
        MERGECELL$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "mergeCell");
        COUNT$2 = new QName("", "count");
    }
}
