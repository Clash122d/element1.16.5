// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRow;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetData;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetDataImpl extends XmlComplexContentImpl implements CTSheetData
{
    private static final long serialVersionUID = 1L;
    private static final QName ROW$0;
    
    public CTSheetDataImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTRow> getRowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RowList extends AbstractList<CTRow>
            {
                @Override
                public CTRow get(final int i) {
                    return CTSheetDataImpl.this.getRowArray(i);
                }
                
                @Override
                public CTRow set(final int i, final CTRow o) {
                    final CTRow old = CTSheetDataImpl.this.getRowArray(i);
                    CTSheetDataImpl.this.setRowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRow o) {
                    CTSheetDataImpl.this.insertNewRow(i).set(o);
                }
                
                @Override
                public CTRow remove(final int i) {
                    final CTRow old = CTSheetDataImpl.this.getRowArray(i);
                    CTSheetDataImpl.this.removeRow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSheetDataImpl.this.sizeOfRowArray();
                }
            }
            return new RowList();
        }
    }
    
    @Override
    public CTRow[] getRowArray() {
        return this.getXmlObjectArray(CTSheetDataImpl.ROW$0, new CTRow[0]);
    }
    
    @Override
    public CTRow getRowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRow target = null;
            target = (CTRow)this.get_store().find_element_user(CTSheetDataImpl.ROW$0, i);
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
            return this.get_store().count_elements(CTSheetDataImpl.ROW$0);
        }
    }
    
    @Override
    public void setRowArray(final CTRow[] rowArray) {
        this.check_orphaned();
        this.arraySetterHelper(rowArray, CTSheetDataImpl.ROW$0);
    }
    
    @Override
    public void setRowArray(final int i, final CTRow row) {
        this.generatedSetterHelperImpl(row, CTSheetDataImpl.ROW$0, i, (short)2);
    }
    
    @Override
    public CTRow insertNewRow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRow target = null;
            target = (CTRow)this.get_store().insert_element_user(CTSheetDataImpl.ROW$0, i);
            return target;
        }
    }
    
    @Override
    public CTRow addNewRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRow target = null;
            target = (CTRow)this.get_store().add_element_user(CTSheetDataImpl.ROW$0);
            return target;
        }
    }
    
    @Override
    public void removeRow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetDataImpl.ROW$0, i);
        }
    }
    
    static {
        ROW$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "row");
    }
}
