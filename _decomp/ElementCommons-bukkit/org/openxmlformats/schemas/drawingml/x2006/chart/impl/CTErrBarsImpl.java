// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDouble;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTNumDataSource;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTBoolean;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTErrValType;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTErrBarType;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTErrDir;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTErrBars;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTErrBarsImpl extends XmlComplexContentImpl implements CTErrBars
{
    private static final long serialVersionUID = 1L;
    private static final QName ERRDIR$0;
    private static final QName ERRBARTYPE$2;
    private static final QName ERRVALTYPE$4;
    private static final QName NOENDCAP$6;
    private static final QName PLUS$8;
    private static final QName MINUS$10;
    private static final QName VAL$12;
    private static final QName SPPR$14;
    private static final QName EXTLST$16;
    
    public CTErrBarsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTErrDir getErrDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrDir target = null;
            target = (CTErrDir)this.get_store().find_element_user(CTErrBarsImpl.ERRDIR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetErrDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTErrBarsImpl.ERRDIR$0) != 0;
        }
    }
    
    @Override
    public void setErrDir(final CTErrDir errDir) {
        this.generatedSetterHelperImpl(errDir, CTErrBarsImpl.ERRDIR$0, 0, (short)1);
    }
    
    @Override
    public CTErrDir addNewErrDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrDir target = null;
            target = (CTErrDir)this.get_store().add_element_user(CTErrBarsImpl.ERRDIR$0);
            return target;
        }
    }
    
    @Override
    public void unsetErrDir() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTErrBarsImpl.ERRDIR$0, 0);
        }
    }
    
    @Override
    public CTErrBarType getErrBarType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBarType target = null;
            target = (CTErrBarType)this.get_store().find_element_user(CTErrBarsImpl.ERRBARTYPE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setErrBarType(final CTErrBarType errBarType) {
        this.generatedSetterHelperImpl(errBarType, CTErrBarsImpl.ERRBARTYPE$2, 0, (short)1);
    }
    
    @Override
    public CTErrBarType addNewErrBarType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrBarType target = null;
            target = (CTErrBarType)this.get_store().add_element_user(CTErrBarsImpl.ERRBARTYPE$2);
            return target;
        }
    }
    
    @Override
    public CTErrValType getErrValType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrValType target = null;
            target = (CTErrValType)this.get_store().find_element_user(CTErrBarsImpl.ERRVALTYPE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setErrValType(final CTErrValType errValType) {
        this.generatedSetterHelperImpl(errValType, CTErrBarsImpl.ERRVALTYPE$4, 0, (short)1);
    }
    
    @Override
    public CTErrValType addNewErrValType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTErrValType target = null;
            target = (CTErrValType)this.get_store().add_element_user(CTErrBarsImpl.ERRVALTYPE$4);
            return target;
        }
    }
    
    @Override
    public CTBoolean getNoEndCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().find_element_user(CTErrBarsImpl.NOENDCAP$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoEndCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTErrBarsImpl.NOENDCAP$6) != 0;
        }
    }
    
    @Override
    public void setNoEndCap(final CTBoolean noEndCap) {
        this.generatedSetterHelperImpl(noEndCap, CTErrBarsImpl.NOENDCAP$6, 0, (short)1);
    }
    
    @Override
    public CTBoolean addNewNoEndCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBoolean target = null;
            target = (CTBoolean)this.get_store().add_element_user(CTErrBarsImpl.NOENDCAP$6);
            return target;
        }
    }
    
    @Override
    public void unsetNoEndCap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTErrBarsImpl.NOENDCAP$6, 0);
        }
    }
    
    @Override
    public CTNumDataSource getPlus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().find_element_user(CTErrBarsImpl.PLUS$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPlus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTErrBarsImpl.PLUS$8) != 0;
        }
    }
    
    @Override
    public void setPlus(final CTNumDataSource plus) {
        this.generatedSetterHelperImpl(plus, CTErrBarsImpl.PLUS$8, 0, (short)1);
    }
    
    @Override
    public CTNumDataSource addNewPlus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().add_element_user(CTErrBarsImpl.PLUS$8);
            return target;
        }
    }
    
    @Override
    public void unsetPlus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTErrBarsImpl.PLUS$8, 0);
        }
    }
    
    @Override
    public CTNumDataSource getMinus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().find_element_user(CTErrBarsImpl.MINUS$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMinus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTErrBarsImpl.MINUS$10) != 0;
        }
    }
    
    @Override
    public void setMinus(final CTNumDataSource minus) {
        this.generatedSetterHelperImpl(minus, CTErrBarsImpl.MINUS$10, 0, (short)1);
    }
    
    @Override
    public CTNumDataSource addNewMinus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNumDataSource target = null;
            target = (CTNumDataSource)this.get_store().add_element_user(CTErrBarsImpl.MINUS$10);
            return target;
        }
    }
    
    @Override
    public void unsetMinus() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTErrBarsImpl.MINUS$10, 0);
        }
    }
    
    @Override
    public CTDouble getVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTErrBarsImpl.VAL$12, 0);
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
            return this.get_store().count_elements(CTErrBarsImpl.VAL$12) != 0;
        }
    }
    
    @Override
    public void setVal(final CTDouble val) {
        this.generatedSetterHelperImpl(val, CTErrBarsImpl.VAL$12, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTErrBarsImpl.VAL$12);
            return target;
        }
    }
    
    @Override
    public void unsetVal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTErrBarsImpl.VAL$12, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTErrBarsImpl.SPPR$14, 0);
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
            return this.get_store().count_elements(CTErrBarsImpl.SPPR$14) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTErrBarsImpl.SPPR$14, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTErrBarsImpl.SPPR$14);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTErrBarsImpl.SPPR$14, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTErrBarsImpl.EXTLST$16, 0);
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
            return this.get_store().count_elements(CTErrBarsImpl.EXTLST$16) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTErrBarsImpl.EXTLST$16, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTErrBarsImpl.EXTLST$16);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTErrBarsImpl.EXTLST$16, 0);
        }
    }
    
    static {
        ERRDIR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "errDir");
        ERRBARTYPE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "errBarType");
        ERRVALTYPE$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "errValType");
        NOENDCAP$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "noEndCap");
        PLUS$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "plus");
        MINUS$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "minus");
        VAL$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "val");
        SPPR$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        EXTLST$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
