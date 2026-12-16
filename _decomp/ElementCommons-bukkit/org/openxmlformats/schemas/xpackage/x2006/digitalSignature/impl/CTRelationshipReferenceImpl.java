// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.xpackage.x2006.digitalSignature.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.xpackage.x2006.digitalSignature.CTRelationshipReference;
import org.apache.xmlbeans.impl.values.JavaStringHolderEx;

public class CTRelationshipReferenceImpl extends JavaStringHolderEx implements CTRelationshipReference
{
    private static final long serialVersionUID = 1L;
    private static final QName SOURCEID$0;
    
    public CTRelationshipReferenceImpl(final SchemaType sType) {
        super(sType, true);
    }
    
    protected CTRelationshipReferenceImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
    
    @Override
    public String getSourceId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelationshipReferenceImpl.SOURCEID$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSourceId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRelationshipReferenceImpl.SOURCEID$0);
            return target;
        }
    }
    
    @Override
    public void setSourceId(final String sourceId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRelationshipReferenceImpl.SOURCEID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRelationshipReferenceImpl.SOURCEID$0);
            }
            target.setStringValue(sourceId);
        }
    }
    
    @Override
    public void xsetSourceId(final XmlString sourceId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRelationshipReferenceImpl.SOURCEID$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRelationshipReferenceImpl.SOURCEID$0);
            }
            target.set(sourceId);
        }
    }
    
    static {
        SOURCEID$0 = new QName("", "SourceId");
    }
}
