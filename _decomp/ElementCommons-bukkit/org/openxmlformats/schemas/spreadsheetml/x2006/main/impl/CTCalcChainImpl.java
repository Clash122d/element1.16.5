// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcCell;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCalcChain;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCalcChainImpl extends XmlComplexContentImpl implements CTCalcChain
{
    private static final long serialVersionUID = 1L;
    private static final QName C$0;
    private static final QName EXTLST$2;
    
    public CTCalcChainImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTCalcCell> getCList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CList extends AbstractList<CTCalcCell>
            {
                @Override
                public CTCalcCell get(final int i) {
                    return CTCalcChainImpl.this.getCArray(i);
                }
                
                @Override
                public CTCalcCell set(final int i, final CTCalcCell o) {
                    final CTCalcCell old = CTCalcChainImpl.this.getCArray(i);
                    CTCalcChainImpl.this.setCArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCalcCell o) {
                    CTCalcChainImpl.this.insertNewC(i).set(o);
                }
                
                @Override
                public CTCalcCell remove(final int i) {
                    final CTCalcCell old = CTCalcChainImpl.this.getCArray(i);
                    CTCalcChainImpl.this.removeC(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTCalcChainImpl.this.sizeOfCArray();
                }
            }
            return new CList();
        }
    }
    
    @Override
    public CTCalcCell[] getCArray() {
        return this.getXmlObjectArray(CTCalcChainImpl.C$0, new CTCalcCell[0]);
    }
    
    @Override
    public CTCalcCell getCArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalcCell target = null;
            target = (CTCalcCell)this.get_store().find_element_user(CTCalcChainImpl.C$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCalcChainImpl.C$0);
        }
    }
    
    @Override
    public void setCArray(final CTCalcCell[] cArray) {
        this.check_orphaned();
        this.arraySetterHelper(cArray, CTCalcChainImpl.C$0);
    }
    
    @Override
    public void setCArray(final int i, final CTCalcCell c) {
        this.generatedSetterHelperImpl(c, CTCalcChainImpl.C$0, i, (short)2);
    }
    
    @Override
    public CTCalcCell insertNewC(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalcCell target = null;
            target = (CTCalcCell)this.get_store().insert_element_user(CTCalcChainImpl.C$0, i);
            return target;
        }
    }
    
    @Override
    public CTCalcCell addNewC() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCalcCell target = null;
            target = (CTCalcCell)this.get_store().add_element_user(CTCalcChainImpl.C$0);
            return target;
        }
    }
    
    @Override
    public void removeC(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCalcChainImpl.C$0, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTCalcChainImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTCalcChainImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTCalcChainImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTCalcChainImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCalcChainImpl.EXTLST$2, 0);
        }
    }
    
    static {
        C$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "c");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
