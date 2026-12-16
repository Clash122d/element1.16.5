// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLCommonMediaNodeData;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLMediaNodeVideo;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLMediaNodeVideoImpl extends XmlComplexContentImpl implements CTTLMediaNodeVideo
{
    private static final long serialVersionUID = 1L;
    private static final QName CMEDIANODE$0;
    private static final QName FULLSCRN$2;
    
    public CTTLMediaNodeVideoImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTLCommonMediaNodeData getCMediaNode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommonMediaNodeData target = null;
            target = (CTTLCommonMediaNodeData)this.get_store().find_element_user(CTTLMediaNodeVideoImpl.CMEDIANODE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCMediaNode(final CTTLCommonMediaNodeData cMediaNode) {
        this.generatedSetterHelperImpl(cMediaNode, CTTLMediaNodeVideoImpl.CMEDIANODE$0, 0, (short)1);
    }
    
    @Override
    public CTTLCommonMediaNodeData addNewCMediaNode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLCommonMediaNodeData target = null;
            target = (CTTLCommonMediaNodeData)this.get_store().add_element_user(CTTLMediaNodeVideoImpl.CMEDIANODE$0);
            return target;
        }
    }
    
    @Override
    public boolean getFullScrn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFullScrn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFullScrn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTLMediaNodeVideoImpl.FULLSCRN$2) != null;
        }
    }
    
    @Override
    public void setFullScrn(final boolean fullScrn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            }
            target.setBooleanValue(fullScrn);
        }
    }
    
    @Override
    public void xsetFullScrn(final XmlBoolean fullScrn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTTLMediaNodeVideoImpl.FULLSCRN$2);
            }
            target.set(fullScrn);
        }
    }
    
    @Override
    public void unsetFullScrn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTLMediaNodeVideoImpl.FULLSCRN$2);
        }
    }
    
    static {
        CMEDIANODE$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cMediaNode");
        FULLSCRN$2 = new QName("", "fullScrn");
    }
}
