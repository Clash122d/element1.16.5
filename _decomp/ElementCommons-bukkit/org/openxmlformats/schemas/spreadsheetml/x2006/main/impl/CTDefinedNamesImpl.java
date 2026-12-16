// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedName;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedNames;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDefinedNamesImpl extends XmlComplexContentImpl implements CTDefinedNames
{
    private static final long serialVersionUID = 1L;
    private static final QName DEFINEDNAME$0;
    
    public CTDefinedNamesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTDefinedName> getDefinedNameList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DefinedNameList extends AbstractList<CTDefinedName>
            {
                @Override
                public CTDefinedName get(final int i) {
                    return CTDefinedNamesImpl.this.getDefinedNameArray(i);
                }
                
                @Override
                public CTDefinedName set(final int i, final CTDefinedName o) {
                    final CTDefinedName old = CTDefinedNamesImpl.this.getDefinedNameArray(i);
                    CTDefinedNamesImpl.this.setDefinedNameArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDefinedName o) {
                    CTDefinedNamesImpl.this.insertNewDefinedName(i).set(o);
                }
                
                @Override
                public CTDefinedName remove(final int i) {
                    final CTDefinedName old = CTDefinedNamesImpl.this.getDefinedNameArray(i);
                    CTDefinedNamesImpl.this.removeDefinedName(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDefinedNamesImpl.this.sizeOfDefinedNameArray();
                }
            }
            return new DefinedNameList();
        }
    }
    
    @Override
    public CTDefinedName[] getDefinedNameArray() {
        return this.getXmlObjectArray(CTDefinedNamesImpl.DEFINEDNAME$0, new CTDefinedName[0]);
    }
    
    @Override
    public CTDefinedName getDefinedNameArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDefinedName target = null;
            target = (CTDefinedName)this.get_store().find_element_user(CTDefinedNamesImpl.DEFINEDNAME$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDefinedNameArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDefinedNamesImpl.DEFINEDNAME$0);
        }
    }
    
    @Override
    public void setDefinedNameArray(final CTDefinedName[] definedNameArray) {
        this.check_orphaned();
        this.arraySetterHelper(definedNameArray, CTDefinedNamesImpl.DEFINEDNAME$0);
    }
    
    @Override
    public void setDefinedNameArray(final int i, final CTDefinedName definedName) {
        this.generatedSetterHelperImpl(definedName, CTDefinedNamesImpl.DEFINEDNAME$0, i, (short)2);
    }
    
    @Override
    public CTDefinedName insertNewDefinedName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDefinedName target = null;
            target = (CTDefinedName)this.get_store().insert_element_user(CTDefinedNamesImpl.DEFINEDNAME$0, i);
            return target;
        }
    }
    
    @Override
    public CTDefinedName addNewDefinedName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDefinedName target = null;
            target = (CTDefinedName)this.get_store().add_element_user(CTDefinedNamesImpl.DEFINEDNAME$0);
            return target;
        }
    }
    
    @Override
    public void removeDefinedName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDefinedNamesImpl.DEFINEDNAME$0, i);
        }
    }
    
    static {
        DEFINEDNAME$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "definedName");
    }
}
