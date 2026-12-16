// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTPicture;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTConnector;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGraphicalObjectFrame;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTShape;
import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTGroupShapeProperties;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShapeNonVisual;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTGroupShape;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGroupShapeImpl extends XmlComplexContentImpl implements CTGroupShape
{
    private static final long serialVersionUID = 1L;
    private static final QName NVGRPSPPR$0;
    private static final QName GRPSPPR$2;
    private static final QName SP$4;
    private static final QName GRPSP$6;
    private static final QName GRAPHICFRAME$8;
    private static final QName CXNSP$10;
    private static final QName PIC$12;
    
    public CTGroupShapeImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTGroupShapeNonVisual getNvGrpSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShapeNonVisual target = null;
            target = (CTGroupShapeNonVisual)this.get_store().find_element_user(CTGroupShapeImpl.NVGRPSPPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setNvGrpSpPr(final CTGroupShapeNonVisual nvGrpSpPr) {
        this.generatedSetterHelperImpl(nvGrpSpPr, CTGroupShapeImpl.NVGRPSPPR$0, 0, (short)1);
    }
    
    @Override
    public CTGroupShapeNonVisual addNewNvGrpSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShapeNonVisual target = null;
            target = (CTGroupShapeNonVisual)this.get_store().add_element_user(CTGroupShapeImpl.NVGRPSPPR$0);
            return target;
        }
    }
    
    @Override
    public CTGroupShapeProperties getGrpSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShapeProperties target = null;
            target = (CTGroupShapeProperties)this.get_store().find_element_user(CTGroupShapeImpl.GRPSPPR$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setGrpSpPr(final CTGroupShapeProperties grpSpPr) {
        this.generatedSetterHelperImpl(grpSpPr, CTGroupShapeImpl.GRPSPPR$2, 0, (short)1);
    }
    
    @Override
    public CTGroupShapeProperties addNewGrpSpPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShapeProperties target = null;
            target = (CTGroupShapeProperties)this.get_store().add_element_user(CTGroupShapeImpl.GRPSPPR$2);
            return target;
        }
    }
    
    @Override
    public List<CTShape> getSpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SpList extends AbstractList<CTShape>
            {
                @Override
                public CTShape get(final int i) {
                    return CTGroupShapeImpl.this.getSpArray(i);
                }
                
                @Override
                public CTShape set(final int i, final CTShape o) {
                    final CTShape old = CTGroupShapeImpl.this.getSpArray(i);
                    CTGroupShapeImpl.this.setSpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShape o) {
                    CTGroupShapeImpl.this.insertNewSp(i).set(o);
                }
                
                @Override
                public CTShape remove(final int i) {
                    final CTShape old = CTGroupShapeImpl.this.getSpArray(i);
                    CTGroupShapeImpl.this.removeSp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupShapeImpl.this.sizeOfSpArray();
                }
            }
            return new SpList();
        }
    }
    
    @Override
    public CTShape[] getSpArray() {
        return this.getXmlObjectArray(CTGroupShapeImpl.SP$4, new CTShape[0]);
    }
    
    @Override
    public CTShape getSpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().find_element_user(CTGroupShapeImpl.SP$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSpArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupShapeImpl.SP$4);
        }
    }
    
    @Override
    public void setSpArray(final CTShape[] spArray) {
        this.check_orphaned();
        this.arraySetterHelper(spArray, CTGroupShapeImpl.SP$4);
    }
    
    @Override
    public void setSpArray(final int i, final CTShape sp) {
        this.generatedSetterHelperImpl(sp, CTGroupShapeImpl.SP$4, i, (short)2);
    }
    
    @Override
    public CTShape insertNewSp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().insert_element_user(CTGroupShapeImpl.SP$4, i);
            return target;
        }
    }
    
    @Override
    public CTShape addNewSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().add_element_user(CTGroupShapeImpl.SP$4);
            return target;
        }
    }
    
    @Override
    public void removeSp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupShapeImpl.SP$4, i);
        }
    }
    
    @Override
    public List<CTGroupShape> getGrpSpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GrpSpList extends AbstractList<CTGroupShape>
            {
                @Override
                public CTGroupShape get(final int i) {
                    return CTGroupShapeImpl.this.getGrpSpArray(i);
                }
                
                @Override
                public CTGroupShape set(final int i, final CTGroupShape o) {
                    final CTGroupShape old = CTGroupShapeImpl.this.getGrpSpArray(i);
                    CTGroupShapeImpl.this.setGrpSpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGroupShape o) {
                    CTGroupShapeImpl.this.insertNewGrpSp(i).set(o);
                }
                
                @Override
                public CTGroupShape remove(final int i) {
                    final CTGroupShape old = CTGroupShapeImpl.this.getGrpSpArray(i);
                    CTGroupShapeImpl.this.removeGrpSp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupShapeImpl.this.sizeOfGrpSpArray();
                }
            }
            return new GrpSpList();
        }
    }
    
    @Override
    public CTGroupShape[] getGrpSpArray() {
        return this.getXmlObjectArray(CTGroupShapeImpl.GRPSP$6, new CTGroupShape[0]);
    }
    
    @Override
    public CTGroupShape getGrpSpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().find_element_user(CTGroupShapeImpl.GRPSP$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGrpSpArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupShapeImpl.GRPSP$6);
        }
    }
    
    @Override
    public void setGrpSpArray(final CTGroupShape[] grpSpArray) {
        this.check_orphaned();
        this.arraySetterHelper(grpSpArray, CTGroupShapeImpl.GRPSP$6);
    }
    
    @Override
    public void setGrpSpArray(final int i, final CTGroupShape grpSp) {
        this.generatedSetterHelperImpl(grpSp, CTGroupShapeImpl.GRPSP$6, i, (short)2);
    }
    
    @Override
    public CTGroupShape insertNewGrpSp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().insert_element_user(CTGroupShapeImpl.GRPSP$6, i);
            return target;
        }
    }
    
    @Override
    public CTGroupShape addNewGrpSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroupShape target = null;
            target = (CTGroupShape)this.get_store().add_element_user(CTGroupShapeImpl.GRPSP$6);
            return target;
        }
    }
    
    @Override
    public void removeGrpSp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupShapeImpl.GRPSP$6, i);
        }
    }
    
    @Override
    public List<CTGraphicalObjectFrame> getGraphicFrameList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GraphicFrameList extends AbstractList<CTGraphicalObjectFrame>
            {
                @Override
                public CTGraphicalObjectFrame get(final int i) {
                    return CTGroupShapeImpl.this.getGraphicFrameArray(i);
                }
                
                @Override
                public CTGraphicalObjectFrame set(final int i, final CTGraphicalObjectFrame o) {
                    final CTGraphicalObjectFrame old = CTGroupShapeImpl.this.getGraphicFrameArray(i);
                    CTGroupShapeImpl.this.setGraphicFrameArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGraphicalObjectFrame o) {
                    CTGroupShapeImpl.this.insertNewGraphicFrame(i).set(o);
                }
                
                @Override
                public CTGraphicalObjectFrame remove(final int i) {
                    final CTGraphicalObjectFrame old = CTGroupShapeImpl.this.getGraphicFrameArray(i);
                    CTGroupShapeImpl.this.removeGraphicFrame(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupShapeImpl.this.sizeOfGraphicFrameArray();
                }
            }
            return new GraphicFrameList();
        }
    }
    
    @Override
    public CTGraphicalObjectFrame[] getGraphicFrameArray() {
        return this.getXmlObjectArray(CTGroupShapeImpl.GRAPHICFRAME$8, new CTGraphicalObjectFrame[0]);
    }
    
    @Override
    public CTGraphicalObjectFrame getGraphicFrameArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrame target = null;
            target = (CTGraphicalObjectFrame)this.get_store().find_element_user(CTGroupShapeImpl.GRAPHICFRAME$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGraphicFrameArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupShapeImpl.GRAPHICFRAME$8);
        }
    }
    
    @Override
    public void setGraphicFrameArray(final CTGraphicalObjectFrame[] graphicFrameArray) {
        this.check_orphaned();
        this.arraySetterHelper(graphicFrameArray, CTGroupShapeImpl.GRAPHICFRAME$8);
    }
    
    @Override
    public void setGraphicFrameArray(final int i, final CTGraphicalObjectFrame graphicFrame) {
        this.generatedSetterHelperImpl(graphicFrame, CTGroupShapeImpl.GRAPHICFRAME$8, i, (short)2);
    }
    
    @Override
    public CTGraphicalObjectFrame insertNewGraphicFrame(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrame target = null;
            target = (CTGraphicalObjectFrame)this.get_store().insert_element_user(CTGroupShapeImpl.GRAPHICFRAME$8, i);
            return target;
        }
    }
    
    @Override
    public CTGraphicalObjectFrame addNewGraphicFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGraphicalObjectFrame target = null;
            target = (CTGraphicalObjectFrame)this.get_store().add_element_user(CTGroupShapeImpl.GRAPHICFRAME$8);
            return target;
        }
    }
    
    @Override
    public void removeGraphicFrame(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupShapeImpl.GRAPHICFRAME$8, i);
        }
    }
    
    @Override
    public List<CTConnector> getCxnSpList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CxnSpList extends AbstractList<CTConnector>
            {
                @Override
                public CTConnector get(final int i) {
                    return CTGroupShapeImpl.this.getCxnSpArray(i);
                }
                
                @Override
                public CTConnector set(final int i, final CTConnector o) {
                    final CTConnector old = CTGroupShapeImpl.this.getCxnSpArray(i);
                    CTGroupShapeImpl.this.setCxnSpArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTConnector o) {
                    CTGroupShapeImpl.this.insertNewCxnSp(i).set(o);
                }
                
                @Override
                public CTConnector remove(final int i) {
                    final CTConnector old = CTGroupShapeImpl.this.getCxnSpArray(i);
                    CTGroupShapeImpl.this.removeCxnSp(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupShapeImpl.this.sizeOfCxnSpArray();
                }
            }
            return new CxnSpList();
        }
    }
    
    @Override
    public CTConnector[] getCxnSpArray() {
        return this.getXmlObjectArray(CTGroupShapeImpl.CXNSP$10, new CTConnector[0]);
    }
    
    @Override
    public CTConnector getCxnSpArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnector target = null;
            target = (CTConnector)this.get_store().find_element_user(CTGroupShapeImpl.CXNSP$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCxnSpArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupShapeImpl.CXNSP$10);
        }
    }
    
    @Override
    public void setCxnSpArray(final CTConnector[] cxnSpArray) {
        this.check_orphaned();
        this.arraySetterHelper(cxnSpArray, CTGroupShapeImpl.CXNSP$10);
    }
    
    @Override
    public void setCxnSpArray(final int i, final CTConnector cxnSp) {
        this.generatedSetterHelperImpl(cxnSp, CTGroupShapeImpl.CXNSP$10, i, (short)2);
    }
    
    @Override
    public CTConnector insertNewCxnSp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnector target = null;
            target = (CTConnector)this.get_store().insert_element_user(CTGroupShapeImpl.CXNSP$10, i);
            return target;
        }
    }
    
    @Override
    public CTConnector addNewCxnSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTConnector target = null;
            target = (CTConnector)this.get_store().add_element_user(CTGroupShapeImpl.CXNSP$10);
            return target;
        }
    }
    
    @Override
    public void removeCxnSp(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupShapeImpl.CXNSP$10, i);
        }
    }
    
    @Override
    public List<CTPicture> getPicList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PicList extends AbstractList<CTPicture>
            {
                @Override
                public CTPicture get(final int i) {
                    return CTGroupShapeImpl.this.getPicArray(i);
                }
                
                @Override
                public CTPicture set(final int i, final CTPicture o) {
                    final CTPicture old = CTGroupShapeImpl.this.getPicArray(i);
                    CTGroupShapeImpl.this.setPicArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPicture o) {
                    CTGroupShapeImpl.this.insertNewPic(i).set(o);
                }
                
                @Override
                public CTPicture remove(final int i) {
                    final CTPicture old = CTGroupShapeImpl.this.getPicArray(i);
                    CTGroupShapeImpl.this.removePic(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupShapeImpl.this.sizeOfPicArray();
                }
            }
            return new PicList();
        }
    }
    
    @Override
    public CTPicture[] getPicArray() {
        return this.getXmlObjectArray(CTGroupShapeImpl.PIC$12, new CTPicture[0]);
    }
    
    @Override
    public CTPicture getPicArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().find_element_user(CTGroupShapeImpl.PIC$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPicArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupShapeImpl.PIC$12);
        }
    }
    
    @Override
    public void setPicArray(final CTPicture[] picArray) {
        this.check_orphaned();
        this.arraySetterHelper(picArray, CTGroupShapeImpl.PIC$12);
    }
    
    @Override
    public void setPicArray(final int i, final CTPicture pic) {
        this.generatedSetterHelperImpl(pic, CTGroupShapeImpl.PIC$12, i, (short)2);
    }
    
    @Override
    public CTPicture insertNewPic(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().insert_element_user(CTGroupShapeImpl.PIC$12, i);
            return target;
        }
    }
    
    @Override
    public CTPicture addNewPic() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().add_element_user(CTGroupShapeImpl.PIC$12);
            return target;
        }
    }
    
    @Override
    public void removePic(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupShapeImpl.PIC$12, i);
        }
    }
    
    static {
        NVGRPSPPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "nvGrpSpPr");
        GRPSPPR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "grpSpPr");
        SP$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "sp");
        GRPSP$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "grpSp");
        GRAPHICFRAME$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "graphicFrame");
        CXNSP$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "cxnSp");
        PIC$12 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "pic");
    }
}
