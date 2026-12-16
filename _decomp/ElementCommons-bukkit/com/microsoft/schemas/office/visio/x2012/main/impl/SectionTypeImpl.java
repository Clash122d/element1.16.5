// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.visio.x2012.main.RowType;
import com.microsoft.schemas.office.visio.x2012.main.TriggerType;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.office.visio.x2012.main.CellType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.SectionType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class SectionTypeImpl extends XmlComplexContentImpl implements SectionType
{
    private static final long serialVersionUID = 1L;
    private static final QName CELL$0;
    private static final QName TRIGGER$2;
    private static final QName ROW$4;
    private static final QName N$6;
    private static final QName DEL$8;
    private static final QName IX$10;
    
    public SectionTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CellType> getCellList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CellList extends AbstractList<CellType>
            {
                @Override
                public CellType get(final int i) {
                    return SectionTypeImpl.this.getCellArray(i);
                }
                
                @Override
                public CellType set(final int i, final CellType o) {
                    final CellType old = SectionTypeImpl.this.getCellArray(i);
                    SectionTypeImpl.this.setCellArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CellType o) {
                    SectionTypeImpl.this.insertNewCell(i).set(o);
                }
                
                @Override
                public CellType remove(final int i) {
                    final CellType old = SectionTypeImpl.this.getCellArray(i);
                    SectionTypeImpl.this.removeCell(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SectionTypeImpl.this.sizeOfCellArray();
                }
            }
            return new CellList();
        }
    }
    
    @Override
    public CellType[] getCellArray() {
        return this.getXmlObjectArray(SectionTypeImpl.CELL$0, new CellType[0]);
    }
    
    @Override
    public CellType getCellArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().find_element_user(SectionTypeImpl.CELL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCellArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SectionTypeImpl.CELL$0);
        }
    }
    
    @Override
    public void setCellArray(final CellType[] cellArray) {
        this.check_orphaned();
        this.arraySetterHelper(cellArray, SectionTypeImpl.CELL$0);
    }
    
    @Override
    public void setCellArray(final int i, final CellType cell) {
        this.generatedSetterHelperImpl(cell, SectionTypeImpl.CELL$0, i, (short)2);
    }
    
    @Override
    public CellType insertNewCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().insert_element_user(SectionTypeImpl.CELL$0, i);
            return target;
        }
    }
    
    @Override
    public CellType addNewCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CellType target = null;
            target = (CellType)this.get_store().add_element_user(SectionTypeImpl.CELL$0);
            return target;
        }
    }
    
    @Override
    public void removeCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SectionTypeImpl.CELL$0, i);
        }
    }
    
    @Override
    public List<TriggerType> getTriggerList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TriggerList extends AbstractList<TriggerType>
            {
                @Override
                public TriggerType get(final int i) {
                    return SectionTypeImpl.this.getTriggerArray(i);
                }
                
                @Override
                public TriggerType set(final int i, final TriggerType o) {
                    final TriggerType old = SectionTypeImpl.this.getTriggerArray(i);
                    SectionTypeImpl.this.setTriggerArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final TriggerType o) {
                    SectionTypeImpl.this.insertNewTrigger(i).set((XmlObject)o);
                }
                
                @Override
                public TriggerType remove(final int i) {
                    final TriggerType old = SectionTypeImpl.this.getTriggerArray(i);
                    SectionTypeImpl.this.removeTrigger(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SectionTypeImpl.this.sizeOfTriggerArray();
                }
            }
            return new TriggerList();
        }
    }
    
    @Override
    public TriggerType[] getTriggerArray() {
        return this.getXmlObjectArray(SectionTypeImpl.TRIGGER$2, new TriggerType[0]);
    }
    
    @Override
    public TriggerType getTriggerArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().find_element_user(SectionTypeImpl.TRIGGER$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTriggerArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SectionTypeImpl.TRIGGER$2);
        }
    }
    
    @Override
    public void setTriggerArray(final TriggerType[] triggerArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])triggerArray, SectionTypeImpl.TRIGGER$2);
    }
    
    @Override
    public void setTriggerArray(final int i, final TriggerType trigger) {
        this.generatedSetterHelperImpl((XmlObject)trigger, SectionTypeImpl.TRIGGER$2, i, (short)2);
    }
    
    @Override
    public TriggerType insertNewTrigger(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().insert_element_user(SectionTypeImpl.TRIGGER$2, i);
            return target;
        }
    }
    
    @Override
    public TriggerType addNewTrigger() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            TriggerType target = null;
            target = (TriggerType)this.get_store().add_element_user(SectionTypeImpl.TRIGGER$2);
            return target;
        }
    }
    
    @Override
    public void removeTrigger(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SectionTypeImpl.TRIGGER$2, i);
        }
    }
    
    @Override
    public List<RowType> getRowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RowList extends AbstractList<RowType>
            {
                @Override
                public RowType get(final int i) {
                    return SectionTypeImpl.this.getRowArray(i);
                }
                
                @Override
                public RowType set(final int i, final RowType o) {
                    final RowType old = SectionTypeImpl.this.getRowArray(i);
                    SectionTypeImpl.this.setRowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final RowType o) {
                    SectionTypeImpl.this.insertNewRow(i).set(o);
                }
                
                @Override
                public RowType remove(final int i) {
                    final RowType old = SectionTypeImpl.this.getRowArray(i);
                    SectionTypeImpl.this.removeRow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return SectionTypeImpl.this.sizeOfRowArray();
                }
            }
            return new RowList();
        }
    }
    
    @Override
    public RowType[] getRowArray() {
        return this.getXmlObjectArray(SectionTypeImpl.ROW$4, new RowType[0]);
    }
    
    @Override
    public RowType getRowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RowType target = null;
            target = (RowType)this.get_store().find_element_user(SectionTypeImpl.ROW$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRowArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(SectionTypeImpl.ROW$4);
        }
    }
    
    @Override
    public void setRowArray(final RowType[] rowArray) {
        this.check_orphaned();
        this.arraySetterHelper(rowArray, SectionTypeImpl.ROW$4);
    }
    
    @Override
    public void setRowArray(final int i, final RowType row) {
        this.generatedSetterHelperImpl(row, SectionTypeImpl.ROW$4, i, (short)2);
    }
    
    @Override
    public RowType insertNewRow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RowType target = null;
            target = (RowType)this.get_store().insert_element_user(SectionTypeImpl.ROW$4, i);
            return target;
        }
    }
    
    @Override
    public RowType addNewRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            RowType target = null;
            target = (RowType)this.get_store().add_element_user(SectionTypeImpl.ROW$4);
            return target;
        }
    }
    
    @Override
    public void removeRow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(SectionTypeImpl.ROW$4, i);
        }
    }
    
    @Override
    public String getN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SectionTypeImpl.N$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetN() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(SectionTypeImpl.N$6);
            return target;
        }
    }
    
    @Override
    public void setN(final String n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SectionTypeImpl.N$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SectionTypeImpl.N$6);
            }
            target.setStringValue(n);
        }
    }
    
    @Override
    public void xsetN(final XmlString n) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(SectionTypeImpl.N$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(SectionTypeImpl.N$6);
            }
            target.set(n);
        }
    }
    
    @Override
    public boolean getDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SectionTypeImpl.DEL$8);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(SectionTypeImpl.DEL$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SectionTypeImpl.DEL$8) != null;
        }
    }
    
    @Override
    public void setDel(final boolean del) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SectionTypeImpl.DEL$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SectionTypeImpl.DEL$8);
            }
            target.setBooleanValue(del);
        }
    }
    
    @Override
    public void xsetDel(final XmlBoolean del) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(SectionTypeImpl.DEL$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(SectionTypeImpl.DEL$8);
            }
            target.set(del);
        }
    }
    
    @Override
    public void unsetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SectionTypeImpl.DEL$8);
        }
    }
    
    @Override
    public long getIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SectionTypeImpl.IX$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SectionTypeImpl.IX$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(SectionTypeImpl.IX$10) != null;
        }
    }
    
    @Override
    public void setIX(final long ix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(SectionTypeImpl.IX$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(SectionTypeImpl.IX$10);
            }
            target.setLongValue(ix);
        }
    }
    
    @Override
    public void xsetIX(final XmlUnsignedInt ix) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(SectionTypeImpl.IX$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(SectionTypeImpl.IX$10);
            }
            target.set(ix);
        }
    }
    
    @Override
    public void unsetIX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(SectionTypeImpl.IX$10);
        }
    }
    
    static {
        CELL$0 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Cell");
        TRIGGER$2 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Trigger");
        ROW$4 = new QName("http://schemas.microsoft.com/office/visio/2012/main", "Row");
        N$6 = new QName("", "N");
        DEL$8 = new QName("", "Del");
        IX$10 = new QName("", "IX");
    }
}
