// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTHeaderFooter;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHeaderFooterImpl extends XmlComplexContentImpl implements CTHeaderFooter
{
    private static final long serialVersionUID = 1L;
    private static final QName ODDHEADER$0;
    private static final QName ODDFOOTER$2;
    private static final QName EVENHEADER$4;
    private static final QName EVENFOOTER$6;
    private static final QName FIRSTHEADER$8;
    private static final QName FIRSTFOOTER$10;
    private static final QName DIFFERENTODDEVEN$12;
    private static final QName DIFFERENTFIRST$14;
    private static final QName SCALEWITHDOC$16;
    private static final QName ALIGNWITHMARGINS$18;
    
    public CTHeaderFooterImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getOddHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.ODDHEADER$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetOddHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.ODDHEADER$0, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetOddHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHeaderFooterImpl.ODDHEADER$0) != 0;
        }
    }
    
    @Override
    public void setOddHeader(final String oddHeader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.ODDHEADER$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTHeaderFooterImpl.ODDHEADER$0);
            }
            target.setStringValue(oddHeader);
        }
    }
    
    @Override
    public void xsetOddHeader(final STXstring oddHeader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.ODDHEADER$0, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTHeaderFooterImpl.ODDHEADER$0);
            }
            target.set(oddHeader);
        }
    }
    
    @Override
    public void unsetOddHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHeaderFooterImpl.ODDHEADER$0, 0);
        }
    }
    
    @Override
    public String getOddFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.ODDFOOTER$2, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetOddFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.ODDFOOTER$2, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetOddFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHeaderFooterImpl.ODDFOOTER$2) != 0;
        }
    }
    
    @Override
    public void setOddFooter(final String oddFooter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.ODDFOOTER$2, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTHeaderFooterImpl.ODDFOOTER$2);
            }
            target.setStringValue(oddFooter);
        }
    }
    
    @Override
    public void xsetOddFooter(final STXstring oddFooter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.ODDFOOTER$2, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTHeaderFooterImpl.ODDFOOTER$2);
            }
            target.set(oddFooter);
        }
    }
    
    @Override
    public void unsetOddFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHeaderFooterImpl.ODDFOOTER$2, 0);
        }
    }
    
    @Override
    public String getEvenHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.EVENHEADER$4, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetEvenHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.EVENHEADER$4, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetEvenHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHeaderFooterImpl.EVENHEADER$4) != 0;
        }
    }
    
    @Override
    public void setEvenHeader(final String evenHeader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.EVENHEADER$4, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTHeaderFooterImpl.EVENHEADER$4);
            }
            target.setStringValue(evenHeader);
        }
    }
    
    @Override
    public void xsetEvenHeader(final STXstring evenHeader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.EVENHEADER$4, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTHeaderFooterImpl.EVENHEADER$4);
            }
            target.set(evenHeader);
        }
    }
    
    @Override
    public void unsetEvenHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHeaderFooterImpl.EVENHEADER$4, 0);
        }
    }
    
    @Override
    public String getEvenFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.EVENFOOTER$6, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetEvenFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.EVENFOOTER$6, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetEvenFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHeaderFooterImpl.EVENFOOTER$6) != 0;
        }
    }
    
    @Override
    public void setEvenFooter(final String evenFooter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.EVENFOOTER$6, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTHeaderFooterImpl.EVENFOOTER$6);
            }
            target.setStringValue(evenFooter);
        }
    }
    
    @Override
    public void xsetEvenFooter(final STXstring evenFooter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.EVENFOOTER$6, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTHeaderFooterImpl.EVENFOOTER$6);
            }
            target.set(evenFooter);
        }
    }
    
    @Override
    public void unsetEvenFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHeaderFooterImpl.EVENFOOTER$6, 0);
        }
    }
    
    @Override
    public String getFirstHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTHEADER$8, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetFirstHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTHEADER$8, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHeaderFooterImpl.FIRSTHEADER$8) != 0;
        }
    }
    
    @Override
    public void setFirstHeader(final String firstHeader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTHEADER$8, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTHeaderFooterImpl.FIRSTHEADER$8);
            }
            target.setStringValue(firstHeader);
        }
    }
    
    @Override
    public void xsetFirstHeader(final STXstring firstHeader) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTHEADER$8, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTHeaderFooterImpl.FIRSTHEADER$8);
            }
            target.set(firstHeader);
        }
    }
    
    @Override
    public void unsetFirstHeader() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHeaderFooterImpl.FIRSTHEADER$8, 0);
        }
    }
    
    @Override
    public String getFirstFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTFOOTER$10, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STXstring xgetFirstFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTFOOTER$10, 0);
            return target;
        }
    }
    
    @Override
    public boolean isSetFirstFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHeaderFooterImpl.FIRSTFOOTER$10) != 0;
        }
    }
    
    @Override
    public void setFirstFooter(final String firstFooter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTFOOTER$10, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTHeaderFooterImpl.FIRSTFOOTER$10);
            }
            target.setStringValue(firstFooter);
        }
    }
    
    @Override
    public void xsetFirstFooter(final STXstring firstFooter) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STXstring target = null;
            target = (STXstring)this.get_store().find_element_user(CTHeaderFooterImpl.FIRSTFOOTER$10, 0);
            if (target == null) {
                target = (STXstring)this.get_store().add_element_user(CTHeaderFooterImpl.FIRSTFOOTER$10);
            }
            target.set(firstFooter);
        }
    }
    
    @Override
    public void unsetFirstFooter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHeaderFooterImpl.FIRSTFOOTER$10, 0);
        }
    }
    
    @Override
    public boolean getDifferentOddEven() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDifferentOddEven() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDifferentOddEven() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTODDEVEN$12) != null;
        }
    }
    
    @Override
    public void setDifferentOddEven(final boolean differentOddEven) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            }
            target.setBooleanValue(differentOddEven);
        }
    }
    
    @Override
    public void xsetDifferentOddEven(final XmlBoolean differentOddEven) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
            }
            target.set(differentOddEven);
        }
    }
    
    @Override
    public void unsetDifferentOddEven() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.DIFFERENTODDEVEN$12);
        }
    }
    
    @Override
    public boolean getDifferentFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDifferentFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDifferentFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTFIRST$14) != null;
        }
    }
    
    @Override
    public void setDifferentFirst(final boolean differentFirst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            }
            target.setBooleanValue(differentFirst);
        }
    }
    
    @Override
    public void xsetDifferentFirst(final XmlBoolean differentFirst) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.DIFFERENTFIRST$14);
            }
            target.set(differentFirst);
        }
    }
    
    @Override
    public void unsetDifferentFirst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.DIFFERENTFIRST$14);
        }
    }
    
    @Override
    public boolean getScaleWithDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.SCALEWITHDOC$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.SCALEWITHDOC$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetScaleWithDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.SCALEWITHDOC$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.SCALEWITHDOC$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetScaleWithDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.SCALEWITHDOC$16) != null;
        }
    }
    
    @Override
    public void setScaleWithDoc(final boolean scaleWithDoc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.SCALEWITHDOC$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.SCALEWITHDOC$16);
            }
            target.setBooleanValue(scaleWithDoc);
        }
    }
    
    @Override
    public void xsetScaleWithDoc(final XmlBoolean scaleWithDoc) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.SCALEWITHDOC$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.SCALEWITHDOC$16);
            }
            target.set(scaleWithDoc);
        }
    }
    
    @Override
    public void unsetScaleWithDoc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.SCALEWITHDOC$16);
        }
    }
    
    @Override
    public boolean getAlignWithMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetAlignWithMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAlignWithMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.ALIGNWITHMARGINS$18) != null;
        }
    }
    
    @Override
    public void setAlignWithMargins(final boolean alignWithMargins) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            }
            target.setBooleanValue(alignWithMargins);
        }
    }
    
    @Override
    public void xsetAlignWithMargins(final XmlBoolean alignWithMargins) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
            }
            target.set(alignWithMargins);
        }
    }
    
    @Override
    public void unsetAlignWithMargins() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.ALIGNWITHMARGINS$18);
        }
    }
    
    static {
        ODDHEADER$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "oddHeader");
        ODDFOOTER$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "oddFooter");
        EVENHEADER$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "evenHeader");
        EVENFOOTER$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "evenFooter");
        FIRSTHEADER$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "firstHeader");
        FIRSTFOOTER$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "firstFooter");
        DIFFERENTODDEVEN$12 = new QName("", "differentOddEven");
        DIFFERENTFIRST$14 = new QName("", "differentFirst");
        SCALEWITHDOC$16 = new QName("", "scaleWithDoc");
        ALIGNWITHMARGINS$18 = new QName("", "alignWithMargins");
    }
}
