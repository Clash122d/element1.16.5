// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTOutlinePr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTOutlinePrImpl extends XmlComplexContentImpl implements CTOutlinePr
{
    private static final long serialVersionUID = 1L;
    private static final QName APPLYSTYLES$0;
    private static final QName SUMMARYBELOW$2;
    private static final QName SUMMARYRIGHT$4;
    private static final QName SHOWOUTLINESYMBOLS$6;
    
    public CTOutlinePrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public boolean getApplyStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.APPLYSTYLES$0);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOutlinePrImpl.APPLYSTYLES$0);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetApplyStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.APPLYSTYLES$0);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTOutlinePrImpl.APPLYSTYLES$0);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetApplyStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOutlinePrImpl.APPLYSTYLES$0) != null;
        }
    }
    
    @Override
    public void setApplyStyles(final boolean applyStyles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.APPLYSTYLES$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOutlinePrImpl.APPLYSTYLES$0);
            }
            target.setBooleanValue(applyStyles);
        }
    }
    
    @Override
    public void xsetApplyStyles(final XmlBoolean applyStyles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.APPLYSTYLES$0);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTOutlinePrImpl.APPLYSTYLES$0);
            }
            target.set(applyStyles);
        }
    }
    
    @Override
    public void unsetApplyStyles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOutlinePrImpl.APPLYSTYLES$0);
        }
    }
    
    @Override
    public boolean getSummaryBelow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYBELOW$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOutlinePrImpl.SUMMARYBELOW$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSummaryBelow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYBELOW$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTOutlinePrImpl.SUMMARYBELOW$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSummaryBelow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYBELOW$2) != null;
        }
    }
    
    @Override
    public void setSummaryBelow(final boolean summaryBelow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYBELOW$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOutlinePrImpl.SUMMARYBELOW$2);
            }
            target.setBooleanValue(summaryBelow);
        }
    }
    
    @Override
    public void xsetSummaryBelow(final XmlBoolean summaryBelow) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYBELOW$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTOutlinePrImpl.SUMMARYBELOW$2);
            }
            target.set(summaryBelow);
        }
    }
    
    @Override
    public void unsetSummaryBelow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOutlinePrImpl.SUMMARYBELOW$2);
        }
    }
    
    @Override
    public boolean getSummaryRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYRIGHT$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOutlinePrImpl.SUMMARYRIGHT$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSummaryRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYRIGHT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTOutlinePrImpl.SUMMARYRIGHT$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSummaryRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYRIGHT$4) != null;
        }
    }
    
    @Override
    public void setSummaryRight(final boolean summaryRight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYRIGHT$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOutlinePrImpl.SUMMARYRIGHT$4);
            }
            target.setBooleanValue(summaryRight);
        }
    }
    
    @Override
    public void xsetSummaryRight(final XmlBoolean summaryRight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.SUMMARYRIGHT$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTOutlinePrImpl.SUMMARYRIGHT$4);
            }
            target.set(summaryRight);
        }
    }
    
    @Override
    public void unsetSummaryRight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOutlinePrImpl.SUMMARYRIGHT$4);
        }
    }
    
    @Override
    public boolean getShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6) != null;
        }
    }
    
    @Override
    public void setShowOutlineSymbols(final boolean showOutlineSymbols) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            }
            target.setBooleanValue(showOutlineSymbols);
        }
    }
    
    @Override
    public void xsetShowOutlineSymbols(final XmlBoolean showOutlineSymbols) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
            }
            target.set(showOutlineSymbols);
        }
    }
    
    @Override
    public void unsetShowOutlineSymbols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTOutlinePrImpl.SHOWOUTLINESYMBOLS$6);
        }
    }
    
    static {
        APPLYSTYLES$0 = new QName("", "applyStyles");
        SUMMARYBELOW$2 = new QName("", "summaryBelow");
        SUMMARYRIGHT$4 = new QName("", "summaryRight");
        SHOWOUTLINESYMBOLS$6 = new QName("", "showOutlineSymbols");
    }
}
