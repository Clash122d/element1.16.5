// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.openxmlformats.schemas.drawingml.x2006.chart.CTExtensionList;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTPictureOptions;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTThickness;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.chart.CTSurface;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSurfaceImpl extends XmlComplexContentImpl implements CTSurface
{
    private static final long serialVersionUID = 1L;
    private static final QName THICKNESS$0;
    private static final QName SPPR$2;
    private static final QName PICTUREOPTIONS$4;
    private static final QName EXTLST$6;
    
    public CTSurfaceImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTThickness getThickness() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTThickness target = null;
            target = (CTThickness)this.get_store().find_element_user(CTSurfaceImpl.THICKNESS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetThickness() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSurfaceImpl.THICKNESS$0) != 0;
        }
    }
    
    @Override
    public void setThickness(final CTThickness thickness) {
        this.generatedSetterHelperImpl((XmlObject)thickness, CTSurfaceImpl.THICKNESS$0, 0, (short)1);
    }
    
    @Override
    public CTThickness addNewThickness() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTThickness target = null;
            target = (CTThickness)this.get_store().add_element_user(CTSurfaceImpl.THICKNESS$0);
            return target;
        }
    }
    
    @Override
    public void unsetThickness() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceImpl.THICKNESS$0, 0);
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTSurfaceImpl.SPPR$2, 0);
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
            return this.get_store().count_elements(CTSurfaceImpl.SPPR$2) != 0;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTSurfaceImpl.SPPR$2, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTSurfaceImpl.SPPR$2);
            return target;
        }
    }
    
    @Override
    public void unsetSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceImpl.SPPR$2, 0);
        }
    }
    
    @Override
    public CTPictureOptions getPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureOptions target = null;
            target = (CTPictureOptions)this.get_store().find_element_user(CTSurfaceImpl.PICTUREOPTIONS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSurfaceImpl.PICTUREOPTIONS$4) != 0;
        }
    }
    
    @Override
    public void setPictureOptions(final CTPictureOptions pictureOptions) {
        this.generatedSetterHelperImpl((XmlObject)pictureOptions, CTSurfaceImpl.PICTUREOPTIONS$4, 0, (short)1);
    }
    
    @Override
    public CTPictureOptions addNewPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureOptions target = null;
            target = (CTPictureOptions)this.get_store().add_element_user(CTSurfaceImpl.PICTUREOPTIONS$4);
            return target;
        }
    }
    
    @Override
    public void unsetPictureOptions() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceImpl.PICTUREOPTIONS$4, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTSurfaceImpl.EXTLST$6, 0);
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
            return this.get_store().count_elements(CTSurfaceImpl.EXTLST$6) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTSurfaceImpl.EXTLST$6, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTSurfaceImpl.EXTLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSurfaceImpl.EXTLST$6, 0);
        }
    }
    
    static {
        THICKNESS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "thickness");
        SPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "spPr");
        PICTUREOPTIONS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "pictureOptions");
        EXTLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/chart", "extLst");
    }
}
