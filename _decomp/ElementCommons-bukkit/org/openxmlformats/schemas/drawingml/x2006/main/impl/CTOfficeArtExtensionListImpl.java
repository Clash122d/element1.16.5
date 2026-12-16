// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtension;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOfficeArtExtensionListImpl extends XmlComplexContentImpl implements CTOfficeArtExtensionList
{
    private static final long serialVersionUID = 1L;
    private static final QName EXT$0;
    
    public CTOfficeArtExtensionListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTOfficeArtExtension> getExtList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ExtList extends AbstractList<CTOfficeArtExtension>
            {
                @Override
                public CTOfficeArtExtension get(final int i) {
                    return CTOfficeArtExtensionListImpl.this.getExtArray(i);
                }
                
                @Override
                public CTOfficeArtExtension set(final int i, final CTOfficeArtExtension o) {
                    final CTOfficeArtExtension old = CTOfficeArtExtensionListImpl.this.getExtArray(i);
                    CTOfficeArtExtensionListImpl.this.setExtArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOfficeArtExtension o) {
                    CTOfficeArtExtensionListImpl.this.insertNewExt(i).set(o);
                }
                
                @Override
                public CTOfficeArtExtension remove(final int i) {
                    final CTOfficeArtExtension old = CTOfficeArtExtensionListImpl.this.getExtArray(i);
                    CTOfficeArtExtensionListImpl.this.removeExt(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTOfficeArtExtensionListImpl.this.sizeOfExtArray();
                }
            }
            return new ExtList();
        }
    }
    
    @Override
    public CTOfficeArtExtension[] getExtArray() {
        return this.getXmlObjectArray(CTOfficeArtExtensionListImpl.EXT$0, new CTOfficeArtExtension[0]);
    }
    
    @Override
    public CTOfficeArtExtension getExtArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtension target = null;
            target = (CTOfficeArtExtension)this.get_store().find_element_user(CTOfficeArtExtensionListImpl.EXT$0, i);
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
            return this.get_store().count_elements(CTOfficeArtExtensionListImpl.EXT$0);
        }
    }
    
    @Override
    public void setExtArray(final CTOfficeArtExtension[] extArray) {
        this.check_orphaned();
        this.arraySetterHelper(extArray, CTOfficeArtExtensionListImpl.EXT$0);
    }
    
    @Override
    public void setExtArray(final int i, final CTOfficeArtExtension ext) {
        this.generatedSetterHelperImpl(ext, CTOfficeArtExtensionListImpl.EXT$0, i, (short)2);
    }
    
    @Override
    public CTOfficeArtExtension insertNewExt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtension target = null;
            target = (CTOfficeArtExtension)this.get_store().insert_element_user(CTOfficeArtExtensionListImpl.EXT$0, i);
            return target;
        }
    }
    
    @Override
    public CTOfficeArtExtension addNewExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtension target = null;
            target = (CTOfficeArtExtension)this.get_store().add_element_user(CTOfficeArtExtensionListImpl.EXT$0);
            return target;
        }
    }
    
    @Override
    public void removeExt(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTOfficeArtExtensionListImpl.EXT$0, i);
        }
    }
    
    static {
        EXT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ext");
    }
}
