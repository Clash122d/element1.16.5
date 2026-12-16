// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTHeaderFooter;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHeaderFooterImpl extends XmlComplexContentImpl implements CTHeaderFooter
{
    private static final long serialVersionUID = 1L;
    private static final QName EXTLST$0;
    private static final QName SLDNUM$2;
    private static final QName HDR$4;
    private static final QName FTR$6;
    private static final QName DT$8;
    
    public CTHeaderFooterImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTHeaderFooterImpl.EXTLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHeaderFooterImpl.EXTLST$0) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTHeaderFooterImpl.EXTLST$0, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTHeaderFooterImpl.EXTLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHeaderFooterImpl.EXTLST$0, 0);
        }
    }
    
    @Override
    public boolean getSldNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.SLDNUM$2);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.SLDNUM$2);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetSldNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.SLDNUM$2);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.SLDNUM$2);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSldNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.SLDNUM$2) != null;
        }
    }
    
    @Override
    public void setSldNum(final boolean sldNum) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.SLDNUM$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.SLDNUM$2);
            }
            target.setBooleanValue(sldNum);
        }
    }
    
    @Override
    public void xsetSldNum(final XmlBoolean sldNum) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.SLDNUM$2);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.SLDNUM$2);
            }
            target.set(sldNum);
        }
    }
    
    @Override
    public void unsetSldNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.SLDNUM$2);
        }
    }
    
    @Override
    public boolean getHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.HDR$4);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.HDR$4);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.HDR$4);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.HDR$4);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.HDR$4) != null;
        }
    }
    
    @Override
    public void setHdr(final boolean hdr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.HDR$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.HDR$4);
            }
            target.setBooleanValue(hdr);
        }
    }
    
    @Override
    public void xsetHdr(final XmlBoolean hdr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.HDR$4);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.HDR$4);
            }
            target.set(hdr);
        }
    }
    
    @Override
    public void unsetHdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.HDR$4);
        }
    }
    
    @Override
    public boolean getFtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.FTR$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.FTR$6);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetFtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.FTR$6);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.FTR$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.FTR$6) != null;
        }
    }
    
    @Override
    public void setFtr(final boolean ftr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.FTR$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.FTR$6);
            }
            target.setBooleanValue(ftr);
        }
    }
    
    @Override
    public void xsetFtr(final XmlBoolean ftr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.FTR$6);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.FTR$6);
            }
            target.set(ftr);
        }
    }
    
    @Override
    public void unsetFtr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.FTR$6);
        }
    }
    
    @Override
    public boolean getDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.DT$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHeaderFooterImpl.DT$8);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.DT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHeaderFooterImpl.DT$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHeaderFooterImpl.DT$8) != null;
        }
    }
    
    @Override
    public void setDt(final boolean dt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHeaderFooterImpl.DT$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHeaderFooterImpl.DT$8);
            }
            target.setBooleanValue(dt);
        }
    }
    
    @Override
    public void xsetDt(final XmlBoolean dt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHeaderFooterImpl.DT$8);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHeaderFooterImpl.DT$8);
            }
            target.set(dt);
        }
    }
    
    @Override
    public void unsetDt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHeaderFooterImpl.DT$8);
        }
    }
    
    static {
        EXTLST$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        SLDNUM$2 = new QName("", "sldNum");
        HDR$4 = new QName("", "hdr");
        FTR$6 = new QName("", "ftr");
        DT$8 = new QName("", "dt");
    }
}
