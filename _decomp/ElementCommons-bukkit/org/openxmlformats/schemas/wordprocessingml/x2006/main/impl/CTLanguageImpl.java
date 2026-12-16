// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STLang;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLanguage;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLanguageImpl extends XmlComplexContentImpl implements CTLanguage
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName EASTASIA$2;
    private static final QName BIDI$4;
    
    public CTLanguageImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLanguageImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STLang xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTLanguageImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLanguageImpl.VAL$0) != null;
        }
    }
    
    @Override
    public void setVal(final String val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLanguageImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLanguageImpl.VAL$0);
            }
            target.setStringValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STLang val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTLanguageImpl.VAL$0);
            if (target == null) {
                target = (STLang)this.get_store().add_attribute_user(CTLanguageImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLanguageImpl.VAL$0);
        }
    }
    
    @Override
    public String getEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLanguageImpl.EASTASIA$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STLang xgetEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTLanguageImpl.EASTASIA$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLanguageImpl.EASTASIA$2) != null;
        }
    }
    
    @Override
    public void setEastAsia(final String eastAsia) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLanguageImpl.EASTASIA$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLanguageImpl.EASTASIA$2);
            }
            target.setStringValue(eastAsia);
        }
    }
    
    @Override
    public void xsetEastAsia(final STLang eastAsia) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTLanguageImpl.EASTASIA$2);
            if (target == null) {
                target = (STLang)this.get_store().add_attribute_user(CTLanguageImpl.EASTASIA$2);
            }
            target.set(eastAsia);
        }
    }
    
    @Override
    public void unsetEastAsia() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLanguageImpl.EASTASIA$2);
        }
    }
    
    @Override
    public String getBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLanguageImpl.BIDI$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STLang xgetBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTLanguageImpl.BIDI$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLanguageImpl.BIDI$4) != null;
        }
    }
    
    @Override
    public void setBidi(final String bidi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLanguageImpl.BIDI$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLanguageImpl.BIDI$4);
            }
            target.setStringValue(bidi);
        }
    }
    
    @Override
    public void xsetBidi(final STLang bidi) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLang target = null;
            target = (STLang)this.get_store().find_attribute_user(CTLanguageImpl.BIDI$4);
            if (target == null) {
                target = (STLang)this.get_store().add_attribute_user(CTLanguageImpl.BIDI$4);
            }
            target.set(bidi);
        }
    }
    
    @Override
    public void unsetBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLanguageImpl.BIDI$4);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        EASTASIA$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "eastAsia");
        BIDI$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bidi");
    }
}
