// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTManualLayout;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLayout;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLayoutImpl extends XmlComplexContentImpl implements CTLayout
{
    private static final long serialVersionUID = 1L;
    private static final QName MANUALLAYOUT$0;
    private static final QName EXTLST$2;
    
    public CTLayoutImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTManualLayout getManualLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTManualLayout target = null;
            target = (CTManualLayout)this.get_store().find_element_user(CTLayoutImpl.MANUALLAYOUT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetManualLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLayoutImpl.MANUALLAYOUT$0) != 0;
        }
    }
    
    @Override
    public void setManualLayout(final CTManualLayout manualLayout) {
        this.generatedSetterHelperImpl(manualLayout, CTLayoutImpl.MANUALLAYOUT$0, 0, (short)1);
    }
    
    @Override
    public CTManualLayout addNewManualLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTManualLayout target = null;
            target = (CTManualLayout)this.get_store().add_element_user(CTLayoutImpl.MANUALLAYOUT$0);
            return target;
        }
    }
    
    @Override
    public void unsetManualLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLayoutImpl.MANUALLAYOUT$0, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTLayoutImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTLayoutImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTLayoutImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTLayoutImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLayoutImpl.EXTLST$2, 0);
        }
    }
    
    static {
        MANUALLAYOUT$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "manualLayout");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
