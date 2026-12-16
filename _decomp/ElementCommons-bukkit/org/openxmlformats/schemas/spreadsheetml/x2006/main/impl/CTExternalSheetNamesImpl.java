// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalSheetName;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalSheetNames;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExternalSheetNamesImpl extends XmlComplexContentImpl implements CTExternalSheetNames
{
    private static final long serialVersionUID = 1L;
    private static final QName SHEETNAME$0;
    
    public CTExternalSheetNamesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTExternalSheetName> getSheetNameList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SheetNameList extends AbstractList<CTExternalSheetName>
            {
                @Override
                public CTExternalSheetName get(final int i) {
                    return CTExternalSheetNamesImpl.this.getSheetNameArray(i);
                }
                
                @Override
                public CTExternalSheetName set(final int i, final CTExternalSheetName o) {
                    final CTExternalSheetName old = CTExternalSheetNamesImpl.this.getSheetNameArray(i);
                    CTExternalSheetNamesImpl.this.setSheetNameArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTExternalSheetName o) {
                    CTExternalSheetNamesImpl.this.insertNewSheetName(i).set(o);
                }
                
                @Override
                public CTExternalSheetName remove(final int i) {
                    final CTExternalSheetName old = CTExternalSheetNamesImpl.this.getSheetNameArray(i);
                    CTExternalSheetNamesImpl.this.removeSheetName(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTExternalSheetNamesImpl.this.sizeOfSheetNameArray();
                }
            }
            return new SheetNameList();
        }
    }
    
    @Override
    public CTExternalSheetName[] getSheetNameArray() {
        return this.getXmlObjectArray(CTExternalSheetNamesImpl.SHEETNAME$0, new CTExternalSheetName[0]);
    }
    
    @Override
    public CTExternalSheetName getSheetNameArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalSheetName target = null;
            target = (CTExternalSheetName)this.get_store().find_element_user(CTExternalSheetNamesImpl.SHEETNAME$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSheetNameArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalSheetNamesImpl.SHEETNAME$0);
        }
    }
    
    @Override
    public void setSheetNameArray(final CTExternalSheetName[] sheetNameArray) {
        this.check_orphaned();
        this.arraySetterHelper(sheetNameArray, CTExternalSheetNamesImpl.SHEETNAME$0);
    }
    
    @Override
    public void setSheetNameArray(final int i, final CTExternalSheetName sheetName) {
        this.generatedSetterHelperImpl(sheetName, CTExternalSheetNamesImpl.SHEETNAME$0, i, (short)2);
    }
    
    @Override
    public CTExternalSheetName insertNewSheetName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalSheetName target = null;
            target = (CTExternalSheetName)this.get_store().insert_element_user(CTExternalSheetNamesImpl.SHEETNAME$0, i);
            return target;
        }
    }
    
    @Override
    public CTExternalSheetName addNewSheetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalSheetName target = null;
            target = (CTExternalSheetName)this.get_store().add_element_user(CTExternalSheetNamesImpl.SHEETNAME$0);
            return target;
        }
    }
    
    @Override
    public void removeSheetName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalSheetNamesImpl.SHEETNAME$0, i);
        }
    }
    
    static {
        SHEETNAME$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sheetName");
    }
}
