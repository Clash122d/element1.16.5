// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.STRowID;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.STColID;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTMarkerImpl extends XmlComplexContentImpl implements CTMarker
{
    private static final long serialVersionUID = 1L;
    private static final QName COL$0;
    private static final QName COLOFF$2;
    private static final QName ROW$4;
    private static final QName ROWOFF$6;
    
    public CTMarkerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public int getCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.COL$0, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STColID xgetCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColID target = null;
            target = (STColID)this.get_store().find_element_user(CTMarkerImpl.COL$0, 0);
            return target;
        }
    }
    
    @Override
    public void setCol(final int col) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.COL$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTMarkerImpl.COL$0);
            }
            target.setIntValue(col);
        }
    }
    
    @Override
    public void xsetCol(final STColID col) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColID target = null;
            target = (STColID)this.get_store().find_element_user(CTMarkerImpl.COL$0, 0);
            if (target == null) {
                target = (STColID)this.get_store().add_element_user(CTMarkerImpl.COL$0);
            }
            target.set(col);
        }
    }
    
    @Override
    public Object getColOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.COLOFF$2, 0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetColOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_element_user(CTMarkerImpl.COLOFF$2, 0);
            return target;
        }
    }
    
    @Override
    public void setColOff(final Object colOff) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.COLOFF$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTMarkerImpl.COLOFF$2);
            }
            target.setObjectValue(colOff);
        }
    }
    
    @Override
    public void xsetColOff(final STCoordinate colOff) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_element_user(CTMarkerImpl.COLOFF$2, 0);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_element_user(CTMarkerImpl.COLOFF$2);
            }
            target.set(colOff);
        }
    }
    
    @Override
    public int getRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.ROW$4, 0);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public STRowID xgetRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRowID target = null;
            target = (STRowID)this.get_store().find_element_user(CTMarkerImpl.ROW$4, 0);
            return target;
        }
    }
    
    @Override
    public void setRow(final int row) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.ROW$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTMarkerImpl.ROW$4);
            }
            target.setIntValue(row);
        }
    }
    
    @Override
    public void xsetRow(final STRowID row) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRowID target = null;
            target = (STRowID)this.get_store().find_element_user(CTMarkerImpl.ROW$4, 0);
            if (target == null) {
                target = (STRowID)this.get_store().add_element_user(CTMarkerImpl.ROW$4);
            }
            target.set(row);
        }
    }
    
    @Override
    public Object getRowOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.ROWOFF$6, 0);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetRowOff() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_element_user(CTMarkerImpl.ROWOFF$6, 0);
            return target;
        }
    }
    
    @Override
    public void setRowOff(final Object rowOff) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTMarkerImpl.ROWOFF$6, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTMarkerImpl.ROWOFF$6);
            }
            target.setObjectValue(rowOff);
        }
    }
    
    @Override
    public void xsetRowOff(final STCoordinate rowOff) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_element_user(CTMarkerImpl.ROWOFF$6, 0);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_element_user(CTMarkerImpl.ROWOFF$6);
            }
            target.set(rowOff);
        }
    }
    
    static {
        COL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "col");
        COLOFF$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "colOff");
        ROW$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "row");
        ROWOFF$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "rowOff");
    }
}
