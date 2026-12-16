// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualPictureProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTNonVisualDrawingProps;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPictureNonVisual;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPictureNonVisualImpl extends XmlComplexContentImpl implements CTPictureNonVisual
{
    private static final long serialVersionUID = 1L;
    private static final QName CNVPR$0;
    private static final QName CNVPICPR$2;
    private static final QName NVPR$4;
    
    public CTPictureNonVisualImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTNonVisualDrawingProps getCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().find_element_user(CTPictureNonVisualImpl.CNVPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvPr(final CTNonVisualDrawingProps cNvPr) {
        this.generatedSetterHelperImpl(cNvPr, CTPictureNonVisualImpl.CNVPR$0, 0, (short)1);
    }
    
    @Override
    public CTNonVisualDrawingProps addNewCNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualDrawingProps target = null;
            target = (CTNonVisualDrawingProps)this.get_store().add_element_user(CTPictureNonVisualImpl.CNVPR$0);
            return target;
        }
    }
    
    @Override
    public CTNonVisualPictureProperties getCNvPicPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualPictureProperties target = null;
            target = (CTNonVisualPictureProperties)this.get_store().find_element_user(CTPictureNonVisualImpl.CNVPICPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCNvPicPr(final CTNonVisualPictureProperties cNvPicPr) {
        this.generatedSetterHelperImpl(cNvPicPr, CTPictureNonVisualImpl.CNVPICPR$2, 0, (short)1);
    }
    
    @Override
    public CTNonVisualPictureProperties addNewCNvPicPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTNonVisualPictureProperties target = null;
            target = (CTNonVisualPictureProperties)this.get_store().add_element_user(CTPictureNonVisualImpl.CNVPICPR$2);
            return target;
        }
    }
    
    @Override
    public CTApplicationNonVisualDrawingProps getNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTApplicationNonVisualDrawingProps target = null;
            target = (CTApplicationNonVisualDrawingProps)this.get_store().find_element_user(CTPictureNonVisualImpl.NVPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvPr(final CTApplicationNonVisualDrawingProps nvPr) {
        this.generatedSetterHelperImpl(nvPr, CTPictureNonVisualImpl.NVPR$4, 0, (short)1);
    }
    
    @Override
    public CTApplicationNonVisualDrawingProps addNewNvPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTApplicationNonVisualDrawingProps target = null;
            target = (CTApplicationNonVisualDrawingProps)this.get_store().add_element_user(CTPictureNonVisualImpl.NVPR$4);
            return target;
        }
    }
    
    static {
        CNVPR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvPr");
        CNVPICPR$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cNvPicPr");
        NVPR$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "nvPr");
    }
}
