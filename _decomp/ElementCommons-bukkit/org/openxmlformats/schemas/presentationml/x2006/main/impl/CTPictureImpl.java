// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionListModify;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTShapeProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTBlipFillProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPictureNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPicture;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPictureImpl extends XmlComplexContentImpl implements CTPicture
{
    private static final long serialVersionUID = 1L;
    private static final QName NVPICPR$0;
    private static final QName BLIPFILL$2;
    private static final QName SPPR$4;
    private static final QName STYLE$6;
    private static final QName EXTLST$8;
    
    public CTPictureImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPictureNonVisual getNvPicPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureNonVisual target = null;
            target = (CTPictureNonVisual)this.get_store().find_element_user(CTPictureImpl.NVPICPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvPicPr(final CTPictureNonVisual nvPicPr) {
        this.generatedSetterHelperImpl(nvPicPr, CTPictureImpl.NVPICPR$0, 0, (short)1);
    }
    
    @Override
    public CTPictureNonVisual addNewNvPicPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPictureNonVisual target = null;
            target = (CTPictureNonVisual)this.get_store().add_element_user(CTPictureImpl.NVPICPR$0);
            return target;
        }
    }
    
    @Override
    public CTBlipFillProperties getBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().find_element_user(CTPictureImpl.BLIPFILL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setBlipFill(final CTBlipFillProperties blipFill) {
        this.generatedSetterHelperImpl(blipFill, CTPictureImpl.BLIPFILL$2, 0, (short)1);
    }
    
    @Override
    public CTBlipFillProperties addNewBlipFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBlipFillProperties target = null;
            target = (CTBlipFillProperties)this.get_store().add_element_user(CTPictureImpl.BLIPFILL$2);
            return target;
        }
    }
    
    @Override
    public CTShapeProperties getSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().find_element_user(CTPictureImpl.SPPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setSpPr(final CTShapeProperties spPr) {
        this.generatedSetterHelperImpl(spPr, CTPictureImpl.SPPR$4, 0, (short)1);
    }
    
    @Override
    public CTShapeProperties addNewSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeProperties target = null;
            target = (CTShapeProperties)this.get_store().add_element_user(CTPictureImpl.SPPR$4);
            return target;
        }
    }
    
    @Override
    public CTShapeStyle getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().find_element_user(CTPictureImpl.STYLE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTPictureImpl.STYLE$6) != 0;
        }
    }
    
    @Override
    public void setStyle(final CTShapeStyle style) {
        this.generatedSetterHelperImpl(style, CTPictureImpl.STYLE$6, 0, (short)1);
    }
    
    @Override
    public CTShapeStyle addNewStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapeStyle target = null;
            target = (CTShapeStyle)this.get_store().add_element_user(CTPictureImpl.STYLE$6);
            return target;
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPictureImpl.STYLE$6, 0);
        }
    }
    
    @Override
    public CTExtensionListModify getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().find_element_user(CTPictureImpl.EXTLST$8, 0);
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
            return this.get_store().count_elements(CTPictureImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionListModify extLst) {
        this.generatedSetterHelperImpl((XmlObject)extLst, CTPictureImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTExtensionListModify addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionListModify target = null;
            target = (CTExtensionListModify)this.get_store().add_element_user(CTPictureImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTPictureImpl.EXTLST$8, 0);
        }
    }
    
    static {
        NVPICPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvPicPr");
        BLIPFILL$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "blipFill");
        SPPR$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "spPr");
        STYLE$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "style");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
    }
}
