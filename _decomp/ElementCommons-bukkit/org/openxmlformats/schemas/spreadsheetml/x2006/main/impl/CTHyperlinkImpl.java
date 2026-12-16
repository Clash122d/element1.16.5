// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHyperlink;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHyperlinkImpl extends XmlComplexContentImpl implements CTHyperlink
{
    private static final long serialVersionUID = 1L;
    private static final QName REF$0;
    private static final QName ID$2;
    private static final QName LOCATION$4;
    private static final QName TOOLTIP$6;
    private static final QName DISPLAY$8;
    
    public CTHyperlinkImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.REF$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTHyperlinkImpl.REF$0);
            return target;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.REF$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.REF$0);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTHyperlinkImpl.REF$0);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTHyperlinkImpl.REF$0);
            }
            target.set(ref);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$2);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.ID$2) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$2);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTHyperlinkImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.ID$2);
        }
    }
    
    @Override
    public String getLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.LOCATION$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTHyperlinkImpl.LOCATION$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.LOCATION$4) != null;
        }
    }
    
    @Override
    public void setLocation(final String location) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.LOCATION$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.LOCATION$4);
            }
            target.setStringValue(location);
        }
    }
    
    @Override
    public void xsetLocation(final STXstring location) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTHyperlinkImpl.LOCATION$4);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTHyperlinkImpl.LOCATION$4);
            }
            target.set(location);
        }
    }
    
    @Override
    public void unsetLocation() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.LOCATION$4);
        }
    }
    
    @Override
    public String getTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$6) != null;
        }
    }
    
    @Override
    public void setTooltip(final String tooltip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.TOOLTIP$6);
            }
            target.setStringValue(tooltip);
        }
    }
    
    @Override
    public void xsetTooltip(final STXstring tooltip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$6);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTHyperlinkImpl.TOOLTIP$6);
            }
            target.set(tooltip);
        }
    }
    
    @Override
    public void unsetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.TOOLTIP$6);
        }
    }
    
    @Override
    public String getDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.DISPLAY$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTHyperlinkImpl.DISPLAY$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.DISPLAY$8) != null;
        }
    }
    
    @Override
    public void setDisplay(final String display) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.DISPLAY$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.DISPLAY$8);
            }
            target.setStringValue(display);
        }
    }
    
    @Override
    public void xsetDisplay(final STXstring display) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTHyperlinkImpl.DISPLAY$8);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTHyperlinkImpl.DISPLAY$8);
            }
            target.set(display);
        }
    }
    
    @Override
    public void unsetDisplay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.DISPLAY$8);
        }
    }
    
    static {
        REF$0 = new QName("", "ref");
        ID$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
        LOCATION$4 = new QName("", "location");
        TOOLTIP$6 = new QName("", "tooltip");
        DISPLAY$8 = new QName("", "display");
    }
}
