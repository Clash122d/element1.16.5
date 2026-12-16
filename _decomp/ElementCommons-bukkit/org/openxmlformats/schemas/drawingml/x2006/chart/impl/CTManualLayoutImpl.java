// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTDouble;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLayoutMode;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTLayoutTarget;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTManualLayout;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTManualLayoutImpl extends XmlComplexContentImpl implements CTManualLayout
{
    private static final long serialVersionUID = 1L;
    private static final QName LAYOUTTARGET$0;
    private static final QName XMODE$2;
    private static final QName YMODE$4;
    private static final QName WMODE$6;
    private static final QName HMODE$8;
    private static final QName X$10;
    private static final QName Y$12;
    private static final QName W$14;
    private static final QName H$16;
    private static final QName EXTLST$18;
    
    public CTManualLayoutImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTLayoutTarget getLayoutTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutTarget target = null;
            target = (CTLayoutTarget)this.get_store().find_element_user(CTManualLayoutImpl.LAYOUTTARGET$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLayoutTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.LAYOUTTARGET$0) != 0;
        }
    }
    
    @Override
    public void setLayoutTarget(final CTLayoutTarget layoutTarget) {
        this.generatedSetterHelperImpl(layoutTarget, CTManualLayoutImpl.LAYOUTTARGET$0, 0, (short)1);
    }
    
    @Override
    public CTLayoutTarget addNewLayoutTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutTarget target = null;
            target = (CTLayoutTarget)this.get_store().add_element_user(CTManualLayoutImpl.LAYOUTTARGET$0);
            return target;
        }
    }
    
    @Override
    public void unsetLayoutTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.LAYOUTTARGET$0, 0);
        }
    }
    
    @Override
    public CTLayoutMode getXMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().find_element_user(CTManualLayoutImpl.XMODE$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetXMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.XMODE$2) != 0;
        }
    }
    
    @Override
    public void setXMode(final CTLayoutMode xMode) {
        this.generatedSetterHelperImpl(xMode, CTManualLayoutImpl.XMODE$2, 0, (short)1);
    }
    
    @Override
    public CTLayoutMode addNewXMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().add_element_user(CTManualLayoutImpl.XMODE$2);
            return target;
        }
    }
    
    @Override
    public void unsetXMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.XMODE$2, 0);
        }
    }
    
    @Override
    public CTLayoutMode getYMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().find_element_user(CTManualLayoutImpl.YMODE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetYMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.YMODE$4) != 0;
        }
    }
    
    @Override
    public void setYMode(final CTLayoutMode yMode) {
        this.generatedSetterHelperImpl(yMode, CTManualLayoutImpl.YMODE$4, 0, (short)1);
    }
    
    @Override
    public CTLayoutMode addNewYMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().add_element_user(CTManualLayoutImpl.YMODE$4);
            return target;
        }
    }
    
    @Override
    public void unsetYMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.YMODE$4, 0);
        }
    }
    
    @Override
    public CTLayoutMode getWMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().find_element_user(CTManualLayoutImpl.WMODE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.WMODE$6) != 0;
        }
    }
    
    @Override
    public void setWMode(final CTLayoutMode wMode) {
        this.generatedSetterHelperImpl(wMode, CTManualLayoutImpl.WMODE$6, 0, (short)1);
    }
    
    @Override
    public CTLayoutMode addNewWMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().add_element_user(CTManualLayoutImpl.WMODE$6);
            return target;
        }
    }
    
    @Override
    public void unsetWMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.WMODE$6, 0);
        }
    }
    
    @Override
    public CTLayoutMode getHMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().find_element_user(CTManualLayoutImpl.HMODE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.HMODE$8) != 0;
        }
    }
    
    @Override
    public void setHMode(final CTLayoutMode hMode) {
        this.generatedSetterHelperImpl(hMode, CTManualLayoutImpl.HMODE$8, 0, (short)1);
    }
    
    @Override
    public CTLayoutMode addNewHMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLayoutMode target = null;
            target = (CTLayoutMode)this.get_store().add_element_user(CTManualLayoutImpl.HMODE$8);
            return target;
        }
    }
    
    @Override
    public void unsetHMode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.HMODE$8, 0);
        }
    }
    
    @Override
    public CTDouble getX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTManualLayoutImpl.X$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.X$10) != 0;
        }
    }
    
    @Override
    public void setX(final CTDouble x) {
        this.generatedSetterHelperImpl(x, CTManualLayoutImpl.X$10, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTManualLayoutImpl.X$10);
            return target;
        }
    }
    
    @Override
    public void unsetX() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.X$10, 0);
        }
    }
    
    @Override
    public CTDouble getY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTManualLayoutImpl.Y$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.Y$12) != 0;
        }
    }
    
    @Override
    public void setY(final CTDouble y) {
        this.generatedSetterHelperImpl(y, CTManualLayoutImpl.Y$12, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTManualLayoutImpl.Y$12);
            return target;
        }
    }
    
    @Override
    public void unsetY() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.Y$12, 0);
        }
    }
    
    @Override
    public CTDouble getW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTManualLayoutImpl.W$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.W$14) != 0;
        }
    }
    
    @Override
    public void setW(final CTDouble w) {
        this.generatedSetterHelperImpl(w, CTManualLayoutImpl.W$14, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTManualLayoutImpl.W$14);
            return target;
        }
    }
    
    @Override
    public void unsetW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.W$14, 0);
        }
    }
    
    @Override
    public CTDouble getH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().find_element_user(CTManualLayoutImpl.H$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTManualLayoutImpl.H$16) != 0;
        }
    }
    
    @Override
    public void setH(final CTDouble h) {
        this.generatedSetterHelperImpl(h, CTManualLayoutImpl.H$16, 0, (short)1);
    }
    
    @Override
    public CTDouble addNewH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDouble target = null;
            target = (CTDouble)this.get_store().add_element_user(CTManualLayoutImpl.H$16);
            return target;
        }
    }
    
    @Override
    public void unsetH() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.H$16, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTManualLayoutImpl.EXTLST$18, 0);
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
            return this.get_store().count_elements(CTManualLayoutImpl.EXTLST$18) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTManualLayoutImpl.EXTLST$18, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTManualLayoutImpl.EXTLST$18);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTManualLayoutImpl.EXTLST$18, 0);
        }
    }
    
    static {
        LAYOUTTARGET$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "layoutTarget");
        XMODE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "xMode");
        YMODE$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "yMode");
        WMODE$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "wMode");
        HMODE$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "hMode");
        X$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "x");
        Y$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "y");
        W$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "w");
        H$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "h");
        EXTLST$18 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
