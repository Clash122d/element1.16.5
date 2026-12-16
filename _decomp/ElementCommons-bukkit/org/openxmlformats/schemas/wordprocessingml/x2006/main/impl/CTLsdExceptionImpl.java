// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumber;
import java.math.BigInteger;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLsdException;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLsdExceptionImpl extends XmlComplexContentImpl implements CTLsdException
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
    private static final QName LOCKED$2;
    private static final QName UIPRIORITY$4;
    private static final QName SEMIHIDDEN$6;
    private static final QName UNHIDEWHENUSED$8;
    private static final QName QFORMAT$10;
    
    public CTLsdExceptionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.NAME$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STString xgetName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTLsdExceptionImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void setName(final String name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.NAME$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLsdExceptionImpl.NAME$0);
            }
            target.setStringValue(name);
        }
    }
    
    @Override
    public void xsetName(final STString name) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STString target = null;
            target = (STString)this.get_store().find_attribute_user(CTLsdExceptionImpl.NAME$0);
            if (target == null) {
                target = (STString)this.get_store().add_attribute_user(CTLsdExceptionImpl.NAME$0);
            }
            target.set(name);
        }
    }
    
    @Override
    public Object getLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.LOCKED$2);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.LOCKED$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLsdExceptionImpl.LOCKED$2) != null;
        }
    }
    
    @Override
    public void setLocked(final Object locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.LOCKED$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLsdExceptionImpl.LOCKED$2);
            }
            target.setObjectValue(locked);
        }
    }
    
    @Override
    public void xsetLocked(final STOnOff locked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.LOCKED$2);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLsdExceptionImpl.LOCKED$2);
            }
            target.set(locked);
        }
    }
    
    @Override
    public void unsetLocked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLsdExceptionImpl.LOCKED$2);
        }
    }
    
    @Override
    public BigInteger getUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.UIPRIORITY$4);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDecimalNumber xgetUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLsdExceptionImpl.UIPRIORITY$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLsdExceptionImpl.UIPRIORITY$4) != null;
        }
    }
    
    @Override
    public void setUiPriority(final BigInteger uiPriority) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.UIPRIORITY$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLsdExceptionImpl.UIPRIORITY$4);
            }
            target.setBigIntegerValue(uiPriority);
        }
    }
    
    @Override
    public void xsetUiPriority(final STDecimalNumber uiPriority) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDecimalNumber target = null;
            target = (STDecimalNumber)this.get_store().find_attribute_user(CTLsdExceptionImpl.UIPRIORITY$4);
            if (target == null) {
                target = (STDecimalNumber)this.get_store().add_attribute_user(CTLsdExceptionImpl.UIPRIORITY$4);
            }
            target.set(uiPriority);
        }
    }
    
    @Override
    public void unsetUiPriority() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLsdExceptionImpl.UIPRIORITY$4);
        }
    }
    
    @Override
    public Object getSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.SEMIHIDDEN$6);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.SEMIHIDDEN$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLsdExceptionImpl.SEMIHIDDEN$6) != null;
        }
    }
    
    @Override
    public void setSemiHidden(final Object semiHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.SEMIHIDDEN$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLsdExceptionImpl.SEMIHIDDEN$6);
            }
            target.setObjectValue(semiHidden);
        }
    }
    
    @Override
    public void xsetSemiHidden(final STOnOff semiHidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.SEMIHIDDEN$6);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLsdExceptionImpl.SEMIHIDDEN$6);
            }
            target.set(semiHidden);
        }
    }
    
    @Override
    public void unsetSemiHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLsdExceptionImpl.SEMIHIDDEN$6);
        }
    }
    
    @Override
    public Object getUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.UNHIDEWHENUSED$8);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.UNHIDEWHENUSED$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLsdExceptionImpl.UNHIDEWHENUSED$8) != null;
        }
    }
    
    @Override
    public void setUnhideWhenUsed(final Object unhideWhenUsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.UNHIDEWHENUSED$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLsdExceptionImpl.UNHIDEWHENUSED$8);
            }
            target.setObjectValue(unhideWhenUsed);
        }
    }
    
    @Override
    public void xsetUnhideWhenUsed(final STOnOff unhideWhenUsed) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.UNHIDEWHENUSED$8);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLsdExceptionImpl.UNHIDEWHENUSED$8);
            }
            target.set(unhideWhenUsed);
        }
    }
    
    @Override
    public void unsetUnhideWhenUsed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLsdExceptionImpl.UNHIDEWHENUSED$8);
        }
    }
    
    @Override
    public Object getQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.QFORMAT$10);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STOnOff xgetQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.QFORMAT$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTLsdExceptionImpl.QFORMAT$10) != null;
        }
    }
    
    @Override
    public void setQFormat(final Object qFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTLsdExceptionImpl.QFORMAT$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTLsdExceptionImpl.QFORMAT$10);
            }
            target.setObjectValue(qFormat);
        }
    }
    
    @Override
    public void xsetQFormat(final STOnOff qFormat) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STOnOff target = null;
            target = (STOnOff)this.get_store().find_attribute_user(CTLsdExceptionImpl.QFORMAT$10);
            if (target == null) {
                target = (STOnOff)this.get_store().add_attribute_user(CTLsdExceptionImpl.QFORMAT$10);
            }
            target.set(qFormat);
        }
    }
    
    @Override
    public void unsetQFormat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTLsdExceptionImpl.QFORMAT$10);
        }
    }
    
    static {
        NAME$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "name");
        LOCKED$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "locked");
        UIPRIORITY$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "uiPriority");
        SEMIHIDDEN$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "semiHidden");
        UNHIDEWHENUSED$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "unhideWhenUsed");
        QFORMAT$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "qFormat");
    }
}
