// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLegendEntry;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTLegendEntryImpl extends XmlComplexContentImpl implements CTLegendEntry
{
    private static final long serialVersionUID = 1L;
    private static final QName IDX$0;
    private static final QName DELETE$2;
    private static final QName TXPR$4;
    private static final QName EXTLST$6;
    
    public CTLegendEntryImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTLegendEntryImpl.IDX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setIdx(final CTUnsignedInt idx) {
        this.generatedSetterHelperImpl(idx, CTLegendEntryImpl.IDX$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTLegendEntryImpl.IDX$0);
            return target;
        }
    }
    
    @Override
    public CTBoolean getDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTLegendEntryImpl.DELETE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendEntryImpl.DELETE$2) != 0;
        }
    }
    
    @Override
    public void setDelete(final CTBoolean delete) {
        this.generatedSetterHelperImpl(delete, CTLegendEntryImpl.DELETE$2, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTLegendEntryImpl.DELETE$2);
            return target;
        }
    }
    
    @Override
    public void unsetDelete() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendEntryImpl.DELETE$2, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTLegendEntryImpl.TXPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTLegendEntryImpl.TXPR$4) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTLegendEntryImpl.TXPR$4, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTLegendEntryImpl.TXPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendEntryImpl.TXPR$4, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTLegendEntryImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTLegendEntryImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTLegendEntryImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTLegendEntryImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTLegendEntryImpl.EXTLST$6, 0);
        }
    }
    
    static {
        IDX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "idx");
        DELETE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "delete");
        TXPR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "txPr");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
