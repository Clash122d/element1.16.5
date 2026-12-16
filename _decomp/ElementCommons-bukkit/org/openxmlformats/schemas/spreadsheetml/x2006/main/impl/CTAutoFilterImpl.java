// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSortState;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFilterColumn;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTAutoFilter;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAutoFilterImpl extends XmlComplexContentImpl implements CTAutoFilter
{
    private static final long serialVersionUID = 1L;
    private static final QName FILTERCOLUMN$0;
    private static final QName SORTSTATE$2;
    private static final QName EXTLST$4;
    private static final QName REF$6;
    
    public CTAutoFilterImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFilterColumn> getFilterColumnList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FilterColumnList extends AbstractList<CTFilterColumn>
            {
                @Override
                public CTFilterColumn get(final int i) {
                    return CTAutoFilterImpl.this.getFilterColumnArray(i);
                }
                
                @Override
                public CTFilterColumn set(final int i, final CTFilterColumn o) {
                    final CTFilterColumn old = CTAutoFilterImpl.this.getFilterColumnArray(i);
                    CTAutoFilterImpl.this.setFilterColumnArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFilterColumn o) {
                    CTAutoFilterImpl.this.insertNewFilterColumn(i).set((XmlObject)o);
                }
                
                @Override
                public CTFilterColumn remove(final int i) {
                    final CTFilterColumn old = CTAutoFilterImpl.this.getFilterColumnArray(i);
                    CTAutoFilterImpl.this.removeFilterColumn(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTAutoFilterImpl.this.sizeOfFilterColumnArray();
                }
            }
            return new FilterColumnList();
        }
    }
    
    @Override
    public CTFilterColumn[] getFilterColumnArray() {
        return this.getXmlObjectArray(CTAutoFilterImpl.FILTERCOLUMN$0, new CTFilterColumn[0]);
    }
    
    @Override
    public CTFilterColumn getFilterColumnArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFilterColumn target = null;
            target = (CTFilterColumn)this.get_store().find_element_user(CTAutoFilterImpl.FILTERCOLUMN$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFilterColumnArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAutoFilterImpl.FILTERCOLUMN$0);
        }
    }
    
    @Override
    public void setFilterColumnArray(final CTFilterColumn[] filterColumnArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])filterColumnArray, CTAutoFilterImpl.FILTERCOLUMN$0);
    }
    
    @Override
    public void setFilterColumnArray(final int i, final CTFilterColumn filterColumn) {
        this.generatedSetterHelperImpl((XmlObject)filterColumn, CTAutoFilterImpl.FILTERCOLUMN$0, i, (short)2);
    }
    
    @Override
    public CTFilterColumn insertNewFilterColumn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFilterColumn target = null;
            target = (CTFilterColumn)this.get_store().insert_element_user(CTAutoFilterImpl.FILTERCOLUMN$0, i);
            return target;
        }
    }
    
    @Override
    public CTFilterColumn addNewFilterColumn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFilterColumn target = null;
            target = (CTFilterColumn)this.get_store().add_element_user(CTAutoFilterImpl.FILTERCOLUMN$0);
            return target;
        }
    }
    
    @Override
    public void removeFilterColumn(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAutoFilterImpl.FILTERCOLUMN$0, i);
        }
    }
    
    @Override
    public CTSortState getSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSortState target = null;
            target = (CTSortState)this.get_store().find_element_user(CTAutoFilterImpl.SORTSTATE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAutoFilterImpl.SORTSTATE$2) != 0;
        }
    }
    
    @Override
    public void setSortState(final CTSortState sortState) {
        this.generatedSetterHelperImpl((XmlObject)sortState, CTAutoFilterImpl.SORTSTATE$2, 0, (short)1);
    }
    
    @Override
    public CTSortState addNewSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSortState target = null;
            target = (CTSortState)this.get_store().add_element_user(CTAutoFilterImpl.SORTSTATE$2);
            return target;
        }
    }
    
    @Override
    public void unsetSortState() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAutoFilterImpl.SORTSTATE$2, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTAutoFilterImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTAutoFilterImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTAutoFilterImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTAutoFilterImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAutoFilterImpl.EXTLST$4, 0);
        }
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAutoFilterImpl.REF$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTAutoFilterImpl.REF$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAutoFilterImpl.REF$6) != null;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAutoFilterImpl.REF$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAutoFilterImpl.REF$6);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTAutoFilterImpl.REF$6);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTAutoFilterImpl.REF$6);
            }
            target.set(ref);
        }
    }
    
    @Override
    public void unsetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAutoFilterImpl.REF$6);
        }
    }
    
    static {
        FILTERCOLUMN$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "filterColumn");
        SORTSTATE$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sortState");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
        REF$6 = new QName("", "ref");
    }
}
