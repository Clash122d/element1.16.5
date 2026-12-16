// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCell;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSingleXmlCellsImpl extends XmlComplexContentImpl implements CTSingleXmlCells
{
    private static final long serialVersionUID = 1L;
    private static final QName SINGLEXMLCELL$0;
    
    public CTSingleXmlCellsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTSingleXmlCell> getSingleXmlCellList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SingleXmlCellList extends AbstractList<CTSingleXmlCell>
            {
                @Override
                public CTSingleXmlCell get(final int i) {
                    return CTSingleXmlCellsImpl.this.getSingleXmlCellArray(i);
                }
                
                @Override
                public CTSingleXmlCell set(final int i, final CTSingleXmlCell o) {
                    final CTSingleXmlCell old = CTSingleXmlCellsImpl.this.getSingleXmlCellArray(i);
                    CTSingleXmlCellsImpl.this.setSingleXmlCellArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSingleXmlCell o) {
                    CTSingleXmlCellsImpl.this.insertNewSingleXmlCell(i).set(o);
                }
                
                @Override
                public CTSingleXmlCell remove(final int i) {
                    final CTSingleXmlCell old = CTSingleXmlCellsImpl.this.getSingleXmlCellArray(i);
                    CTSingleXmlCellsImpl.this.removeSingleXmlCell(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSingleXmlCellsImpl.this.sizeOfSingleXmlCellArray();
                }
            }
            return new SingleXmlCellList();
        }
    }
    
    @Override
    public CTSingleXmlCell[] getSingleXmlCellArray() {
        return this.getXmlObjectArray(CTSingleXmlCellsImpl.SINGLEXMLCELL$0, new CTSingleXmlCell[0]);
    }
    
    @Override
    public CTSingleXmlCell getSingleXmlCellArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSingleXmlCell target = null;
            target = (CTSingleXmlCell)this.get_store().find_element_user(CTSingleXmlCellsImpl.SINGLEXMLCELL$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSingleXmlCellArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSingleXmlCellsImpl.SINGLEXMLCELL$0);
        }
    }
    
    @Override
    public void setSingleXmlCellArray(final CTSingleXmlCell[] singleXmlCellArray) {
        this.check_orphaned();
        this.arraySetterHelper(singleXmlCellArray, CTSingleXmlCellsImpl.SINGLEXMLCELL$0);
    }
    
    @Override
    public void setSingleXmlCellArray(final int i, final CTSingleXmlCell singleXmlCell) {
        this.generatedSetterHelperImpl(singleXmlCell, CTSingleXmlCellsImpl.SINGLEXMLCELL$0, i, (short)2);
    }
    
    @Override
    public CTSingleXmlCell insertNewSingleXmlCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSingleXmlCell target = null;
            target = (CTSingleXmlCell)this.get_store().insert_element_user(CTSingleXmlCellsImpl.SINGLEXMLCELL$0, i);
            return target;
        }
    }
    
    @Override
    public CTSingleXmlCell addNewSingleXmlCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSingleXmlCell target = null;
            target = (CTSingleXmlCell)this.get_store().add_element_user(CTSingleXmlCellsImpl.SINGLEXMLCELL$0);
            return target;
        }
    }
    
    @Override
    public void removeSingleXmlCell(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSingleXmlCellsImpl.SINGLEXMLCELL$0, i);
        }
    }
    
    static {
        SINGLEXMLCELL$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "singleXmlCell");
    }
}
