// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableGrid;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableProperties;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTable;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableImpl extends XmlComplexContentImpl implements CTTable
{
    private static final long serialVersionUID = 1L;
    private static final QName TBLPR$0;
    private static final QName TBLGRID$2;
    private static final QName TR$4;
    
    public CTTableImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTableProperties getTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableProperties target = null;
            target = (CTTableProperties)this.get_store().find_element_user(CTTableImpl.TBLPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableImpl.TBLPR$0) != 0;
        }
    }
    
    @Override
    public void setTblPr(final CTTableProperties tblPr) {
        this.generatedSetterHelperImpl(tblPr, CTTableImpl.TBLPR$0, 0, (short)1);
    }
    
    @Override
    public CTTableProperties addNewTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableProperties target = null;
            target = (CTTableProperties)this.get_store().add_element_user(CTTableImpl.TBLPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetTblPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableImpl.TBLPR$0, 0);
        }
    }
    
    @Override
    public CTTableGrid getTblGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableGrid target = null;
            target = (CTTableGrid)this.get_store().find_element_user(CTTableImpl.TBLGRID$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setTblGrid(final CTTableGrid tblGrid) {
        this.generatedSetterHelperImpl(tblGrid, CTTableImpl.TBLGRID$2, 0, (short)1);
    }
    
    @Override
    public CTTableGrid addNewTblGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableGrid target = null;
            target = (CTTableGrid)this.get_store().add_element_user(CTTableImpl.TBLGRID$2);
            return target;
        }
    }
    
    @Override
    public List<CTTableRow> getTrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TrList extends AbstractList<CTTableRow>
            {
                @Override
                public CTTableRow get(final int i) {
                    return CTTableImpl.this.getTrArray(i);
                }
                
                @Override
                public CTTableRow set(final int i, final CTTableRow o) {
                    final CTTableRow old = CTTableImpl.this.getTrArray(i);
                    CTTableImpl.this.setTrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTableRow o) {
                    CTTableImpl.this.insertNewTr(i).set(o);
                }
                
                @Override
                public CTTableRow remove(final int i) {
                    final CTTableRow old = CTTableImpl.this.getTrArray(i);
                    CTTableImpl.this.removeTr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTableImpl.this.sizeOfTrArray();
                }
            }
            return new TrList();
        }
    }
    
    @Override
    public CTTableRow[] getTrArray() {
        return this.getXmlObjectArray(CTTableImpl.TR$4, new CTTableRow[0]);
    }
    
    @Override
    public CTTableRow getTrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableRow target = null;
            target = (CTTableRow)this.get_store().find_element_user(CTTableImpl.TR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableImpl.TR$4);
        }
    }
    
    @Override
    public void setTrArray(final CTTableRow[] trArray) {
        this.check_orphaned();
        this.arraySetterHelper(trArray, CTTableImpl.TR$4);
    }
    
    @Override
    public void setTrArray(final int i, final CTTableRow tr) {
        this.generatedSetterHelperImpl(tr, CTTableImpl.TR$4, i, (short)2);
    }
    
    @Override
    public CTTableRow insertNewTr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableRow target = null;
            target = (CTTableRow)this.get_store().insert_element_user(CTTableImpl.TR$4, i);
            return target;
        }
    }
    
    @Override
    public CTTableRow addNewTr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableRow target = null;
            target = (CTTableRow)this.get_store().add_element_user(CTTableImpl.TR$4);
            return target;
        }
    }
    
    @Override
    public void removeTr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableImpl.TR$4, i);
        }
    }
    
    static {
        TBLPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblPr");
        TBLGRID$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tblGrid");
        TR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tr");
    }
}
