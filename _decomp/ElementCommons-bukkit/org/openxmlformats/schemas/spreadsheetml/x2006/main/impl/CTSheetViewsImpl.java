// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetView;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSheetViews;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSheetViewsImpl extends XmlComplexContentImpl implements CTSheetViews
{
    private static final long serialVersionUID = 1L;
    private static final QName SHEETVIEW$0;
    private static final QName EXTLST$2;
    
    public CTSheetViewsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTSheetView> getSheetViewList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SheetViewList extends AbstractList<CTSheetView>
            {
                @Override
                public CTSheetView get(final int i) {
                    return CTSheetViewsImpl.this.getSheetViewArray(i);
                }
                
                @Override
                public CTSheetView set(final int i, final CTSheetView o) {
                    final CTSheetView old = CTSheetViewsImpl.this.getSheetViewArray(i);
                    CTSheetViewsImpl.this.setSheetViewArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSheetView o) {
                    CTSheetViewsImpl.this.insertNewSheetView(i).set(o);
                }
                
                @Override
                public CTSheetView remove(final int i) {
                    final CTSheetView old = CTSheetViewsImpl.this.getSheetViewArray(i);
                    CTSheetViewsImpl.this.removeSheetView(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSheetViewsImpl.this.sizeOfSheetViewArray();
                }
            }
            return new SheetViewList();
        }
    }
    
    @Override
    public CTSheetView[] getSheetViewArray() {
        return this.getXmlObjectArray(CTSheetViewsImpl.SHEETVIEW$0, new CTSheetView[0]);
    }
    
    @Override
    public CTSheetView getSheetViewArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetView target = null;
            target = (CTSheetView)this.get_store().find_element_user(CTSheetViewsImpl.SHEETVIEW$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSheetViewArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetViewsImpl.SHEETVIEW$0);
        }
    }
    
    @Override
    public void setSheetViewArray(final CTSheetView[] sheetViewArray) {
        this.check_orphaned();
        this.arraySetterHelper(sheetViewArray, CTSheetViewsImpl.SHEETVIEW$0);
    }
    
    @Override
    public void setSheetViewArray(final int i, final CTSheetView sheetView) {
        this.generatedSetterHelperImpl(sheetView, CTSheetViewsImpl.SHEETVIEW$0, i, (short)2);
    }
    
    @Override
    public CTSheetView insertNewSheetView(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetView target = null;
            target = (CTSheetView)this.get_store().insert_element_user(CTSheetViewsImpl.SHEETVIEW$0, i);
            return target;
        }
    }
    
    @Override
    public CTSheetView addNewSheetView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSheetView target = null;
            target = (CTSheetView)this.get_store().add_element_user(CTSheetViewsImpl.SHEETVIEW$0);
            return target;
        }
    }
    
    @Override
    public void removeSheetView(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetViewsImpl.SHEETVIEW$0, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSheetViewsImpl.EXTLST$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSheetViewsImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTSheetViewsImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSheetViewsImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSheetViewsImpl.EXTLST$2, 0);
        }
    }
    
    static {
        SHEETVIEW$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetView");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
