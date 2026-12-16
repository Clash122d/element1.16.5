// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtension;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExtensionListImpl extends XmlComplexContentImpl implements CTExtensionList
{
    private static final long serialVersionUID = 1L;
    private static final QName EXT$0;
    
    public CTExtensionListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTExtension> getExtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ExtList extends AbstractList<CTExtension>
            {
                @Override
                public CTExtension get(final int i) {
                    return CTExtensionListImpl.this.getExtArray(i);
                }
                
                @Override
                public CTExtension set(final int i, final CTExtension o) {
                    final CTExtension old = CTExtensionListImpl.this.getExtArray(i);
                    CTExtensionListImpl.this.setExtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTExtension o) {
                    CTExtensionListImpl.this.insertNewExt(i).set((XmlObject)o);
                }
                
                @Override
                public CTExtension remove(final int i) {
                    final CTExtension old = CTExtensionListImpl.this.getExtArray(i);
                    CTExtensionListImpl.this.removeExt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTExtensionListImpl.this.sizeOfExtArray();
                }
            }
            return new ExtList();
        }
    }
    
    @Override
    public CTExtension[] getExtArray() {
        return this.getXmlObjectArray(CTExtensionListImpl.EXT$0, new CTExtension[0]);
    }
    
    @Override
    public CTExtension getExtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtension target = null;
            target = (CTExtension)this.get_store().find_element_user(CTExtensionListImpl.EXT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfExtArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExtensionListImpl.EXT$0);
        }
    }
    
    @Override
    public void setExtArray(final CTExtension[] extArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])extArray, CTExtensionListImpl.EXT$0);
    }
    
    @Override
    public void setExtArray(final int i, final CTExtension ext) {
        this.generatedSetterHelperImpl((XmlObject)ext, CTExtensionListImpl.EXT$0, i, (short)2);
    }
    
    @Override
    public CTExtension insertNewExt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtension target = null;
            target = (CTExtension)this.get_store().insert_element_user(CTExtensionListImpl.EXT$0, i);
            return target;
        }
    }
    
    @Override
    public CTExtension addNewExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtension target = null;
            target = (CTExtension)this.get_store().add_element_user(CTExtensionListImpl.EXT$0);
            return target;
        }
    }
    
    @Override
    public void removeExt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExtensionListImpl.EXT$0, i);
        }
    }
    
    static {
        EXT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "ext");
    }
}
