// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STShortHexNumber;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSym;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSymImpl extends XmlComplexContentImpl implements CTSym
{
    private static final long serialVersionUID = 1L;
    private static final QName FONT$0;
    private static final QName CHAR$2;
    
    public CTSymImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSymImpl.FONT$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTSymImpl.FONT$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSymImpl.FONT$0) != null;
        }
    }
    
    @Override
    public void setFont(final String font) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSymImpl.FONT$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSymImpl.FONT$0);
            }
            target.setStringValue(font);
        }
    }
    
    @Override
    public void xsetFont(final STString font) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTSymImpl.FONT$0);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTSymImpl.FONT$0);
            }
            target.set(font);
        }
    }
    
    @Override
    public void unsetFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSymImpl.FONT$0);
        }
    }
    
    @Override
    public byte[] getChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSymImpl.CHAR$2);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STShortHexNumber xgetChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShortHexNumber target = null;
            target = (STShortHexNumber)this.get_store().find_attribute_user(CTSymImpl.CHAR$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSymImpl.CHAR$2) != null;
        }
    }
    
    @Override
    public void setChar(final byte[] xchar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSymImpl.CHAR$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSymImpl.CHAR$2);
            }
            target.setByteArrayValue(xchar);
        }
    }
    
    @Override
    public void xsetChar(final STShortHexNumber xchar) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STShortHexNumber target = null;
            target = (STShortHexNumber)this.get_store().find_attribute_user(CTSymImpl.CHAR$2);
            if (target == null) {
                target = (STShortHexNumber)this.get_store().add_attribute_user(CTSymImpl.CHAR$2);
            }
            target.set((XmlObject)xchar);
        }
    }
    
    @Override
    public void unsetChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSymImpl.CHAR$2);
        }
    }
    
    static {
        FONT$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "font");
        CHAR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "char");
    }
}
