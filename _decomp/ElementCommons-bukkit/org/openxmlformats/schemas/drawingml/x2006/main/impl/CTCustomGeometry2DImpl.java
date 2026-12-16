// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTPath2DList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomRect;
import org.openxmlformats.schemas.drawingml.x2006.main.CTConnectionSiteList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAdjustHandleList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGeomGuideList;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTCustomGeometry2D;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTCustomGeometry2DImpl extends XmlComplexContentImpl implements CTCustomGeometry2D
{
    private static final long serialVersionUID = 1L;
    private static final QName AVLST$0;
    private static final QName GDLST$2;
    private static final QName AHLST$4;
    private static final QName CXNLST$6;
    private static final QName RECT$8;
    private static final QName PATHLST$10;
    
    public CTCustomGeometry2DImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGeomGuideList getAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuideList target = null;
            target = (CTGeomGuideList)this.get_store().find_element_user(CTCustomGeometry2DImpl.AVLST$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCustomGeometry2DImpl.AVLST$0) != 0;
        }
    }
    
    @Override
    public void setAvLst(final CTGeomGuideList avLst) {
        this.generatedSetterHelperImpl(avLst, CTCustomGeometry2DImpl.AVLST$0, 0, (short)1);
    }
    
    @Override
    public CTGeomGuideList addNewAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuideList target = null;
            target = (CTGeomGuideList)this.get_store().add_element_user(CTCustomGeometry2DImpl.AVLST$0);
            return target;
        }
    }
    
    @Override
    public void unsetAvLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCustomGeometry2DImpl.AVLST$0, 0);
        }
    }
    
    @Override
    public CTGeomGuideList getGdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuideList target = null;
            target = (CTGeomGuideList)this.get_store().find_element_user(CTCustomGeometry2DImpl.GDLST$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCustomGeometry2DImpl.GDLST$2) != 0;
        }
    }
    
    @Override
    public void setGdLst(final CTGeomGuideList gdLst) {
        this.generatedSetterHelperImpl(gdLst, CTCustomGeometry2DImpl.GDLST$2, 0, (short)1);
    }
    
    @Override
    public CTGeomGuideList addNewGdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomGuideList target = null;
            target = (CTGeomGuideList)this.get_store().add_element_user(CTCustomGeometry2DImpl.GDLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetGdLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCustomGeometry2DImpl.GDLST$2, 0);
        }
    }
    
    @Override
    public CTAdjustHandleList getAhLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjustHandleList target = null;
            target = (CTAdjustHandleList)this.get_store().find_element_user(CTCustomGeometry2DImpl.AHLST$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAhLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCustomGeometry2DImpl.AHLST$4) != 0;
        }
    }
    
    @Override
    public void setAhLst(final CTAdjustHandleList ahLst) {
        this.generatedSetterHelperImpl(ahLst, CTCustomGeometry2DImpl.AHLST$4, 0, (short)1);
    }
    
    @Override
    public CTAdjustHandleList addNewAhLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAdjustHandleList target = null;
            target = (CTAdjustHandleList)this.get_store().add_element_user(CTCustomGeometry2DImpl.AHLST$4);
            return target;
        }
    }
    
    @Override
    public void unsetAhLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCustomGeometry2DImpl.AHLST$4, 0);
        }
    }
    
    @Override
    public CTConnectionSiteList getCxnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectionSiteList target = null;
            target = (CTConnectionSiteList)this.get_store().find_element_user(CTCustomGeometry2DImpl.CXNLST$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCxnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCustomGeometry2DImpl.CXNLST$6) != 0;
        }
    }
    
    @Override
    public void setCxnLst(final CTConnectionSiteList cxnLst) {
        this.generatedSetterHelperImpl(cxnLst, CTCustomGeometry2DImpl.CXNLST$6, 0, (short)1);
    }
    
    @Override
    public CTConnectionSiteList addNewCxnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnectionSiteList target = null;
            target = (CTConnectionSiteList)this.get_store().add_element_user(CTCustomGeometry2DImpl.CXNLST$6);
            return target;
        }
    }
    
    @Override
    public void unsetCxnLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCustomGeometry2DImpl.CXNLST$6, 0);
        }
    }
    
    @Override
    public CTGeomRect getRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomRect target = null;
            target = (CTGeomRect)this.get_store().find_element_user(CTCustomGeometry2DImpl.RECT$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTCustomGeometry2DImpl.RECT$8) != 0;
        }
    }
    
    @Override
    public void setRect(final CTGeomRect rect) {
        this.generatedSetterHelperImpl(rect, CTCustomGeometry2DImpl.RECT$8, 0, (short)1);
    }
    
    @Override
    public CTGeomRect addNewRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGeomRect target = null;
            target = (CTGeomRect)this.get_store().add_element_user(CTCustomGeometry2DImpl.RECT$8);
            return target;
        }
    }
    
    @Override
    public void unsetRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTCustomGeometry2DImpl.RECT$8, 0);
        }
    }
    
    @Override
    public CTPath2DList getPathLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DList target = null;
            target = (CTPath2DList)this.get_store().find_element_user(CTCustomGeometry2DImpl.PATHLST$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPathLst(final CTPath2DList pathLst) {
        this.generatedSetterHelperImpl(pathLst, CTCustomGeometry2DImpl.PATHLST$10, 0, (short)1);
    }
    
    @Override
    public CTPath2DList addNewPathLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath2DList target = null;
            target = (CTPath2DList)this.get_store().add_element_user(CTCustomGeometry2DImpl.PATHLST$10);
            return target;
        }
    }
    
    static {
        AVLST$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "avLst");
        GDLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "gdLst");
        AHLST$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ahLst");
        CXNLST$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cxnLst");
        RECT$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "rect");
        PATHLST$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "pathLst");
    }
}
