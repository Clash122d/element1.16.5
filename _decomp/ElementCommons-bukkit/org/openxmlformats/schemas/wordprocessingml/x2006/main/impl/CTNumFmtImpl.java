// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STNumberFormat;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTNumFmt;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumFmtImpl extends XmlComplexContentImpl implements CTNumFmt
{
    private static final long serialVersionUID = 1L;
    private static final QName VAL$0;
    private static final QName FORMAT$2;
    
    public CTNumFmtImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public STNumberFormat.Enum getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.VAL$0);
            if (target == null) {
                return null;
            }
            return (STNumberFormat.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STNumberFormat xgetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumberFormat target = null;
            target = (STNumberFormat)this.get_store().find_attribute_user(CTNumFmtImpl.VAL$0);
            return target;
        }
    }
    
    @Override
    public void setVal(final STNumberFormat.Enum val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.VAL$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumFmtImpl.VAL$0);
            }
            target.setEnumValue(val);
        }
    }
    
    @Override
    public void xsetVal(final STNumberFormat val) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumberFormat target = null;
            target = (STNumberFormat)this.get_store().find_attribute_user(CTNumFmtImpl.VAL$0);
            if (target == null) {
                target = (STNumberFormat)this.get_store().add_attribute_user(CTNumFmtImpl.VAL$0);
            }
            target.set(val);
        }
    }
    
    @Override
    public String getFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.FORMAT$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTNumFmtImpl.FORMAT$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNumFmtImpl.FORMAT$2) != null;
        }
    }
    
    @Override
    public void setFormat(final String format) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.FORMAT$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumFmtImpl.FORMAT$2);
            }
            target.setStringValue(format);
        }
    }
    
    @Override
    public void xsetFormat(final STString format) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTNumFmtImpl.FORMAT$2);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTNumFmtImpl.FORMAT$2);
            }
            target.set(format);
        }
    }
    
    @Override
    public void unsetFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNumFmtImpl.FORMAT$2);
        }
    }
    
    static {
        VAL$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "val");
        FORMAT$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "format");
    }
}
