// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrData;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTStrRef;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTStrRefImpl extends XmlComplexContentImpl implements CTStrRef
{
    private static final long serialVersionUID = 1L;
    private static final QName F$0;
    private static final QName STRCACHE$2;
    private static final QName EXTLST$4;
    
    public CTStrRefImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTStrRefImpl.F$0, 0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetF() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTStrRefImpl.F$0, 0);
            return target;
        }
    }
    
    @Override
    public void setF(final String f) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_element_user(CTStrRefImpl.F$0, 0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_element_user(CTStrRefImpl.F$0);
            }
            target.setStringValue(f);
        }
    }
    
    @Override
    public void xsetF(final XmlString f) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_element_user(CTStrRefImpl.F$0, 0);
            if (target == null) {
                target = (XmlString)this.get_store().add_element_user(CTStrRefImpl.F$0);
            }
            target.set(f);
        }
    }
    
    @Override
    public CTStrData getStrCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrData target = null;
            target = (CTStrData)this.get_store().find_element_user(CTStrRefImpl.STRCACHE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStrCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTStrRefImpl.STRCACHE$2) != 0;
        }
    }
    
    @Override
    public void setStrCache(final CTStrData strCache) {
        this.generatedSetterHelperImpl(strCache, CTStrRefImpl.STRCACHE$2, 0, (short)1);
    }
    
    @Override
    public CTStrData addNewStrCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStrData target = null;
            target = (CTStrData)this.get_store().add_element_user(CTStrRefImpl.STRCACHE$2);
            return target;
        }
    }
    
    @Override
    public void unsetStrCache() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrRefImpl.STRCACHE$2, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTStrRefImpl.EXTLST$4, 0);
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
            return this.get_store().count_elements(CTStrRefImpl.EXTLST$4) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTStrRefImpl.EXTLST$4, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTStrRefImpl.EXTLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTStrRefImpl.EXTLST$4, 0);
        }
    }
    
    static {
        F$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "f");
        STRCACHE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "strCache");
        EXTLST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
