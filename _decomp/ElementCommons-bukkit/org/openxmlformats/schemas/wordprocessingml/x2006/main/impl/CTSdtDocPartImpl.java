// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSdtDocPart;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSdtDocPartImpl extends XmlComplexContentImpl implements CTSdtDocPart
{
    private static final long serialVersionUID = 1L;
    private static final QName DOCPARTGALLERY$0;
    private static final QName DOCPARTCATEGORY$2;
    private static final QName DOCPARTUNIQUE$4;
    
    public CTSdtDocPartImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTString getDocPartGallery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSdtDocPartImpl.DOCPARTGALLERY$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocPartGallery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtDocPartImpl.DOCPARTGALLERY$0) != 0;
        }
    }
    
    @Override
    public void setDocPartGallery(final CTString docPartGallery) {
        this.generatedSetterHelperImpl(docPartGallery, CTSdtDocPartImpl.DOCPARTGALLERY$0, 0, (short)1);
    }
    
    @Override
    public CTString addNewDocPartGallery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSdtDocPartImpl.DOCPARTGALLERY$0);
            return target;
        }
    }
    
    @Override
    public void unsetDocPartGallery() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtDocPartImpl.DOCPARTGALLERY$0, 0);
        }
    }
    
    @Override
    public CTString getDocPartCategory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTSdtDocPartImpl.DOCPARTCATEGORY$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocPartCategory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtDocPartImpl.DOCPARTCATEGORY$2) != 0;
        }
    }
    
    @Override
    public void setDocPartCategory(final CTString docPartCategory) {
        this.generatedSetterHelperImpl(docPartCategory, CTSdtDocPartImpl.DOCPARTCATEGORY$2, 0, (short)1);
    }
    
    @Override
    public CTString addNewDocPartCategory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTSdtDocPartImpl.DOCPARTCATEGORY$2);
            return target;
        }
    }
    
    @Override
    public void unsetDocPartCategory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtDocPartImpl.DOCPARTCATEGORY$2, 0);
        }
    }
    
    @Override
    public CTOnOff getDocPartUnique() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSdtDocPartImpl.DOCPARTUNIQUE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocPartUnique() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSdtDocPartImpl.DOCPARTUNIQUE$4) != 0;
        }
    }
    
    @Override
    public void setDocPartUnique(final CTOnOff docPartUnique) {
        this.generatedSetterHelperImpl(docPartUnique, CTSdtDocPartImpl.DOCPARTUNIQUE$4, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewDocPartUnique() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSdtDocPartImpl.DOCPARTUNIQUE$4);
            return target;
        }
    }
    
    @Override
    public void unsetDocPartUnique() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSdtDocPartImpl.DOCPARTUNIQUE$4, 0);
        }
    }
    
    static {
        DOCPARTGALLERY$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docPartGallery");
        DOCPARTCATEGORY$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docPartCategory");
        DOCPARTUNIQUE$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docPartUnique");
    }
}
