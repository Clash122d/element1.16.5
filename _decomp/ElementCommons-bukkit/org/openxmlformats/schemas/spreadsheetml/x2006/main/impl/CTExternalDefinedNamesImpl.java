// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalDefinedName;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalDefinedNames;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExternalDefinedNamesImpl extends XmlComplexContentImpl implements CTExternalDefinedNames
{
    private static final long serialVersionUID = 1L;
    private static final QName DEFINEDNAME$0;
    
    public CTExternalDefinedNamesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTExternalDefinedName> getDefinedNameList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DefinedNameList extends AbstractList<CTExternalDefinedName>
            {
                @Override
                public CTExternalDefinedName get(final int i) {
                    return CTExternalDefinedNamesImpl.this.getDefinedNameArray(i);
                }
                
                @Override
                public CTExternalDefinedName set(final int i, final CTExternalDefinedName o) {
                    final CTExternalDefinedName old = CTExternalDefinedNamesImpl.this.getDefinedNameArray(i);
                    CTExternalDefinedNamesImpl.this.setDefinedNameArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTExternalDefinedName o) {
                    CTExternalDefinedNamesImpl.this.insertNewDefinedName(i).set(o);
                }
                
                @Override
                public CTExternalDefinedName remove(final int i) {
                    final CTExternalDefinedName old = CTExternalDefinedNamesImpl.this.getDefinedNameArray(i);
                    CTExternalDefinedNamesImpl.this.removeDefinedName(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTExternalDefinedNamesImpl.this.sizeOfDefinedNameArray();
                }
            }
            return new DefinedNameList();
        }
    }
    
    @Override
    public CTExternalDefinedName[] getDefinedNameArray() {
        return this.getXmlObjectArray(CTExternalDefinedNamesImpl.DEFINEDNAME$0, new CTExternalDefinedName[0]);
    }
    
    @Override
    public CTExternalDefinedName getDefinedNameArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalDefinedName target = null;
            target = (CTExternalDefinedName)this.get_store().find_element_user(CTExternalDefinedNamesImpl.DEFINEDNAME$0, i);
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
            return this.get_store().count_elements(CTExternalDefinedNamesImpl.DEFINEDNAME$0);
        }
    }
    
    @Override
    public void setDefinedNameArray(final CTExternalDefinedName[] definedNameArray) {
        this.check_orphaned();
        this.arraySetterHelper(definedNameArray, CTExternalDefinedNamesImpl.DEFINEDNAME$0);
    }
    
    @Override
    public void setDefinedNameArray(final int i, final CTExternalDefinedName definedName) {
        this.generatedSetterHelperImpl(definedName, CTExternalDefinedNamesImpl.DEFINEDNAME$0, i, (short)2);
    }
    
    @Override
    public CTExternalDefinedName insertNewDefinedName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalDefinedName target = null;
            target = (CTExternalDefinedName)this.get_store().insert_element_user(CTExternalDefinedNamesImpl.DEFINEDNAME$0, i);
            return target;
        }
    }
    
    @Override
    public CTExternalDefinedName addNewDefinedName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalDefinedName target = null;
            target = (CTExternalDefinedName)this.get_store().add_element_user(CTExternalDefinedNamesImpl.DEFINEDNAME$0);
            return target;
        }
    }
    
    @Override
    public void removeDefinedName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalDefinedNamesImpl.DEFINEDNAME$0, i);
        }
    }
    
    static {
        DEFINEDNAME$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "definedName");
    }
}
