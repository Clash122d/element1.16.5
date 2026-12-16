// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTVideoFile;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTVideoFileImpl extends XmlComplexContentImpl implements CTVideoFile
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName LINK$2;
    private static final QName CONTENTTYPE$4;
    
    public CTVideoFileImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTVideoFileImpl.EXTLST$0, 0);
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
            return this.get_store().count_elements(CTVideoFileImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTVideoFileImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTVideoFileImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTVideoFileImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public String getLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVideoFileImpl.LINK$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTVideoFileImpl.LINK$2);
            return target;
        }
    }
    
    @Override
    public void setLink(final String link) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVideoFileImpl.LINK$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTVideoFileImpl.LINK$2);
            }
            target.setStringValue(link);
        }
    }
    
    @Override
    public void xsetLink(final STRelationshipId link) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTVideoFileImpl.LINK$2);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTVideoFileImpl.LINK$2);
            }
            target.set(link);
        }
    }
    
    @Override
    public String getContentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVideoFileImpl.CONTENTTYPE$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetContentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTVideoFileImpl.CONTENTTYPE$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetContentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTVideoFileImpl.CONTENTTYPE$4) != null;
        }
    }
    
    @Override
    public void setContentType(final String contentType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTVideoFileImpl.CONTENTTYPE$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTVideoFileImpl.CONTENTTYPE$4);
            }
            target.setStringValue(contentType);
        }
    }
    
    @Override
    public void xsetContentType(final XmlString contentType) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTVideoFileImpl.CONTENTTYPE$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTVideoFileImpl.CONTENTTYPE$4);
            }
            target.set(contentType);
        }
    }
    
    @Override
    public void unsetContentType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTVideoFileImpl.CONTENTTYPE$4);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        LINK$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "link");
        CONTENTTYPE$4 = new QName("", "contentType");
    }
}
