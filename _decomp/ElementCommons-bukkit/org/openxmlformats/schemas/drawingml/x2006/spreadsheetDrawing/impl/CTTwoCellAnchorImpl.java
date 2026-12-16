// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.STEditAs;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTAnchorClientData;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTRel;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPicture;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnector;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGraphicalObjectFrame;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShape;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShape;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTMarker;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTTwoCellAnchor;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTwoCellAnchorImpl extends XmlComplexContentImpl implements CTTwoCellAnchor
{
    private static final long serialVersionUID = 1L;
    private static final QName FROM$0;
    private static final QName TO$2;
    private static final QName SP$4;
    private static final QName GRPSP$6;
    private static final QName GRAPHICFRAME$8;
    private static final QName CXNSP$10;
    private static final QName PIC$12;
    private static final QName CONTENTPART$14;
    private static final QName CLIENTDATA$16;
    private static final QName EDITAS$18;
    
    public CTTwoCellAnchorImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTMarker getFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarker target = null;
            target = (CTMarker)this.get_store().find_element_user(CTTwoCellAnchorImpl.FROM$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setFrom(final CTMarker from) {
        this.generatedSetterHelperImpl(from, CTTwoCellAnchorImpl.FROM$0, 0, (short)1);
    }
    
    @Override
    public CTMarker addNewFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarker target = null;
            target = (CTMarker)this.get_store().add_element_user(CTTwoCellAnchorImpl.FROM$0);
            return target;
        }
    }
    
    @Override
    public CTMarker getTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarker target = null;
            target = (CTMarker)this.get_store().find_element_user(CTTwoCellAnchorImpl.TO$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setTo(final CTMarker to) {
        this.generatedSetterHelperImpl(to, CTTwoCellAnchorImpl.TO$2, 0, (short)1);
    }
    
    @Override
    public CTMarker addNewTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarker target = null;
            target = (CTMarker)this.get_store().add_element_user(CTTwoCellAnchorImpl.TO$2);
            return target;
        }
    }
    
    @Override
    public CTShape getSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().find_element_user(CTTwoCellAnchorImpl.SP$4, 0);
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
            return this.get_store().count_elements(CTTwoCellAnchorImpl.SP$4) != 0;
        }
    }
    
    @Override
    public void setSp(final CTShape sp) {
        this.generatedSetterHelperImpl(sp, CTTwoCellAnchorImpl.SP$4, 0, (short)1);
    }
    
    @Override
    public CTShape addNewSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().add_element_user(CTTwoCellAnchorImpl.SP$4);
            return target;
        }
    }
    
    @Override
    public void unsetSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTwoCellAnchorImpl.SP$4, 0);
        }
    }
    
    @Override
    public CTGroupShape getGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().find_element_user(CTTwoCellAnchorImpl.GRPSP$6, 0);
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
            return this.get_store().count_elements(CTTwoCellAnchorImpl.GRPSP$6) != 0;
        }
    }
    
    @Override
    public void setGrpSp(final CTGroupShape grpSp) {
        this.generatedSetterHelperImpl(grpSp, CTTwoCellAnchorImpl.GRPSP$6, 0, (short)1);
    }
    
    @Override
    public CTGroupShape addNewGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().add_element_user(CTTwoCellAnchorImpl.GRPSP$6);
            return target;
        }
    }
    
    @Override
    public void unsetGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTwoCellAnchorImpl.GRPSP$6, 0);
        }
    }
    
    @Override
    public CTGraphicalObjectFrame getGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrame target = null;
            target = (CTGraphicalObjectFrame)this.get_store().find_element_user(CTTwoCellAnchorImpl.GRAPHICFRAME$8, 0);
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
            return this.get_store().count_elements(CTTwoCellAnchorImpl.GRAPHICFRAME$8) != 0;
        }
    }
    
    @Override
    public void setGraphicFrame(final CTGraphicalObjectFrame graphicFrame) {
        this.generatedSetterHelperImpl(graphicFrame, CTTwoCellAnchorImpl.GRAPHICFRAME$8, 0, (short)1);
    }
    
    @Override
    public CTGraphicalObjectFrame addNewGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrame target = null;
            target = (CTGraphicalObjectFrame)this.get_store().add_element_user(CTTwoCellAnchorImpl.GRAPHICFRAME$8);
            return target;
        }
    }
    
    @Override
    public void unsetGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTwoCellAnchorImpl.GRAPHICFRAME$8, 0);
        }
    }
    
    @Override
    public CTConnector getCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnector target = null;
            target = (CTConnector)this.get_store().find_element_user(CTTwoCellAnchorImpl.CXNSP$10, 0);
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
            return this.get_store().count_elements(CTTwoCellAnchorImpl.CXNSP$10) != 0;
        }
    }
    
    @Override
    public void setCxnSp(final CTConnector cxnSp) {
        this.generatedSetterHelperImpl(cxnSp, CTTwoCellAnchorImpl.CXNSP$10, 0, (short)1);
    }
    
    @Override
    public CTConnector addNewCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnector target = null;
            target = (CTConnector)this.get_store().add_element_user(CTTwoCellAnchorImpl.CXNSP$10);
            return target;
        }
    }
    
    @Override
    public void unsetCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTwoCellAnchorImpl.CXNSP$10, 0);
        }
    }
    
    @Override
    public CTPicture getPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().find_element_user(CTTwoCellAnchorImpl.PIC$12, 0);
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
            return this.get_store().count_elements(CTTwoCellAnchorImpl.PIC$12) != 0;
        }
    }
    
    @Override
    public void setPic(final CTPicture pic) {
        this.generatedSetterHelperImpl(pic, CTTwoCellAnchorImpl.PIC$12, 0, (short)1);
    }
    
    @Override
    public CTPicture addNewPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().add_element_user(CTTwoCellAnchorImpl.PIC$12);
            return target;
        }
    }
    
    @Override
    public void unsetPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTwoCellAnchorImpl.PIC$12, 0);
        }
    }
    
    @Override
    public CTRel getContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTTwoCellAnchorImpl.CONTENTPART$14, 0);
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
            return this.get_store().count_elements(CTTwoCellAnchorImpl.CONTENTPART$14) != 0;
        }
    }
    
    @Override
    public void setContentPart(final CTRel contentPart) {
        this.generatedSetterHelperImpl((XmlObject)contentPart, CTTwoCellAnchorImpl.CONTENTPART$14, 0, (short)1);
    }
    
    @Override
    public CTRel addNewContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTTwoCellAnchorImpl.CONTENTPART$14);
            return target;
        }
    }
    
    @Override
    public void unsetContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTwoCellAnchorImpl.CONTENTPART$14, 0);
        }
    }
    
    @Override
    public CTAnchorClientData getClientData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorClientData target = null;
            target = (CTAnchorClientData)this.get_store().find_element_user(CTTwoCellAnchorImpl.CLIENTDATA$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setClientData(final CTAnchorClientData clientData) {
        this.generatedSetterHelperImpl(clientData, CTTwoCellAnchorImpl.CLIENTDATA$16, 0, (short)1);
    }
    
    @Override
    public CTAnchorClientData addNewClientData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorClientData target = null;
            target = (CTAnchorClientData)this.get_store().add_element_user(CTTwoCellAnchorImpl.CLIENTDATA$16);
            return target;
        }
    }
    
    @Override
    public STEditAs.Enum getEditAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTwoCellAnchorImpl.EDITAS$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTTwoCellAnchorImpl.EDITAS$18);
            }
            if (target == null) {
                return null;
            }
            return (STEditAs.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STEditAs xgetEditAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEditAs target = null;
            target = (STEditAs)this.get_store().find_attribute_user(CTTwoCellAnchorImpl.EDITAS$18);
            if (target == null) {
                target = (STEditAs)this.get_default_attribute_value(CTTwoCellAnchorImpl.EDITAS$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEditAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTTwoCellAnchorImpl.EDITAS$18) != null;
        }
    }
    
    @Override
    public void setEditAs(final STEditAs.Enum editAs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTwoCellAnchorImpl.EDITAS$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTwoCellAnchorImpl.EDITAS$18);
            }
            target.setEnumValue(editAs);
        }
    }
    
    @Override
    public void xsetEditAs(final STEditAs editAs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEditAs target = null;
            target = (STEditAs)this.get_store().find_attribute_user(CTTwoCellAnchorImpl.EDITAS$18);
            if (target == null) {
                target = (STEditAs)this.get_store().add_attribute_user(CTTwoCellAnchorImpl.EDITAS$18);
            }
            target.set(editAs);
        }
    }
    
    @Override
    public void unsetEditAs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTTwoCellAnchorImpl.EDITAS$18);
        }
    }
    
    static {
        FROM$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "from");
        TO$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "to");
        SP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "sp");
        GRPSP$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "grpSp");
        GRAPHICFRAME$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "graphicFrame");
        CXNSP$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cxnSp");
        PIC$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "pic");
        CONTENTPART$14 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "contentPart");
        CLIENTDATA$16 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "clientData");
        EDITAS$18 = new QName("", "editAs");
    }
}
