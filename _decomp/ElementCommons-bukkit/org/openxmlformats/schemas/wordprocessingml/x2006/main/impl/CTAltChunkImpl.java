// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAltChunkPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAltChunk;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAltChunkImpl extends XmlComplexContentImpl implements CTAltChunk
{
    private static final long serialVersionUID = 1L;
    private static final QName ALTCHUNKPR$0;
    private static final QName ID$2;
    
    public CTAltChunkImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTAltChunkPr getAltChunkPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAltChunkPr target = null;
            target = (CTAltChunkPr)this.get_store().find_element_user(CTAltChunkImpl.ALTCHUNKPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAltChunkPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAltChunkImpl.ALTCHUNKPR$0) != 0;
        }
    }
    
    @Override
    public void setAltChunkPr(final CTAltChunkPr altChunkPr) {
        this.generatedSetterHelperImpl((XmlObject)altChunkPr, CTAltChunkImpl.ALTCHUNKPR$0, 0, (short)1);
    }
    
    @Override
    public CTAltChunkPr addNewAltChunkPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAltChunkPr target = null;
            target = (CTAltChunkPr)this.get_store().add_element_user(CTAltChunkImpl.ALTCHUNKPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetAltChunkPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAltChunkImpl.ALTCHUNKPR$0, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAltChunkImpl.ID$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTAltChunkImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTAltChunkImpl.ID$2) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTAltChunkImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTAltChunkImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTAltChunkImpl.ID$2);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTAltChunkImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTAltChunkImpl.ID$2);
        }
    }
    
    static {
        ALTCHUNKPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "altChunkPr");
        ID$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
