// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLayout;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTx;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTTitle;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTitleImpl extends XmlComplexContentImpl implements CTTitle
{
    private static final long serialVersionUID = 1L;
    private static final QName TX$0;
    private static final QName LAYOUT$2;
    private static final QName OVERLAY$4;
    private static final QName SPPR$6;
    private static final QName TXPR$8;
    private static final QName EXTLST$10;
    
    public CTTitleImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTx getTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTx target = null;
            target = (CTTx)this.get_store().find_element_user(CTTitleImpl.TX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTitleImpl.TX$0) != 0;
        }
    }
    
    @Override
    public void setTx(final CTTx tx) {
        this.generatedSetterHelperImpl(tx, CTTitleImpl.TX$0, 0, (short)1);
    }
    
    @Override
    public CTTx addNewTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTx target = null;
            target = (CTTx)this.get_store().add_element_user(CTTitleImpl.TX$0);
            return target;
        }
    }
    
    @Override
    public void unsetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTitleImpl.TX$0, 0);
        }
    }
    
    @Override
    public CTLayout getLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayout target = null;
            target = (CTLayout)this.get_store().find_element_user(CTTitleImpl.LAYOUT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTitleImpl.LAYOUT$2) != 0;
        }
    }
    
    @Override
    public void setLayout(final CTLayout layout) {
        this.generatedSetterHelperImpl(layout, CTTitleImpl.LAYOUT$2, 0, (short)1);
    }
    
    @Override
    public CTLayout addNewLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayout target = null;
            target = (CTLayout)this.get_store().add_element_user(CTTitleImpl.LAYOUT$2);
            return target;
        }
    }
    
    @Override
    public void unsetLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTitleImpl.LAYOUT$2, 0);
        }
    }
    
    @Override
    public CTBoolean getOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTTitleImpl.OVERLAY$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTitleImpl.OVERLAY$4) != 0;
        }
    }
    
    @Override
    public void setOverlay(final CTBoolean overlay) {
        this.generatedSetterHelperImpl(overlay, CTTitleImpl.OVERLAY$4, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTTitleImpl.OVERLAY$4);
            return target;
        }
    }
    
    @Override
    public void unsetOverlay() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTitleImpl.OVERLAY$4, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTTitleImpl.SPPR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTitleImpl.SPPR$6) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTTitleImpl.SPPR$6, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTTitleImpl.SPPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTitleImpl.SPPR$6, 0);
        }
    }
    
    @Override
    public CTTextBody getTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().find_element_user(CTTitleImpl.TXPR$8, 0);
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
            return this.get_store().count_elements(CTTitleImpl.TXPR$8) != 0;
        }
    }
    
    @Override
    public void setTxPr(final CTTextBody txPr) {
        this.generatedSetterHelperImpl(txPr, CTTitleImpl.TXPR$8, 0, (short)1);
    }
    
    @Override
    public CTTextBody addNewTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextBody target = null;
            target = (CTTextBody)this.get_store().add_element_user(CTTitleImpl.TXPR$8);
            return target;
        }
    }
    
    @Override
    public void unsetTxPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTitleImpl.TXPR$8, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTTitleImpl.EXTLST$10, 0);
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
            return this.get_store().count_elements(CTTitleImpl.EXTLST$10) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTTitleImpl.EXTLST$10, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTTitleImpl.EXTLST$10);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTitleImpl.EXTLST$10, 0);
        }
    }
    
    static {
        TX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tx");
        LAYOUT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "layout");
        OVERLAY$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "overlay");
        SPPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        TXPR$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "txPr");
        EXTLST$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
