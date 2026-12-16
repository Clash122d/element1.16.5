// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOleObject;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOleObjects;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOleObjectsImpl extends XmlComplexContentImpl implements CTOleObjects
{
    private static final long serialVersionUID = 1L;
    private static final QName OLEOBJECT$0;
    
    public CTOleObjectsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTOleObject> getOleObjectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OleObjectList extends AbstractList<CTOleObject>
            {
                @Override
                public CTOleObject get(final int i) {
                    return CTOleObjectsImpl.this.getOleObjectArray(i);
                }
                
                @Override
                public CTOleObject set(final int i, final CTOleObject o) {
                    final CTOleObject old = CTOleObjectsImpl.this.getOleObjectArray(i);
                    CTOleObjectsImpl.this.setOleObjectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOleObject o) {
                    CTOleObjectsImpl.this.insertNewOleObject(i).set(o);
                }
                
                @Override
                public CTOleObject remove(final int i) {
                    final CTOleObject old = CTOleObjectsImpl.this.getOleObjectArray(i);
                    CTOleObjectsImpl.this.removeOleObject(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOleObjectsImpl.this.sizeOfOleObjectArray();
                }
            }
            return new OleObjectList();
        }
    }
    
    @Override
    public CTOleObject[] getOleObjectArray() {
        return this.getXmlObjectArray(CTOleObjectsImpl.OLEOBJECT$0, new CTOleObject[0]);
    }
    
    @Override
    public CTOleObject getOleObjectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObject target = null;
            target = (CTOleObject)this.get_store().find_element_user(CTOleObjectsImpl.OLEOBJECT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOleObjectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTOleObjectsImpl.OLEOBJECT$0);
        }
    }
    
    @Override
    public void setOleObjectArray(final CTOleObject[] oleObjectArray) {
        this.check_orphaned();
        this.arraySetterHelper(oleObjectArray, CTOleObjectsImpl.OLEOBJECT$0);
    }
    
    @Override
    public void setOleObjectArray(final int i, final CTOleObject oleObject) {
        this.generatedSetterHelperImpl(oleObject, CTOleObjectsImpl.OLEOBJECT$0, i, (short)2);
    }
    
    @Override
    public CTOleObject insertNewOleObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObject target = null;
            target = (CTOleObject)this.get_store().insert_element_user(CTOleObjectsImpl.OLEOBJECT$0, i);
            return target;
        }
    }
    
    @Override
    public CTOleObject addNewOleObject() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOleObject target = null;
            target = (CTOleObject)this.get_store().add_element_user(CTOleObjectsImpl.OLEOBJECT$0);
            return target;
        }
    }
    
    @Override
    public void removeOleObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOleObjectsImpl.OLEOBJECT$0, i);
        }
    }
    
    static {
        OLEOBJECT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "oleObject");
    }
}
