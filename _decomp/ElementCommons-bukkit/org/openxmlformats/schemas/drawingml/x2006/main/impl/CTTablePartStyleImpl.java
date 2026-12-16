// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyleCellStyle;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyleTextStyle;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTablePartStyle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTablePartStyleImpl extends XmlComplexContentImpl implements CTTablePartStyle
{
    private static final long serialVersionUID = 1L;
    private static final QName TCTXSTYLE$0;
    private static final QName TCSTYLE$2;
    
    public CTTablePartStyleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTableStyleTextStyle getTcTxStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleTextStyle target = null;
            target = (CTTableStyleTextStyle)this.get_store().find_element_user(CTTablePartStyleImpl.TCTXSTYLE$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcTxStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePartStyleImpl.TCTXSTYLE$0) != 0;
        }
    }
    
    @Override
    public void setTcTxStyle(final CTTableStyleTextStyle tcTxStyle) {
        this.generatedSetterHelperImpl(tcTxStyle, CTTablePartStyleImpl.TCTXSTYLE$0, 0, (short)1);
    }
    
    @Override
    public CTTableStyleTextStyle addNewTcTxStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleTextStyle target = null;
            target = (CTTableStyleTextStyle)this.get_store().add_element_user(CTTablePartStyleImpl.TCTXSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void unsetTcTxStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePartStyleImpl.TCTXSTYLE$0, 0);
        }
    }
    
    @Override
    public CTTableStyleCellStyle getTcStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleCellStyle target = null;
            target = (CTTableStyleCellStyle)this.get_store().find_element_user(CTTablePartStyleImpl.TCSTYLE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTcStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTablePartStyleImpl.TCSTYLE$2) != 0;
        }
    }
    
    @Override
    public void setTcStyle(final CTTableStyleCellStyle tcStyle) {
        this.generatedSetterHelperImpl(tcStyle, CTTablePartStyleImpl.TCSTYLE$2, 0, (short)1);
    }
    
    @Override
    public CTTableStyleCellStyle addNewTcStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTableStyleCellStyle target = null;
            target = (CTTableStyleCellStyle)this.get_store().add_element_user(CTTablePartStyleImpl.TCSTYLE$2);
            return target;
        }
    }
    
    @Override
    public void unsetTcStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTablePartStyleImpl.TCSTYLE$2, 0);
        }
    }
    
    static {
        TCTXSTYLE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tcTxStyle");
        TCSTYLE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "tcStyle");
    }
}
