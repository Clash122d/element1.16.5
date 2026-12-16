// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalReference;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTExternalReferences;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTExternalReferencesImpl extends XmlComplexContentImpl implements CTExternalReferences
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTERNALREFERENCE$0;
    
    public CTExternalReferencesImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTExternalReference> getExternalReferenceList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ExternalReferenceList extends AbstractList<CTExternalReference>
            {
                @Override
                public CTExternalReference get(final int i) {
                    return CTExternalReferencesImpl.this.getExternalReferenceArray(i);
                }
                
                @Override
                public CTExternalReference set(final int i, final CTExternalReference o) {
                    final CTExternalReference old = CTExternalReferencesImpl.this.getExternalReferenceArray(i);
                    CTExternalReferencesImpl.this.setExternalReferenceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTExternalReference o) {
                    CTExternalReferencesImpl.this.insertNewExternalReference(i).set(o);
                }
                
                @Override
                public CTExternalReference remove(final int i) {
                    final CTExternalReference old = CTExternalReferencesImpl.this.getExternalReferenceArray(i);
                    CTExternalReferencesImpl.this.removeExternalReference(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTExternalReferencesImpl.this.sizeOfExternalReferenceArray();
                }
            }
            return new ExternalReferenceList();
        }
    }
    
    @Override
    public CTExternalReference[] getExternalReferenceArray() {
        return this.getXmlObjectArray(CTExternalReferencesImpl.EXTERNALREFERENCE$0, new CTExternalReference[0]);
    }
    
    @Override
    public CTExternalReference getExternalReferenceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalReference target = null;
            target = (CTExternalReference)this.get_store().find_element_user(CTExternalReferencesImpl.EXTERNALREFERENCE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfExternalReferenceArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTExternalReferencesImpl.EXTERNALREFERENCE$0);
        }
    }
    
    @Override
    public void setExternalReferenceArray(final CTExternalReference[] externalReferenceArray) {
        this.check_orphaned();
        this.arraySetterHelper(externalReferenceArray, CTExternalReferencesImpl.EXTERNALREFERENCE$0);
    }
    
    @Override
    public void setExternalReferenceArray(final int i, final CTExternalReference externalReference) {
        this.generatedSetterHelperImpl(externalReference, CTExternalReferencesImpl.EXTERNALREFERENCE$0, i, (short)2);
    }
    
    @Override
    public CTExternalReference insertNewExternalReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalReference target = null;
            target = (CTExternalReference)this.get_store().insert_element_user(CTExternalReferencesImpl.EXTERNALREFERENCE$0, i);
            return target;
        }
    }
    
    @Override
    public CTExternalReference addNewExternalReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExternalReference target = null;
            target = (CTExternalReference)this.get_store().add_element_user(CTExternalReferencesImpl.EXTERNALREFERENCE$0);
            return target;
        }
    }
    
    @Override
    public void removeExternalReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTExternalReferencesImpl.EXTERNALREFERENCE$0, i);
        }
    }
    
    static {
        EXTERNALREFERENCE$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "externalReference");
    }
}
