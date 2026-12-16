// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBookView;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBookViews;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTBookViewsImpl extends XmlComplexContentImpl implements CTBookViews
{
    private static final long serialVersionUID = 1L;
    private static final QName WORKBOOKVIEW$0;
    
    public CTBookViewsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTBookView> getWorkbookViewList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WorkbookViewList extends AbstractList<CTBookView>
            {
                @Override
                public CTBookView get(final int i) {
                    return CTBookViewsImpl.this.getWorkbookViewArray(i);
                }
                
                @Override
                public CTBookView set(final int i, final CTBookView o) {
                    final CTBookView old = CTBookViewsImpl.this.getWorkbookViewArray(i);
                    CTBookViewsImpl.this.setWorkbookViewArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBookView o) {
                    CTBookViewsImpl.this.insertNewWorkbookView(i).set(o);
                }
                
                @Override
                public CTBookView remove(final int i) {
                    final CTBookView old = CTBookViewsImpl.this.getWorkbookViewArray(i);
                    CTBookViewsImpl.this.removeWorkbookView(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTBookViewsImpl.this.sizeOfWorkbookViewArray();
                }
            }
            return new WorkbookViewList();
        }
    }
    
    @Override
    public CTBookView[] getWorkbookViewArray() {
        return this.getXmlObjectArray(CTBookViewsImpl.WORKBOOKVIEW$0, new CTBookView[0]);
    }
    
    @Override
    public CTBookView getWorkbookViewArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookView target = null;
            target = (CTBookView)this.get_store().find_element_user(CTBookViewsImpl.WORKBOOKVIEW$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfWorkbookViewArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTBookViewsImpl.WORKBOOKVIEW$0);
        }
    }
    
    @Override
    public void setWorkbookViewArray(final CTBookView[] workbookViewArray) {
        this.check_orphaned();
        this.arraySetterHelper(workbookViewArray, CTBookViewsImpl.WORKBOOKVIEW$0);
    }
    
    @Override
    public void setWorkbookViewArray(final int i, final CTBookView workbookView) {
        this.generatedSetterHelperImpl(workbookView, CTBookViewsImpl.WORKBOOKVIEW$0, i, (short)2);
    }
    
    @Override
    public CTBookView insertNewWorkbookView(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookView target = null;
            target = (CTBookView)this.get_store().insert_element_user(CTBookViewsImpl.WORKBOOKVIEW$0, i);
            return target;
        }
    }
    
    @Override
    public CTBookView addNewWorkbookView() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBookView target = null;
            target = (CTBookView)this.get_store().add_element_user(CTBookViewsImpl.WORKBOOKVIEW$0);
            return target;
        }
    }
    
    @Override
    public void removeWorkbookView(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTBookViewsImpl.WORKBOOKVIEW$0, i);
        }
    }
    
    static {
        WORKBOOKVIEW$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "workbookView");
    }
}
