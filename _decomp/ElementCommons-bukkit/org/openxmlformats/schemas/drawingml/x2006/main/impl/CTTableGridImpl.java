// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCol;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableGrid;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableGridImpl extends XmlComplexContentImpl implements CTTableGrid
{
    private static final long serialVersionUID = 1L;
    private static final QName GRIDCOL$0;
    
    public CTTableGridImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTableCol> getGridColList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GridColList extends AbstractList<CTTableCol>
            {
                @Override
                public CTTableCol get(final int i) {
                    return CTTableGridImpl.this.getGridColArray(i);
                }
                
                @Override
                public CTTableCol set(final int i, final CTTableCol o) {
                    final CTTableCol old = CTTableGridImpl.this.getGridColArray(i);
                    CTTableGridImpl.this.setGridColArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTableCol o) {
                    CTTableGridImpl.this.insertNewGridCol(i).set(o);
                }
                
                @Override
                public CTTableCol remove(final int i) {
                    final CTTableCol old = CTTableGridImpl.this.getGridColArray(i);
                    CTTableGridImpl.this.removeGridCol(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTableGridImpl.this.sizeOfGridColArray();
                }
            }
            return new GridColList();
        }
    }
    
    @Override
    public CTTableCol[] getGridColArray() {
        return this.getXmlObjectArray(CTTableGridImpl.GRIDCOL$0, new CTTableCol[0]);
    }
    
    @Override
    public CTTableCol getGridColArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCol target = null;
            target = (CTTableCol)this.get_store().find_element_user(CTTableGridImpl.GRIDCOL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGridColArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableGridImpl.GRIDCOL$0);
        }
    }
    
    @Override
    public void setGridColArray(final CTTableCol[] gridColArray) {
        this.check_orphaned();
        this.arraySetterHelper(gridColArray, CTTableGridImpl.GRIDCOL$0);
    }
    
    @Override
    public void setGridColArray(final int i, final CTTableCol gridCol) {
        this.generatedSetterHelperImpl(gridCol, CTTableGridImpl.GRIDCOL$0, i, (short)2);
    }
    
    @Override
    public CTTableCol insertNewGridCol(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCol target = null;
            target = (CTTableCol)this.get_store().insert_element_user(CTTableGridImpl.GRIDCOL$0, i);
            return target;
        }
    }
    
    @Override
    public CTTableCol addNewGridCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCol target = null;
            target = (CTTableCol)this.get_store().add_element_user(CTTableGridImpl.GRIDCOL$0);
            return target;
        }
    }
    
    @Override
    public void removeGridCol(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableGridImpl.GRIDCOL$0, i);
        }
    }
    
    static {
        GRIDCOL$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gridCol");
    }
}
