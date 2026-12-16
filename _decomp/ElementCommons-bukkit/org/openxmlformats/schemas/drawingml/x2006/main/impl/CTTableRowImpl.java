// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableCell;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableRow;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTableRowImpl extends XmlComplexContentImpl implements CTTableRow
{
    private static final long serialVersionUID = 1L;
    private static final QName TC$0;
    private static final QName EXTLST$2;
    private static final QName H$4;
    
    public CTTableRowImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTableCell> getTcList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TcList extends AbstractList<CTTableCell>
            {
                @Override
                public CTTableCell get(final int i) {
                    return CTTableRowImpl.this.getTcArray(i);
                }
                
                @Override
                public CTTableCell set(final int i, final CTTableCell o) {
                    final CTTableCell old = CTTableRowImpl.this.getTcArray(i);
                    CTTableRowImpl.this.setTcArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTableCell o) {
                    CTTableRowImpl.this.insertNewTc(i).set(o);
                }
                
                @Override
                public CTTableCell remove(final int i) {
                    final CTTableCell old = CTTableRowImpl.this.getTcArray(i);
                    CTTableRowImpl.this.removeTc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTTableRowImpl.this.sizeOfTcArray();
                }
            }
            return new TcList();
        }
    }
    
    @Override
    public CTTableCell[] getTcArray() {
        return this.getXmlObjectArray(CTTableRowImpl.TC$0, new CTTableCell[0]);
    }
    
    @Override
    public CTTableCell getTcArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCell target = null;
            target = (CTTableCell)this.get_store().find_element_user(CTTableRowImpl.TC$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTcArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTableRowImpl.TC$0);
        }
    }
    
    @Override
    public void setTcArray(final CTTableCell[] tcArray) {
        this.check_orphaned();
        this.arraySetterHelper(tcArray, CTTableRowImpl.TC$0);
    }
    
    @Override
    public void setTcArray(final int i, final CTTableCell tc) {
        this.generatedSetterHelperImpl(tc, CTTableRowImpl.TC$0, i, (short)2);
    }
    
    @Override
    public CTTableCell insertNewTc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCell target = null;
            target = (CTTableCell)this.get_store().insert_element_user(CTTableRowImpl.TC$0, i);
            return target;
        }
    }
    
    @Override
    public CTTableCell addNewTc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableCell target = null;
            target = (CTTableCell)this.get_store().add_element_user(CTTableRowImpl.TC$0);
            return target;
        }
    }
    
    @Override
    public void removeTc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableRowImpl.TC$0, i);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTTableRowImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTTableRowImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTableRowImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTTableRowImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTableRowImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public Object getH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableRowImpl.H$4);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STCoordinate xgetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTableRowImpl.H$4);
            return target;
        }
    }
    
    @Override
    public void setH(final Object h) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTableRowImpl.H$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTableRowImpl.H$4);
            }
            target.setObjectValue(h);
        }
    }
    
    @Override
    public void xsetH(final STCoordinate h) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STCoordinate target = null;
            target = (STCoordinate)this.get_store().find_attribute_user(CTTableRowImpl.H$4);
            if (target == null) {
                target = (STCoordinate)this.get_store().add_attribute_user(CTTableRowImpl.H$4);
            }
            target.set(h);
        }
    }
    
    static {
        TC$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tc");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        H$4 = new QName("", "h");
    }
}
