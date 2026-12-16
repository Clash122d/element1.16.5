// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlDouble;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STUnsignedIntHex;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTColorImpl extends XmlComplexContentImpl implements CTColor
{
    private static final long serialVersionUID = 1L;
    private static final QName AUTO$0;
    private static final QName INDEXED$2;
    private static final QName RGB$4;
    private static final QName THEME$6;
    private static final QName TINT$8;
    
    public CTColorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.AUTO$0);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColorImpl.AUTO$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.AUTO$0) != null;
        }
    }
    
    @Override
    public void setAuto(final boolean auto) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.AUTO$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.AUTO$0);
            }
            target.setBooleanValue(auto);
        }
    }
    
    @Override
    public void xsetAuto(final XmlBoolean auto) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTColorImpl.AUTO$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTColorImpl.AUTO$0);
            }
            target.set(auto);
        }
    }
    
    @Override
    public void unsetAuto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.AUTO$0);
        }
    }
    
    @Override
    public long getIndexed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.INDEXED$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetIndexed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColorImpl.INDEXED$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetIndexed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.INDEXED$2) != null;
        }
    }
    
    @Override
    public void setIndexed(final long indexed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.INDEXED$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.INDEXED$2);
            }
            target.setLongValue(indexed);
        }
    }
    
    @Override
    public void xsetIndexed(final XmlUnsignedInt indexed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColorImpl.INDEXED$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTColorImpl.INDEXED$2);
            }
            target.set(indexed);
        }
    }
    
    @Override
    public void unsetIndexed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.INDEXED$2);
        }
    }
    
    @Override
    public byte[] getRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.RGB$4);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STUnsignedIntHex xgetRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedIntHex target = null;
            target = (STUnsignedIntHex)this.get_store().find_attribute_user(CTColorImpl.RGB$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.RGB$4) != null;
        }
    }
    
    @Override
    public void setRgb(final byte[] rgb) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.RGB$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.RGB$4);
            }
            target.setByteArrayValue(rgb);
        }
    }
    
    @Override
    public void xsetRgb(final STUnsignedIntHex rgb) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STUnsignedIntHex target = null;
            target = (STUnsignedIntHex)this.get_store().find_attribute_user(CTColorImpl.RGB$4);
            if (target == null) {
                target = (STUnsignedIntHex)this.get_store().add_attribute_user(CTColorImpl.RGB$4);
            }
            target.set(rgb);
        }
    }
    
    @Override
    public void unsetRgb() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.RGB$4);
        }
    }
    
    @Override
    public long getTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEME$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColorImpl.THEME$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.THEME$6) != null;
        }
    }
    
    @Override
    public void setTheme(final long theme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.THEME$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.THEME$6);
            }
            target.setLongValue(theme);
        }
    }
    
    @Override
    public void xsetTheme(final XmlUnsignedInt theme) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTColorImpl.THEME$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTColorImpl.THEME$6);
            }
            target.set(theme);
        }
    }
    
    @Override
    public void unsetTheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.THEME$6);
        }
    }
    
    @Override
    public double getTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.TINT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTColorImpl.TINT$8);
            }
            if (target == null) {
                return 0.0;
            }
            return target.getDoubleValue();
        }
    }
    
    @Override
    public XmlDouble xgetTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTColorImpl.TINT$8);
            if (target == null) {
                target = (XmlDouble)this.get_default_attribute_value(CTColorImpl.TINT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTColorImpl.TINT$8) != null;
        }
    }
    
    @Override
    public void setTint(final double tint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTColorImpl.TINT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTColorImpl.TINT$8);
            }
            target.setDoubleValue(tint);
        }
    }
    
    @Override
    public void xsetTint(final XmlDouble tint) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlDouble target = null;
            target = (XmlDouble)this.get_store().find_attribute_user(CTColorImpl.TINT$8);
            if (target == null) {
                target = (XmlDouble)this.get_store().add_attribute_user(CTColorImpl.TINT$8);
            }
            target.set(tint);
        }
    }
    
    @Override
    public void unsetTint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTColorImpl.TINT$8);
        }
    }
    
    static {
        AUTO$0 = new QName("", "auto");
        INDEXED$2 = new QName("", "indexed");
        RGB$4 = new QName("", "rgb");
        THEME$6 = new QName("", "theme");
        TINT$8 = new QName("", "tint");
    }
}
