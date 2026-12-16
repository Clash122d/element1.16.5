// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTAnchorClientData;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTRel;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPicture;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnector;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShape;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShape;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPositiveSize2D;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTPoint2D;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTAbsoluteAnchor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTAbsoluteAnchorImpl extends XmlComplexContentImpl implements CTAbsoluteAnchor
{
    private static final long serialVersionUID = 1L;
    private static final QName POS$0;
    private static final QName EXT$2;
    private static final QName SP$4;
    private static final QName GRPSP$6;
    private static final QName GRAPHICFRAME$8;
    private static final QName CXNSP$10;
    private static final QName PIC$12;
    private static final QName CONTENTPART$14;
    private static final QName CLIENTDATA$16;
    
    public CTAbsoluteAnchorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPoint2D getPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().find_element_user(CTAbsoluteAnchorImpl.POS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setPos(final CTPoint2D pos) {
        this.generatedSetterHelperImpl(pos, CTAbsoluteAnchorImpl.POS$0, 0, (short)1);
    }
    
    @Override
    public CTPoint2D addNewPos() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPoint2D target = null;
            target = (CTPoint2D)this.get_store().add_element_user(CTAbsoluteAnchorImpl.POS$0);
            return target;
        }
    }
    
    @Override
    public CTPositiveSize2D getExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().find_element_user(CTAbsoluteAnchorImpl.EXT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setExt(final CTPositiveSize2D ext) {
        this.generatedSetterHelperImpl(ext, CTAbsoluteAnchorImpl.EXT$2, 0, (short)1);
    }
    
    @Override
    public CTPositiveSize2D addNewExt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPositiveSize2D target = null;
            target = (CTPositiveSize2D)this.get_store().add_element_user(CTAbsoluteAnchorImpl.EXT$2);
            return target;
        }
    }
    
    @Override
    public CTShape getSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().find_element_user(CTAbsoluteAnchorImpl.SP$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbsoluteAnchorImpl.SP$4) != 0;
        }
    }
    
    @Override
    public void setSp(final CTShape sp) {
        this.generatedSetterHelperImpl(sp, CTAbsoluteAnchorImpl.SP$4, 0, (short)1);
    }
    
    @Override
    public CTShape addNewSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().add_element_user(CTAbsoluteAnchorImpl.SP$4);
            return target;
        }
    }
    
    @Override
    public void unsetSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbsoluteAnchorImpl.SP$4, 0);
        }
    }
    
    @Override
    public CTGroupShape getGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().find_element_user(CTAbsoluteAnchorImpl.GRPSP$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbsoluteAnchorImpl.GRPSP$6) != 0;
        }
    }
    
    @Override
    public void setGrpSp(final CTGroupShape grpSp) {
        this.generatedSetterHelperImpl(grpSp, CTAbsoluteAnchorImpl.GRPSP$6, 0, (short)1);
    }
    
    @Override
    public CTGroupShape addNewGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().add_element_user(CTAbsoluteAnchorImpl.GRPSP$6);
            return target;
        }
    }
    
    @Override
    public void unsetGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbsoluteAnchorImpl.GRPSP$6, 0);
        }
    }
    
    @Override
    public CTGraphicalObjectFrame getGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrame target = null;
            target = (CTGraphicalObjectFrame)this.get_store().find_element_user(CTAbsoluteAnchorImpl.GRAPHICFRAME$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbsoluteAnchorImpl.GRAPHICFRAME$8) != 0;
        }
    }
    
    @Override
    public void setGraphicFrame(final CTGraphicalObjectFrame graphicFrame) {
        this.generatedSetterHelperImpl(graphicFrame, CTAbsoluteAnchorImpl.GRAPHICFRAME$8, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObjectFrame addNewGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrame target = null;
            target = (CTGraphicalObjectFrame)this.get_store().add_element_user(CTAbsoluteAnchorImpl.GRAPHICFRAME$8);
            return target;
        }
    }
    
    @Override
    public void unsetGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbsoluteAnchorImpl.GRAPHICFRAME$8, 0);
        }
    }
    
    @Override
    public CTConnector getCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnector target = null;
            target = (CTConnector)this.get_store().find_element_user(CTAbsoluteAnchorImpl.CXNSP$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbsoluteAnchorImpl.CXNSP$10) != 0;
        }
    }
    
    @Override
    public void setCxnSp(final CTConnector cxnSp) {
        this.generatedSetterHelperImpl(cxnSp, CTAbsoluteAnchorImpl.CXNSP$10, 0, (short)1);
    }
    
    @Override
    public CTConnector addNewCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnector target = null;
            target = (CTConnector)this.get_store().add_element_user(CTAbsoluteAnchorImpl.CXNSP$10);
            return target;
        }
    }
    
    @Override
    public void unsetCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbsoluteAnchorImpl.CXNSP$10, 0);
        }
    }
    
    @Override
    public CTPicture getPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().find_element_user(CTAbsoluteAnchorImpl.PIC$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbsoluteAnchorImpl.PIC$12) != 0;
        }
    }
    
    @Override
    public void setPic(final CTPicture pic) {
        this.generatedSetterHelperImpl(pic, CTAbsoluteAnchorImpl.PIC$12, 0, (short)1);
    }
    
    @Override
    public CTPicture addNewPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().add_element_user(CTAbsoluteAnchorImpl.PIC$12);
            return target;
        }
    }
    
    @Override
    public void unsetPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbsoluteAnchorImpl.PIC$12, 0);
        }
    }
    
    @Override
    public CTRel getContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTAbsoluteAnchorImpl.CONTENTPART$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTAbsoluteAnchorImpl.CONTENTPART$14) != 0;
        }
    }
    
    @Override
    public void setContentPart(final CTRel contentPart) {
        this.generatedSetterHelperImpl((XmlObject)contentPart, CTAbsoluteAnchorImpl.CONTENTPART$14, 0, (short)1);
    }
    
    @Override
    public CTRel addNewContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTAbsoluteAnchorImpl.CONTENTPART$14);
            return target;
        }
    }
    
    @Override
    public void unsetContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTAbsoluteAnchorImpl.CONTENTPART$14, 0);
        }
    }
    
    @Override
    public CTAnchorClientData getClientData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorClientData target = null;
            target = (CTAnchorClientData)this.get_store().find_element_user(CTAbsoluteAnchorImpl.CLIENTDATA$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setClientData(final CTAnchorClientData clientData) {
        this.generatedSetterHelperImpl(clientData, CTAbsoluteAnchorImpl.CLIENTDATA$16, 0, (short)1);
    }
    
    @Override
    public CTAnchorClientData addNewClientData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorClientData target = null;
            target = (CTAnchorClientData)this.get_store().add_element_user(CTAbsoluteAnchorImpl.CLIENTDATA$16);
            return target;
        }
    }
    
    static {
        POS$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "pos");
        EXT$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "ext");
        SP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "sp");
        GRPSP$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "grpSp");
        GRAPHICFRAME$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "graphicFrame");
        CXNSP$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cxnSp");
        PIC$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "pic");
        CONTENTPART$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "contentPart");
        CLIENTDATA$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "clientData");
    }
}
