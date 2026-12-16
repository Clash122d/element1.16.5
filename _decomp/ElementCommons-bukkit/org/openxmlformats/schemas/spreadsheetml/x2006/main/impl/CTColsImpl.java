// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCol;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCols;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColsImpl extends XmlComplexContentImpl implements CTCols
{
    private static final long serialVersionUID = 1L;
    private static final QName COL$0;
    
    public CTColsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCol> getColList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColList extends AbstractList<CTCol>
            {
                @Override
                public CTCol get(final int i) {
                    return CTColsImpl.this.getColArray(i);
                }
                
                @Override
                public CTCol set(final int i, final CTCol o) {
                    final CTCol old = CTColsImpl.this.getColArray(i);
                    CTColsImpl.this.setColArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCol o) {
                    CTColsImpl.this.insertNewCol(i).set(o);
                }
                
                @Override
                public CTCol remove(final int i) {
                    final CTCol old = CTColsImpl.this.getColArray(i);
                    CTColsImpl.this.removeCol(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTColsImpl.this.sizeOfColArray();
                }
            }
            return new ColList();
        }
    }
    
    @Override
    public CTCol[] getColArray() {
        return this.getXmlObjectArray(CTColsImpl.COL$0, new CTCol[0]);
    }
    
    @Override
    public CTCol getColArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCol target = null;
            target = (CTCol)this.get_store().find_element_user(CTColsImpl.COL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfColArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTColsImpl.COL$0);
        }
    }
    
    @Override
    public void setColArray(final CTCol[] colArray) {
        this.check_orphaned();
        this.arraySetterHelper(colArray, CTColsImpl.COL$0);
    }
    
    @Override
    public void setColArray(final int i, final CTCol col) {
        this.generatedSetterHelperImpl(col, CTColsImpl.COL$0, i, (short)2);
    }
    
    @Override
    public CTCol insertNewCol(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCol target = null;
            target = (CTCol)this.get_store().insert_element_user(CTColsImpl.COL$0, i);
            return target;
        }
    }
    
    @Override
    public CTCol addNewCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCol target = null;
            target = (CTCol)this.get_store().add_element_user(CTColsImpl.COL$0);
            return target;
        }
    }
    
    @Override
    public void removeCol(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTColsImpl.COL$0, i);
        }
    }
    
    static {
        COL$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "col");
    }
}
