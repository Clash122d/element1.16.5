// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STRef;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTLocation;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLocationImpl extends XmlComplexContentImpl implements CTLocation
{
    private static final long serialVersionUID = 1L;
    private static final QName REF$0;
    private static final QName FIRSTHEADERROW$2;
    private static final QName FIRSTDATAROW$4;
    private static final QName FIRSTDATACOL$6;
    private static final QName ROWPAGECOUNT$8;
    private static final QName COLPAGECOUNT$10;
    
    public CTLocationImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.REF$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRef xgetRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTLocationImpl.REF$0);
            return target;
        }
    }
    
    @Override
    public void setRef(final String ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.REF$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLocationImpl.REF$0);
            }
            target.setStringValue(ref);
        }
    }
    
    @Override
    public void xsetRef(final STRef ref) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRef target = null;
            target = (STRef)this.get_store().find_attribute_user(CTLocationImpl.REF$0);
            if (target == null) {
                target = (STRef)this.get_store().add_attribute_user(CTLocationImpl.REF$0);
            }
            target.set(ref);
        }
    }
    
    @Override
    public long getFirstHeaderRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.FIRSTHEADERROW$2);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFirstHeaderRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.FIRSTHEADERROW$2);
            return target;
        }
    }
    
    @Override
    public void setFirstHeaderRow(final long firstHeaderRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.FIRSTHEADERROW$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLocationImpl.FIRSTHEADERROW$2);
            }
            target.setLongValue(firstHeaderRow);
        }
    }
    
    @Override
    public void xsetFirstHeaderRow(final XmlUnsignedInt firstHeaderRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.FIRSTHEADERROW$2);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTLocationImpl.FIRSTHEADERROW$2);
            }
            target.set(firstHeaderRow);
        }
    }
    
    @Override
    public long getFirstDataRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATAROW$4);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFirstDataRow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATAROW$4);
            return target;
        }
    }
    
    @Override
    public void setFirstDataRow(final long firstDataRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATAROW$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLocationImpl.FIRSTDATAROW$4);
            }
            target.setLongValue(firstDataRow);
        }
    }
    
    @Override
    public void xsetFirstDataRow(final XmlUnsignedInt firstDataRow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATAROW$4);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTLocationImpl.FIRSTDATAROW$4);
            }
            target.set(firstDataRow);
        }
    }
    
    @Override
    public long getFirstDataCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATACOL$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFirstDataCol() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATACOL$6);
            return target;
        }
    }
    
    @Override
    public void setFirstDataCol(final long firstDataCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATACOL$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLocationImpl.FIRSTDATACOL$6);
            }
            target.setLongValue(firstDataCol);
        }
    }
    
    @Override
    public void xsetFirstDataCol(final XmlUnsignedInt firstDataCol) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.FIRSTDATACOL$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTLocationImpl.FIRSTDATACOL$6);
            }
            target.set(firstDataCol);
        }
    }
    
    @Override
    public long getRowPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.ROWPAGECOUNT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTLocationImpl.ROWPAGECOUNT$8);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetRowPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.ROWPAGECOUNT$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTLocationImpl.ROWPAGECOUNT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRowPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLocationImpl.ROWPAGECOUNT$8) != null;
        }
    }
    
    @Override
    public void setRowPageCount(final long rowPageCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.ROWPAGECOUNT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLocationImpl.ROWPAGECOUNT$8);
            }
            target.setLongValue(rowPageCount);
        }
    }
    
    @Override
    public void xsetRowPageCount(final XmlUnsignedInt rowPageCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.ROWPAGECOUNT$8);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTLocationImpl.ROWPAGECOUNT$8);
            }
            target.set(rowPageCount);
        }
    }
    
    @Override
    public void unsetRowPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLocationImpl.ROWPAGECOUNT$8);
        }
    }
    
    @Override
    public long getColPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.COLPAGECOUNT$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTLocationImpl.COLPAGECOUNT$10);
            }
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetColPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.COLPAGECOUNT$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_default_attribute_value(CTLocationImpl.COLPAGECOUNT$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetColPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLocationImpl.COLPAGECOUNT$10) != null;
        }
    }
    
    @Override
    public void setColPageCount(final long colPageCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLocationImpl.COLPAGECOUNT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLocationImpl.COLPAGECOUNT$10);
            }
            target.setLongValue(colPageCount);
        }
    }
    
    @Override
    public void xsetColPageCount(final XmlUnsignedInt colPageCount) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(CTLocationImpl.COLPAGECOUNT$10);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(CTLocationImpl.COLPAGECOUNT$10);
            }
            target.set(colPageCount);
        }
    }
    
    @Override
    public void unsetColPageCount() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLocationImpl.COLPAGECOUNT$10);
        }
    }
    
    static {
        REF$0 = new QName("", "ref");
        FIRSTHEADERROW$2 = new QName("", "firstHeaderRow");
        FIRSTDATAROW$4 = new QName("", "firstDataRow");
        FIRSTDATACOL$6 = new QName("", "firstDataCol");
        ROWPAGECOUNT$8 = new QName("", "rowPageCount");
        COLPAGECOUNT$10 = new QName("", "colPageCount");
    }
}
