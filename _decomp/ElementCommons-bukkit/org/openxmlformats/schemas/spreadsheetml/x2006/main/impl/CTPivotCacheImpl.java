// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTPivotCache;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPivotCacheImpl extends XmlComplexContentImpl implements CTPivotCache
{
    private static final long serialVersionUID = 1L;
    private static final QName CACHEID$0;
    private static final QName ID$2;
    
    public CTPivotCacheImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getCacheId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheImpl.CACHEID$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetCacheId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheImpl.CACHEID$0);
            return target;
        }
    }
    
    @Override
    public void setCacheId(final long cacheId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheImpl.CACHEID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheImpl.CACHEID$0);
            }
            target.setLongValue(cacheId);
        }
    }
    
    @Override
    public void xsetCacheId(final XmlUnsignedInt cacheId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTPivotCacheImpl.CACHEID$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTPivotCacheImpl.CACHEID$0);
            }
            target.set(cacheId);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheImpl.ID$2);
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
            target = (STRelationshipId)this.get_store().find_attribute_user(CTPivotCacheImpl.ID$2);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPivotCacheImpl.ID$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPivotCacheImpl.ID$2);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTPivotCacheImpl.ID$2);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTPivotCacheImpl.ID$2);
            }
            target.set(id);
        }
    }
    
    static {
        CACHEID$0 = new QName("", "cacheId");
        ID$2 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
    }
}
