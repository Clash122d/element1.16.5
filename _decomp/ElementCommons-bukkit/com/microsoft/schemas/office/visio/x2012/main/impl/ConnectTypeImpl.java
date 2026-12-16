// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.office.visio.x2012.main.impl;

import org.apache.xmlbeans.XmlInt;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.office.visio.x2012.main.ConnectType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class ConnectTypeImpl extends XmlComplexContentImpl implements ConnectType
{
    private static final long serialVersionUID = 1L;
    private static final QName FROMSHEET$0;
    private static final QName FROMCELL$2;
    private static final QName FROMPART$4;
    private static final QName TOSHEET$6;
    private static final QName TOCELL$8;
    private static final QName TOPART$10;
    
    public ConnectTypeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public long getFromSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.FROMSHEET$0);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetFromSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ConnectTypeImpl.FROMSHEET$0);
            return target;
        }
    }
    
    @Override
    public void setFromSheet(final long fromSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.FROMSHEET$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ConnectTypeImpl.FROMSHEET$0);
            }
            target.setLongValue(fromSheet);
        }
    }
    
    @Override
    public void xsetFromSheet(final XmlUnsignedInt fromSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ConnectTypeImpl.FROMSHEET$0);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(ConnectTypeImpl.FROMSHEET$0);
            }
            target.set(fromSheet);
        }
    }
    
    @Override
    public String getFromCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.FROMCELL$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetFromCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ConnectTypeImpl.FROMCELL$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetFromCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ConnectTypeImpl.FROMCELL$2) != null;
        }
    }
    
    @Override
    public void setFromCell(final String fromCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.FROMCELL$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ConnectTypeImpl.FROMCELL$2);
            }
            target.setStringValue(fromCell);
        }
    }
    
    @Override
    public void xsetFromCell(final XmlString fromCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ConnectTypeImpl.FROMCELL$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(ConnectTypeImpl.FROMCELL$2);
            }
            target.set(fromCell);
        }
    }
    
    @Override
    public void unsetFromCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ConnectTypeImpl.FROMCELL$2);
        }
    }
    
    @Override
    public int getFromPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.FROMPART$4);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetFromPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(ConnectTypeImpl.FROMPART$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetFromPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ConnectTypeImpl.FROMPART$4) != null;
        }
    }
    
    @Override
    public void setFromPart(final int fromPart) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.FROMPART$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ConnectTypeImpl.FROMPART$4);
            }
            target.setIntValue(fromPart);
        }
    }
    
    @Override
    public void xsetFromPart(final XmlInt fromPart) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(ConnectTypeImpl.FROMPART$4);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(ConnectTypeImpl.FROMPART$4);
            }
            target.set(fromPart);
        }
    }
    
    @Override
    public void unsetFromPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ConnectTypeImpl.FROMPART$4);
        }
    }
    
    @Override
    public long getToSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.TOSHEET$6);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public XmlUnsignedInt xgetToSheet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ConnectTypeImpl.TOSHEET$6);
            return target;
        }
    }
    
    @Override
    public void setToSheet(final long toSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.TOSHEET$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ConnectTypeImpl.TOSHEET$6);
            }
            target.setLongValue(toSheet);
        }
    }
    
    @Override
    public void xsetToSheet(final XmlUnsignedInt toSheet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlUnsignedInt target = null;
            target = (XmlUnsignedInt)this.get_store().find_attribute_user(ConnectTypeImpl.TOSHEET$6);
            if (target == null) {
                target = (XmlUnsignedInt)this.get_store().add_attribute_user(ConnectTypeImpl.TOSHEET$6);
            }
            target.set(toSheet);
        }
    }
    
    @Override
    public String getToCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.TOCELL$8);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetToCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ConnectTypeImpl.TOCELL$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetToCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ConnectTypeImpl.TOCELL$8) != null;
        }
    }
    
    @Override
    public void setToCell(final String toCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.TOCELL$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ConnectTypeImpl.TOCELL$8);
            }
            target.setStringValue(toCell);
        }
    }
    
    @Override
    public void xsetToCell(final XmlString toCell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(ConnectTypeImpl.TOCELL$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(ConnectTypeImpl.TOCELL$8);
            }
            target.set(toCell);
        }
    }
    
    @Override
    public void unsetToCell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ConnectTypeImpl.TOCELL$8);
        }
    }
    
    @Override
    public int getToPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.TOPART$10);
            if (target == null) {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    @Override
    public XmlInt xgetToPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(ConnectTypeImpl.TOPART$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetToPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(ConnectTypeImpl.TOPART$10) != null;
        }
    }
    
    @Override
    public void setToPart(final int toPart) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(ConnectTypeImpl.TOPART$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(ConnectTypeImpl.TOPART$10);
            }
            target.setIntValue(toPart);
        }
    }
    
    @Override
    public void xsetToPart(final XmlInt toPart) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInt target = null;
            target = (XmlInt)this.get_store().find_attribute_user(ConnectTypeImpl.TOPART$10);
            if (target == null) {
                target = (XmlInt)this.get_store().add_attribute_user(ConnectTypeImpl.TOPART$10);
            }
            target.set(toPart);
        }
    }
    
    @Override
    public void unsetToPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(ConnectTypeImpl.TOPART$10);
        }
    }
    
    static {
        FROMSHEET$0 = new QName("", "FromSheet");
        FROMCELL$2 = new QName("", "FromCell");
        FROMPART$4 = new QName("", "FromPart");
        TOSHEET$6 = new QName("", "ToSheet");
        TOCELL$8 = new QName("", "ToCell");
        TOPART$10 = new QName("", "ToPart");
    }
}
