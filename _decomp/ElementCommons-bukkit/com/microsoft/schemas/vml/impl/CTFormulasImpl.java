// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.vml.CTF;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTFormulas;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFormulasImpl extends XmlComplexContentImpl implements CTFormulas
{
    private static final long serialVersionUID = 1L;
    private static final QName F$0;
    
    public CTFormulasImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTF> getFList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FList extends AbstractList<CTF>
            {
                @Override
                public CTF get(final int i) {
                    return CTFormulasImpl.this.getFArray(i);
                }
                
                @Override
                public CTF set(final int i, final CTF o) {
                    final CTF old = CTFormulasImpl.this.getFArray(i);
                    CTFormulasImpl.this.setFArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTF o) {
                    CTFormulasImpl.this.insertNewF(i).set(o);
                }
                
                @Override
                public CTF remove(final int i) {
                    final CTF old = CTFormulasImpl.this.getFArray(i);
                    CTFormulasImpl.this.removeF(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFormulasImpl.this.sizeOfFArray();
                }
            }
            return new FList();
        }
    }
    
    @Override
    public CTF[] getFArray() {
        return this.getXmlObjectArray(CTFormulasImpl.F$0, new CTF[0]);
    }
    
    @Override
    public CTF getFArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().find_element_user(CTFormulasImpl.F$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFormulasImpl.F$0);
        }
    }
    
    @Override
    public void setFArray(final CTF[] fArray) {
        this.check_orphaned();
        this.arraySetterHelper(fArray, CTFormulasImpl.F$0);
    }
    
    @Override
    public void setFArray(final int i, final CTF f) {
        this.generatedSetterHelperImpl(f, CTFormulasImpl.F$0, i, (short)2);
    }
    
    @Override
    public CTF insertNewF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().insert_element_user(CTFormulasImpl.F$0, i);
            return target;
        }
    }
    
    @Override
    public CTF addNewF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTF target = null;
            target = (CTF)this.get_store().add_element_user(CTFormulasImpl.F$0);
            return target;
        }
    }
    
    @Override
    public void removeF(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFormulasImpl.F$0, i);
        }
    }
    
    static {
        F$0 = new QName("urn:schemas-microsoft-com:vml", "f");
    }
}
