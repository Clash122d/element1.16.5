// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumFmt;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumFmtImpl extends XmlComplexContentImpl implements CTNumFmt
{
    private static final long serialVersionUID = 1L;
    private static final QName FORMATCODE$0;
    private static final QName SOURCELINKED$2;
    
    public CTNumFmtImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$0);
            return target;
        }
    }
    
    @Override
    public void setFormatCode(final String formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumFmtImpl.FORMATCODE$0);
            }
            target.setStringValue(formatCode);
        }
    }
    
    @Override
    public void xsetFormatCode(final STXstring formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$0);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTNumFmtImpl.FORMATCODE$0);
            }
            target.set(formatCode);
        }
    }
    
    @Override
    public boolean getSourceLinked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.SOURCELINKED$2);
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSourceLinked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNumFmtImpl.SOURCELINKED$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetSourceLinked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTNumFmtImpl.SOURCELINKED$2) != null;
        }
    }
    
    @Override
    public void setSourceLinked(final boolean sourceLinked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.SOURCELINKED$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumFmtImpl.SOURCELINKED$2);
            }
            target.setBooleanValue(sourceLinked);
        }
    }
    
    @Override
    public void xsetSourceLinked(final XmlBoolean sourceLinked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTNumFmtImpl.SOURCELINKED$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTNumFmtImpl.SOURCELINKED$2);
            }
            target.set(sourceLinked);
        }
    }
    
    @Override
    public void unsetSourceLinked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTNumFmtImpl.SOURCELINKED$2);
        }
    }
    
    static {
        FORMATCODE$0 = new QName("", "formatCode");
        SOURCELINKED$2 = new QName("", "sourceLinked");
    }
}
