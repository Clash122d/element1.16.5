// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDisplacedByCustomXml;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPerm;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPermImpl extends XmlComplexContentImpl implements CTPerm
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName DISPLACEDBYCUSTOMXML$2;
    
    public CTPermImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermImpl.ID$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTPermImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPermImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTPermImpl.ID$0);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTPermImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public STDisplacedByCustomXml.Enum getDisplacedByCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermImpl.DISPLACEDBYCUSTOMXML$2);
            if (target == null) {
                return null;
            }
            return (STDisplacedByCustomXml.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STDisplacedByCustomXml xgetDisplacedByCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDisplacedByCustomXml target = null;
            target = (STDisplacedByCustomXml)this.get_store().find_attribute_user(CTPermImpl.DISPLACEDBYCUSTOMXML$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetDisplacedByCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPermImpl.DISPLACEDBYCUSTOMXML$2) != null;
        }
    }
    
    @Override
    public void setDisplacedByCustomXml(final STDisplacedByCustomXml.Enum displacedByCustomXml) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPermImpl.DISPLACEDBYCUSTOMXML$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPermImpl.DISPLACEDBYCUSTOMXML$2);
            }
            target.setEnumValue((StringEnumAbstractBase)displacedByCustomXml);
        }
    }
    
    @Override
    public void xsetDisplacedByCustomXml(final STDisplacedByCustomXml displacedByCustomXml) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDisplacedByCustomXml target = null;
            target = (STDisplacedByCustomXml)this.get_store().find_attribute_user(CTPermImpl.DISPLACEDBYCUSTOMXML$2);
            if (target == null) {
                target = (STDisplacedByCustomXml)this.get_store().add_attribute_user(CTPermImpl.DISPLACEDBYCUSTOMXML$2);
            }
            target.set((XmlObject)displacedByCustomXml);
        }
    }
    
    @Override
    public void unsetDisplacedByCustomXml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPermImpl.DISPLACEDBYCUSTOMXML$2);
        }
    }
    
    static {
        ID$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "id");
        DISPLACEDBYCUSTOMXML$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "displacedByCustomXml");
    }
}
