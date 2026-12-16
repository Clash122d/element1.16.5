// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import com.microsoft.schemas.vml.STEditAs;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STColorType;
import com.microsoft.schemas.office.office.STInsetMode;
import com.microsoft.schemas.office.office.STDiagramLayout;
import com.microsoft.schemas.office.office.STHrAlign;
import org.apache.xmlbeans.XmlFloat;
import org.apache.xmlbeans.XmlInteger;
import java.math.BigInteger;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import com.microsoft.schemas.office.office.CTDiagram;
import com.microsoft.schemas.vml.CTRoundRect;
import com.microsoft.schemas.vml.CTRect;
import com.microsoft.schemas.vml.CTPolyLine;
import com.microsoft.schemas.vml.CTOval;
import com.microsoft.schemas.vml.CTLine;
import com.microsoft.schemas.vml.CTImage;
import com.microsoft.schemas.vml.CTCurve;
import com.microsoft.schemas.vml.CTArc;
import com.microsoft.schemas.vml.CTShapetype;
import com.microsoft.schemas.vml.CTShape;
import com.microsoft.schemas.office.powerpoint.CTRel;
import com.microsoft.schemas.office.excel.CTClientData;
import com.microsoft.schemas.office.word.CTBorder;
import com.microsoft.schemas.office.word.CTAnchorLock;
import com.microsoft.schemas.office.word.CTWrap;
import com.microsoft.schemas.office.office.CTSignatureLine;
import com.microsoft.schemas.office.office.CTClipPath;
import com.microsoft.schemas.office.office.CTLock;
import com.microsoft.schemas.office.office.CTCallout;
import com.microsoft.schemas.office.office.CTExtrusion;
import com.microsoft.schemas.office.office.CTSkew;
import com.microsoft.schemas.vml.CTImageData;
import com.microsoft.schemas.vml.CTTextPath;
import com.microsoft.schemas.vml.CTTextbox;
import com.microsoft.schemas.vml.CTShadow;
import com.microsoft.schemas.vml.CTStroke;
import com.microsoft.schemas.vml.CTFill;
import com.microsoft.schemas.vml.CTHandles;
import com.microsoft.schemas.vml.CTFormulas;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import com.microsoft.schemas.vml.CTPath;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTGroup;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTGroupImpl extends XmlComplexContentImpl implements CTGroup
{
    private static final long serialVersionUID = 1L;
    private static final QName PATH$0;
    private static final QName FORMULAS$2;
    private static final QName HANDLES$4;
    private static final QName FILL$6;
    private static final QName STROKE$8;
    private static final QName SHADOW$10;
    private static final QName TEXTBOX$12;
    private static final QName TEXTPATH$14;
    private static final QName IMAGEDATA$16;
    private static final QName SKEW$18;
    private static final QName EXTRUSION$20;
    private static final QName CALLOUT$22;
    private static final QName LOCK$24;
    private static final QName CLIPPATH$26;
    private static final QName SIGNATURELINE$28;
    private static final QName WRAP$30;
    private static final QName ANCHORLOCK$32;
    private static final QName BORDERTOP$34;
    private static final QName BORDERBOTTOM$36;
    private static final QName BORDERLEFT$38;
    private static final QName BORDERRIGHT$40;
    private static final QName CLIENTDATA$42;
    private static final QName TEXTDATA$44;
    private static final QName GROUP$46;
    private static final QName SHAPE$48;
    private static final QName SHAPETYPE$50;
    private static final QName ARC$52;
    private static final QName CURVE$54;
    private static final QName IMAGE$56;
    private static final QName LINE$58;
    private static final QName OVAL$60;
    private static final QName POLYLINE$62;
    private static final QName RECT$64;
    private static final QName ROUNDRECT$66;
    private static final QName DIAGRAM$68;
    private static final QName ID$70;
    private static final QName STYLE$72;
    private static final QName HREF$74;
    private static final QName TARGET$76;
    private static final QName CLASS1$78;
    private static final QName TITLE$80;
    private static final QName ALT$82;
    private static final QName COORDSIZE$84;
    private static final QName COORDORIGIN$86;
    private static final QName WRAPCOORDS$88;
    private static final QName PRINT$90;
    private static final QName SPID$92;
    private static final QName ONED$94;
    private static final QName REGROUPID$96;
    private static final QName DOUBLECLICKNOTIFY$98;
    private static final QName BUTTON$100;
    private static final QName USERHIDDEN$102;
    private static final QName BULLET$104;
    private static final QName HR$106;
    private static final QName HRSTD$108;
    private static final QName HRNOSHADE$110;
    private static final QName HRPCT$112;
    private static final QName HRALIGN$114;
    private static final QName ALLOWINCELL$116;
    private static final QName ALLOWOVERLAP$118;
    private static final QName USERDRAWN$120;
    private static final QName BORDERTOPCOLOR$122;
    private static final QName BORDERLEFTCOLOR$124;
    private static final QName BORDERBOTTOMCOLOR$126;
    private static final QName BORDERRIGHTCOLOR$128;
    private static final QName DGMLAYOUT$130;
    private static final QName DGMNODEKIND$132;
    private static final QName DGMLAYOUTMRU$134;
    private static final QName INSETMODE$136;
    private static final QName FILLED$138;
    private static final QName FILLCOLOR$140;
    private static final QName EDITAS$142;
    private static final QName TABLEPROPERTIES$144;
    private static final QName TABLELIMITS$146;
    
    public CTGroupImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTPath> getPathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PathList extends AbstractList<CTPath>
            {
                @Override
                public CTPath get(final int i) {
                    return CTGroupImpl.this.getPathArray(i);
                }
                
                @Override
                public CTPath set(final int i, final CTPath o) {
                    final CTPath old = CTGroupImpl.this.getPathArray(i);
                    CTGroupImpl.this.setPathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath o) {
                    CTGroupImpl.this.insertNewPath(i).set(o);
                }
                
                @Override
                public CTPath remove(final int i) {
                    final CTPath old = CTGroupImpl.this.getPathArray(i);
                    CTGroupImpl.this.removePath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfPathArray();
                }
            }
            return new PathList();
        }
    }
    
    @Override
    public CTPath[] getPathArray() {
        return this.getXmlObjectArray(CTGroupImpl.PATH$0, new CTPath[0]);
    }
    
    @Override
    public CTPath getPathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().find_element_user(CTGroupImpl.PATH$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.PATH$0);
        }
    }
    
    @Override
    public void setPathArray(final CTPath[] pathArray) {
        this.check_orphaned();
        this.arraySetterHelper(pathArray, CTGroupImpl.PATH$0);
    }
    
    @Override
    public void setPathArray(final int i, final CTPath path) {
        this.generatedSetterHelperImpl(path, CTGroupImpl.PATH$0, i, (short)2);
    }
    
    @Override
    public CTPath insertNewPath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().insert_element_user(CTGroupImpl.PATH$0, i);
            return target;
        }
    }
    
    @Override
    public CTPath addNewPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().add_element_user(CTGroupImpl.PATH$0);
            return target;
        }
    }
    
    @Override
    public void removePath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.PATH$0, i);
        }
    }
    
    @Override
    public List<CTFormulas> getFormulasList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FormulasList extends AbstractList<CTFormulas>
            {
                @Override
                public CTFormulas get(final int i) {
                    return CTGroupImpl.this.getFormulasArray(i);
                }
                
                @Override
                public CTFormulas set(final int i, final CTFormulas o) {
                    final CTFormulas old = CTGroupImpl.this.getFormulasArray(i);
                    CTGroupImpl.this.setFormulasArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFormulas o) {
                    CTGroupImpl.this.insertNewFormulas(i).set(o);
                }
                
                @Override
                public CTFormulas remove(final int i) {
                    final CTFormulas old = CTGroupImpl.this.getFormulasArray(i);
                    CTGroupImpl.this.removeFormulas(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfFormulasArray();
                }
            }
            return new FormulasList();
        }
    }
    
    @Override
    public CTFormulas[] getFormulasArray() {
        return this.getXmlObjectArray(CTGroupImpl.FORMULAS$2, new CTFormulas[0]);
    }
    
    @Override
    public CTFormulas getFormulasArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().find_element_user(CTGroupImpl.FORMULAS$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFormulasArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.FORMULAS$2);
        }
    }
    
    @Override
    public void setFormulasArray(final CTFormulas[] formulasArray) {
        this.check_orphaned();
        this.arraySetterHelper(formulasArray, CTGroupImpl.FORMULAS$2);
    }
    
    @Override
    public void setFormulasArray(final int i, final CTFormulas formulas) {
        this.generatedSetterHelperImpl(formulas, CTGroupImpl.FORMULAS$2, i, (short)2);
    }
    
    @Override
    public CTFormulas insertNewFormulas(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().insert_element_user(CTGroupImpl.FORMULAS$2, i);
            return target;
        }
    }
    
    @Override
    public CTFormulas addNewFormulas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().add_element_user(CTGroupImpl.FORMULAS$2);
            return target;
        }
    }
    
    @Override
    public void removeFormulas(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.FORMULAS$2, i);
        }
    }
    
    @Override
    public List<CTHandles> getHandlesList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HandlesList extends AbstractList<CTHandles>
            {
                @Override
                public CTHandles get(final int i) {
                    return CTGroupImpl.this.getHandlesArray(i);
                }
                
                @Override
                public CTHandles set(final int i, final CTHandles o) {
                    final CTHandles old = CTGroupImpl.this.getHandlesArray(i);
                    CTGroupImpl.this.setHandlesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHandles o) {
                    CTGroupImpl.this.insertNewHandles(i).set(o);
                }
                
                @Override
                public CTHandles remove(final int i) {
                    final CTHandles old = CTGroupImpl.this.getHandlesArray(i);
                    CTGroupImpl.this.removeHandles(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfHandlesArray();
                }
            }
            return new HandlesList();
        }
    }
    
    @Override
    public CTHandles[] getHandlesArray() {
        return this.getXmlObjectArray(CTGroupImpl.HANDLES$4, new CTHandles[0]);
    }
    
    @Override
    public CTHandles getHandlesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().find_element_user(CTGroupImpl.HANDLES$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHandlesArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.HANDLES$4);
        }
    }
    
    @Override
    public void setHandlesArray(final CTHandles[] handlesArray) {
        this.check_orphaned();
        this.arraySetterHelper(handlesArray, CTGroupImpl.HANDLES$4);
    }
    
    @Override
    public void setHandlesArray(final int i, final CTHandles handles) {
        this.generatedSetterHelperImpl(handles, CTGroupImpl.HANDLES$4, i, (short)2);
    }
    
    @Override
    public CTHandles insertNewHandles(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().insert_element_user(CTGroupImpl.HANDLES$4, i);
            return target;
        }
    }
    
    @Override
    public CTHandles addNewHandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().add_element_user(CTGroupImpl.HANDLES$4);
            return target;
        }
    }
    
    @Override
    public void removeHandles(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.HANDLES$4, i);
        }
    }
    
    @Override
    public List<CTFill> getFillList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FillList extends AbstractList<CTFill>
            {
                @Override
                public CTFill get(final int i) {
                    return CTGroupImpl.this.getFillArray(i);
                }
                
                @Override
                public CTFill set(final int i, final CTFill o) {
                    final CTFill old = CTGroupImpl.this.getFillArray(i);
                    CTGroupImpl.this.setFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFill o) {
                    CTGroupImpl.this.insertNewFill(i).set(o);
                }
                
                @Override
                public CTFill remove(final int i) {
                    final CTFill old = CTGroupImpl.this.getFillArray(i);
                    CTGroupImpl.this.removeFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfFillArray();
                }
            }
            return new FillList();
        }
    }
    
    @Override
    public CTFill[] getFillArray() {
        return this.getXmlObjectArray(CTGroupImpl.FILL$6, new CTFill[0]);
    }
    
    @Override
    public CTFill getFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().find_element_user(CTGroupImpl.FILL$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFillArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.FILL$6);
        }
    }
    
    @Override
    public void setFillArray(final CTFill[] fillArray) {
        this.check_orphaned();
        this.arraySetterHelper(fillArray, CTGroupImpl.FILL$6);
    }
    
    @Override
    public void setFillArray(final int i, final CTFill fill) {
        this.generatedSetterHelperImpl(fill, CTGroupImpl.FILL$6, i, (short)2);
    }
    
    @Override
    public CTFill insertNewFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().insert_element_user(CTGroupImpl.FILL$6, i);
            return target;
        }
    }
    
    @Override
    public CTFill addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().add_element_user(CTGroupImpl.FILL$6);
            return target;
        }
    }
    
    @Override
    public void removeFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.FILL$6, i);
        }
    }
    
    @Override
    public List<CTStroke> getStrokeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class StrokeList extends AbstractList<CTStroke>
            {
                @Override
                public CTStroke get(final int i) {
                    return CTGroupImpl.this.getStrokeArray(i);
                }
                
                @Override
                public CTStroke set(final int i, final CTStroke o) {
                    final CTStroke old = CTGroupImpl.this.getStrokeArray(i);
                    CTGroupImpl.this.setStrokeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTStroke o) {
                    CTGroupImpl.this.insertNewStroke(i).set(o);
                }
                
                @Override
                public CTStroke remove(final int i) {
                    final CTStroke old = CTGroupImpl.this.getStrokeArray(i);
                    CTGroupImpl.this.removeStroke(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfStrokeArray();
                }
            }
            return new StrokeList();
        }
    }
    
    @Override
    public CTStroke[] getStrokeArray() {
        return this.getXmlObjectArray(CTGroupImpl.STROKE$8, new CTStroke[0]);
    }
    
    @Override
    public CTStroke getStrokeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().find_element_user(CTGroupImpl.STROKE$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfStrokeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.STROKE$8);
        }
    }
    
    @Override
    public void setStrokeArray(final CTStroke[] strokeArray) {
        this.check_orphaned();
        this.arraySetterHelper(strokeArray, CTGroupImpl.STROKE$8);
    }
    
    @Override
    public void setStrokeArray(final int i, final CTStroke stroke) {
        this.generatedSetterHelperImpl(stroke, CTGroupImpl.STROKE$8, i, (short)2);
    }
    
    @Override
    public CTStroke insertNewStroke(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().insert_element_user(CTGroupImpl.STROKE$8, i);
            return target;
        }
    }
    
    @Override
    public CTStroke addNewStroke() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().add_element_user(CTGroupImpl.STROKE$8);
            return target;
        }
    }
    
    @Override
    public void removeStroke(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.STROKE$8, i);
        }
    }
    
    @Override
    public List<CTShadow> getShadowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShadowList extends AbstractList<CTShadow>
            {
                @Override
                public CTShadow get(final int i) {
                    return CTGroupImpl.this.getShadowArray(i);
                }
                
                @Override
                public CTShadow set(final int i, final CTShadow o) {
                    final CTShadow old = CTGroupImpl.this.getShadowArray(i);
                    CTGroupImpl.this.setShadowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShadow o) {
                    CTGroupImpl.this.insertNewShadow(i).set(o);
                }
                
                @Override
                public CTShadow remove(final int i) {
                    final CTShadow old = CTGroupImpl.this.getShadowArray(i);
                    CTGroupImpl.this.removeShadow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfShadowArray();
                }
            }
            return new ShadowList();
        }
    }
    
    @Override
    public CTShadow[] getShadowArray() {
        return this.getXmlObjectArray(CTGroupImpl.SHADOW$10, new CTShadow[0]);
    }
    
    @Override
    public CTShadow getShadowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().find_element_user(CTGroupImpl.SHADOW$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfShadowArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.SHADOW$10);
        }
    }
    
    @Override
    public void setShadowArray(final CTShadow[] shadowArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadowArray, CTGroupImpl.SHADOW$10);
    }
    
    @Override
    public void setShadowArray(final int i, final CTShadow shadow) {
        this.generatedSetterHelperImpl(shadow, CTGroupImpl.SHADOW$10, i, (short)2);
    }
    
    @Override
    public CTShadow insertNewShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().insert_element_user(CTGroupImpl.SHADOW$10, i);
            return target;
        }
    }
    
    @Override
    public CTShadow addNewShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().add_element_user(CTGroupImpl.SHADOW$10);
            return target;
        }
    }
    
    @Override
    public void removeShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.SHADOW$10, i);
        }
    }
    
    @Override
    public List<CTTextbox> getTextboxList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextboxList extends AbstractList<CTTextbox>
            {
                @Override
                public CTTextbox get(final int i) {
                    return CTGroupImpl.this.getTextboxArray(i);
                }
                
                @Override
                public CTTextbox set(final int i, final CTTextbox o) {
                    final CTTextbox old = CTGroupImpl.this.getTextboxArray(i);
                    CTGroupImpl.this.setTextboxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextbox o) {
                    CTGroupImpl.this.insertNewTextbox(i).set(o);
                }
                
                @Override
                public CTTextbox remove(final int i) {
                    final CTTextbox old = CTGroupImpl.this.getTextboxArray(i);
                    CTGroupImpl.this.removeTextbox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfTextboxArray();
                }
            }
            return new TextboxList();
        }
    }
    
    @Override
    public CTTextbox[] getTextboxArray() {
        return this.getXmlObjectArray(CTGroupImpl.TEXTBOX$12, new CTTextbox[0]);
    }
    
    @Override
    public CTTextbox getTextboxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().find_element_user(CTGroupImpl.TEXTBOX$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTextboxArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.TEXTBOX$12);
        }
    }
    
    @Override
    public void setTextboxArray(final CTTextbox[] textboxArray) {
        this.check_orphaned();
        this.arraySetterHelper(textboxArray, CTGroupImpl.TEXTBOX$12);
    }
    
    @Override
    public void setTextboxArray(final int i, final CTTextbox textbox) {
        this.generatedSetterHelperImpl(textbox, CTGroupImpl.TEXTBOX$12, i, (short)2);
    }
    
    @Override
    public CTTextbox insertNewTextbox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().insert_element_user(CTGroupImpl.TEXTBOX$12, i);
            return target;
        }
    }
    
    @Override
    public CTTextbox addNewTextbox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().add_element_user(CTGroupImpl.TEXTBOX$12);
            return target;
        }
    }
    
    @Override
    public void removeTextbox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.TEXTBOX$12, i);
        }
    }
    
    @Override
    public List<CTTextPath> getTextpathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextpathList extends AbstractList<CTTextPath>
            {
                @Override
                public CTTextPath get(final int i) {
                    return CTGroupImpl.this.getTextpathArray(i);
                }
                
                @Override
                public CTTextPath set(final int i, final CTTextPath o) {
                    final CTTextPath old = CTGroupImpl.this.getTextpathArray(i);
                    CTGroupImpl.this.setTextpathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextPath o) {
                    CTGroupImpl.this.insertNewTextpath(i).set(o);
                }
                
                @Override
                public CTTextPath remove(final int i) {
                    final CTTextPath old = CTGroupImpl.this.getTextpathArray(i);
                    CTGroupImpl.this.removeTextpath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfTextpathArray();
                }
            }
            return new TextpathList();
        }
    }
    
    @Override
    public CTTextPath[] getTextpathArray() {
        return this.getXmlObjectArray(CTGroupImpl.TEXTPATH$14, new CTTextPath[0]);
    }
    
    @Override
    public CTTextPath getTextpathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().find_element_user(CTGroupImpl.TEXTPATH$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTextpathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.TEXTPATH$14);
        }
    }
    
    @Override
    public void setTextpathArray(final CTTextPath[] textpathArray) {
        this.check_orphaned();
        this.arraySetterHelper(textpathArray, CTGroupImpl.TEXTPATH$14);
    }
    
    @Override
    public void setTextpathArray(final int i, final CTTextPath textpath) {
        this.generatedSetterHelperImpl(textpath, CTGroupImpl.TEXTPATH$14, i, (short)2);
    }
    
    @Override
    public CTTextPath insertNewTextpath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().insert_element_user(CTGroupImpl.TEXTPATH$14, i);
            return target;
        }
    }
    
    @Override
    public CTTextPath addNewTextpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().add_element_user(CTGroupImpl.TEXTPATH$14);
            return target;
        }
    }
    
    @Override
    public void removeTextpath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.TEXTPATH$14, i);
        }
    }
    
    @Override
    public List<CTImageData> getImagedataList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ImagedataList extends AbstractList<CTImageData>
            {
                @Override
                public CTImageData get(final int i) {
                    return CTGroupImpl.this.getImagedataArray(i);
                }
                
                @Override
                public CTImageData set(final int i, final CTImageData o) {
                    final CTImageData old = CTGroupImpl.this.getImagedataArray(i);
                    CTGroupImpl.this.setImagedataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTImageData o) {
                    CTGroupImpl.this.insertNewImagedata(i).set(o);
                }
                
                @Override
                public CTImageData remove(final int i) {
                    final CTImageData old = CTGroupImpl.this.getImagedataArray(i);
                    CTGroupImpl.this.removeImagedata(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfImagedataArray();
                }
            }
            return new ImagedataList();
        }
    }
    
    @Override
    public CTImageData[] getImagedataArray() {
        return this.getXmlObjectArray(CTGroupImpl.IMAGEDATA$16, new CTImageData[0]);
    }
    
    @Override
    public CTImageData getImagedataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().find_element_user(CTGroupImpl.IMAGEDATA$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfImagedataArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.IMAGEDATA$16);
        }
    }
    
    @Override
    public void setImagedataArray(final CTImageData[] imagedataArray) {
        this.check_orphaned();
        this.arraySetterHelper(imagedataArray, CTGroupImpl.IMAGEDATA$16);
    }
    
    @Override
    public void setImagedataArray(final int i, final CTImageData imagedata) {
        this.generatedSetterHelperImpl(imagedata, CTGroupImpl.IMAGEDATA$16, i, (short)2);
    }
    
    @Override
    public CTImageData insertNewImagedata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().insert_element_user(CTGroupImpl.IMAGEDATA$16, i);
            return target;
        }
    }
    
    @Override
    public CTImageData addNewImagedata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().add_element_user(CTGroupImpl.IMAGEDATA$16);
            return target;
        }
    }
    
    @Override
    public void removeImagedata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.IMAGEDATA$16, i);
        }
    }
    
    @Override
    public List<CTSkew> getSkewList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SkewList extends AbstractList<CTSkew>
            {
                @Override
                public CTSkew get(final int i) {
                    return CTGroupImpl.this.getSkewArray(i);
                }
                
                @Override
                public CTSkew set(final int i, final CTSkew o) {
                    final CTSkew old = CTGroupImpl.this.getSkewArray(i);
                    CTGroupImpl.this.setSkewArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSkew o) {
                    CTGroupImpl.this.insertNewSkew(i).set((XmlObject)o);
                }
                
                @Override
                public CTSkew remove(final int i) {
                    final CTSkew old = CTGroupImpl.this.getSkewArray(i);
                    CTGroupImpl.this.removeSkew(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfSkewArray();
                }
            }
            return new SkewList();
        }
    }
    
    @Override
    public CTSkew[] getSkewArray() {
        return this.getXmlObjectArray(CTGroupImpl.SKEW$18, new CTSkew[0]);
    }
    
    @Override
    public CTSkew getSkewArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().find_element_user(CTGroupImpl.SKEW$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSkewArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.SKEW$18);
        }
    }
    
    @Override
    public void setSkewArray(final CTSkew[] skewArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])skewArray, CTGroupImpl.SKEW$18);
    }
    
    @Override
    public void setSkewArray(final int i, final CTSkew skew) {
        this.generatedSetterHelperImpl((XmlObject)skew, CTGroupImpl.SKEW$18, i, (short)2);
    }
    
    @Override
    public CTSkew insertNewSkew(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().insert_element_user(CTGroupImpl.SKEW$18, i);
            return target;
        }
    }
    
    @Override
    public CTSkew addNewSkew() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().add_element_user(CTGroupImpl.SKEW$18);
            return target;
        }
    }
    
    @Override
    public void removeSkew(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.SKEW$18, i);
        }
    }
    
    @Override
    public List<CTExtrusion> getExtrusionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ExtrusionList extends AbstractList<CTExtrusion>
            {
                @Override
                public CTExtrusion get(final int i) {
                    return CTGroupImpl.this.getExtrusionArray(i);
                }
                
                @Override
                public CTExtrusion set(final int i, final CTExtrusion o) {
                    final CTExtrusion old = CTGroupImpl.this.getExtrusionArray(i);
                    CTGroupImpl.this.setExtrusionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTExtrusion o) {
                    CTGroupImpl.this.insertNewExtrusion(i).set((XmlObject)o);
                }
                
                @Override
                public CTExtrusion remove(final int i) {
                    final CTExtrusion old = CTGroupImpl.this.getExtrusionArray(i);
                    CTGroupImpl.this.removeExtrusion(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfExtrusionArray();
                }
            }
            return new ExtrusionList();
        }
    }
    
    @Override
    public CTExtrusion[] getExtrusionArray() {
        return this.getXmlObjectArray(CTGroupImpl.EXTRUSION$20, new CTExtrusion[0]);
    }
    
    @Override
    public CTExtrusion getExtrusionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().find_element_user(CTGroupImpl.EXTRUSION$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfExtrusionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.EXTRUSION$20);
        }
    }
    
    @Override
    public void setExtrusionArray(final CTExtrusion[] extrusionArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])extrusionArray, CTGroupImpl.EXTRUSION$20);
    }
    
    @Override
    public void setExtrusionArray(final int i, final CTExtrusion extrusion) {
        this.generatedSetterHelperImpl((XmlObject)extrusion, CTGroupImpl.EXTRUSION$20, i, (short)2);
    }
    
    @Override
    public CTExtrusion insertNewExtrusion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().insert_element_user(CTGroupImpl.EXTRUSION$20, i);
            return target;
        }
    }
    
    @Override
    public CTExtrusion addNewExtrusion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().add_element_user(CTGroupImpl.EXTRUSION$20);
            return target;
        }
    }
    
    @Override
    public void removeExtrusion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.EXTRUSION$20, i);
        }
    }
    
    @Override
    public List<CTCallout> getCalloutList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CalloutList extends AbstractList<CTCallout>
            {
                @Override
                public CTCallout get(final int i) {
                    return CTGroupImpl.this.getCalloutArray(i);
                }
                
                @Override
                public CTCallout set(final int i, final CTCallout o) {
                    final CTCallout old = CTGroupImpl.this.getCalloutArray(i);
                    CTGroupImpl.this.setCalloutArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCallout o) {
                    CTGroupImpl.this.insertNewCallout(i).set((XmlObject)o);
                }
                
                @Override
                public CTCallout remove(final int i) {
                    final CTCallout old = CTGroupImpl.this.getCalloutArray(i);
                    CTGroupImpl.this.removeCallout(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfCalloutArray();
                }
            }
            return new CalloutList();
        }
    }
    
    @Override
    public CTCallout[] getCalloutArray() {
        return this.getXmlObjectArray(CTGroupImpl.CALLOUT$22, new CTCallout[0]);
    }
    
    @Override
    public CTCallout getCalloutArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().find_element_user(CTGroupImpl.CALLOUT$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCalloutArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.CALLOUT$22);
        }
    }
    
    @Override
    public void setCalloutArray(final CTCallout[] calloutArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])calloutArray, CTGroupImpl.CALLOUT$22);
    }
    
    @Override
    public void setCalloutArray(final int i, final CTCallout callout) {
        this.generatedSetterHelperImpl((XmlObject)callout, CTGroupImpl.CALLOUT$22, i, (short)2);
    }
    
    @Override
    public CTCallout insertNewCallout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().insert_element_user(CTGroupImpl.CALLOUT$22, i);
            return target;
        }
    }
    
    @Override
    public CTCallout addNewCallout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().add_element_user(CTGroupImpl.CALLOUT$22);
            return target;
        }
    }
    
    @Override
    public void removeCallout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.CALLOUT$22, i);
        }
    }
    
    @Override
    public List<CTLock> getLockList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LockList extends AbstractList<CTLock>
            {
                @Override
                public CTLock get(final int i) {
                    return CTGroupImpl.this.getLockArray(i);
                }
                
                @Override
                public CTLock set(final int i, final CTLock o) {
                    final CTLock old = CTGroupImpl.this.getLockArray(i);
                    CTGroupImpl.this.setLockArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLock o) {
                    CTGroupImpl.this.insertNewLock(i).set(o);
                }
                
                @Override
                public CTLock remove(final int i) {
                    final CTLock old = CTGroupImpl.this.getLockArray(i);
                    CTGroupImpl.this.removeLock(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfLockArray();
                }
            }
            return new LockList();
        }
    }
    
    @Override
    public CTLock[] getLockArray() {
        return this.getXmlObjectArray(CTGroupImpl.LOCK$24, new CTLock[0]);
    }
    
    @Override
    public CTLock getLockArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().find_element_user(CTGroupImpl.LOCK$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLockArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.LOCK$24);
        }
    }
    
    @Override
    public void setLockArray(final CTLock[] lockArray) {
        this.check_orphaned();
        this.arraySetterHelper(lockArray, CTGroupImpl.LOCK$24);
    }
    
    @Override
    public void setLockArray(final int i, final CTLock lock) {
        this.generatedSetterHelperImpl(lock, CTGroupImpl.LOCK$24, i, (short)2);
    }
    
    @Override
    public CTLock insertNewLock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().insert_element_user(CTGroupImpl.LOCK$24, i);
            return target;
        }
    }
    
    @Override
    public CTLock addNewLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().add_element_user(CTGroupImpl.LOCK$24);
            return target;
        }
    }
    
    @Override
    public void removeLock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.LOCK$24, i);
        }
    }
    
    @Override
    public List<CTClipPath> getClippathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ClippathList extends AbstractList<CTClipPath>
            {
                @Override
                public CTClipPath get(final int i) {
                    return CTGroupImpl.this.getClippathArray(i);
                }
                
                @Override
                public CTClipPath set(final int i, final CTClipPath o) {
                    final CTClipPath old = CTGroupImpl.this.getClippathArray(i);
                    CTGroupImpl.this.setClippathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTClipPath o) {
                    CTGroupImpl.this.insertNewClippath(i).set((XmlObject)o);
                }
                
                @Override
                public CTClipPath remove(final int i) {
                    final CTClipPath old = CTGroupImpl.this.getClippathArray(i);
                    CTGroupImpl.this.removeClippath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfClippathArray();
                }
            }
            return new ClippathList();
        }
    }
    
    @Override
    public CTClipPath[] getClippathArray() {
        return this.getXmlObjectArray(CTGroupImpl.CLIPPATH$26, new CTClipPath[0]);
    }
    
    @Override
    public CTClipPath getClippathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().find_element_user(CTGroupImpl.CLIPPATH$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfClippathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.CLIPPATH$26);
        }
    }
    
    @Override
    public void setClippathArray(final CTClipPath[] clippathArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])clippathArray, CTGroupImpl.CLIPPATH$26);
    }
    
    @Override
    public void setClippathArray(final int i, final CTClipPath clippath) {
        this.generatedSetterHelperImpl((XmlObject)clippath, CTGroupImpl.CLIPPATH$26, i, (short)2);
    }
    
    @Override
    public CTClipPath insertNewClippath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().insert_element_user(CTGroupImpl.CLIPPATH$26, i);
            return target;
        }
    }
    
    @Override
    public CTClipPath addNewClippath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().add_element_user(CTGroupImpl.CLIPPATH$26);
            return target;
        }
    }
    
    @Override
    public void removeClippath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.CLIPPATH$26, i);
        }
    }
    
    @Override
    public List<CTSignatureLine> getSignaturelineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SignaturelineList extends AbstractList<CTSignatureLine>
            {
                @Override
                public CTSignatureLine get(final int i) {
                    return CTGroupImpl.this.getSignaturelineArray(i);
                }
                
                @Override
                public CTSignatureLine set(final int i, final CTSignatureLine o) {
                    final CTSignatureLine old = CTGroupImpl.this.getSignaturelineArray(i);
                    CTGroupImpl.this.setSignaturelineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSignatureLine o) {
                    CTGroupImpl.this.insertNewSignatureline(i).set(o);
                }
                
                @Override
                public CTSignatureLine remove(final int i) {
                    final CTSignatureLine old = CTGroupImpl.this.getSignaturelineArray(i);
                    CTGroupImpl.this.removeSignatureline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfSignaturelineArray();
                }
            }
            return new SignaturelineList();
        }
    }
    
    @Override
    public CTSignatureLine[] getSignaturelineArray() {
        return this.getXmlObjectArray(CTGroupImpl.SIGNATURELINE$28, new CTSignatureLine[0]);
    }
    
    @Override
    public CTSignatureLine getSignaturelineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().find_element_user(CTGroupImpl.SIGNATURELINE$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSignaturelineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.SIGNATURELINE$28);
        }
    }
    
    @Override
    public void setSignaturelineArray(final CTSignatureLine[] signaturelineArray) {
        this.check_orphaned();
        this.arraySetterHelper(signaturelineArray, CTGroupImpl.SIGNATURELINE$28);
    }
    
    @Override
    public void setSignaturelineArray(final int i, final CTSignatureLine signatureline) {
        this.generatedSetterHelperImpl(signatureline, CTGroupImpl.SIGNATURELINE$28, i, (short)2);
    }
    
    @Override
    public CTSignatureLine insertNewSignatureline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().insert_element_user(CTGroupImpl.SIGNATURELINE$28, i);
            return target;
        }
    }
    
    @Override
    public CTSignatureLine addNewSignatureline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().add_element_user(CTGroupImpl.SIGNATURELINE$28);
            return target;
        }
    }
    
    @Override
    public void removeSignatureline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.SIGNATURELINE$28, i);
        }
    }
    
    @Override
    public List<CTWrap> getWrapList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WrapList extends AbstractList<CTWrap>
            {
                @Override
                public CTWrap get(final int i) {
                    return CTGroupImpl.this.getWrapArray(i);
                }
                
                @Override
                public CTWrap set(final int i, final CTWrap o) {
                    final CTWrap old = CTGroupImpl.this.getWrapArray(i);
                    CTGroupImpl.this.setWrapArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTWrap o) {
                    CTGroupImpl.this.insertNewWrap(i).set((XmlObject)o);
                }
                
                @Override
                public CTWrap remove(final int i) {
                    final CTWrap old = CTGroupImpl.this.getWrapArray(i);
                    CTGroupImpl.this.removeWrap(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfWrapArray();
                }
            }
            return new WrapList();
        }
    }
    
    @Override
    public CTWrap[] getWrapArray() {
        return this.getXmlObjectArray(CTGroupImpl.WRAP$30, new CTWrap[0]);
    }
    
    @Override
    public CTWrap getWrapArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().find_element_user(CTGroupImpl.WRAP$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfWrapArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.WRAP$30);
        }
    }
    
    @Override
    public void setWrapArray(final CTWrap[] wrapArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])wrapArray, CTGroupImpl.WRAP$30);
    }
    
    @Override
    public void setWrapArray(final int i, final CTWrap wrap) {
        this.generatedSetterHelperImpl((XmlObject)wrap, CTGroupImpl.WRAP$30, i, (short)2);
    }
    
    @Override
    public CTWrap insertNewWrap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().insert_element_user(CTGroupImpl.WRAP$30, i);
            return target;
        }
    }
    
    @Override
    public CTWrap addNewWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().add_element_user(CTGroupImpl.WRAP$30);
            return target;
        }
    }
    
    @Override
    public void removeWrap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.WRAP$30, i);
        }
    }
    
    @Override
    public List<CTAnchorLock> getAnchorlockList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnchorlockList extends AbstractList<CTAnchorLock>
            {
                @Override
                public CTAnchorLock get(final int i) {
                    return CTGroupImpl.this.getAnchorlockArray(i);
                }
                
                @Override
                public CTAnchorLock set(final int i, final CTAnchorLock o) {
                    final CTAnchorLock old = CTGroupImpl.this.getAnchorlockArray(i);
                    CTGroupImpl.this.setAnchorlockArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAnchorLock o) {
                    CTGroupImpl.this.insertNewAnchorlock(i).set((XmlObject)o);
                }
                
                @Override
                public CTAnchorLock remove(final int i) {
                    final CTAnchorLock old = CTGroupImpl.this.getAnchorlockArray(i);
                    CTGroupImpl.this.removeAnchorlock(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfAnchorlockArray();
                }
            }
            return new AnchorlockList();
        }
    }
    
    @Override
    public CTAnchorLock[] getAnchorlockArray() {
        return this.getXmlObjectArray(CTGroupImpl.ANCHORLOCK$32, new CTAnchorLock[0]);
    }
    
    @Override
    public CTAnchorLock getAnchorlockArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().find_element_user(CTGroupImpl.ANCHORLOCK$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnchorlockArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.ANCHORLOCK$32);
        }
    }
    
    @Override
    public void setAnchorlockArray(final CTAnchorLock[] anchorlockArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])anchorlockArray, CTGroupImpl.ANCHORLOCK$32);
    }
    
    @Override
    public void setAnchorlockArray(final int i, final CTAnchorLock anchorlock) {
        this.generatedSetterHelperImpl((XmlObject)anchorlock, CTGroupImpl.ANCHORLOCK$32, i, (short)2);
    }
    
    @Override
    public CTAnchorLock insertNewAnchorlock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().insert_element_user(CTGroupImpl.ANCHORLOCK$32, i);
            return target;
        }
    }
    
    @Override
    public CTAnchorLock addNewAnchorlock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().add_element_user(CTGroupImpl.ANCHORLOCK$32);
            return target;
        }
    }
    
    @Override
    public void removeAnchorlock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.ANCHORLOCK$32, i);
        }
    }
    
    @Override
    public List<CTBorder> getBordertopList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BordertopList extends AbstractList<CTBorder>
            {
                @Override
                public CTBorder get(final int i) {
                    return CTGroupImpl.this.getBordertopArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTGroupImpl.this.getBordertopArray(i);
                    CTGroupImpl.this.setBordertopArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTGroupImpl.this.insertNewBordertop(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTGroupImpl.this.getBordertopArray(i);
                    CTGroupImpl.this.removeBordertop(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfBordertopArray();
                }
            }
            return new BordertopList();
        }
    }
    
    @Override
    public CTBorder[] getBordertopArray() {
        return this.getXmlObjectArray(CTGroupImpl.BORDERTOP$34, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBordertopArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTGroupImpl.BORDERTOP$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBordertopArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.BORDERTOP$34);
        }
    }
    
    @Override
    public void setBordertopArray(final CTBorder[] bordertopArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])bordertopArray, CTGroupImpl.BORDERTOP$34);
    }
    
    @Override
    public void setBordertopArray(final int i, final CTBorder bordertop) {
        this.generatedSetterHelperImpl((XmlObject)bordertop, CTGroupImpl.BORDERTOP$34, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBordertop(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTGroupImpl.BORDERTOP$34, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBordertop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTGroupImpl.BORDERTOP$34);
            return target;
        }
    }
    
    @Override
    public void removeBordertop(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.BORDERTOP$34, i);
        }
    }
    
    @Override
    public List<CTBorder> getBorderbottomList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BorderbottomList extends AbstractList<CTBorder>
            {
                @Override
                public CTBorder get(final int i) {
                    return CTGroupImpl.this.getBorderbottomArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTGroupImpl.this.getBorderbottomArray(i);
                    CTGroupImpl.this.setBorderbottomArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTGroupImpl.this.insertNewBorderbottom(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTGroupImpl.this.getBorderbottomArray(i);
                    CTGroupImpl.this.removeBorderbottom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfBorderbottomArray();
                }
            }
            return new BorderbottomList();
        }
    }
    
    @Override
    public CTBorder[] getBorderbottomArray() {
        return this.getXmlObjectArray(CTGroupImpl.BORDERBOTTOM$36, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderbottomArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTGroupImpl.BORDERBOTTOM$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBorderbottomArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.BORDERBOTTOM$36);
        }
    }
    
    @Override
    public void setBorderbottomArray(final CTBorder[] borderbottomArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderbottomArray, CTGroupImpl.BORDERBOTTOM$36);
    }
    
    @Override
    public void setBorderbottomArray(final int i, final CTBorder borderbottom) {
        this.generatedSetterHelperImpl((XmlObject)borderbottom, CTGroupImpl.BORDERBOTTOM$36, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderbottom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTGroupImpl.BORDERBOTTOM$36, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderbottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTGroupImpl.BORDERBOTTOM$36);
            return target;
        }
    }
    
    @Override
    public void removeBorderbottom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.BORDERBOTTOM$36, i);
        }
    }
    
    @Override
    public List<CTBorder> getBorderleftList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BorderleftList extends AbstractList<CTBorder>
            {
                @Override
                public CTBorder get(final int i) {
                    return CTGroupImpl.this.getBorderleftArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTGroupImpl.this.getBorderleftArray(i);
                    CTGroupImpl.this.setBorderleftArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTGroupImpl.this.insertNewBorderleft(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTGroupImpl.this.getBorderleftArray(i);
                    CTGroupImpl.this.removeBorderleft(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfBorderleftArray();
                }
            }
            return new BorderleftList();
        }
    }
    
    @Override
    public CTBorder[] getBorderleftArray() {
        return this.getXmlObjectArray(CTGroupImpl.BORDERLEFT$38, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderleftArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTGroupImpl.BORDERLEFT$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBorderleftArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.BORDERLEFT$38);
        }
    }
    
    @Override
    public void setBorderleftArray(final CTBorder[] borderleftArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderleftArray, CTGroupImpl.BORDERLEFT$38);
    }
    
    @Override
    public void setBorderleftArray(final int i, final CTBorder borderleft) {
        this.generatedSetterHelperImpl((XmlObject)borderleft, CTGroupImpl.BORDERLEFT$38, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderleft(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTGroupImpl.BORDERLEFT$38, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderleft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTGroupImpl.BORDERLEFT$38);
            return target;
        }
    }
    
    @Override
    public void removeBorderleft(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.BORDERLEFT$38, i);
        }
    }
    
    @Override
    public List<CTBorder> getBorderrightList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BorderrightList extends AbstractList<CTBorder>
            {
                @Override
                public CTBorder get(final int i) {
                    return CTGroupImpl.this.getBorderrightArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTGroupImpl.this.getBorderrightArray(i);
                    CTGroupImpl.this.setBorderrightArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTGroupImpl.this.insertNewBorderright(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTGroupImpl.this.getBorderrightArray(i);
                    CTGroupImpl.this.removeBorderright(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfBorderrightArray();
                }
            }
            return new BorderrightList();
        }
    }
    
    @Override
    public CTBorder[] getBorderrightArray() {
        return this.getXmlObjectArray(CTGroupImpl.BORDERRIGHT$40, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderrightArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTGroupImpl.BORDERRIGHT$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBorderrightArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.BORDERRIGHT$40);
        }
    }
    
    @Override
    public void setBorderrightArray(final CTBorder[] borderrightArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderrightArray, CTGroupImpl.BORDERRIGHT$40);
    }
    
    @Override
    public void setBorderrightArray(final int i, final CTBorder borderright) {
        this.generatedSetterHelperImpl((XmlObject)borderright, CTGroupImpl.BORDERRIGHT$40, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderright(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTGroupImpl.BORDERRIGHT$40, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTGroupImpl.BORDERRIGHT$40);
            return target;
        }
    }
    
    @Override
    public void removeBorderright(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.BORDERRIGHT$40, i);
        }
    }
    
    @Override
    public List<CTClientData> getClientDataList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ClientDataList extends AbstractList<CTClientData>
            {
                @Override
                public CTClientData get(final int i) {
                    return CTGroupImpl.this.getClientDataArray(i);
                }
                
                @Override
                public CTClientData set(final int i, final CTClientData o) {
                    final CTClientData old = CTGroupImpl.this.getClientDataArray(i);
                    CTGroupImpl.this.setClientDataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTClientData o) {
                    CTGroupImpl.this.insertNewClientData(i).set(o);
                }
                
                @Override
                public CTClientData remove(final int i) {
                    final CTClientData old = CTGroupImpl.this.getClientDataArray(i);
                    CTGroupImpl.this.removeClientData(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfClientDataArray();
                }
            }
            return new ClientDataList();
        }
    }
    
    @Override
    public CTClientData[] getClientDataArray() {
        return this.getXmlObjectArray(CTGroupImpl.CLIENTDATA$42, new CTClientData[0]);
    }
    
    @Override
    public CTClientData getClientDataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().find_element_user(CTGroupImpl.CLIENTDATA$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfClientDataArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.CLIENTDATA$42);
        }
    }
    
    @Override
    public void setClientDataArray(final CTClientData[] clientDataArray) {
        this.check_orphaned();
        this.arraySetterHelper(clientDataArray, CTGroupImpl.CLIENTDATA$42);
    }
    
    @Override
    public void setClientDataArray(final int i, final CTClientData clientData) {
        this.generatedSetterHelperImpl(clientData, CTGroupImpl.CLIENTDATA$42, i, (short)2);
    }
    
    @Override
    public CTClientData insertNewClientData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().insert_element_user(CTGroupImpl.CLIENTDATA$42, i);
            return target;
        }
    }
    
    @Override
    public CTClientData addNewClientData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().add_element_user(CTGroupImpl.CLIENTDATA$42);
            return target;
        }
    }
    
    @Override
    public void removeClientData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.CLIENTDATA$42, i);
        }
    }
    
    @Override
    public List<CTRel> getTextdataList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TextdataList extends AbstractList<CTRel>
            {
                @Override
                public CTRel get(final int i) {
                    return CTGroupImpl.this.getTextdataArray(i);
                }
                
                @Override
                public CTRel set(final int i, final CTRel o) {
                    final CTRel old = CTGroupImpl.this.getTextdataArray(i);
                    CTGroupImpl.this.setTextdataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRel o) {
                    CTGroupImpl.this.insertNewTextdata(i).set((XmlObject)o);
                }
                
                @Override
                public CTRel remove(final int i) {
                    final CTRel old = CTGroupImpl.this.getTextdataArray(i);
                    CTGroupImpl.this.removeTextdata(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfTextdataArray();
                }
            }
            return new TextdataList();
        }
    }
    
    @Override
    public CTRel[] getTextdataArray() {
        return this.getXmlObjectArray(CTGroupImpl.TEXTDATA$44, new CTRel[0]);
    }
    
    @Override
    public CTRel getTextdataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTGroupImpl.TEXTDATA$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTextdataArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.TEXTDATA$44);
        }
    }
    
    @Override
    public void setTextdataArray(final CTRel[] textdataArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])textdataArray, CTGroupImpl.TEXTDATA$44);
    }
    
    @Override
    public void setTextdataArray(final int i, final CTRel textdata) {
        this.generatedSetterHelperImpl((XmlObject)textdata, CTGroupImpl.TEXTDATA$44, i, (short)2);
    }
    
    @Override
    public CTRel insertNewTextdata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().insert_element_user(CTGroupImpl.TEXTDATA$44, i);
            return target;
        }
    }
    
    @Override
    public CTRel addNewTextdata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTGroupImpl.TEXTDATA$44);
            return target;
        }
    }
    
    @Override
    public void removeTextdata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.TEXTDATA$44, i);
        }
    }
    
    @Override
    public List<CTGroup> getGroupList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class GroupList extends AbstractList<CTGroup>
            {
                @Override
                public CTGroup get(final int i) {
                    return CTGroupImpl.this.getGroupArray(i);
                }
                
                @Override
                public CTGroup set(final int i, final CTGroup o) {
                    final CTGroup old = CTGroupImpl.this.getGroupArray(i);
                    CTGroupImpl.this.setGroupArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTGroup o) {
                    CTGroupImpl.this.insertNewGroup(i).set(o);
                }
                
                @Override
                public CTGroup remove(final int i) {
                    final CTGroup old = CTGroupImpl.this.getGroupArray(i);
                    CTGroupImpl.this.removeGroup(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfGroupArray();
                }
            }
            return new GroupList();
        }
    }
    
    @Override
    public CTGroup[] getGroupArray() {
        return this.getXmlObjectArray(CTGroupImpl.GROUP$46, new CTGroup[0]);
    }
    
    @Override
    public CTGroup getGroupArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroup target = null;
            target = (CTGroup)this.get_store().find_element_user(CTGroupImpl.GROUP$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfGroupArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.GROUP$46);
        }
    }
    
    @Override
    public void setGroupArray(final CTGroup[] groupArray) {
        this.check_orphaned();
        this.arraySetterHelper(groupArray, CTGroupImpl.GROUP$46);
    }
    
    @Override
    public void setGroupArray(final int i, final CTGroup group) {
        this.generatedSetterHelperImpl(group, CTGroupImpl.GROUP$46, i, (short)2);
    }
    
    @Override
    public CTGroup insertNewGroup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroup target = null;
            target = (CTGroup)this.get_store().insert_element_user(CTGroupImpl.GROUP$46, i);
            return target;
        }
    }
    
    @Override
    public CTGroup addNewGroup() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTGroup target = null;
            target = (CTGroup)this.get_store().add_element_user(CTGroupImpl.GROUP$46);
            return target;
        }
    }
    
    @Override
    public void removeGroup(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.GROUP$46, i);
        }
    }
    
    @Override
    public List<CTShape> getShapeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShapeList extends AbstractList<CTShape>
            {
                @Override
                public CTShape get(final int i) {
                    return CTGroupImpl.this.getShapeArray(i);
                }
                
                @Override
                public CTShape set(final int i, final CTShape o) {
                    final CTShape old = CTGroupImpl.this.getShapeArray(i);
                    CTGroupImpl.this.setShapeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShape o) {
                    CTGroupImpl.this.insertNewShape(i).set(o);
                }
                
                @Override
                public CTShape remove(final int i) {
                    final CTShape old = CTGroupImpl.this.getShapeArray(i);
                    CTGroupImpl.this.removeShape(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfShapeArray();
                }
            }
            return new ShapeList();
        }
    }
    
    @Override
    public CTShape[] getShapeArray() {
        return this.getXmlObjectArray(CTGroupImpl.SHAPE$48, new CTShape[0]);
    }
    
    @Override
    public CTShape getShapeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().find_element_user(CTGroupImpl.SHAPE$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfShapeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.SHAPE$48);
        }
    }
    
    @Override
    public void setShapeArray(final CTShape[] shapeArray) {
        this.check_orphaned();
        this.arraySetterHelper(shapeArray, CTGroupImpl.SHAPE$48);
    }
    
    @Override
    public void setShapeArray(final int i, final CTShape shape) {
        this.generatedSetterHelperImpl(shape, CTGroupImpl.SHAPE$48, i, (short)2);
    }
    
    @Override
    public CTShape insertNewShape(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().insert_element_user(CTGroupImpl.SHAPE$48, i);
            return target;
        }
    }
    
    @Override
    public CTShape addNewShape() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShape target = null;
            target = (CTShape)this.get_store().add_element_user(CTGroupImpl.SHAPE$48);
            return target;
        }
    }
    
    @Override
    public void removeShape(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.SHAPE$48, i);
        }
    }
    
    @Override
    public List<CTShapetype> getShapetypeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShapetypeList extends AbstractList<CTShapetype>
            {
                @Override
                public CTShapetype get(final int i) {
                    return CTGroupImpl.this.getShapetypeArray(i);
                }
                
                @Override
                public CTShapetype set(final int i, final CTShapetype o) {
                    final CTShapetype old = CTGroupImpl.this.getShapetypeArray(i);
                    CTGroupImpl.this.setShapetypeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShapetype o) {
                    CTGroupImpl.this.insertNewShapetype(i).set(o);
                }
                
                @Override
                public CTShapetype remove(final int i) {
                    final CTShapetype old = CTGroupImpl.this.getShapetypeArray(i);
                    CTGroupImpl.this.removeShapetype(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfShapetypeArray();
                }
            }
            return new ShapetypeList();
        }
    }
    
    @Override
    public CTShapetype[] getShapetypeArray() {
        return this.getXmlObjectArray(CTGroupImpl.SHAPETYPE$50, new CTShapetype[0]);
    }
    
    @Override
    public CTShapetype getShapetypeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapetype target = null;
            target = (CTShapetype)this.get_store().find_element_user(CTGroupImpl.SHAPETYPE$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfShapetypeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.SHAPETYPE$50);
        }
    }
    
    @Override
    public void setShapetypeArray(final CTShapetype[] shapetypeArray) {
        this.check_orphaned();
        this.arraySetterHelper(shapetypeArray, CTGroupImpl.SHAPETYPE$50);
    }
    
    @Override
    public void setShapetypeArray(final int i, final CTShapetype shapetype) {
        this.generatedSetterHelperImpl(shapetype, CTGroupImpl.SHAPETYPE$50, i, (short)2);
    }
    
    @Override
    public CTShapetype insertNewShapetype(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapetype target = null;
            target = (CTShapetype)this.get_store().insert_element_user(CTGroupImpl.SHAPETYPE$50, i);
            return target;
        }
    }
    
    @Override
    public CTShapetype addNewShapetype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShapetype target = null;
            target = (CTShapetype)this.get_store().add_element_user(CTGroupImpl.SHAPETYPE$50);
            return target;
        }
    }
    
    @Override
    public void removeShapetype(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.SHAPETYPE$50, i);
        }
    }
    
    @Override
    public List<CTArc> getArcList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ArcList extends AbstractList<CTArc>
            {
                @Override
                public CTArc get(final int i) {
                    return CTGroupImpl.this.getArcArray(i);
                }
                
                @Override
                public CTArc set(final int i, final CTArc o) {
                    final CTArc old = CTGroupImpl.this.getArcArray(i);
                    CTGroupImpl.this.setArcArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTArc o) {
                    CTGroupImpl.this.insertNewArc(i).set((XmlObject)o);
                }
                
                @Override
                public CTArc remove(final int i) {
                    final CTArc old = CTGroupImpl.this.getArcArray(i);
                    CTGroupImpl.this.removeArc(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfArcArray();
                }
            }
            return new ArcList();
        }
    }
    
    @Override
    public CTArc[] getArcArray() {
        return this.getXmlObjectArray(CTGroupImpl.ARC$52, new CTArc[0]);
    }
    
    @Override
    public CTArc getArcArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArc target = null;
            target = (CTArc)this.get_store().find_element_user(CTGroupImpl.ARC$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfArcArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.ARC$52);
        }
    }
    
    @Override
    public void setArcArray(final CTArc[] arcArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])arcArray, CTGroupImpl.ARC$52);
    }
    
    @Override
    public void setArcArray(final int i, final CTArc arc) {
        this.generatedSetterHelperImpl((XmlObject)arc, CTGroupImpl.ARC$52, i, (short)2);
    }
    
    @Override
    public CTArc insertNewArc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArc target = null;
            target = (CTArc)this.get_store().insert_element_user(CTGroupImpl.ARC$52, i);
            return target;
        }
    }
    
    @Override
    public CTArc addNewArc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTArc target = null;
            target = (CTArc)this.get_store().add_element_user(CTGroupImpl.ARC$52);
            return target;
        }
    }
    
    @Override
    public void removeArc(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.ARC$52, i);
        }
    }
    
    @Override
    public List<CTCurve> getCurveList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CurveList extends AbstractList<CTCurve>
            {
                @Override
                public CTCurve get(final int i) {
                    return CTGroupImpl.this.getCurveArray(i);
                }
                
                @Override
                public CTCurve set(final int i, final CTCurve o) {
                    final CTCurve old = CTGroupImpl.this.getCurveArray(i);
                    CTGroupImpl.this.setCurveArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCurve o) {
                    CTGroupImpl.this.insertNewCurve(i).set((XmlObject)o);
                }
                
                @Override
                public CTCurve remove(final int i) {
                    final CTCurve old = CTGroupImpl.this.getCurveArray(i);
                    CTGroupImpl.this.removeCurve(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfCurveArray();
                }
            }
            return new CurveList();
        }
    }
    
    @Override
    public CTCurve[] getCurveArray() {
        return this.getXmlObjectArray(CTGroupImpl.CURVE$54, new CTCurve[0]);
    }
    
    @Override
    public CTCurve getCurveArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCurve target = null;
            target = (CTCurve)this.get_store().find_element_user(CTGroupImpl.CURVE$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCurveArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.CURVE$54);
        }
    }
    
    @Override
    public void setCurveArray(final CTCurve[] curveArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])curveArray, CTGroupImpl.CURVE$54);
    }
    
    @Override
    public void setCurveArray(final int i, final CTCurve curve) {
        this.generatedSetterHelperImpl((XmlObject)curve, CTGroupImpl.CURVE$54, i, (short)2);
    }
    
    @Override
    public CTCurve insertNewCurve(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCurve target = null;
            target = (CTCurve)this.get_store().insert_element_user(CTGroupImpl.CURVE$54, i);
            return target;
        }
    }
    
    @Override
    public CTCurve addNewCurve() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCurve target = null;
            target = (CTCurve)this.get_store().add_element_user(CTGroupImpl.CURVE$54);
            return target;
        }
    }
    
    @Override
    public void removeCurve(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.CURVE$54, i);
        }
    }
    
    @Override
    public List<CTImage> getImageList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ImageList extends AbstractList<CTImage>
            {
                @Override
                public CTImage get(final int i) {
                    return CTGroupImpl.this.getImageArray(i);
                }
                
                @Override
                public CTImage set(final int i, final CTImage o) {
                    final CTImage old = CTGroupImpl.this.getImageArray(i);
                    CTGroupImpl.this.setImageArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTImage o) {
                    CTGroupImpl.this.insertNewImage(i).set((XmlObject)o);
                }
                
                @Override
                public CTImage remove(final int i) {
                    final CTImage old = CTGroupImpl.this.getImageArray(i);
                    CTGroupImpl.this.removeImage(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfImageArray();
                }
            }
            return new ImageList();
        }
    }
    
    @Override
    public CTImage[] getImageArray() {
        return this.getXmlObjectArray(CTGroupImpl.IMAGE$56, new CTImage[0]);
    }
    
    @Override
    public CTImage getImageArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImage target = null;
            target = (CTImage)this.get_store().find_element_user(CTGroupImpl.IMAGE$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfImageArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.IMAGE$56);
        }
    }
    
    @Override
    public void setImageArray(final CTImage[] imageArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])imageArray, CTGroupImpl.IMAGE$56);
    }
    
    @Override
    public void setImageArray(final int i, final CTImage image) {
        this.generatedSetterHelperImpl((XmlObject)image, CTGroupImpl.IMAGE$56, i, (short)2);
    }
    
    @Override
    public CTImage insertNewImage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImage target = null;
            target = (CTImage)this.get_store().insert_element_user(CTGroupImpl.IMAGE$56, i);
            return target;
        }
    }
    
    @Override
    public CTImage addNewImage() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImage target = null;
            target = (CTImage)this.get_store().add_element_user(CTGroupImpl.IMAGE$56);
            return target;
        }
    }
    
    @Override
    public void removeImage(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.IMAGE$56, i);
        }
    }
    
    @Override
    public List<CTLine> getLineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LineList extends AbstractList<CTLine>
            {
                @Override
                public CTLine get(final int i) {
                    return CTGroupImpl.this.getLineArray(i);
                }
                
                @Override
                public CTLine set(final int i, final CTLine o) {
                    final CTLine old = CTGroupImpl.this.getLineArray(i);
                    CTGroupImpl.this.setLineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLine o) {
                    CTGroupImpl.this.insertNewLine(i).set(o);
                }
                
                @Override
                public CTLine remove(final int i) {
                    final CTLine old = CTGroupImpl.this.getLineArray(i);
                    CTGroupImpl.this.removeLine(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfLineArray();
                }
            }
            return new LineList();
        }
    }
    
    @Override
    public CTLine[] getLineArray() {
        return this.getXmlObjectArray(CTGroupImpl.LINE$58, new CTLine[0]);
    }
    
    @Override
    public CTLine getLineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLine target = null;
            target = (CTLine)this.get_store().find_element_user(CTGroupImpl.LINE$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.LINE$58);
        }
    }
    
    @Override
    public void setLineArray(final CTLine[] lineArray) {
        this.check_orphaned();
        this.arraySetterHelper(lineArray, CTGroupImpl.LINE$58);
    }
    
    @Override
    public void setLineArray(final int i, final CTLine line) {
        this.generatedSetterHelperImpl(line, CTGroupImpl.LINE$58, i, (short)2);
    }
    
    @Override
    public CTLine insertNewLine(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLine target = null;
            target = (CTLine)this.get_store().insert_element_user(CTGroupImpl.LINE$58, i);
            return target;
        }
    }
    
    @Override
    public CTLine addNewLine() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLine target = null;
            target = (CTLine)this.get_store().add_element_user(CTGroupImpl.LINE$58);
            return target;
        }
    }
    
    @Override
    public void removeLine(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.LINE$58, i);
        }
    }
    
    @Override
    public List<CTOval> getOvalList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OvalList extends AbstractList<CTOval>
            {
                @Override
                public CTOval get(final int i) {
                    return CTGroupImpl.this.getOvalArray(i);
                }
                
                @Override
                public CTOval set(final int i, final CTOval o) {
                    final CTOval old = CTGroupImpl.this.getOvalArray(i);
                    CTGroupImpl.this.setOvalArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOval o) {
                    CTGroupImpl.this.insertNewOval(i).set(o);
                }
                
                @Override
                public CTOval remove(final int i) {
                    final CTOval old = CTGroupImpl.this.getOvalArray(i);
                    CTGroupImpl.this.removeOval(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfOvalArray();
                }
            }
            return new OvalList();
        }
    }
    
    @Override
    public CTOval[] getOvalArray() {
        return this.getXmlObjectArray(CTGroupImpl.OVAL$60, new CTOval[0]);
    }
    
    @Override
    public CTOval getOvalArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOval target = null;
            target = (CTOval)this.get_store().find_element_user(CTGroupImpl.OVAL$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOvalArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.OVAL$60);
        }
    }
    
    @Override
    public void setOvalArray(final CTOval[] ovalArray) {
        this.check_orphaned();
        this.arraySetterHelper(ovalArray, CTGroupImpl.OVAL$60);
    }
    
    @Override
    public void setOvalArray(final int i, final CTOval oval) {
        this.generatedSetterHelperImpl(oval, CTGroupImpl.OVAL$60, i, (short)2);
    }
    
    @Override
    public CTOval insertNewOval(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOval target = null;
            target = (CTOval)this.get_store().insert_element_user(CTGroupImpl.OVAL$60, i);
            return target;
        }
    }
    
    @Override
    public CTOval addNewOval() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOval target = null;
            target = (CTOval)this.get_store().add_element_user(CTGroupImpl.OVAL$60);
            return target;
        }
    }
    
    @Override
    public void removeOval(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.OVAL$60, i);
        }
    }
    
    @Override
    public List<CTPolyLine> getPolylineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PolylineList extends AbstractList<CTPolyLine>
            {
                @Override
                public CTPolyLine get(final int i) {
                    return CTGroupImpl.this.getPolylineArray(i);
                }
                
                @Override
                public CTPolyLine set(final int i, final CTPolyLine o) {
                    final CTPolyLine old = CTGroupImpl.this.getPolylineArray(i);
                    CTGroupImpl.this.setPolylineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPolyLine o) {
                    CTGroupImpl.this.insertNewPolyline(i).set((XmlObject)o);
                }
                
                @Override
                public CTPolyLine remove(final int i) {
                    final CTPolyLine old = CTGroupImpl.this.getPolylineArray(i);
                    CTGroupImpl.this.removePolyline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfPolylineArray();
                }
            }
            return new PolylineList();
        }
    }
    
    @Override
    public CTPolyLine[] getPolylineArray() {
        return this.getXmlObjectArray(CTGroupImpl.POLYLINE$62, new CTPolyLine[0]);
    }
    
    @Override
    public CTPolyLine getPolylineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPolyLine target = null;
            target = (CTPolyLine)this.get_store().find_element_user(CTGroupImpl.POLYLINE$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPolylineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.POLYLINE$62);
        }
    }
    
    @Override
    public void setPolylineArray(final CTPolyLine[] polylineArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])polylineArray, CTGroupImpl.POLYLINE$62);
    }
    
    @Override
    public void setPolylineArray(final int i, final CTPolyLine polyline) {
        this.generatedSetterHelperImpl((XmlObject)polyline, CTGroupImpl.POLYLINE$62, i, (short)2);
    }
    
    @Override
    public CTPolyLine insertNewPolyline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPolyLine target = null;
            target = (CTPolyLine)this.get_store().insert_element_user(CTGroupImpl.POLYLINE$62, i);
            return target;
        }
    }
    
    @Override
    public CTPolyLine addNewPolyline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPolyLine target = null;
            target = (CTPolyLine)this.get_store().add_element_user(CTGroupImpl.POLYLINE$62);
            return target;
        }
    }
    
    @Override
    public void removePolyline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.POLYLINE$62, i);
        }
    }
    
    @Override
    public List<CTRect> getRectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RectList extends AbstractList<CTRect>
            {
                @Override
                public CTRect get(final int i) {
                    return CTGroupImpl.this.getRectArray(i);
                }
                
                @Override
                public CTRect set(final int i, final CTRect o) {
                    final CTRect old = CTGroupImpl.this.getRectArray(i);
                    CTGroupImpl.this.setRectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRect o) {
                    CTGroupImpl.this.insertNewRect(i).set(o);
                }
                
                @Override
                public CTRect remove(final int i) {
                    final CTRect old = CTGroupImpl.this.getRectArray(i);
                    CTGroupImpl.this.removeRect(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfRectArray();
                }
            }
            return new RectList();
        }
    }
    
    @Override
    public CTRect[] getRectArray() {
        return this.getXmlObjectArray(CTGroupImpl.RECT$64, new CTRect[0]);
    }
    
    @Override
    public CTRect getRectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRect target = null;
            target = (CTRect)this.get_store().find_element_user(CTGroupImpl.RECT$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.RECT$64);
        }
    }
    
    @Override
    public void setRectArray(final CTRect[] rectArray) {
        this.check_orphaned();
        this.arraySetterHelper(rectArray, CTGroupImpl.RECT$64);
    }
    
    @Override
    public void setRectArray(final int i, final CTRect rect) {
        this.generatedSetterHelperImpl(rect, CTGroupImpl.RECT$64, i, (short)2);
    }
    
    @Override
    public CTRect insertNewRect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRect target = null;
            target = (CTRect)this.get_store().insert_element_user(CTGroupImpl.RECT$64, i);
            return target;
        }
    }
    
    @Override
    public CTRect addNewRect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRect target = null;
            target = (CTRect)this.get_store().add_element_user(CTGroupImpl.RECT$64);
            return target;
        }
    }
    
    @Override
    public void removeRect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.RECT$64, i);
        }
    }
    
    @Override
    public List<CTRoundRect> getRoundrectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RoundrectList extends AbstractList<CTRoundRect>
            {
                @Override
                public CTRoundRect get(final int i) {
                    return CTGroupImpl.this.getRoundrectArray(i);
                }
                
                @Override
                public CTRoundRect set(final int i, final CTRoundRect o) {
                    final CTRoundRect old = CTGroupImpl.this.getRoundrectArray(i);
                    CTGroupImpl.this.setRoundrectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRoundRect o) {
                    CTGroupImpl.this.insertNewRoundrect(i).set(o);
                }
                
                @Override
                public CTRoundRect remove(final int i) {
                    final CTRoundRect old = CTGroupImpl.this.getRoundrectArray(i);
                    CTGroupImpl.this.removeRoundrect(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfRoundrectArray();
                }
            }
            return new RoundrectList();
        }
    }
    
    @Override
    public CTRoundRect[] getRoundrectArray() {
        return this.getXmlObjectArray(CTGroupImpl.ROUNDRECT$66, new CTRoundRect[0]);
    }
    
    @Override
    public CTRoundRect getRoundrectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRoundRect target = null;
            target = (CTRoundRect)this.get_store().find_element_user(CTGroupImpl.ROUNDRECT$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRoundrectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.ROUNDRECT$66);
        }
    }
    
    @Override
    public void setRoundrectArray(final CTRoundRect[] roundrectArray) {
        this.check_orphaned();
        this.arraySetterHelper(roundrectArray, CTGroupImpl.ROUNDRECT$66);
    }
    
    @Override
    public void setRoundrectArray(final int i, final CTRoundRect roundrect) {
        this.generatedSetterHelperImpl(roundrect, CTGroupImpl.ROUNDRECT$66, i, (short)2);
    }
    
    @Override
    public CTRoundRect insertNewRoundrect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRoundRect target = null;
            target = (CTRoundRect)this.get_store().insert_element_user(CTGroupImpl.ROUNDRECT$66, i);
            return target;
        }
    }
    
    @Override
    public CTRoundRect addNewRoundrect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRoundRect target = null;
            target = (CTRoundRect)this.get_store().add_element_user(CTGroupImpl.ROUNDRECT$66);
            return target;
        }
    }
    
    @Override
    public void removeRoundrect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.ROUNDRECT$66, i);
        }
    }
    
    @Override
    public List<CTDiagram> getDiagramList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DiagramList extends AbstractList<CTDiagram>
            {
                @Override
                public CTDiagram get(final int i) {
                    return CTGroupImpl.this.getDiagramArray(i);
                }
                
                @Override
                public CTDiagram set(final int i, final CTDiagram o) {
                    final CTDiagram old = CTGroupImpl.this.getDiagramArray(i);
                    CTGroupImpl.this.setDiagramArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDiagram o) {
                    CTGroupImpl.this.insertNewDiagram(i).set((XmlObject)o);
                }
                
                @Override
                public CTDiagram remove(final int i) {
                    final CTDiagram old = CTGroupImpl.this.getDiagramArray(i);
                    CTGroupImpl.this.removeDiagram(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTGroupImpl.this.sizeOfDiagramArray();
                }
            }
            return new DiagramList();
        }
    }
    
    @Override
    public CTDiagram[] getDiagramArray() {
        return this.getXmlObjectArray(CTGroupImpl.DIAGRAM$68, new CTDiagram[0]);
    }
    
    @Override
    public CTDiagram getDiagramArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDiagram target = null;
            target = (CTDiagram)this.get_store().find_element_user(CTGroupImpl.DIAGRAM$68, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDiagramArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTGroupImpl.DIAGRAM$68);
        }
    }
    
    @Override
    public void setDiagramArray(final CTDiagram[] diagramArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])diagramArray, CTGroupImpl.DIAGRAM$68);
    }
    
    @Override
    public void setDiagramArray(final int i, final CTDiagram diagram) {
        this.generatedSetterHelperImpl((XmlObject)diagram, CTGroupImpl.DIAGRAM$68, i, (short)2);
    }
    
    @Override
    public CTDiagram insertNewDiagram(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDiagram target = null;
            target = (CTDiagram)this.get_store().insert_element_user(CTGroupImpl.DIAGRAM$68, i);
            return target;
        }
    }
    
    @Override
    public CTDiagram addNewDiagram() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDiagram target = null;
            target = (CTDiagram)this.get_store().add_element_user(CTGroupImpl.DIAGRAM$68);
            return target;
        }
    }
    
    @Override
    public void removeDiagram(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTGroupImpl.DIAGRAM$68, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ID$70);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.ID$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.ID$70) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ID$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.ID$70);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.ID$70);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.ID$70);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.ID$70);
        }
    }
    
    @Override
    public String getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.STYLE$72);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.STYLE$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.STYLE$72) != null;
        }
    }
    
    @Override
    public void setStyle(final String style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.STYLE$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.STYLE$72);
            }
            target.setStringValue(style);
        }
    }
    
    @Override
    public void xsetStyle(final XmlString style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.STYLE$72);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.STYLE$72);
            }
            target.set(style);
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.STYLE$72);
        }
    }
    
    @Override
    public String getHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HREF$74);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.HREF$74);
            return target;
        }
    }
    
    @Override
    public boolean isSetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.HREF$74) != null;
        }
    }
    
    @Override
    public void setHref(final String href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HREF$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.HREF$74);
            }
            target.setStringValue(href);
        }
    }
    
    @Override
    public void xsetHref(final XmlString href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.HREF$74);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.HREF$74);
            }
            target.set(href);
        }
    }
    
    @Override
    public void unsetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.HREF$74);
        }
    }
    
    @Override
    public String getTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TARGET$76);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TARGET$76);
            return target;
        }
    }
    
    @Override
    public boolean isSetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.TARGET$76) != null;
        }
    }
    
    @Override
    public void setTarget(final String targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TARGET$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.TARGET$76);
            }
            target.setStringValue(targetValue);
        }
    }
    
    @Override
    public void xsetTarget(final XmlString targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TARGET$76);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.TARGET$76);
            }
            target.set(targetValue);
        }
    }
    
    @Override
    public void unsetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.TARGET$76);
        }
    }
    
    @Override
    public String getClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.CLASS1$78);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.CLASS1$78);
            return target;
        }
    }
    
    @Override
    public boolean isSetClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.CLASS1$78) != null;
        }
    }
    
    @Override
    public void setClass1(final String class1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.CLASS1$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.CLASS1$78);
            }
            target.setStringValue(class1);
        }
    }
    
    @Override
    public void xsetClass1(final XmlString class1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.CLASS1$78);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.CLASS1$78);
            }
            target.set(class1);
        }
    }
    
    @Override
    public void unsetClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.CLASS1$78);
        }
    }
    
    @Override
    public String getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TITLE$80);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TITLE$80);
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.TITLE$80) != null;
        }
    }
    
    @Override
    public void setTitle(final String title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TITLE$80);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.TITLE$80);
            }
            target.setStringValue(title);
        }
    }
    
    @Override
    public void xsetTitle(final XmlString title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TITLE$80);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.TITLE$80);
            }
            target.set(title);
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.TITLE$80);
        }
    }
    
    @Override
    public String getAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ALT$82);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.ALT$82);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.ALT$82) != null;
        }
    }
    
    @Override
    public void setAlt(final String alt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ALT$82);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.ALT$82);
            }
            target.setStringValue(alt);
        }
    }
    
    @Override
    public void xsetAlt(final XmlString alt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.ALT$82);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.ALT$82);
            }
            target.set(alt);
        }
    }
    
    @Override
    public void unsetAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.ALT$82);
        }
    }
    
    @Override
    public String getCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.COORDSIZE$84);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.COORDSIZE$84);
            return target;
        }
    }
    
    @Override
    public boolean isSetCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.COORDSIZE$84) != null;
        }
    }
    
    @Override
    public void setCoordsize(final String coordsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.COORDSIZE$84);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.COORDSIZE$84);
            }
            target.setStringValue(coordsize);
        }
    }
    
    @Override
    public void xsetCoordsize(final XmlString coordsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.COORDSIZE$84);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.COORDSIZE$84);
            }
            target.set(coordsize);
        }
    }
    
    @Override
    public void unsetCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.COORDSIZE$84);
        }
    }
    
    @Override
    public String getCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.COORDORIGIN$86);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.COORDORIGIN$86);
            return target;
        }
    }
    
    @Override
    public boolean isSetCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.COORDORIGIN$86) != null;
        }
    }
    
    @Override
    public void setCoordorigin(final String coordorigin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.COORDORIGIN$86);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.COORDORIGIN$86);
            }
            target.setStringValue(coordorigin);
        }
    }
    
    @Override
    public void xsetCoordorigin(final XmlString coordorigin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.COORDORIGIN$86);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.COORDORIGIN$86);
            }
            target.set(coordorigin);
        }
    }
    
    @Override
    public void unsetCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.COORDORIGIN$86);
        }
    }
    
    @Override
    public String getWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.WRAPCOORDS$88);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.WRAPCOORDS$88);
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.WRAPCOORDS$88) != null;
        }
    }
    
    @Override
    public void setWrapcoords(final String wrapcoords) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.WRAPCOORDS$88);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.WRAPCOORDS$88);
            }
            target.setStringValue(wrapcoords);
        }
    }
    
    @Override
    public void xsetWrapcoords(final XmlString wrapcoords) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.WRAPCOORDS$88);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.WRAPCOORDS$88);
            }
            target.set(wrapcoords);
        }
    }
    
    @Override
    public void unsetWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.WRAPCOORDS$88);
        }
    }
    
    @Override
    public STTrueFalse.Enum getPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.PRINT$90);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.PRINT$90);
            return target;
        }
    }
    
    @Override
    public boolean isSetPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.PRINT$90) != null;
        }
    }
    
    @Override
    public void setPrint(final STTrueFalse.Enum print) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.PRINT$90);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.PRINT$90);
            }
            target.setEnumValue(print);
        }
    }
    
    @Override
    public void xsetPrint(final STTrueFalse print) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.PRINT$90);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.PRINT$90);
            }
            target.set(print);
        }
    }
    
    @Override
    public void unsetPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.PRINT$90);
        }
    }
    
    @Override
    public String getSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.SPID$92);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.SPID$92);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.SPID$92) != null;
        }
    }
    
    @Override
    public void setSpid(final String spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.SPID$92);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.SPID$92);
            }
            target.setStringValue(spid);
        }
    }
    
    @Override
    public void xsetSpid(final XmlString spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.SPID$92);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.SPID$92);
            }
            target.set(spid);
        }
    }
    
    @Override
    public void unsetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.SPID$92);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ONED$94);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.ONED$94);
            return target;
        }
    }
    
    @Override
    public boolean isSetOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.ONED$94) != null;
        }
    }
    
    @Override
    public void setOned(final STTrueFalse.Enum oned) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ONED$94);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.ONED$94);
            }
            target.setEnumValue(oned);
        }
    }
    
    @Override
    public void xsetOned(final STTrueFalse oned) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.ONED$94);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.ONED$94);
            }
            target.set(oned);
        }
    }
    
    @Override
    public void unsetOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.ONED$94);
        }
    }
    
    @Override
    public BigInteger getRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.REGROUPID$96);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public XmlInteger xgetRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTGroupImpl.REGROUPID$96);
            return target;
        }
    }
    
    @Override
    public boolean isSetRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.REGROUPID$96) != null;
        }
    }
    
    @Override
    public void setRegroupid(final BigInteger regroupid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.REGROUPID$96);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.REGROUPID$96);
            }
            target.setBigIntegerValue(regroupid);
        }
    }
    
    @Override
    public void xsetRegroupid(final XmlInteger regroupid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTGroupImpl.REGROUPID$96);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_attribute_user(CTGroupImpl.REGROUPID$96);
            }
            target.set(regroupid);
        }
    }
    
    @Override
    public void unsetRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.REGROUPID$96);
        }
    }
    
    @Override
    public STTrueFalse.Enum getDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DOUBLECLICKNOTIFY$98);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.DOUBLECLICKNOTIFY$98);
            return target;
        }
    }
    
    @Override
    public boolean isSetDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.DOUBLECLICKNOTIFY$98) != null;
        }
    }
    
    @Override
    public void setDoubleclicknotify(final STTrueFalse.Enum doubleclicknotify) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DOUBLECLICKNOTIFY$98);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.DOUBLECLICKNOTIFY$98);
            }
            target.setEnumValue(doubleclicknotify);
        }
    }
    
    @Override
    public void xsetDoubleclicknotify(final STTrueFalse doubleclicknotify) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.DOUBLECLICKNOTIFY$98);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.DOUBLECLICKNOTIFY$98);
            }
            target.set(doubleclicknotify);
        }
    }
    
    @Override
    public void unsetDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.DOUBLECLICKNOTIFY$98);
        }
    }
    
    @Override
    public STTrueFalse.Enum getButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BUTTON$100);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.BUTTON$100);
            return target;
        }
    }
    
    @Override
    public boolean isSetButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.BUTTON$100) != null;
        }
    }
    
    @Override
    public void setButton(final STTrueFalse.Enum button) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BUTTON$100);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.BUTTON$100);
            }
            target.setEnumValue(button);
        }
    }
    
    @Override
    public void xsetButton(final STTrueFalse button) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.BUTTON$100);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.BUTTON$100);
            }
            target.set(button);
        }
    }
    
    @Override
    public void unsetButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.BUTTON$100);
        }
    }
    
    @Override
    public STTrueFalse.Enum getUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.USERHIDDEN$102);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.USERHIDDEN$102);
            return target;
        }
    }
    
    @Override
    public boolean isSetUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.USERHIDDEN$102) != null;
        }
    }
    
    @Override
    public void setUserhidden(final STTrueFalse.Enum userhidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.USERHIDDEN$102);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.USERHIDDEN$102);
            }
            target.setEnumValue(userhidden);
        }
    }
    
    @Override
    public void xsetUserhidden(final STTrueFalse userhidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.USERHIDDEN$102);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.USERHIDDEN$102);
            }
            target.set(userhidden);
        }
    }
    
    @Override
    public void unsetUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.USERHIDDEN$102);
        }
    }
    
    @Override
    public STTrueFalse.Enum getBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BULLET$104);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.BULLET$104);
            return target;
        }
    }
    
    @Override
    public boolean isSetBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.BULLET$104) != null;
        }
    }
    
    @Override
    public void setBullet(final STTrueFalse.Enum bullet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BULLET$104);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.BULLET$104);
            }
            target.setEnumValue(bullet);
        }
    }
    
    @Override
    public void xsetBullet(final STTrueFalse bullet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.BULLET$104);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.BULLET$104);
            }
            target.set(bullet);
        }
    }
    
    @Override
    public void unsetBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.BULLET$104);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HR$106);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.HR$106);
            return target;
        }
    }
    
    @Override
    public boolean isSetHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.HR$106) != null;
        }
    }
    
    @Override
    public void setHr(final STTrueFalse.Enum hr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HR$106);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.HR$106);
            }
            target.setEnumValue(hr);
        }
    }
    
    @Override
    public void xsetHr(final STTrueFalse hr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.HR$106);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.HR$106);
            }
            target.set(hr);
        }
    }
    
    @Override
    public void unsetHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.HR$106);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRSTD$108);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.HRSTD$108);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.HRSTD$108) != null;
        }
    }
    
    @Override
    public void setHrstd(final STTrueFalse.Enum hrstd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRSTD$108);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.HRSTD$108);
            }
            target.setEnumValue(hrstd);
        }
    }
    
    @Override
    public void xsetHrstd(final STTrueFalse hrstd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.HRSTD$108);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.HRSTD$108);
            }
            target.set(hrstd);
        }
    }
    
    @Override
    public void unsetHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.HRSTD$108);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRNOSHADE$110);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.HRNOSHADE$110);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.HRNOSHADE$110) != null;
        }
    }
    
    @Override
    public void setHrnoshade(final STTrueFalse.Enum hrnoshade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRNOSHADE$110);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.HRNOSHADE$110);
            }
            target.setEnumValue(hrnoshade);
        }
    }
    
    @Override
    public void xsetHrnoshade(final STTrueFalse hrnoshade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.HRNOSHADE$110);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.HRNOSHADE$110);
            }
            target.set(hrnoshade);
        }
    }
    
    @Override
    public void unsetHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.HRNOSHADE$110);
        }
    }
    
    @Override
    public float getHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRPCT$112);
            if (target == null) {
                return 0.0f;
            }
            return target.getFloatValue();
        }
    }
    
    @Override
    public XmlFloat xgetHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTGroupImpl.HRPCT$112);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.HRPCT$112) != null;
        }
    }
    
    @Override
    public void setHrpct(final float hrpct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRPCT$112);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.HRPCT$112);
            }
            target.setFloatValue(hrpct);
        }
    }
    
    @Override
    public void xsetHrpct(final XmlFloat hrpct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTGroupImpl.HRPCT$112);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_attribute_user(CTGroupImpl.HRPCT$112);
            }
            target.set(hrpct);
        }
    }
    
    @Override
    public void unsetHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.HRPCT$112);
        }
    }
    
    @Override
    public STHrAlign.Enum getHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRALIGN$114);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGroupImpl.HRALIGN$114);
            }
            if (target == null) {
                return null;
            }
            return (STHrAlign.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STHrAlign xgetHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHrAlign target = null;
            target = (STHrAlign)this.get_store().find_attribute_user(CTGroupImpl.HRALIGN$114);
            if (target == null) {
                target = (STHrAlign)this.get_default_attribute_value(CTGroupImpl.HRALIGN$114);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.HRALIGN$114) != null;
        }
    }
    
    @Override
    public void setHralign(final STHrAlign.Enum hralign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.HRALIGN$114);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.HRALIGN$114);
            }
            target.setEnumValue((StringEnumAbstractBase)hralign);
        }
    }
    
    @Override
    public void xsetHralign(final STHrAlign hralign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHrAlign target = null;
            target = (STHrAlign)this.get_store().find_attribute_user(CTGroupImpl.HRALIGN$114);
            if (target == null) {
                target = (STHrAlign)this.get_store().add_attribute_user(CTGroupImpl.HRALIGN$114);
            }
            target.set((XmlObject)hralign);
        }
    }
    
    @Override
    public void unsetHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.HRALIGN$114);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ALLOWINCELL$116);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.ALLOWINCELL$116);
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.ALLOWINCELL$116) != null;
        }
    }
    
    @Override
    public void setAllowincell(final STTrueFalse.Enum allowincell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ALLOWINCELL$116);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.ALLOWINCELL$116);
            }
            target.setEnumValue(allowincell);
        }
    }
    
    @Override
    public void xsetAllowincell(final STTrueFalse allowincell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.ALLOWINCELL$116);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.ALLOWINCELL$116);
            }
            target.set(allowincell);
        }
    }
    
    @Override
    public void unsetAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.ALLOWINCELL$116);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ALLOWOVERLAP$118);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.ALLOWOVERLAP$118);
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.ALLOWOVERLAP$118) != null;
        }
    }
    
    @Override
    public void setAllowoverlap(final STTrueFalse.Enum allowoverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.ALLOWOVERLAP$118);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.ALLOWOVERLAP$118);
            }
            target.setEnumValue(allowoverlap);
        }
    }
    
    @Override
    public void xsetAllowoverlap(final STTrueFalse allowoverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.ALLOWOVERLAP$118);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.ALLOWOVERLAP$118);
            }
            target.set(allowoverlap);
        }
    }
    
    @Override
    public void unsetAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.ALLOWOVERLAP$118);
        }
    }
    
    @Override
    public STTrueFalse.Enum getUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.USERDRAWN$120);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.USERDRAWN$120);
            return target;
        }
    }
    
    @Override
    public boolean isSetUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.USERDRAWN$120) != null;
        }
    }
    
    @Override
    public void setUserdrawn(final STTrueFalse.Enum userdrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.USERDRAWN$120);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.USERDRAWN$120);
            }
            target.setEnumValue(userdrawn);
        }
    }
    
    @Override
    public void xsetUserdrawn(final STTrueFalse userdrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.USERDRAWN$120);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.USERDRAWN$120);
            }
            target.set(userdrawn);
        }
    }
    
    @Override
    public void unsetUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.USERDRAWN$120);
        }
    }
    
    @Override
    public String getBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERTOPCOLOR$122);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERTOPCOLOR$122);
            return target;
        }
    }
    
    @Override
    public boolean isSetBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.BORDERTOPCOLOR$122) != null;
        }
    }
    
    @Override
    public void setBordertopcolor(final String bordertopcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERTOPCOLOR$122);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.BORDERTOPCOLOR$122);
            }
            target.setStringValue(bordertopcolor);
        }
    }
    
    @Override
    public void xsetBordertopcolor(final XmlString bordertopcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERTOPCOLOR$122);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.BORDERTOPCOLOR$122);
            }
            target.set(bordertopcolor);
        }
    }
    
    @Override
    public void unsetBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.BORDERTOPCOLOR$122);
        }
    }
    
    @Override
    public String getBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERLEFTCOLOR$124);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERLEFTCOLOR$124);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.BORDERLEFTCOLOR$124) != null;
        }
    }
    
    @Override
    public void setBorderleftcolor(final String borderleftcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERLEFTCOLOR$124);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.BORDERLEFTCOLOR$124);
            }
            target.setStringValue(borderleftcolor);
        }
    }
    
    @Override
    public void xsetBorderleftcolor(final XmlString borderleftcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERLEFTCOLOR$124);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.BORDERLEFTCOLOR$124);
            }
            target.set(borderleftcolor);
        }
    }
    
    @Override
    public void unsetBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.BORDERLEFTCOLOR$124);
        }
    }
    
    @Override
    public String getBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERBOTTOMCOLOR$126);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERBOTTOMCOLOR$126);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.BORDERBOTTOMCOLOR$126) != null;
        }
    }
    
    @Override
    public void setBorderbottomcolor(final String borderbottomcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERBOTTOMCOLOR$126);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.BORDERBOTTOMCOLOR$126);
            }
            target.setStringValue(borderbottomcolor);
        }
    }
    
    @Override
    public void xsetBorderbottomcolor(final XmlString borderbottomcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERBOTTOMCOLOR$126);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.BORDERBOTTOMCOLOR$126);
            }
            target.set(borderbottomcolor);
        }
    }
    
    @Override
    public void unsetBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.BORDERBOTTOMCOLOR$126);
        }
    }
    
    @Override
    public String getBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERRIGHTCOLOR$128);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERRIGHTCOLOR$128);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.BORDERRIGHTCOLOR$128) != null;
        }
    }
    
    @Override
    public void setBorderrightcolor(final String borderrightcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.BORDERRIGHTCOLOR$128);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.BORDERRIGHTCOLOR$128);
            }
            target.setStringValue(borderrightcolor);
        }
    }
    
    @Override
    public void xsetBorderrightcolor(final XmlString borderrightcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.BORDERRIGHTCOLOR$128);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.BORDERRIGHTCOLOR$128);
            }
            target.set(borderrightcolor);
        }
    }
    
    @Override
    public void unsetBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.BORDERRIGHTCOLOR$128);
        }
    }
    
    @Override
    public BigInteger getDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUT$130);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDiagramLayout xgetDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUT$130);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUT$130) != null;
        }
    }
    
    @Override
    public void setDgmlayout(final BigInteger dgmlayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUT$130);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.DGMLAYOUT$130);
            }
            target.setBigIntegerValue(dgmlayout);
        }
    }
    
    @Override
    public void xsetDgmlayout(final STDiagramLayout dgmlayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUT$130);
            if (target == null) {
                target = (STDiagramLayout)this.get_store().add_attribute_user(CTGroupImpl.DGMLAYOUT$130);
            }
            target.set((XmlObject)dgmlayout);
        }
    }
    
    @Override
    public void unsetDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.DGMLAYOUT$130);
        }
    }
    
    @Override
    public BigInteger getDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DGMNODEKIND$132);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public XmlInteger xgetDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTGroupImpl.DGMNODEKIND$132);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.DGMNODEKIND$132) != null;
        }
    }
    
    @Override
    public void setDgmnodekind(final BigInteger dgmnodekind) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DGMNODEKIND$132);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.DGMNODEKIND$132);
            }
            target.setBigIntegerValue(dgmnodekind);
        }
    }
    
    @Override
    public void xsetDgmnodekind(final XmlInteger dgmnodekind) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTGroupImpl.DGMNODEKIND$132);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_attribute_user(CTGroupImpl.DGMNODEKIND$132);
            }
            target.set(dgmnodekind);
        }
    }
    
    @Override
    public void unsetDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.DGMNODEKIND$132);
        }
    }
    
    @Override
    public BigInteger getDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUTMRU$134);
            if (target == null) {
                return null;
            }
            return target.getBigIntegerValue();
        }
    }
    
    @Override
    public STDiagramLayout xgetDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUTMRU$134);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUTMRU$134) != null;
        }
    }
    
    @Override
    public void setDgmlayoutmru(final BigInteger dgmlayoutmru) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUTMRU$134);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.DGMLAYOUTMRU$134);
            }
            target.setBigIntegerValue(dgmlayoutmru);
        }
    }
    
    @Override
    public void xsetDgmlayoutmru(final STDiagramLayout dgmlayoutmru) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTGroupImpl.DGMLAYOUTMRU$134);
            if (target == null) {
                target = (STDiagramLayout)this.get_store().add_attribute_user(CTGroupImpl.DGMLAYOUTMRU$134);
            }
            target.set((XmlObject)dgmlayoutmru);
        }
    }
    
    @Override
    public void unsetDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.DGMLAYOUTMRU$134);
        }
    }
    
    @Override
    public STInsetMode.Enum getInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.INSETMODE$136);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTGroupImpl.INSETMODE$136);
            }
            if (target == null) {
                return null;
            }
            return (STInsetMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STInsetMode xgetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STInsetMode target = null;
            target = (STInsetMode)this.get_store().find_attribute_user(CTGroupImpl.INSETMODE$136);
            if (target == null) {
                target = (STInsetMode)this.get_default_attribute_value(CTGroupImpl.INSETMODE$136);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.INSETMODE$136) != null;
        }
    }
    
    @Override
    public void setInsetmode(final STInsetMode.Enum insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.INSETMODE$136);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.INSETMODE$136);
            }
            target.setEnumValue(insetmode);
        }
    }
    
    @Override
    public void xsetInsetmode(final STInsetMode insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STInsetMode target = null;
            target = (STInsetMode)this.get_store().find_attribute_user(CTGroupImpl.INSETMODE$136);
            if (target == null) {
                target = (STInsetMode)this.get_store().add_attribute_user(CTGroupImpl.INSETMODE$136);
            }
            target.set(insetmode);
        }
    }
    
    @Override
    public void unsetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.INSETMODE$136);
        }
    }
    
    @Override
    public STTrueFalse.Enum getFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.FILLED$138);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.FILLED$138);
            return target;
        }
    }
    
    @Override
    public boolean isSetFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.FILLED$138) != null;
        }
    }
    
    @Override
    public void setFilled(final STTrueFalse.Enum filled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.FILLED$138);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.FILLED$138);
            }
            target.setEnumValue(filled);
        }
    }
    
    @Override
    public void xsetFilled(final STTrueFalse filled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTGroupImpl.FILLED$138);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTGroupImpl.FILLED$138);
            }
            target.set(filled);
        }
    }
    
    @Override
    public void unsetFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.FILLED$138);
        }
    }
    
    @Override
    public String getFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.FILLCOLOR$140);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTGroupImpl.FILLCOLOR$140);
            return target;
        }
    }
    
    @Override
    public boolean isSetFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.FILLCOLOR$140) != null;
        }
    }
    
    @Override
    public void setFillcolor(final String fillcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.FILLCOLOR$140);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.FILLCOLOR$140);
            }
            target.setStringValue(fillcolor);
        }
    }
    
    @Override
    public void xsetFillcolor(final STColorType fillcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTGroupImpl.FILLCOLOR$140);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTGroupImpl.FILLCOLOR$140);
            }
            target.set(fillcolor);
        }
    }
    
    @Override
    public void unsetFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.FILLCOLOR$140);
        }
    }
    
    @Override
    public STEditAs.Enum getEditas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.EDITAS$142);
            if (target == null) {
                return null;
            }
            return (STEditAs.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STEditAs xgetEditas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEditAs target = null;
            target = (STEditAs)this.get_store().find_attribute_user(CTGroupImpl.EDITAS$142);
            return target;
        }
    }
    
    @Override
    public boolean isSetEditas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.EDITAS$142) != null;
        }
    }
    
    @Override
    public void setEditas(final STEditAs.Enum editas) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.EDITAS$142);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.EDITAS$142);
            }
            target.setEnumValue((StringEnumAbstractBase)editas);
        }
    }
    
    @Override
    public void xsetEditas(final STEditAs editas) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STEditAs target = null;
            target = (STEditAs)this.get_store().find_attribute_user(CTGroupImpl.EDITAS$142);
            if (target == null) {
                target = (STEditAs)this.get_store().add_attribute_user(CTGroupImpl.EDITAS$142);
            }
            target.set((XmlObject)editas);
        }
    }
    
    @Override
    public void unsetEditas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.EDITAS$142);
        }
    }
    
    @Override
    public String getTableproperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TABLEPROPERTIES$144);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTableproperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TABLEPROPERTIES$144);
            return target;
        }
    }
    
    @Override
    public boolean isSetTableproperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.TABLEPROPERTIES$144) != null;
        }
    }
    
    @Override
    public void setTableproperties(final String tableproperties) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TABLEPROPERTIES$144);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.TABLEPROPERTIES$144);
            }
            target.setStringValue(tableproperties);
        }
    }
    
    @Override
    public void xsetTableproperties(final XmlString tableproperties) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TABLEPROPERTIES$144);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.TABLEPROPERTIES$144);
            }
            target.set(tableproperties);
        }
    }
    
    @Override
    public void unsetTableproperties() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.TABLEPROPERTIES$144);
        }
    }
    
    @Override
    public String getTablelimits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TABLELIMITS$146);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTablelimits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TABLELIMITS$146);
            return target;
        }
    }
    
    @Override
    public boolean isSetTablelimits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTGroupImpl.TABLELIMITS$146) != null;
        }
    }
    
    @Override
    public void setTablelimits(final String tablelimits) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTGroupImpl.TABLELIMITS$146);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTGroupImpl.TABLELIMITS$146);
            }
            target.setStringValue(tablelimits);
        }
    }
    
    @Override
    public void xsetTablelimits(final XmlString tablelimits) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTGroupImpl.TABLELIMITS$146);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTGroupImpl.TABLELIMITS$146);
            }
            target.set(tablelimits);
        }
    }
    
    @Override
    public void unsetTablelimits() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTGroupImpl.TABLELIMITS$146);
        }
    }
    
    static {
        PATH$0 = new QName("urn:schemas-microsoft-com:vml", "path");
        FORMULAS$2 = new QName("urn:schemas-microsoft-com:vml", "formulas");
        HANDLES$4 = new QName("urn:schemas-microsoft-com:vml", "handles");
        FILL$6 = new QName("urn:schemas-microsoft-com:vml", "fill");
        STROKE$8 = new QName("urn:schemas-microsoft-com:vml", "stroke");
        SHADOW$10 = new QName("urn:schemas-microsoft-com:vml", "shadow");
        TEXTBOX$12 = new QName("urn:schemas-microsoft-com:vml", "textbox");
        TEXTPATH$14 = new QName("urn:schemas-microsoft-com:vml", "textpath");
        IMAGEDATA$16 = new QName("urn:schemas-microsoft-com:vml", "imagedata");
        SKEW$18 = new QName("urn:schemas-microsoft-com:office:office", "skew");
        EXTRUSION$20 = new QName("urn:schemas-microsoft-com:office:office", "extrusion");
        CALLOUT$22 = new QName("urn:schemas-microsoft-com:office:office", "callout");
        LOCK$24 = new QName("urn:schemas-microsoft-com:office:office", "lock");
        CLIPPATH$26 = new QName("urn:schemas-microsoft-com:office:office", "clippath");
        SIGNATURELINE$28 = new QName("urn:schemas-microsoft-com:office:office", "signatureline");
        WRAP$30 = new QName("urn:schemas-microsoft-com:office:word", "wrap");
        ANCHORLOCK$32 = new QName("urn:schemas-microsoft-com:office:word", "anchorlock");
        BORDERTOP$34 = new QName("urn:schemas-microsoft-com:office:word", "bordertop");
        BORDERBOTTOM$36 = new QName("urn:schemas-microsoft-com:office:word", "borderbottom");
        BORDERLEFT$38 = new QName("urn:schemas-microsoft-com:office:word", "borderleft");
        BORDERRIGHT$40 = new QName("urn:schemas-microsoft-com:office:word", "borderright");
        CLIENTDATA$42 = new QName("urn:schemas-microsoft-com:office:excel", "ClientData");
        TEXTDATA$44 = new QName("urn:schemas-microsoft-com:office:powerpoint", "textdata");
        GROUP$46 = new QName("urn:schemas-microsoft-com:vml", "group");
        SHAPE$48 = new QName("urn:schemas-microsoft-com:vml", "shape");
        SHAPETYPE$50 = new QName("urn:schemas-microsoft-com:vml", "shapetype");
        ARC$52 = new QName("urn:schemas-microsoft-com:vml", "arc");
        CURVE$54 = new QName("urn:schemas-microsoft-com:vml", "curve");
        IMAGE$56 = new QName("urn:schemas-microsoft-com:vml", "image");
        LINE$58 = new QName("urn:schemas-microsoft-com:vml", "line");
        OVAL$60 = new QName("urn:schemas-microsoft-com:vml", "oval");
        POLYLINE$62 = new QName("urn:schemas-microsoft-com:vml", "polyline");
        RECT$64 = new QName("urn:schemas-microsoft-com:vml", "rect");
        ROUNDRECT$66 = new QName("urn:schemas-microsoft-com:vml", "roundrect");
        DIAGRAM$68 = new QName("urn:schemas-microsoft-com:office:office", "diagram");
        ID$70 = new QName("", "id");
        STYLE$72 = new QName("", "style");
        HREF$74 = new QName("", "href");
        TARGET$76 = new QName("", "target");
        CLASS1$78 = new QName("", "class");
        TITLE$80 = new QName("", "title");
        ALT$82 = new QName("", "alt");
        COORDSIZE$84 = new QName("", "coordsize");
        COORDORIGIN$86 = new QName("", "coordorigin");
        WRAPCOORDS$88 = new QName("", "wrapcoords");
        PRINT$90 = new QName("", "print");
        SPID$92 = new QName("urn:schemas-microsoft-com:office:office", "spid");
        ONED$94 = new QName("urn:schemas-microsoft-com:office:office", "oned");
        REGROUPID$96 = new QName("urn:schemas-microsoft-com:office:office", "regroupid");
        DOUBLECLICKNOTIFY$98 = new QName("urn:schemas-microsoft-com:office:office", "doubleclicknotify");
        BUTTON$100 = new QName("urn:schemas-microsoft-com:office:office", "button");
        USERHIDDEN$102 = new QName("urn:schemas-microsoft-com:office:office", "userhidden");
        BULLET$104 = new QName("urn:schemas-microsoft-com:office:office", "bullet");
        HR$106 = new QName("urn:schemas-microsoft-com:office:office", "hr");
        HRSTD$108 = new QName("urn:schemas-microsoft-com:office:office", "hrstd");
        HRNOSHADE$110 = new QName("urn:schemas-microsoft-com:office:office", "hrnoshade");
        HRPCT$112 = new QName("urn:schemas-microsoft-com:office:office", "hrpct");
        HRALIGN$114 = new QName("urn:schemas-microsoft-com:office:office", "hralign");
        ALLOWINCELL$116 = new QName("urn:schemas-microsoft-com:office:office", "allowincell");
        ALLOWOVERLAP$118 = new QName("urn:schemas-microsoft-com:office:office", "allowoverlap");
        USERDRAWN$120 = new QName("urn:schemas-microsoft-com:office:office", "userdrawn");
        BORDERTOPCOLOR$122 = new QName("urn:schemas-microsoft-com:office:office", "bordertopcolor");
        BORDERLEFTCOLOR$124 = new QName("urn:schemas-microsoft-com:office:office", "borderleftcolor");
        BORDERBOTTOMCOLOR$126 = new QName("urn:schemas-microsoft-com:office:office", "borderbottomcolor");
        BORDERRIGHTCOLOR$128 = new QName("urn:schemas-microsoft-com:office:office", "borderrightcolor");
        DGMLAYOUT$130 = new QName("urn:schemas-microsoft-com:office:office", "dgmlayout");
        DGMNODEKIND$132 = new QName("urn:schemas-microsoft-com:office:office", "dgmnodekind");
        DGMLAYOUTMRU$134 = new QName("urn:schemas-microsoft-com:office:office", "dgmlayoutmru");
        INSETMODE$136 = new QName("urn:schemas-microsoft-com:office:office", "insetmode");
        FILLED$138 = new QName("", "filled");
        FILLCOLOR$140 = new QName("", "fillcolor");
        EDITAS$142 = new QName("", "editas");
        TABLEPROPERTIES$144 = new QName("urn:schemas-microsoft-com:office:office", "tableproperties");
        TABLELIMITS$146 = new QName("urn:schemas-microsoft-com:office:office", "tablelimits");
    }
}
