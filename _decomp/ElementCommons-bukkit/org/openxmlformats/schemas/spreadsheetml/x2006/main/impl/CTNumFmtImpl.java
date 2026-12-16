// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STNumFmtId;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTNumFmt;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTNumFmtImpl extends XmlComplexContentImpl implements CTNumFmt
{
    private static final long serialVersionUID = 1L;
    private static final QName NUMFMTID$0;
    private static final QName FORMATCODE$2;
    
    public CTNumFmtImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.NUMFMTID$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STNumFmtId xgetNumFmtId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTNumFmtImpl.NUMFMTID$0);
            return target;
        }
    }
    
    @Override
    public void setNumFmtId(final long numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.NUMFMTID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumFmtImpl.NUMFMTID$0);
            }
            target.setLongValue(numFmtId);
        }
    }
    
    @Override
    public void xsetNumFmtId(final STNumFmtId numFmtId) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STNumFmtId target = null;
            target = (STNumFmtId)this.get_store().find_attribute_user(CTNumFmtImpl.NUMFMTID$0);
            if (target == null) {
                target = (STNumFmtId)this.get_store().add_attribute_user(CTNumFmtImpl.NUMFMTID$0);
            }
            target.set(numFmtId);
        }
    }
    
    @Override
    public String getFormatCode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$2);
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
            target = (STXstring)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$2);
            return target;
        }
    }
    
    @Override
    public void setFormatCode(final String formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTNumFmtImpl.FORMATCODE$2);
            }
            target.setStringValue(formatCode);
        }
    }
    
    @Override
    public void xsetFormatCode(final STXstring formatCode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_attribute_user(CTNumFmtImpl.FORMATCODE$2);
            if (target == null) {
                target = (STXstring)this.get_store().add_attribute_user(CTNumFmtImpl.FORMATCODE$2);
            }
            target.set(formatCode);
        }
    }
    
    static {
        NUMFMTID$0 = new QName("", "numFmtId");
        FORMATCODE$2 = new QName("", "formatCode");
    }
}
