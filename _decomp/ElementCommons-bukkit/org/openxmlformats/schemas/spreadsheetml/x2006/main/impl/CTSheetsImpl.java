// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheet;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheets;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetsImpl extends XmlComplexContentImpl implements CTSheets
{
    private static final long serialVersionUID = 1L;
    private static final QName SHEET$0;
    
    public CTSheetsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTSheet> getSheetList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SheetList extends AbstractList<CTSheet>
            {
                @Override
                public CTSheet get(final int i) {
                    return CTSheetsImpl.this.getSheetArray(i);
                }
                
                @Override
                public CTSheet set(final int i, final CTSheet o) {
                    final CTSheet old = CTSheetsImpl.this.getSheetArray(i);
                    CTSheetsImpl.this.setSheetArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSheet o) {
                    CTSheetsImpl.this.insertNewSheet(i).set(o);
                }
                
                @Override
                public CTSheet remove(final int i) {
                    final CTSheet old = CTSheetsImpl.this.getSheetArray(i);
                    CTSheetsImpl.this.removeSheet(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSheetsImpl.this.sizeOfSheetArray();
                }
            }
            return new SheetList();
        }
    }
    
    @Override
    public CTSheet[] getSheetArray() {
        return this.getXmlObjectArray(CTSheetsImpl.SHEET$0, new CTSheet[0]);
    }
    
    @Override
    public CTSheet getSheetArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheet target = null;
            target = (CTSheet)this.get_store().find_element_user(CTSheetsImpl.SHEET$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSheetArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetsImpl.SHEET$0);
        }
    }
    
    @Override
    public void setSheetArray(final CTSheet[] sheetArray) {
        this.check_orphaned();
        this.arraySetterHelper(sheetArray, CTSheetsImpl.SHEET$0);
    }
    
    @Override
    public void setSheetArray(final int i, final CTSheet sheet) {
        this.generatedSetterHelperImpl(sheet, CTSheetsImpl.SHEET$0, i, (short)2);
    }
    
    @Override
    public CTSheet insertNewSheet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheet target = null;
            target = (CTSheet)this.get_store().insert_element_user(CTSheetsImpl.SHEET$0, i);
            return target;
        }
    }
    
    @Override
    public CTSheet addNewSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheet target = null;
            target = (CTSheet)this.get_store().add_element_user(CTSheetsImpl.SHEET$0);
            return target;
        }
    }
    
    @Override
    public void removeSheet(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetsImpl.SHEET$0, i);
        }
    }
    
    static {
        SHEET$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheet");
    }
}
