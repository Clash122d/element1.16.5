// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTAxDataSource;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSerTx;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurfaceSer;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSurfaceSerImpl extends XmlComplexContentImpl implements CTSurfaceSer
{
    private static final long serialVersionUID = 1L;
    private static final QName IDX$0;
    private static final QName ORDER$2;
    private static final QName TX$4;
    private static final QName SPPR$6;
    private static final QName CAT$8;
    private static final QName VAL$10;
    private static final QName EXTLST$12;
    
    public CTSurfaceSerImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTUnsignedInt getIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTSurfaceSerImpl.IDX$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setIdx(final CTUnsignedInt idx) {
        this.generatedSetterHelperImpl(idx, CTSurfaceSerImpl.IDX$0, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewIdx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTSurfaceSerImpl.IDX$0);
            return target;
        }
    }
    
    @Override
    public CTUnsignedInt getOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().find_element_user(CTSurfaceSerImpl.ORDER$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setOrder(final CTUnsignedInt order) {
        this.generatedSetterHelperImpl(order, CTSurfaceSerImpl.ORDER$2, 0, (short)1);
    }
    
    @Override
    public CTUnsignedInt addNewOrder() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnsignedInt target = null;
            target = (CTUnsignedInt)this.get_store().add_element_user(CTSurfaceSerImpl.ORDER$2);
            return target;
        }
    }
    
    @Override
    public CTSerTx getTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().find_element_user(CTSurfaceSerImpl.TX$4, 0);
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
            return this.get_store().count_elements(CTSurfaceSerImpl.TX$4) != 0;
        }
    }
    
    @Override
    public void setTx(final CTSerTx tx) {
        this.generatedSetterHelperImpl(tx, CTSurfaceSerImpl.TX$4, 0, (short)1);
    }
    
    @Override
    public CTSerTx addNewTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSerTx target = null;
            target = (CTSerTx)this.get_store().add_element_user(CTSurfaceSerImpl.TX$4);
            return target;
        }
    }
    
    @Override
    public void unsetTx() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceSerImpl.TX$4, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTSurfaceSerImpl.SPPR$6, 0);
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
            return this.get_store().count_elements(CTSurfaceSerImpl.SPPR$6) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTSurfaceSerImpl.SPPR$6, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTSurfaceSerImpl.SPPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceSerImpl.SPPR$6, 0);
        }
    }
    
    @Override
    public CTAxDataSource getCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().find_element_user(CTSurfaceSerImpl.CAT$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSurfaceSerImpl.CAT$8) != 0;
        }
    }
    
    @Override
    public void setCat(final CTAxDataSource cat) {
        this.generatedSetterHelperImpl(cat, CTSurfaceSerImpl.CAT$8, 0, (short)1);
    }
    
    @Override
    public CTAxDataSource addNewCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAxDataSource target = null;
            target = (CTAxDataSource)this.get_store().add_element_user(CTSurfaceSerImpl.CAT$8);
            return target;
        }
    }
    
    @Override
    public void unsetCat() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceSerImpl.CAT$8, 0);
        }
    }
    
    @Override
    public CTNumDataSource getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().find_element_user(CTSurfaceSerImpl.VAL$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSurfaceSerImpl.VAL$10) != 0;
        }
    }
    
    @Override
    public void setVal(final CTNumDataSource val) {
        this.generatedSetterHelperImpl(val, CTSurfaceSerImpl.VAL$10, 0, (short)1);
    }
    
    @Override
    public CTNumDataSource addNewVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().add_element_user(CTSurfaceSerImpl.VAL$10);
            return target;
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceSerImpl.VAL$10, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSurfaceSerImpl.EXTLST$12, 0);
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
            return this.get_store().count_elements(CTSurfaceSerImpl.EXTLST$12) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTSurfaceSerImpl.EXTLST$12, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSurfaceSerImpl.EXTLST$12);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceSerImpl.EXTLST$12, 0);
        }
    }
    
    static {
        IDX$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "idx");
        ORDER$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "order");
        TX$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "tx");
        SPPR$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        CAT$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "cat");
        VAL$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "val");
        EXTLST$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
