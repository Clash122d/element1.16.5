// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblGridCol;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblGridBase;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTblGridBaseImpl extends XmlComplexContentImpl implements CTTblGridBase
{
    private static final long serialVersionUID = 1L;
    private static final QName GRIDCOL$0;
    
    public CTTblGridBaseImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTblGridCol> getGridColList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GridColList extends AbstractList<CTTblGridCol>
            {
                @Override
                public CTTblGridCol get(final int i) {
                    return CTTblGridBaseImpl.this.getGridColArray(i);
                }
                
                @Override
                public CTTblGridCol set(final int i, final CTTblGridCol o) {
                    final CTTblGridCol old = CTTblGridBaseImpl.this.getGridColArray(i);
                    CTTblGridBaseImpl.this.setGridColArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTblGridCol o) {
                    CTTblGridBaseImpl.this.insertNewGridCol(i).set(o);
                }
                
                @Override
                public CTTblGridCol remove(final int i) {
                    final CTTblGridCol old = CTTblGridBaseImpl.this.getGridColArray(i);
                    CTTblGridBaseImpl.this.removeGridCol(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTblGridBaseImpl.this.sizeOfGridColArray();
                }
            }
            return new GridColList();
        }
    }
    
    @Override
    public CTTblGridCol[] getGridColArray() {
        return this.getXmlObjectArray(CTTblGridBaseImpl.GRIDCOL$0, new CTTblGridCol[0]);
    }
    
    @Override
    public CTTblGridCol getGridColArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblGridCol target = null;
            target = (CTTblGridCol)this.get_store().find_element_user(CTTblGridBaseImpl.GRIDCOL$0, i);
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
            return this.get_store().count_elements(CTTblGridBaseImpl.GRIDCOL$0);
        }
    }
    
    @Override
    public void setGridColArray(final CTTblGridCol[] gridColArray) {
        this.check_orphaned();
        this.arraySetterHelper(gridColArray, CTTblGridBaseImpl.GRIDCOL$0);
    }
    
    @Override
    public void setGridColArray(final int i, final CTTblGridCol gridCol) {
        this.generatedSetterHelperImpl(gridCol, CTTblGridBaseImpl.GRIDCOL$0, i, (short)2);
    }
    
    @Override
    public CTTblGridCol insertNewGridCol(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblGridCol target = null;
            target = (CTTblGridCol)this.get_store().insert_element_user(CTTblGridBaseImpl.GRIDCOL$0, i);
            return target;
        }
    }
    
    @Override
    public CTTblGridCol addNewGridCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTblGridCol target = null;
            target = (CTTblGridCol)this.get_store().add_element_user(CTTblGridBaseImpl.GRIDCOL$0);
            return target;
        }
    }
    
    @Override
    public void removeGridCol(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTblGridBaseImpl.GRIDCOL$0, i);
        }
    }
    
    static {
        GRIDCOL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "gridCol");
    }
}
