// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIgnoredError;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIgnoredErrors;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTIgnoredErrorsImpl extends XmlComplexContentImpl implements CTIgnoredErrors
{
    private static final long serialVersionUID = 1L;
    private static final QName IGNOREDERROR$0;
    private static final QName EXTLST$2;
    
    public CTIgnoredErrorsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTIgnoredError> getIgnoredErrorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class IgnoredErrorList extends AbstractList<CTIgnoredError>
            {
                @Override
                public CTIgnoredError get(final int i) {
                    return CTIgnoredErrorsImpl.this.getIgnoredErrorArray(i);
                }
                
                @Override
                public CTIgnoredError set(final int i, final CTIgnoredError o) {
                    final CTIgnoredError old = CTIgnoredErrorsImpl.this.getIgnoredErrorArray(i);
                    CTIgnoredErrorsImpl.this.setIgnoredErrorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTIgnoredError o) {
                    CTIgnoredErrorsImpl.this.insertNewIgnoredError(i).set(o);
                }
                
                @Override
                public CTIgnoredError remove(final int i) {
                    final CTIgnoredError old = CTIgnoredErrorsImpl.this.getIgnoredErrorArray(i);
                    CTIgnoredErrorsImpl.this.removeIgnoredError(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTIgnoredErrorsImpl.this.sizeOfIgnoredErrorArray();
                }
            }
            return new IgnoredErrorList();
        }
    }
    
    @Override
    public CTIgnoredError[] getIgnoredErrorArray() {
        return this.getXmlObjectArray(CTIgnoredErrorsImpl.IGNOREDERROR$0, new CTIgnoredError[0]);
    }
    
    @Override
    public CTIgnoredError getIgnoredErrorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIgnoredError target = null;
            target = (CTIgnoredError)this.get_store().find_element_user(CTIgnoredErrorsImpl.IGNOREDERROR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfIgnoredErrorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTIgnoredErrorsImpl.IGNOREDERROR$0);
        }
    }
    
    @Override
    public void setIgnoredErrorArray(final CTIgnoredError[] ignoredErrorArray) {
        this.check_orphaned();
        this.arraySetterHelper(ignoredErrorArray, CTIgnoredErrorsImpl.IGNOREDERROR$0);
    }
    
    @Override
    public void setIgnoredErrorArray(final int i, final CTIgnoredError ignoredError) {
        this.generatedSetterHelperImpl(ignoredError, CTIgnoredErrorsImpl.IGNOREDERROR$0, i, (short)2);
    }
    
    @Override
    public CTIgnoredError insertNewIgnoredError(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIgnoredError target = null;
            target = (CTIgnoredError)this.get_store().insert_element_user(CTIgnoredErrorsImpl.IGNOREDERROR$0, i);
            return target;
        }
    }
    
    @Override
    public CTIgnoredError addNewIgnoredError() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIgnoredError target = null;
            target = (CTIgnoredError)this.get_store().add_element_user(CTIgnoredErrorsImpl.IGNOREDERROR$0);
            return target;
        }
    }
    
    @Override
    public void removeIgnoredError(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTIgnoredErrorsImpl.IGNOREDERROR$0, i);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTIgnoredErrorsImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTIgnoredErrorsImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTIgnoredErrorsImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTIgnoredErrorsImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTIgnoredErrorsImpl.EXTLST$2, 0);
        }
    }
    
    static {
        IGNOREDERROR$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "ignoredError");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extLst");
    }
}
