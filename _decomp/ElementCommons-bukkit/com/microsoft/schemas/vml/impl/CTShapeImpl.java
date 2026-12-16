// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import org.apache.xmlbeans.XmlBase64Binary;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalseBlank;
import com.microsoft.schemas.office.office.STBWMode;
import com.microsoft.schemas.office.office.STConnectorType;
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
import com.microsoft.schemas.office.office.CTEquationXml;
import com.microsoft.schemas.office.powerpoint.CTEmpty;
import com.microsoft.schemas.office.office.CTInk;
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
import com.microsoft.schemas.vml.CTShape;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTShapeImpl extends XmlComplexContentImpl implements CTShape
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
    private static final QName INK$46;
    private static final QName ISCOMMENT$48;
    private static final QName EQUATIONXML$50;
    private static final QName ID$52;
    private static final QName STYLE$54;
    private static final QName HREF$56;
    private static final QName TARGET$58;
    private static final QName CLASS1$60;
    private static final QName TITLE$62;
    private static final QName ALT$64;
    private static final QName COORDSIZE$66;
    private static final QName COORDORIGIN$68;
    private static final QName WRAPCOORDS$70;
    private static final QName PRINT$72;
    private static final QName SPID$74;
    private static final QName ONED$76;
    private static final QName REGROUPID$78;
    private static final QName DOUBLECLICKNOTIFY$80;
    private static final QName BUTTON$82;
    private static final QName USERHIDDEN$84;
    private static final QName BULLET$86;
    private static final QName HR$88;
    private static final QName HRSTD$90;
    private static final QName HRNOSHADE$92;
    private static final QName HRPCT$94;
    private static final QName HRALIGN$96;
    private static final QName ALLOWINCELL$98;
    private static final QName ALLOWOVERLAP$100;
    private static final QName USERDRAWN$102;
    private static final QName BORDERTOPCOLOR$104;
    private static final QName BORDERLEFTCOLOR$106;
    private static final QName BORDERBOTTOMCOLOR$108;
    private static final QName BORDERRIGHTCOLOR$110;
    private static final QName DGMLAYOUT$112;
    private static final QName DGMNODEKIND$114;
    private static final QName DGMLAYOUTMRU$116;
    private static final QName INSETMODE$118;
    private static final QName CHROMAKEY$120;
    private static final QName FILLED$122;
    private static final QName FILLCOLOR$124;
    private static final QName OPACITY$126;
    private static final QName STROKED$128;
    private static final QName STROKECOLOR$130;
    private static final QName STROKEWEIGHT$132;
    private static final QName INSETPEN$134;
    private static final QName SPT$136;
    private static final QName CONNECTORTYPE$138;
    private static final QName BWMODE$140;
    private static final QName BWPURE$142;
    private static final QName BWNORMAL$144;
    private static final QName FORCEDASH$146;
    private static final QName OLEICON$148;
    private static final QName OLE$150;
    private static final QName PREFERRELATIVE$152;
    private static final QName CLIPTOWRAP$154;
    private static final QName CLIP$156;
    private static final QName TYPE$158;
    private static final QName ADJ$160;
    private static final QName PATH2$162;
    private static final QName GFXDATA$164;
    private static final QName EQUATIONXML2$166;
    
    public CTShapeImpl(final SchemaType sType) {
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
                    return CTShapeImpl.this.getPathArray(i);
                }
                
                @Override
                public CTPath set(final int i, final CTPath o) {
                    final CTPath old = CTShapeImpl.this.getPathArray(i);
                    CTShapeImpl.this.setPathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath o) {
                    CTShapeImpl.this.insertNewPath(i).set(o);
                }
                
                @Override
                public CTPath remove(final int i) {
                    final CTPath old = CTShapeImpl.this.getPathArray(i);
                    CTShapeImpl.this.removePath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfPathArray();
                }
            }
            return new PathList();
        }
    }
    
    @Override
    public CTPath[] getPathArray() {
        return this.getXmlObjectArray(CTShapeImpl.PATH$0, new CTPath[0]);
    }
    
    @Override
    public CTPath getPathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().find_element_user(CTShapeImpl.PATH$0, i);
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
            return this.get_store().count_elements(CTShapeImpl.PATH$0);
        }
    }
    
    @Override
    public void setPathArray(final CTPath[] pathArray) {
        this.check_orphaned();
        this.arraySetterHelper(pathArray, CTShapeImpl.PATH$0);
    }
    
    @Override
    public void setPathArray(final int i, final CTPath path) {
        this.generatedSetterHelperImpl(path, CTShapeImpl.PATH$0, i, (short)2);
    }
    
    @Override
    public CTPath insertNewPath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().insert_element_user(CTShapeImpl.PATH$0, i);
            return target;
        }
    }
    
    @Override
    public CTPath addNewPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().add_element_user(CTShapeImpl.PATH$0);
            return target;
        }
    }
    
    @Override
    public void removePath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.PATH$0, i);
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
                    return CTShapeImpl.this.getFormulasArray(i);
                }
                
                @Override
                public CTFormulas set(final int i, final CTFormulas o) {
                    final CTFormulas old = CTShapeImpl.this.getFormulasArray(i);
                    CTShapeImpl.this.setFormulasArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFormulas o) {
                    CTShapeImpl.this.insertNewFormulas(i).set(o);
                }
                
                @Override
                public CTFormulas remove(final int i) {
                    final CTFormulas old = CTShapeImpl.this.getFormulasArray(i);
                    CTShapeImpl.this.removeFormulas(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfFormulasArray();
                }
            }
            return new FormulasList();
        }
    }
    
    @Override
    public CTFormulas[] getFormulasArray() {
        return this.getXmlObjectArray(CTShapeImpl.FORMULAS$2, new CTFormulas[0]);
    }
    
    @Override
    public CTFormulas getFormulasArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().find_element_user(CTShapeImpl.FORMULAS$2, i);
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
            return this.get_store().count_elements(CTShapeImpl.FORMULAS$2);
        }
    }
    
    @Override
    public void setFormulasArray(final CTFormulas[] formulasArray) {
        this.check_orphaned();
        this.arraySetterHelper(formulasArray, CTShapeImpl.FORMULAS$2);
    }
    
    @Override
    public void setFormulasArray(final int i, final CTFormulas formulas) {
        this.generatedSetterHelperImpl(formulas, CTShapeImpl.FORMULAS$2, i, (short)2);
    }
    
    @Override
    public CTFormulas insertNewFormulas(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().insert_element_user(CTShapeImpl.FORMULAS$2, i);
            return target;
        }
    }
    
    @Override
    public CTFormulas addNewFormulas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().add_element_user(CTShapeImpl.FORMULAS$2);
            return target;
        }
    }
    
    @Override
    public void removeFormulas(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.FORMULAS$2, i);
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
                    return CTShapeImpl.this.getHandlesArray(i);
                }
                
                @Override
                public CTHandles set(final int i, final CTHandles o) {
                    final CTHandles old = CTShapeImpl.this.getHandlesArray(i);
                    CTShapeImpl.this.setHandlesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHandles o) {
                    CTShapeImpl.this.insertNewHandles(i).set(o);
                }
                
                @Override
                public CTHandles remove(final int i) {
                    final CTHandles old = CTShapeImpl.this.getHandlesArray(i);
                    CTShapeImpl.this.removeHandles(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfHandlesArray();
                }
            }
            return new HandlesList();
        }
    }
    
    @Override
    public CTHandles[] getHandlesArray() {
        return this.getXmlObjectArray(CTShapeImpl.HANDLES$4, new CTHandles[0]);
    }
    
    @Override
    public CTHandles getHandlesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().find_element_user(CTShapeImpl.HANDLES$4, i);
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
            return this.get_store().count_elements(CTShapeImpl.HANDLES$4);
        }
    }
    
    @Override
    public void setHandlesArray(final CTHandles[] handlesArray) {
        this.check_orphaned();
        this.arraySetterHelper(handlesArray, CTShapeImpl.HANDLES$4);
    }
    
    @Override
    public void setHandlesArray(final int i, final CTHandles handles) {
        this.generatedSetterHelperImpl(handles, CTShapeImpl.HANDLES$4, i, (short)2);
    }
    
    @Override
    public CTHandles insertNewHandles(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().insert_element_user(CTShapeImpl.HANDLES$4, i);
            return target;
        }
    }
    
    @Override
    public CTHandles addNewHandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().add_element_user(CTShapeImpl.HANDLES$4);
            return target;
        }
    }
    
    @Override
    public void removeHandles(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.HANDLES$4, i);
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
                    return CTShapeImpl.this.getFillArray(i);
                }
                
                @Override
                public CTFill set(final int i, final CTFill o) {
                    final CTFill old = CTShapeImpl.this.getFillArray(i);
                    CTShapeImpl.this.setFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFill o) {
                    CTShapeImpl.this.insertNewFill(i).set(o);
                }
                
                @Override
                public CTFill remove(final int i) {
                    final CTFill old = CTShapeImpl.this.getFillArray(i);
                    CTShapeImpl.this.removeFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfFillArray();
                }
            }
            return new FillList();
        }
    }
    
    @Override
    public CTFill[] getFillArray() {
        return this.getXmlObjectArray(CTShapeImpl.FILL$6, new CTFill[0]);
    }
    
    @Override
    public CTFill getFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().find_element_user(CTShapeImpl.FILL$6, i);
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
            return this.get_store().count_elements(CTShapeImpl.FILL$6);
        }
    }
    
    @Override
    public void setFillArray(final CTFill[] fillArray) {
        this.check_orphaned();
        this.arraySetterHelper(fillArray, CTShapeImpl.FILL$6);
    }
    
    @Override
    public void setFillArray(final int i, final CTFill fill) {
        this.generatedSetterHelperImpl(fill, CTShapeImpl.FILL$6, i, (short)2);
    }
    
    @Override
    public CTFill insertNewFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().insert_element_user(CTShapeImpl.FILL$6, i);
            return target;
        }
    }
    
    @Override
    public CTFill addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().add_element_user(CTShapeImpl.FILL$6);
            return target;
        }
    }
    
    @Override
    public void removeFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.FILL$6, i);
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
                    return CTShapeImpl.this.getStrokeArray(i);
                }
                
                @Override
                public CTStroke set(final int i, final CTStroke o) {
                    final CTStroke old = CTShapeImpl.this.getStrokeArray(i);
                    CTShapeImpl.this.setStrokeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTStroke o) {
                    CTShapeImpl.this.insertNewStroke(i).set(o);
                }
                
                @Override
                public CTStroke remove(final int i) {
                    final CTStroke old = CTShapeImpl.this.getStrokeArray(i);
                    CTShapeImpl.this.removeStroke(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfStrokeArray();
                }
            }
            return new StrokeList();
        }
    }
    
    @Override
    public CTStroke[] getStrokeArray() {
        return this.getXmlObjectArray(CTShapeImpl.STROKE$8, new CTStroke[0]);
    }
    
    @Override
    public CTStroke getStrokeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().find_element_user(CTShapeImpl.STROKE$8, i);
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
            return this.get_store().count_elements(CTShapeImpl.STROKE$8);
        }
    }
    
    @Override
    public void setStrokeArray(final CTStroke[] strokeArray) {
        this.check_orphaned();
        this.arraySetterHelper(strokeArray, CTShapeImpl.STROKE$8);
    }
    
    @Override
    public void setStrokeArray(final int i, final CTStroke stroke) {
        this.generatedSetterHelperImpl(stroke, CTShapeImpl.STROKE$8, i, (short)2);
    }
    
    @Override
    public CTStroke insertNewStroke(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().insert_element_user(CTShapeImpl.STROKE$8, i);
            return target;
        }
    }
    
    @Override
    public CTStroke addNewStroke() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().add_element_user(CTShapeImpl.STROKE$8);
            return target;
        }
    }
    
    @Override
    public void removeStroke(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.STROKE$8, i);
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
                    return CTShapeImpl.this.getShadowArray(i);
                }
                
                @Override
                public CTShadow set(final int i, final CTShadow o) {
                    final CTShadow old = CTShapeImpl.this.getShadowArray(i);
                    CTShapeImpl.this.setShadowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShadow o) {
                    CTShapeImpl.this.insertNewShadow(i).set(o);
                }
                
                @Override
                public CTShadow remove(final int i) {
                    final CTShadow old = CTShapeImpl.this.getShadowArray(i);
                    CTShapeImpl.this.removeShadow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfShadowArray();
                }
            }
            return new ShadowList();
        }
    }
    
    @Override
    public CTShadow[] getShadowArray() {
        return this.getXmlObjectArray(CTShapeImpl.SHADOW$10, new CTShadow[0]);
    }
    
    @Override
    public CTShadow getShadowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().find_element_user(CTShapeImpl.SHADOW$10, i);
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
            return this.get_store().count_elements(CTShapeImpl.SHADOW$10);
        }
    }
    
    @Override
    public void setShadowArray(final CTShadow[] shadowArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadowArray, CTShapeImpl.SHADOW$10);
    }
    
    @Override
    public void setShadowArray(final int i, final CTShadow shadow) {
        this.generatedSetterHelperImpl(shadow, CTShapeImpl.SHADOW$10, i, (short)2);
    }
    
    @Override
    public CTShadow insertNewShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().insert_element_user(CTShapeImpl.SHADOW$10, i);
            return target;
        }
    }
    
    @Override
    public CTShadow addNewShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().add_element_user(CTShapeImpl.SHADOW$10);
            return target;
        }
    }
    
    @Override
    public void removeShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.SHADOW$10, i);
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
                    return CTShapeImpl.this.getTextboxArray(i);
                }
                
                @Override
                public CTTextbox set(final int i, final CTTextbox o) {
                    final CTTextbox old = CTShapeImpl.this.getTextboxArray(i);
                    CTShapeImpl.this.setTextboxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextbox o) {
                    CTShapeImpl.this.insertNewTextbox(i).set(o);
                }
                
                @Override
                public CTTextbox remove(final int i) {
                    final CTTextbox old = CTShapeImpl.this.getTextboxArray(i);
                    CTShapeImpl.this.removeTextbox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfTextboxArray();
                }
            }
            return new TextboxList();
        }
    }
    
    @Override
    public CTTextbox[] getTextboxArray() {
        return this.getXmlObjectArray(CTShapeImpl.TEXTBOX$12, new CTTextbox[0]);
    }
    
    @Override
    public CTTextbox getTextboxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().find_element_user(CTShapeImpl.TEXTBOX$12, i);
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
            return this.get_store().count_elements(CTShapeImpl.TEXTBOX$12);
        }
    }
    
    @Override
    public void setTextboxArray(final CTTextbox[] textboxArray) {
        this.check_orphaned();
        this.arraySetterHelper(textboxArray, CTShapeImpl.TEXTBOX$12);
    }
    
    @Override
    public void setTextboxArray(final int i, final CTTextbox textbox) {
        this.generatedSetterHelperImpl(textbox, CTShapeImpl.TEXTBOX$12, i, (short)2);
    }
    
    @Override
    public CTTextbox insertNewTextbox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().insert_element_user(CTShapeImpl.TEXTBOX$12, i);
            return target;
        }
    }
    
    @Override
    public CTTextbox addNewTextbox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().add_element_user(CTShapeImpl.TEXTBOX$12);
            return target;
        }
    }
    
    @Override
    public void removeTextbox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.TEXTBOX$12, i);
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
                    return CTShapeImpl.this.getTextpathArray(i);
                }
                
                @Override
                public CTTextPath set(final int i, final CTTextPath o) {
                    final CTTextPath old = CTShapeImpl.this.getTextpathArray(i);
                    CTShapeImpl.this.setTextpathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextPath o) {
                    CTShapeImpl.this.insertNewTextpath(i).set(o);
                }
                
                @Override
                public CTTextPath remove(final int i) {
                    final CTTextPath old = CTShapeImpl.this.getTextpathArray(i);
                    CTShapeImpl.this.removeTextpath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfTextpathArray();
                }
            }
            return new TextpathList();
        }
    }
    
    @Override
    public CTTextPath[] getTextpathArray() {
        return this.getXmlObjectArray(CTShapeImpl.TEXTPATH$14, new CTTextPath[0]);
    }
    
    @Override
    public CTTextPath getTextpathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().find_element_user(CTShapeImpl.TEXTPATH$14, i);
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
            return this.get_store().count_elements(CTShapeImpl.TEXTPATH$14);
        }
    }
    
    @Override
    public void setTextpathArray(final CTTextPath[] textpathArray) {
        this.check_orphaned();
        this.arraySetterHelper(textpathArray, CTShapeImpl.TEXTPATH$14);
    }
    
    @Override
    public void setTextpathArray(final int i, final CTTextPath textpath) {
        this.generatedSetterHelperImpl(textpath, CTShapeImpl.TEXTPATH$14, i, (short)2);
    }
    
    @Override
    public CTTextPath insertNewTextpath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().insert_element_user(CTShapeImpl.TEXTPATH$14, i);
            return target;
        }
    }
    
    @Override
    public CTTextPath addNewTextpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().add_element_user(CTShapeImpl.TEXTPATH$14);
            return target;
        }
    }
    
    @Override
    public void removeTextpath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.TEXTPATH$14, i);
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
                    return CTShapeImpl.this.getImagedataArray(i);
                }
                
                @Override
                public CTImageData set(final int i, final CTImageData o) {
                    final CTImageData old = CTShapeImpl.this.getImagedataArray(i);
                    CTShapeImpl.this.setImagedataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTImageData o) {
                    CTShapeImpl.this.insertNewImagedata(i).set(o);
                }
                
                @Override
                public CTImageData remove(final int i) {
                    final CTImageData old = CTShapeImpl.this.getImagedataArray(i);
                    CTShapeImpl.this.removeImagedata(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfImagedataArray();
                }
            }
            return new ImagedataList();
        }
    }
    
    @Override
    public CTImageData[] getImagedataArray() {
        return this.getXmlObjectArray(CTShapeImpl.IMAGEDATA$16, new CTImageData[0]);
    }
    
    @Override
    public CTImageData getImagedataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().find_element_user(CTShapeImpl.IMAGEDATA$16, i);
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
            return this.get_store().count_elements(CTShapeImpl.IMAGEDATA$16);
        }
    }
    
    @Override
    public void setImagedataArray(final CTImageData[] imagedataArray) {
        this.check_orphaned();
        this.arraySetterHelper(imagedataArray, CTShapeImpl.IMAGEDATA$16);
    }
    
    @Override
    public void setImagedataArray(final int i, final CTImageData imagedata) {
        this.generatedSetterHelperImpl(imagedata, CTShapeImpl.IMAGEDATA$16, i, (short)2);
    }
    
    @Override
    public CTImageData insertNewImagedata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().insert_element_user(CTShapeImpl.IMAGEDATA$16, i);
            return target;
        }
    }
    
    @Override
    public CTImageData addNewImagedata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().add_element_user(CTShapeImpl.IMAGEDATA$16);
            return target;
        }
    }
    
    @Override
    public void removeImagedata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.IMAGEDATA$16, i);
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
                    return CTShapeImpl.this.getSkewArray(i);
                }
                
                @Override
                public CTSkew set(final int i, final CTSkew o) {
                    final CTSkew old = CTShapeImpl.this.getSkewArray(i);
                    CTShapeImpl.this.setSkewArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSkew o) {
                    CTShapeImpl.this.insertNewSkew(i).set((XmlObject)o);
                }
                
                @Override
                public CTSkew remove(final int i) {
                    final CTSkew old = CTShapeImpl.this.getSkewArray(i);
                    CTShapeImpl.this.removeSkew(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfSkewArray();
                }
            }
            return new SkewList();
        }
    }
    
    @Override
    public CTSkew[] getSkewArray() {
        return this.getXmlObjectArray(CTShapeImpl.SKEW$18, new CTSkew[0]);
    }
    
    @Override
    public CTSkew getSkewArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().find_element_user(CTShapeImpl.SKEW$18, i);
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
            return this.get_store().count_elements(CTShapeImpl.SKEW$18);
        }
    }
    
    @Override
    public void setSkewArray(final CTSkew[] skewArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])skewArray, CTShapeImpl.SKEW$18);
    }
    
    @Override
    public void setSkewArray(final int i, final CTSkew skew) {
        this.generatedSetterHelperImpl((XmlObject)skew, CTShapeImpl.SKEW$18, i, (short)2);
    }
    
    @Override
    public CTSkew insertNewSkew(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().insert_element_user(CTShapeImpl.SKEW$18, i);
            return target;
        }
    }
    
    @Override
    public CTSkew addNewSkew() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().add_element_user(CTShapeImpl.SKEW$18);
            return target;
        }
    }
    
    @Override
    public void removeSkew(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.SKEW$18, i);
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
                    return CTShapeImpl.this.getExtrusionArray(i);
                }
                
                @Override
                public CTExtrusion set(final int i, final CTExtrusion o) {
                    final CTExtrusion old = CTShapeImpl.this.getExtrusionArray(i);
                    CTShapeImpl.this.setExtrusionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTExtrusion o) {
                    CTShapeImpl.this.insertNewExtrusion(i).set((XmlObject)o);
                }
                
                @Override
                public CTExtrusion remove(final int i) {
                    final CTExtrusion old = CTShapeImpl.this.getExtrusionArray(i);
                    CTShapeImpl.this.removeExtrusion(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfExtrusionArray();
                }
            }
            return new ExtrusionList();
        }
    }
    
    @Override
    public CTExtrusion[] getExtrusionArray() {
        return this.getXmlObjectArray(CTShapeImpl.EXTRUSION$20, new CTExtrusion[0]);
    }
    
    @Override
    public CTExtrusion getExtrusionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().find_element_user(CTShapeImpl.EXTRUSION$20, i);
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
            return this.get_store().count_elements(CTShapeImpl.EXTRUSION$20);
        }
    }
    
    @Override
    public void setExtrusionArray(final CTExtrusion[] extrusionArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])extrusionArray, CTShapeImpl.EXTRUSION$20);
    }
    
    @Override
    public void setExtrusionArray(final int i, final CTExtrusion extrusion) {
        this.generatedSetterHelperImpl((XmlObject)extrusion, CTShapeImpl.EXTRUSION$20, i, (short)2);
    }
    
    @Override
    public CTExtrusion insertNewExtrusion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().insert_element_user(CTShapeImpl.EXTRUSION$20, i);
            return target;
        }
    }
    
    @Override
    public CTExtrusion addNewExtrusion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().add_element_user(CTShapeImpl.EXTRUSION$20);
            return target;
        }
    }
    
    @Override
    public void removeExtrusion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.EXTRUSION$20, i);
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
                    return CTShapeImpl.this.getCalloutArray(i);
                }
                
                @Override
                public CTCallout set(final int i, final CTCallout o) {
                    final CTCallout old = CTShapeImpl.this.getCalloutArray(i);
                    CTShapeImpl.this.setCalloutArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCallout o) {
                    CTShapeImpl.this.insertNewCallout(i).set((XmlObject)o);
                }
                
                @Override
                public CTCallout remove(final int i) {
                    final CTCallout old = CTShapeImpl.this.getCalloutArray(i);
                    CTShapeImpl.this.removeCallout(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfCalloutArray();
                }
            }
            return new CalloutList();
        }
    }
    
    @Override
    public CTCallout[] getCalloutArray() {
        return this.getXmlObjectArray(CTShapeImpl.CALLOUT$22, new CTCallout[0]);
    }
    
    @Override
    public CTCallout getCalloutArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().find_element_user(CTShapeImpl.CALLOUT$22, i);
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
            return this.get_store().count_elements(CTShapeImpl.CALLOUT$22);
        }
    }
    
    @Override
    public void setCalloutArray(final CTCallout[] calloutArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])calloutArray, CTShapeImpl.CALLOUT$22);
    }
    
    @Override
    public void setCalloutArray(final int i, final CTCallout callout) {
        this.generatedSetterHelperImpl((XmlObject)callout, CTShapeImpl.CALLOUT$22, i, (short)2);
    }
    
    @Override
    public CTCallout insertNewCallout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().insert_element_user(CTShapeImpl.CALLOUT$22, i);
            return target;
        }
    }
    
    @Override
    public CTCallout addNewCallout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().add_element_user(CTShapeImpl.CALLOUT$22);
            return target;
        }
    }
    
    @Override
    public void removeCallout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.CALLOUT$22, i);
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
                    return CTShapeImpl.this.getLockArray(i);
                }
                
                @Override
                public CTLock set(final int i, final CTLock o) {
                    final CTLock old = CTShapeImpl.this.getLockArray(i);
                    CTShapeImpl.this.setLockArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLock o) {
                    CTShapeImpl.this.insertNewLock(i).set(o);
                }
                
                @Override
                public CTLock remove(final int i) {
                    final CTLock old = CTShapeImpl.this.getLockArray(i);
                    CTShapeImpl.this.removeLock(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfLockArray();
                }
            }
            return new LockList();
        }
    }
    
    @Override
    public CTLock[] getLockArray() {
        return this.getXmlObjectArray(CTShapeImpl.LOCK$24, new CTLock[0]);
    }
    
    @Override
    public CTLock getLockArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().find_element_user(CTShapeImpl.LOCK$24, i);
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
            return this.get_store().count_elements(CTShapeImpl.LOCK$24);
        }
    }
    
    @Override
    public void setLockArray(final CTLock[] lockArray) {
        this.check_orphaned();
        this.arraySetterHelper(lockArray, CTShapeImpl.LOCK$24);
    }
    
    @Override
    public void setLockArray(final int i, final CTLock lock) {
        this.generatedSetterHelperImpl(lock, CTShapeImpl.LOCK$24, i, (short)2);
    }
    
    @Override
    public CTLock insertNewLock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().insert_element_user(CTShapeImpl.LOCK$24, i);
            return target;
        }
    }
    
    @Override
    public CTLock addNewLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().add_element_user(CTShapeImpl.LOCK$24);
            return target;
        }
    }
    
    @Override
    public void removeLock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.LOCK$24, i);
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
                    return CTShapeImpl.this.getClippathArray(i);
                }
                
                @Override
                public CTClipPath set(final int i, final CTClipPath o) {
                    final CTClipPath old = CTShapeImpl.this.getClippathArray(i);
                    CTShapeImpl.this.setClippathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTClipPath o) {
                    CTShapeImpl.this.insertNewClippath(i).set((XmlObject)o);
                }
                
                @Override
                public CTClipPath remove(final int i) {
                    final CTClipPath old = CTShapeImpl.this.getClippathArray(i);
                    CTShapeImpl.this.removeClippath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfClippathArray();
                }
            }
            return new ClippathList();
        }
    }
    
    @Override
    public CTClipPath[] getClippathArray() {
        return this.getXmlObjectArray(CTShapeImpl.CLIPPATH$26, new CTClipPath[0]);
    }
    
    @Override
    public CTClipPath getClippathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().find_element_user(CTShapeImpl.CLIPPATH$26, i);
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
            return this.get_store().count_elements(CTShapeImpl.CLIPPATH$26);
        }
    }
    
    @Override
    public void setClippathArray(final CTClipPath[] clippathArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])clippathArray, CTShapeImpl.CLIPPATH$26);
    }
    
    @Override
    public void setClippathArray(final int i, final CTClipPath clippath) {
        this.generatedSetterHelperImpl((XmlObject)clippath, CTShapeImpl.CLIPPATH$26, i, (short)2);
    }
    
    @Override
    public CTClipPath insertNewClippath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().insert_element_user(CTShapeImpl.CLIPPATH$26, i);
            return target;
        }
    }
    
    @Override
    public CTClipPath addNewClippath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().add_element_user(CTShapeImpl.CLIPPATH$26);
            return target;
        }
    }
    
    @Override
    public void removeClippath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.CLIPPATH$26, i);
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
                    return CTShapeImpl.this.getSignaturelineArray(i);
                }
                
                @Override
                public CTSignatureLine set(final int i, final CTSignatureLine o) {
                    final CTSignatureLine old = CTShapeImpl.this.getSignaturelineArray(i);
                    CTShapeImpl.this.setSignaturelineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSignatureLine o) {
                    CTShapeImpl.this.insertNewSignatureline(i).set(o);
                }
                
                @Override
                public CTSignatureLine remove(final int i) {
                    final CTSignatureLine old = CTShapeImpl.this.getSignaturelineArray(i);
                    CTShapeImpl.this.removeSignatureline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfSignaturelineArray();
                }
            }
            return new SignaturelineList();
        }
    }
    
    @Override
    public CTSignatureLine[] getSignaturelineArray() {
        return this.getXmlObjectArray(CTShapeImpl.SIGNATURELINE$28, new CTSignatureLine[0]);
    }
    
    @Override
    public CTSignatureLine getSignaturelineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().find_element_user(CTShapeImpl.SIGNATURELINE$28, i);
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
            return this.get_store().count_elements(CTShapeImpl.SIGNATURELINE$28);
        }
    }
    
    @Override
    public void setSignaturelineArray(final CTSignatureLine[] signaturelineArray) {
        this.check_orphaned();
        this.arraySetterHelper(signaturelineArray, CTShapeImpl.SIGNATURELINE$28);
    }
    
    @Override
    public void setSignaturelineArray(final int i, final CTSignatureLine signatureline) {
        this.generatedSetterHelperImpl(signatureline, CTShapeImpl.SIGNATURELINE$28, i, (short)2);
    }
    
    @Override
    public CTSignatureLine insertNewSignatureline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().insert_element_user(CTShapeImpl.SIGNATURELINE$28, i);
            return target;
        }
    }
    
    @Override
    public CTSignatureLine addNewSignatureline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().add_element_user(CTShapeImpl.SIGNATURELINE$28);
            return target;
        }
    }
    
    @Override
    public void removeSignatureline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.SIGNATURELINE$28, i);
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
                    return CTShapeImpl.this.getWrapArray(i);
                }
                
                @Override
                public CTWrap set(final int i, final CTWrap o) {
                    final CTWrap old = CTShapeImpl.this.getWrapArray(i);
                    CTShapeImpl.this.setWrapArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTWrap o) {
                    CTShapeImpl.this.insertNewWrap(i).set((XmlObject)o);
                }
                
                @Override
                public CTWrap remove(final int i) {
                    final CTWrap old = CTShapeImpl.this.getWrapArray(i);
                    CTShapeImpl.this.removeWrap(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfWrapArray();
                }
            }
            return new WrapList();
        }
    }
    
    @Override
    public CTWrap[] getWrapArray() {
        return this.getXmlObjectArray(CTShapeImpl.WRAP$30, new CTWrap[0]);
    }
    
    @Override
    public CTWrap getWrapArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().find_element_user(CTShapeImpl.WRAP$30, i);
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
            return this.get_store().count_elements(CTShapeImpl.WRAP$30);
        }
    }
    
    @Override
    public void setWrapArray(final CTWrap[] wrapArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])wrapArray, CTShapeImpl.WRAP$30);
    }
    
    @Override
    public void setWrapArray(final int i, final CTWrap wrap) {
        this.generatedSetterHelperImpl((XmlObject)wrap, CTShapeImpl.WRAP$30, i, (short)2);
    }
    
    @Override
    public CTWrap insertNewWrap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().insert_element_user(CTShapeImpl.WRAP$30, i);
            return target;
        }
    }
    
    @Override
    public CTWrap addNewWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().add_element_user(CTShapeImpl.WRAP$30);
            return target;
        }
    }
    
    @Override
    public void removeWrap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.WRAP$30, i);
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
                    return CTShapeImpl.this.getAnchorlockArray(i);
                }
                
                @Override
                public CTAnchorLock set(final int i, final CTAnchorLock o) {
                    final CTAnchorLock old = CTShapeImpl.this.getAnchorlockArray(i);
                    CTShapeImpl.this.setAnchorlockArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAnchorLock o) {
                    CTShapeImpl.this.insertNewAnchorlock(i).set((XmlObject)o);
                }
                
                @Override
                public CTAnchorLock remove(final int i) {
                    final CTAnchorLock old = CTShapeImpl.this.getAnchorlockArray(i);
                    CTShapeImpl.this.removeAnchorlock(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfAnchorlockArray();
                }
            }
            return new AnchorlockList();
        }
    }
    
    @Override
    public CTAnchorLock[] getAnchorlockArray() {
        return this.getXmlObjectArray(CTShapeImpl.ANCHORLOCK$32, new CTAnchorLock[0]);
    }
    
    @Override
    public CTAnchorLock getAnchorlockArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().find_element_user(CTShapeImpl.ANCHORLOCK$32, i);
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
            return this.get_store().count_elements(CTShapeImpl.ANCHORLOCK$32);
        }
    }
    
    @Override
    public void setAnchorlockArray(final CTAnchorLock[] anchorlockArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])anchorlockArray, CTShapeImpl.ANCHORLOCK$32);
    }
    
    @Override
    public void setAnchorlockArray(final int i, final CTAnchorLock anchorlock) {
        this.generatedSetterHelperImpl((XmlObject)anchorlock, CTShapeImpl.ANCHORLOCK$32, i, (short)2);
    }
    
    @Override
    public CTAnchorLock insertNewAnchorlock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().insert_element_user(CTShapeImpl.ANCHORLOCK$32, i);
            return target;
        }
    }
    
    @Override
    public CTAnchorLock addNewAnchorlock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().add_element_user(CTShapeImpl.ANCHORLOCK$32);
            return target;
        }
    }
    
    @Override
    public void removeAnchorlock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.ANCHORLOCK$32, i);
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
                    return CTShapeImpl.this.getBordertopArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTShapeImpl.this.getBordertopArray(i);
                    CTShapeImpl.this.setBordertopArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTShapeImpl.this.insertNewBordertop(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTShapeImpl.this.getBordertopArray(i);
                    CTShapeImpl.this.removeBordertop(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfBordertopArray();
                }
            }
            return new BordertopList();
        }
    }
    
    @Override
    public CTBorder[] getBordertopArray() {
        return this.getXmlObjectArray(CTShapeImpl.BORDERTOP$34, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBordertopArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTShapeImpl.BORDERTOP$34, i);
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
            return this.get_store().count_elements(CTShapeImpl.BORDERTOP$34);
        }
    }
    
    @Override
    public void setBordertopArray(final CTBorder[] bordertopArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])bordertopArray, CTShapeImpl.BORDERTOP$34);
    }
    
    @Override
    public void setBordertopArray(final int i, final CTBorder bordertop) {
        this.generatedSetterHelperImpl((XmlObject)bordertop, CTShapeImpl.BORDERTOP$34, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBordertop(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTShapeImpl.BORDERTOP$34, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBordertop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTShapeImpl.BORDERTOP$34);
            return target;
        }
    }
    
    @Override
    public void removeBordertop(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.BORDERTOP$34, i);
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
                    return CTShapeImpl.this.getBorderbottomArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTShapeImpl.this.getBorderbottomArray(i);
                    CTShapeImpl.this.setBorderbottomArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTShapeImpl.this.insertNewBorderbottom(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTShapeImpl.this.getBorderbottomArray(i);
                    CTShapeImpl.this.removeBorderbottom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfBorderbottomArray();
                }
            }
            return new BorderbottomList();
        }
    }
    
    @Override
    public CTBorder[] getBorderbottomArray() {
        return this.getXmlObjectArray(CTShapeImpl.BORDERBOTTOM$36, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderbottomArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTShapeImpl.BORDERBOTTOM$36, i);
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
            return this.get_store().count_elements(CTShapeImpl.BORDERBOTTOM$36);
        }
    }
    
    @Override
    public void setBorderbottomArray(final CTBorder[] borderbottomArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderbottomArray, CTShapeImpl.BORDERBOTTOM$36);
    }
    
    @Override
    public void setBorderbottomArray(final int i, final CTBorder borderbottom) {
        this.generatedSetterHelperImpl((XmlObject)borderbottom, CTShapeImpl.BORDERBOTTOM$36, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderbottom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTShapeImpl.BORDERBOTTOM$36, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderbottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTShapeImpl.BORDERBOTTOM$36);
            return target;
        }
    }
    
    @Override
    public void removeBorderbottom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.BORDERBOTTOM$36, i);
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
                    return CTShapeImpl.this.getBorderleftArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTShapeImpl.this.getBorderleftArray(i);
                    CTShapeImpl.this.setBorderleftArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTShapeImpl.this.insertNewBorderleft(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTShapeImpl.this.getBorderleftArray(i);
                    CTShapeImpl.this.removeBorderleft(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfBorderleftArray();
                }
            }
            return new BorderleftList();
        }
    }
    
    @Override
    public CTBorder[] getBorderleftArray() {
        return this.getXmlObjectArray(CTShapeImpl.BORDERLEFT$38, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderleftArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTShapeImpl.BORDERLEFT$38, i);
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
            return this.get_store().count_elements(CTShapeImpl.BORDERLEFT$38);
        }
    }
    
    @Override
    public void setBorderleftArray(final CTBorder[] borderleftArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderleftArray, CTShapeImpl.BORDERLEFT$38);
    }
    
    @Override
    public void setBorderleftArray(final int i, final CTBorder borderleft) {
        this.generatedSetterHelperImpl((XmlObject)borderleft, CTShapeImpl.BORDERLEFT$38, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderleft(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTShapeImpl.BORDERLEFT$38, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderleft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTShapeImpl.BORDERLEFT$38);
            return target;
        }
    }
    
    @Override
    public void removeBorderleft(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.BORDERLEFT$38, i);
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
                    return CTShapeImpl.this.getBorderrightArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTShapeImpl.this.getBorderrightArray(i);
                    CTShapeImpl.this.setBorderrightArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTShapeImpl.this.insertNewBorderright(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTShapeImpl.this.getBorderrightArray(i);
                    CTShapeImpl.this.removeBorderright(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfBorderrightArray();
                }
            }
            return new BorderrightList();
        }
    }
    
    @Override
    public CTBorder[] getBorderrightArray() {
        return this.getXmlObjectArray(CTShapeImpl.BORDERRIGHT$40, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderrightArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTShapeImpl.BORDERRIGHT$40, i);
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
            return this.get_store().count_elements(CTShapeImpl.BORDERRIGHT$40);
        }
    }
    
    @Override
    public void setBorderrightArray(final CTBorder[] borderrightArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderrightArray, CTShapeImpl.BORDERRIGHT$40);
    }
    
    @Override
    public void setBorderrightArray(final int i, final CTBorder borderright) {
        this.generatedSetterHelperImpl((XmlObject)borderright, CTShapeImpl.BORDERRIGHT$40, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderright(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTShapeImpl.BORDERRIGHT$40, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTShapeImpl.BORDERRIGHT$40);
            return target;
        }
    }
    
    @Override
    public void removeBorderright(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.BORDERRIGHT$40, i);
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
                    return CTShapeImpl.this.getClientDataArray(i);
                }
                
                @Override
                public CTClientData set(final int i, final CTClientData o) {
                    final CTClientData old = CTShapeImpl.this.getClientDataArray(i);
                    CTShapeImpl.this.setClientDataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTClientData o) {
                    CTShapeImpl.this.insertNewClientData(i).set(o);
                }
                
                @Override
                public CTClientData remove(final int i) {
                    final CTClientData old = CTShapeImpl.this.getClientDataArray(i);
                    CTShapeImpl.this.removeClientData(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfClientDataArray();
                }
            }
            return new ClientDataList();
        }
    }
    
    @Override
    public CTClientData[] getClientDataArray() {
        return this.getXmlObjectArray(CTShapeImpl.CLIENTDATA$42, new CTClientData[0]);
    }
    
    @Override
    public CTClientData getClientDataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().find_element_user(CTShapeImpl.CLIENTDATA$42, i);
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
            return this.get_store().count_elements(CTShapeImpl.CLIENTDATA$42);
        }
    }
    
    @Override
    public void setClientDataArray(final CTClientData[] clientDataArray) {
        this.check_orphaned();
        this.arraySetterHelper(clientDataArray, CTShapeImpl.CLIENTDATA$42);
    }
    
    @Override
    public void setClientDataArray(final int i, final CTClientData clientData) {
        this.generatedSetterHelperImpl(clientData, CTShapeImpl.CLIENTDATA$42, i, (short)2);
    }
    
    @Override
    public CTClientData insertNewClientData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().insert_element_user(CTShapeImpl.CLIENTDATA$42, i);
            return target;
        }
    }
    
    @Override
    public CTClientData addNewClientData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().add_element_user(CTShapeImpl.CLIENTDATA$42);
            return target;
        }
    }
    
    @Override
    public void removeClientData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.CLIENTDATA$42, i);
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
                    return CTShapeImpl.this.getTextdataArray(i);
                }
                
                @Override
                public CTRel set(final int i, final CTRel o) {
                    final CTRel old = CTShapeImpl.this.getTextdataArray(i);
                    CTShapeImpl.this.setTextdataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRel o) {
                    CTShapeImpl.this.insertNewTextdata(i).set((XmlObject)o);
                }
                
                @Override
                public CTRel remove(final int i) {
                    final CTRel old = CTShapeImpl.this.getTextdataArray(i);
                    CTShapeImpl.this.removeTextdata(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfTextdataArray();
                }
            }
            return new TextdataList();
        }
    }
    
    @Override
    public CTRel[] getTextdataArray() {
        return this.getXmlObjectArray(CTShapeImpl.TEXTDATA$44, new CTRel[0]);
    }
    
    @Override
    public CTRel getTextdataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTShapeImpl.TEXTDATA$44, i);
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
            return this.get_store().count_elements(CTShapeImpl.TEXTDATA$44);
        }
    }
    
    @Override
    public void setTextdataArray(final CTRel[] textdataArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])textdataArray, CTShapeImpl.TEXTDATA$44);
    }
    
    @Override
    public void setTextdataArray(final int i, final CTRel textdata) {
        this.generatedSetterHelperImpl((XmlObject)textdata, CTShapeImpl.TEXTDATA$44, i, (short)2);
    }
    
    @Override
    public CTRel insertNewTextdata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().insert_element_user(CTShapeImpl.TEXTDATA$44, i);
            return target;
        }
    }
    
    @Override
    public CTRel addNewTextdata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTShapeImpl.TEXTDATA$44);
            return target;
        }
    }
    
    @Override
    public void removeTextdata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.TEXTDATA$44, i);
        }
    }
    
    @Override
    public List<CTInk> getInkList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class InkList extends AbstractList<CTInk>
            {
                @Override
                public CTInk get(final int i) {
                    return CTShapeImpl.this.getInkArray(i);
                }
                
                @Override
                public CTInk set(final int i, final CTInk o) {
                    final CTInk old = CTShapeImpl.this.getInkArray(i);
                    CTShapeImpl.this.setInkArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTInk o) {
                    CTShapeImpl.this.insertNewInk(i).set((XmlObject)o);
                }
                
                @Override
                public CTInk remove(final int i) {
                    final CTInk old = CTShapeImpl.this.getInkArray(i);
                    CTShapeImpl.this.removeInk(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfInkArray();
                }
            }
            return new InkList();
        }
    }
    
    @Override
    public CTInk[] getInkArray() {
        return this.getXmlObjectArray(CTShapeImpl.INK$46, new CTInk[0]);
    }
    
    @Override
    public CTInk getInkArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInk target = null;
            target = (CTInk)this.get_store().find_element_user(CTShapeImpl.INK$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfInkArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeImpl.INK$46);
        }
    }
    
    @Override
    public void setInkArray(final CTInk[] inkArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])inkArray, CTShapeImpl.INK$46);
    }
    
    @Override
    public void setInkArray(final int i, final CTInk ink) {
        this.generatedSetterHelperImpl((XmlObject)ink, CTShapeImpl.INK$46, i, (short)2);
    }
    
    @Override
    public CTInk insertNewInk(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInk target = null;
            target = (CTInk)this.get_store().insert_element_user(CTShapeImpl.INK$46, i);
            return target;
        }
    }
    
    @Override
    public CTInk addNewInk() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInk target = null;
            target = (CTInk)this.get_store().add_element_user(CTShapeImpl.INK$46);
            return target;
        }
    }
    
    @Override
    public void removeInk(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.INK$46, i);
        }
    }
    
    @Override
    public List<CTEmpty> getIscommentList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class IscommentList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTShapeImpl.this.getIscommentArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTShapeImpl.this.getIscommentArray(i);
                    CTShapeImpl.this.setIscommentArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTShapeImpl.this.insertNewIscomment(i).set((XmlObject)o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTShapeImpl.this.getIscommentArray(i);
                    CTShapeImpl.this.removeIscomment(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfIscommentArray();
                }
            }
            return new IscommentList();
        }
    }
    
    @Override
    public CTEmpty[] getIscommentArray() {
        return this.getXmlObjectArray(CTShapeImpl.ISCOMMENT$48, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getIscommentArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTShapeImpl.ISCOMMENT$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfIscommentArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeImpl.ISCOMMENT$48);
        }
    }
    
    @Override
    public void setIscommentArray(final CTEmpty[] iscommentArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])iscommentArray, CTShapeImpl.ISCOMMENT$48);
    }
    
    @Override
    public void setIscommentArray(final int i, final CTEmpty iscomment) {
        this.generatedSetterHelperImpl((XmlObject)iscomment, CTShapeImpl.ISCOMMENT$48, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewIscomment(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTShapeImpl.ISCOMMENT$48, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewIscomment() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTShapeImpl.ISCOMMENT$48);
            return target;
        }
    }
    
    @Override
    public void removeIscomment(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.ISCOMMENT$48, i);
        }
    }
    
    @Override
    public List<CTEquationXml> getEquationxmlList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EquationxmlList extends AbstractList<CTEquationXml>
            {
                @Override
                public CTEquationXml get(final int i) {
                    return CTShapeImpl.this.getEquationxmlArray(i);
                }
                
                @Override
                public CTEquationXml set(final int i, final CTEquationXml o) {
                    final CTEquationXml old = CTShapeImpl.this.getEquationxmlArray(i);
                    CTShapeImpl.this.setEquationxmlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEquationXml o) {
                    CTShapeImpl.this.insertNewEquationxml(i).set((XmlObject)o);
                }
                
                @Override
                public CTEquationXml remove(final int i) {
                    final CTEquationXml old = CTShapeImpl.this.getEquationxmlArray(i);
                    CTShapeImpl.this.removeEquationxml(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTShapeImpl.this.sizeOfEquationxmlArray();
                }
            }
            return new EquationxmlList();
        }
    }
    
    @Override
    public CTEquationXml[] getEquationxmlArray() {
        return this.getXmlObjectArray(CTShapeImpl.EQUATIONXML$50, new CTEquationXml[0]);
    }
    
    @Override
    public CTEquationXml getEquationxmlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEquationXml target = null;
            target = (CTEquationXml)this.get_store().find_element_user(CTShapeImpl.EQUATIONXML$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEquationxmlArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTShapeImpl.EQUATIONXML$50);
        }
    }
    
    @Override
    public void setEquationxmlArray(final CTEquationXml[] equationxmlArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])equationxmlArray, CTShapeImpl.EQUATIONXML$50);
    }
    
    @Override
    public void setEquationxmlArray(final int i, final CTEquationXml equationxml) {
        this.generatedSetterHelperImpl((XmlObject)equationxml, CTShapeImpl.EQUATIONXML$50, i, (short)2);
    }
    
    @Override
    public CTEquationXml insertNewEquationxml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEquationXml target = null;
            target = (CTEquationXml)this.get_store().insert_element_user(CTShapeImpl.EQUATIONXML$50, i);
            return target;
        }
    }
    
    @Override
    public CTEquationXml addNewEquationxml() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEquationXml target = null;
            target = (CTEquationXml)this.get_store().add_element_user(CTShapeImpl.EQUATIONXML$50);
            return target;
        }
    }
    
    @Override
    public void removeEquationxml(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTShapeImpl.EQUATIONXML$50, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ID$52);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.ID$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.ID$52) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ID$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.ID$52);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.ID$52);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.ID$52);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.ID$52);
        }
    }
    
    @Override
    public String getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STYLE$54);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.STYLE$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.STYLE$54) != null;
        }
    }
    
    @Override
    public void setStyle(final String style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STYLE$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.STYLE$54);
            }
            target.setStringValue(style);
        }
    }
    
    @Override
    public void xsetStyle(final XmlString style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.STYLE$54);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.STYLE$54);
            }
            target.set(style);
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.STYLE$54);
        }
    }
    
    @Override
    public String getHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HREF$56);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.HREF$56);
            return target;
        }
    }
    
    @Override
    public boolean isSetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.HREF$56) != null;
        }
    }
    
    @Override
    public void setHref(final String href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HREF$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.HREF$56);
            }
            target.setStringValue(href);
        }
    }
    
    @Override
    public void xsetHref(final XmlString href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.HREF$56);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.HREF$56);
            }
            target.set(href);
        }
    }
    
    @Override
    public void unsetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.HREF$56);
        }
    }
    
    @Override
    public String getTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TARGET$58);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TARGET$58);
            return target;
        }
    }
    
    @Override
    public boolean isSetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.TARGET$58) != null;
        }
    }
    
    @Override
    public void setTarget(final String targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TARGET$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.TARGET$58);
            }
            target.setStringValue(targetValue);
        }
    }
    
    @Override
    public void xsetTarget(final XmlString targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TARGET$58);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.TARGET$58);
            }
            target.set(targetValue);
        }
    }
    
    @Override
    public void unsetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.TARGET$58);
        }
    }
    
    @Override
    public String getClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CLASS1$60);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.CLASS1$60);
            return target;
        }
    }
    
    @Override
    public boolean isSetClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.CLASS1$60) != null;
        }
    }
    
    @Override
    public void setClass1(final String class1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CLASS1$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.CLASS1$60);
            }
            target.setStringValue(class1);
        }
    }
    
    @Override
    public void xsetClass1(final XmlString class1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.CLASS1$60);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.CLASS1$60);
            }
            target.set(class1);
        }
    }
    
    @Override
    public void unsetClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.CLASS1$60);
        }
    }
    
    @Override
    public String getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TITLE$62);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TITLE$62);
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.TITLE$62) != null;
        }
    }
    
    @Override
    public void setTitle(final String title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TITLE$62);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.TITLE$62);
            }
            target.setStringValue(title);
        }
    }
    
    @Override
    public void xsetTitle(final XmlString title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TITLE$62);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.TITLE$62);
            }
            target.set(title);
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.TITLE$62);
        }
    }
    
    @Override
    public String getAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ALT$64);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.ALT$64);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.ALT$64) != null;
        }
    }
    
    @Override
    public void setAlt(final String alt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ALT$64);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.ALT$64);
            }
            target.setStringValue(alt);
        }
    }
    
    @Override
    public void xsetAlt(final XmlString alt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.ALT$64);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.ALT$64);
            }
            target.set(alt);
        }
    }
    
    @Override
    public void unsetAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.ALT$64);
        }
    }
    
    @Override
    public String getCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.COORDSIZE$66);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.COORDSIZE$66);
            return target;
        }
    }
    
    @Override
    public boolean isSetCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.COORDSIZE$66) != null;
        }
    }
    
    @Override
    public void setCoordsize(final String coordsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.COORDSIZE$66);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.COORDSIZE$66);
            }
            target.setStringValue(coordsize);
        }
    }
    
    @Override
    public void xsetCoordsize(final XmlString coordsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.COORDSIZE$66);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.COORDSIZE$66);
            }
            target.set(coordsize);
        }
    }
    
    @Override
    public void unsetCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.COORDSIZE$66);
        }
    }
    
    @Override
    public String getCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.COORDORIGIN$68);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.COORDORIGIN$68);
            return target;
        }
    }
    
    @Override
    public boolean isSetCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.COORDORIGIN$68) != null;
        }
    }
    
    @Override
    public void setCoordorigin(final String coordorigin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.COORDORIGIN$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.COORDORIGIN$68);
            }
            target.setStringValue(coordorigin);
        }
    }
    
    @Override
    public void xsetCoordorigin(final XmlString coordorigin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.COORDORIGIN$68);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.COORDORIGIN$68);
            }
            target.set(coordorigin);
        }
    }
    
    @Override
    public void unsetCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.COORDORIGIN$68);
        }
    }
    
    @Override
    public String getWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.WRAPCOORDS$70);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.WRAPCOORDS$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.WRAPCOORDS$70) != null;
        }
    }
    
    @Override
    public void setWrapcoords(final String wrapcoords) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.WRAPCOORDS$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.WRAPCOORDS$70);
            }
            target.setStringValue(wrapcoords);
        }
    }
    
    @Override
    public void xsetWrapcoords(final XmlString wrapcoords) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.WRAPCOORDS$70);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.WRAPCOORDS$70);
            }
            target.set(wrapcoords);
        }
    }
    
    @Override
    public void unsetWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.WRAPCOORDS$70);
        }
    }
    
    @Override
    public STTrueFalse.Enum getPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.PRINT$72);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.PRINT$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.PRINT$72) != null;
        }
    }
    
    @Override
    public void setPrint(final STTrueFalse.Enum print) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.PRINT$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.PRINT$72);
            }
            target.setEnumValue(print);
        }
    }
    
    @Override
    public void xsetPrint(final STTrueFalse print) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.PRINT$72);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.PRINT$72);
            }
            target.set(print);
        }
    }
    
    @Override
    public void unsetPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.PRINT$72);
        }
    }
    
    @Override
    public String getSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.SPID$74);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.SPID$74);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.SPID$74) != null;
        }
    }
    
    @Override
    public void setSpid(final String spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.SPID$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.SPID$74);
            }
            target.setStringValue(spid);
        }
    }
    
    @Override
    public void xsetSpid(final XmlString spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.SPID$74);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.SPID$74);
            }
            target.set(spid);
        }
    }
    
    @Override
    public void unsetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.SPID$74);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ONED$76);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.ONED$76);
            return target;
        }
    }
    
    @Override
    public boolean isSetOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.ONED$76) != null;
        }
    }
    
    @Override
    public void setOned(final STTrueFalse.Enum oned) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ONED$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.ONED$76);
            }
            target.setEnumValue(oned);
        }
    }
    
    @Override
    public void xsetOned(final STTrueFalse oned) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.ONED$76);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.ONED$76);
            }
            target.set(oned);
        }
    }
    
    @Override
    public void unsetOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.ONED$76);
        }
    }
    
    @Override
    public BigInteger getRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.REGROUPID$78);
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
            target = (XmlInteger)this.get_store().find_attribute_user(CTShapeImpl.REGROUPID$78);
            return target;
        }
    }
    
    @Override
    public boolean isSetRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.REGROUPID$78) != null;
        }
    }
    
    @Override
    public void setRegroupid(final BigInteger regroupid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.REGROUPID$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.REGROUPID$78);
            }
            target.setBigIntegerValue(regroupid);
        }
    }
    
    @Override
    public void xsetRegroupid(final XmlInteger regroupid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTShapeImpl.REGROUPID$78);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_attribute_user(CTShapeImpl.REGROUPID$78);
            }
            target.set(regroupid);
        }
    }
    
    @Override
    public void unsetRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.REGROUPID$78);
        }
    }
    
    @Override
    public STTrueFalse.Enum getDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DOUBLECLICKNOTIFY$80);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.DOUBLECLICKNOTIFY$80);
            return target;
        }
    }
    
    @Override
    public boolean isSetDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.DOUBLECLICKNOTIFY$80) != null;
        }
    }
    
    @Override
    public void setDoubleclicknotify(final STTrueFalse.Enum doubleclicknotify) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DOUBLECLICKNOTIFY$80);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.DOUBLECLICKNOTIFY$80);
            }
            target.setEnumValue(doubleclicknotify);
        }
    }
    
    @Override
    public void xsetDoubleclicknotify(final STTrueFalse doubleclicknotify) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.DOUBLECLICKNOTIFY$80);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.DOUBLECLICKNOTIFY$80);
            }
            target.set(doubleclicknotify);
        }
    }
    
    @Override
    public void unsetDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.DOUBLECLICKNOTIFY$80);
        }
    }
    
    @Override
    public STTrueFalse.Enum getButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BUTTON$82);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.BUTTON$82);
            return target;
        }
    }
    
    @Override
    public boolean isSetButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BUTTON$82) != null;
        }
    }
    
    @Override
    public void setButton(final STTrueFalse.Enum button) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BUTTON$82);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BUTTON$82);
            }
            target.setEnumValue(button);
        }
    }
    
    @Override
    public void xsetButton(final STTrueFalse button) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.BUTTON$82);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.BUTTON$82);
            }
            target.set(button);
        }
    }
    
    @Override
    public void unsetButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BUTTON$82);
        }
    }
    
    @Override
    public STTrueFalse.Enum getUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.USERHIDDEN$84);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.USERHIDDEN$84);
            return target;
        }
    }
    
    @Override
    public boolean isSetUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.USERHIDDEN$84) != null;
        }
    }
    
    @Override
    public void setUserhidden(final STTrueFalse.Enum userhidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.USERHIDDEN$84);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.USERHIDDEN$84);
            }
            target.setEnumValue(userhidden);
        }
    }
    
    @Override
    public void xsetUserhidden(final STTrueFalse userhidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.USERHIDDEN$84);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.USERHIDDEN$84);
            }
            target.set(userhidden);
        }
    }
    
    @Override
    public void unsetUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.USERHIDDEN$84);
        }
    }
    
    @Override
    public STTrueFalse.Enum getBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BULLET$86);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.BULLET$86);
            return target;
        }
    }
    
    @Override
    public boolean isSetBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BULLET$86) != null;
        }
    }
    
    @Override
    public void setBullet(final STTrueFalse.Enum bullet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BULLET$86);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BULLET$86);
            }
            target.setEnumValue(bullet);
        }
    }
    
    @Override
    public void xsetBullet(final STTrueFalse bullet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.BULLET$86);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.BULLET$86);
            }
            target.set(bullet);
        }
    }
    
    @Override
    public void unsetBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BULLET$86);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HR$88);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.HR$88);
            return target;
        }
    }
    
    @Override
    public boolean isSetHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.HR$88) != null;
        }
    }
    
    @Override
    public void setHr(final STTrueFalse.Enum hr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HR$88);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.HR$88);
            }
            target.setEnumValue(hr);
        }
    }
    
    @Override
    public void xsetHr(final STTrueFalse hr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.HR$88);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.HR$88);
            }
            target.set(hr);
        }
    }
    
    @Override
    public void unsetHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.HR$88);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRSTD$90);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.HRSTD$90);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.HRSTD$90) != null;
        }
    }
    
    @Override
    public void setHrstd(final STTrueFalse.Enum hrstd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRSTD$90);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.HRSTD$90);
            }
            target.setEnumValue(hrstd);
        }
    }
    
    @Override
    public void xsetHrstd(final STTrueFalse hrstd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.HRSTD$90);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.HRSTD$90);
            }
            target.set(hrstd);
        }
    }
    
    @Override
    public void unsetHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.HRSTD$90);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRNOSHADE$92);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.HRNOSHADE$92);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.HRNOSHADE$92) != null;
        }
    }
    
    @Override
    public void setHrnoshade(final STTrueFalse.Enum hrnoshade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRNOSHADE$92);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.HRNOSHADE$92);
            }
            target.setEnumValue(hrnoshade);
        }
    }
    
    @Override
    public void xsetHrnoshade(final STTrueFalse hrnoshade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.HRNOSHADE$92);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.HRNOSHADE$92);
            }
            target.set(hrnoshade);
        }
    }
    
    @Override
    public void unsetHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.HRNOSHADE$92);
        }
    }
    
    @Override
    public float getHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRPCT$94);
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
            target = (XmlFloat)this.get_store().find_attribute_user(CTShapeImpl.HRPCT$94);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.HRPCT$94) != null;
        }
    }
    
    @Override
    public void setHrpct(final float hrpct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRPCT$94);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.HRPCT$94);
            }
            target.setFloatValue(hrpct);
        }
    }
    
    @Override
    public void xsetHrpct(final XmlFloat hrpct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTShapeImpl.HRPCT$94);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_attribute_user(CTShapeImpl.HRPCT$94);
            }
            target.set(hrpct);
        }
    }
    
    @Override
    public void unsetHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.HRPCT$94);
        }
    }
    
    @Override
    public STHrAlign.Enum getHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRALIGN$96);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShapeImpl.HRALIGN$96);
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
            target = (STHrAlign)this.get_store().find_attribute_user(CTShapeImpl.HRALIGN$96);
            if (target == null) {
                target = (STHrAlign)this.get_default_attribute_value(CTShapeImpl.HRALIGN$96);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.HRALIGN$96) != null;
        }
    }
    
    @Override
    public void setHralign(final STHrAlign.Enum hralign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.HRALIGN$96);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.HRALIGN$96);
            }
            target.setEnumValue((StringEnumAbstractBase)hralign);
        }
    }
    
    @Override
    public void xsetHralign(final STHrAlign hralign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHrAlign target = null;
            target = (STHrAlign)this.get_store().find_attribute_user(CTShapeImpl.HRALIGN$96);
            if (target == null) {
                target = (STHrAlign)this.get_store().add_attribute_user(CTShapeImpl.HRALIGN$96);
            }
            target.set((XmlObject)hralign);
        }
    }
    
    @Override
    public void unsetHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.HRALIGN$96);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ALLOWINCELL$98);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.ALLOWINCELL$98);
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.ALLOWINCELL$98) != null;
        }
    }
    
    @Override
    public void setAllowincell(final STTrueFalse.Enum allowincell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ALLOWINCELL$98);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.ALLOWINCELL$98);
            }
            target.setEnumValue(allowincell);
        }
    }
    
    @Override
    public void xsetAllowincell(final STTrueFalse allowincell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.ALLOWINCELL$98);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.ALLOWINCELL$98);
            }
            target.set(allowincell);
        }
    }
    
    @Override
    public void unsetAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.ALLOWINCELL$98);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ALLOWOVERLAP$100);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.ALLOWOVERLAP$100);
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.ALLOWOVERLAP$100) != null;
        }
    }
    
    @Override
    public void setAllowoverlap(final STTrueFalse.Enum allowoverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ALLOWOVERLAP$100);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.ALLOWOVERLAP$100);
            }
            target.setEnumValue(allowoverlap);
        }
    }
    
    @Override
    public void xsetAllowoverlap(final STTrueFalse allowoverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.ALLOWOVERLAP$100);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.ALLOWOVERLAP$100);
            }
            target.set(allowoverlap);
        }
    }
    
    @Override
    public void unsetAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.ALLOWOVERLAP$100);
        }
    }
    
    @Override
    public STTrueFalse.Enum getUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.USERDRAWN$102);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.USERDRAWN$102);
            return target;
        }
    }
    
    @Override
    public boolean isSetUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.USERDRAWN$102) != null;
        }
    }
    
    @Override
    public void setUserdrawn(final STTrueFalse.Enum userdrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.USERDRAWN$102);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.USERDRAWN$102);
            }
            target.setEnumValue(userdrawn);
        }
    }
    
    @Override
    public void xsetUserdrawn(final STTrueFalse userdrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.USERDRAWN$102);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.USERDRAWN$102);
            }
            target.set(userdrawn);
        }
    }
    
    @Override
    public void unsetUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.USERDRAWN$102);
        }
    }
    
    @Override
    public String getBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERTOPCOLOR$104);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERTOPCOLOR$104);
            return target;
        }
    }
    
    @Override
    public boolean isSetBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BORDERTOPCOLOR$104) != null;
        }
    }
    
    @Override
    public void setBordertopcolor(final String bordertopcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERTOPCOLOR$104);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BORDERTOPCOLOR$104);
            }
            target.setStringValue(bordertopcolor);
        }
    }
    
    @Override
    public void xsetBordertopcolor(final XmlString bordertopcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERTOPCOLOR$104);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.BORDERTOPCOLOR$104);
            }
            target.set(bordertopcolor);
        }
    }
    
    @Override
    public void unsetBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BORDERTOPCOLOR$104);
        }
    }
    
    @Override
    public String getBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERLEFTCOLOR$106);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERLEFTCOLOR$106);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BORDERLEFTCOLOR$106) != null;
        }
    }
    
    @Override
    public void setBorderleftcolor(final String borderleftcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERLEFTCOLOR$106);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BORDERLEFTCOLOR$106);
            }
            target.setStringValue(borderleftcolor);
        }
    }
    
    @Override
    public void xsetBorderleftcolor(final XmlString borderleftcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERLEFTCOLOR$106);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.BORDERLEFTCOLOR$106);
            }
            target.set(borderleftcolor);
        }
    }
    
    @Override
    public void unsetBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BORDERLEFTCOLOR$106);
        }
    }
    
    @Override
    public String getBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERBOTTOMCOLOR$108);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERBOTTOMCOLOR$108);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BORDERBOTTOMCOLOR$108) != null;
        }
    }
    
    @Override
    public void setBorderbottomcolor(final String borderbottomcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERBOTTOMCOLOR$108);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BORDERBOTTOMCOLOR$108);
            }
            target.setStringValue(borderbottomcolor);
        }
    }
    
    @Override
    public void xsetBorderbottomcolor(final XmlString borderbottomcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERBOTTOMCOLOR$108);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.BORDERBOTTOMCOLOR$108);
            }
            target.set(borderbottomcolor);
        }
    }
    
    @Override
    public void unsetBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BORDERBOTTOMCOLOR$108);
        }
    }
    
    @Override
    public String getBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERRIGHTCOLOR$110);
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
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERRIGHTCOLOR$110);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BORDERRIGHTCOLOR$110) != null;
        }
    }
    
    @Override
    public void setBorderrightcolor(final String borderrightcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BORDERRIGHTCOLOR$110);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BORDERRIGHTCOLOR$110);
            }
            target.setStringValue(borderrightcolor);
        }
    }
    
    @Override
    public void xsetBorderrightcolor(final XmlString borderrightcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.BORDERRIGHTCOLOR$110);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.BORDERRIGHTCOLOR$110);
            }
            target.set(borderrightcolor);
        }
    }
    
    @Override
    public void unsetBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BORDERRIGHTCOLOR$110);
        }
    }
    
    @Override
    public BigInteger getDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUT$112);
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
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUT$112);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUT$112) != null;
        }
    }
    
    @Override
    public void setDgmlayout(final BigInteger dgmlayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUT$112);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.DGMLAYOUT$112);
            }
            target.setBigIntegerValue(dgmlayout);
        }
    }
    
    @Override
    public void xsetDgmlayout(final STDiagramLayout dgmlayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUT$112);
            if (target == null) {
                target = (STDiagramLayout)this.get_store().add_attribute_user(CTShapeImpl.DGMLAYOUT$112);
            }
            target.set((XmlObject)dgmlayout);
        }
    }
    
    @Override
    public void unsetDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.DGMLAYOUT$112);
        }
    }
    
    @Override
    public BigInteger getDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DGMNODEKIND$114);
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
            target = (XmlInteger)this.get_store().find_attribute_user(CTShapeImpl.DGMNODEKIND$114);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.DGMNODEKIND$114) != null;
        }
    }
    
    @Override
    public void setDgmnodekind(final BigInteger dgmnodekind) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DGMNODEKIND$114);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.DGMNODEKIND$114);
            }
            target.setBigIntegerValue(dgmnodekind);
        }
    }
    
    @Override
    public void xsetDgmnodekind(final XmlInteger dgmnodekind) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTShapeImpl.DGMNODEKIND$114);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_attribute_user(CTShapeImpl.DGMNODEKIND$114);
            }
            target.set(dgmnodekind);
        }
    }
    
    @Override
    public void unsetDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.DGMNODEKIND$114);
        }
    }
    
    @Override
    public BigInteger getDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUTMRU$116);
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
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUTMRU$116);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUTMRU$116) != null;
        }
    }
    
    @Override
    public void setDgmlayoutmru(final BigInteger dgmlayoutmru) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUTMRU$116);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.DGMLAYOUTMRU$116);
            }
            target.setBigIntegerValue(dgmlayoutmru);
        }
    }
    
    @Override
    public void xsetDgmlayoutmru(final STDiagramLayout dgmlayoutmru) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTShapeImpl.DGMLAYOUTMRU$116);
            if (target == null) {
                target = (STDiagramLayout)this.get_store().add_attribute_user(CTShapeImpl.DGMLAYOUTMRU$116);
            }
            target.set((XmlObject)dgmlayoutmru);
        }
    }
    
    @Override
    public void unsetDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.DGMLAYOUTMRU$116);
        }
    }
    
    @Override
    public STInsetMode.Enum getInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.INSETMODE$118);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShapeImpl.INSETMODE$118);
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
            target = (STInsetMode)this.get_store().find_attribute_user(CTShapeImpl.INSETMODE$118);
            if (target == null) {
                target = (STInsetMode)this.get_default_attribute_value(CTShapeImpl.INSETMODE$118);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.INSETMODE$118) != null;
        }
    }
    
    @Override
    public void setInsetmode(final STInsetMode.Enum insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.INSETMODE$118);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.INSETMODE$118);
            }
            target.setEnumValue(insetmode);
        }
    }
    
    @Override
    public void xsetInsetmode(final STInsetMode insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STInsetMode target = null;
            target = (STInsetMode)this.get_store().find_attribute_user(CTShapeImpl.INSETMODE$118);
            if (target == null) {
                target = (STInsetMode)this.get_store().add_attribute_user(CTShapeImpl.INSETMODE$118);
            }
            target.set(insetmode);
        }
    }
    
    @Override
    public void unsetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.INSETMODE$118);
        }
    }
    
    @Override
    public String getChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CHROMAKEY$120);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShapeImpl.CHROMAKEY$120);
            return target;
        }
    }
    
    @Override
    public boolean isSetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.CHROMAKEY$120) != null;
        }
    }
    
    @Override
    public void setChromakey(final String chromakey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CHROMAKEY$120);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.CHROMAKEY$120);
            }
            target.setStringValue(chromakey);
        }
    }
    
    @Override
    public void xsetChromakey(final STColorType chromakey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShapeImpl.CHROMAKEY$120);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTShapeImpl.CHROMAKEY$120);
            }
            target.set(chromakey);
        }
    }
    
    @Override
    public void unsetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.CHROMAKEY$120);
        }
    }
    
    @Override
    public STTrueFalse.Enum getFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FILLED$122);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.FILLED$122);
            return target;
        }
    }
    
    @Override
    public boolean isSetFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.FILLED$122) != null;
        }
    }
    
    @Override
    public void setFilled(final STTrueFalse.Enum filled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FILLED$122);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.FILLED$122);
            }
            target.setEnumValue(filled);
        }
    }
    
    @Override
    public void xsetFilled(final STTrueFalse filled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.FILLED$122);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.FILLED$122);
            }
            target.set(filled);
        }
    }
    
    @Override
    public void unsetFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.FILLED$122);
        }
    }
    
    @Override
    public String getFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FILLCOLOR$124);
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
            target = (STColorType)this.get_store().find_attribute_user(CTShapeImpl.FILLCOLOR$124);
            return target;
        }
    }
    
    @Override
    public boolean isSetFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.FILLCOLOR$124) != null;
        }
    }
    
    @Override
    public void setFillcolor(final String fillcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FILLCOLOR$124);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.FILLCOLOR$124);
            }
            target.setStringValue(fillcolor);
        }
    }
    
    @Override
    public void xsetFillcolor(final STColorType fillcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShapeImpl.FILLCOLOR$124);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTShapeImpl.FILLCOLOR$124);
            }
            target.set(fillcolor);
        }
    }
    
    @Override
    public void unsetFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.FILLCOLOR$124);
        }
    }
    
    @Override
    public String getOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.OPACITY$126);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.OPACITY$126);
            return target;
        }
    }
    
    @Override
    public boolean isSetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.OPACITY$126) != null;
        }
    }
    
    @Override
    public void setOpacity(final String opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.OPACITY$126);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.OPACITY$126);
            }
            target.setStringValue(opacity);
        }
    }
    
    @Override
    public void xsetOpacity(final XmlString opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.OPACITY$126);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.OPACITY$126);
            }
            target.set(opacity);
        }
    }
    
    @Override
    public void unsetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.OPACITY$126);
        }
    }
    
    @Override
    public STTrueFalse.Enum getStroked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STROKED$128);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetStroked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.STROKED$128);
            return target;
        }
    }
    
    @Override
    public boolean isSetStroked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.STROKED$128) != null;
        }
    }
    
    @Override
    public void setStroked(final STTrueFalse.Enum stroked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STROKED$128);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.STROKED$128);
            }
            target.setEnumValue(stroked);
        }
    }
    
    @Override
    public void xsetStroked(final STTrueFalse stroked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.STROKED$128);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.STROKED$128);
            }
            target.set(stroked);
        }
    }
    
    @Override
    public void unsetStroked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.STROKED$128);
        }
    }
    
    @Override
    public String getStrokecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STROKECOLOR$130);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STColorType xgetStrokecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShapeImpl.STROKECOLOR$130);
            return target;
        }
    }
    
    @Override
    public boolean isSetStrokecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.STROKECOLOR$130) != null;
        }
    }
    
    @Override
    public void setStrokecolor(final String strokecolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STROKECOLOR$130);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.STROKECOLOR$130);
            }
            target.setStringValue(strokecolor);
        }
    }
    
    @Override
    public void xsetStrokecolor(final STColorType strokecolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTShapeImpl.STROKECOLOR$130);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTShapeImpl.STROKECOLOR$130);
            }
            target.set(strokecolor);
        }
    }
    
    @Override
    public void unsetStrokecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.STROKECOLOR$130);
        }
    }
    
    @Override
    public String getStrokeweight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STROKEWEIGHT$132);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetStrokeweight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.STROKEWEIGHT$132);
            return target;
        }
    }
    
    @Override
    public boolean isSetStrokeweight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.STROKEWEIGHT$132) != null;
        }
    }
    
    @Override
    public void setStrokeweight(final String strokeweight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.STROKEWEIGHT$132);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.STROKEWEIGHT$132);
            }
            target.setStringValue(strokeweight);
        }
    }
    
    @Override
    public void xsetStrokeweight(final XmlString strokeweight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.STROKEWEIGHT$132);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.STROKEWEIGHT$132);
            }
            target.set(strokeweight);
        }
    }
    
    @Override
    public void unsetStrokeweight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.STROKEWEIGHT$132);
        }
    }
    
    @Override
    public STTrueFalse.Enum getInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.INSETPEN$134);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.INSETPEN$134);
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.INSETPEN$134) != null;
        }
    }
    
    @Override
    public void setInsetpen(final STTrueFalse.Enum insetpen) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.INSETPEN$134);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.INSETPEN$134);
            }
            target.setEnumValue(insetpen);
        }
    }
    
    @Override
    public void xsetInsetpen(final STTrueFalse insetpen) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.INSETPEN$134);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.INSETPEN$134);
            }
            target.set(insetpen);
        }
    }
    
    @Override
    public void unsetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.INSETPEN$134);
        }
    }
    
    @Override
    public float getSpt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.SPT$136);
            if (target == null) {
                return 0.0f;
            }
            return target.getFloatValue();
        }
    }
    
    @Override
    public XmlFloat xgetSpt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTShapeImpl.SPT$136);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.SPT$136) != null;
        }
    }
    
    @Override
    public void setSpt(final float spt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.SPT$136);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.SPT$136);
            }
            target.setFloatValue(spt);
        }
    }
    
    @Override
    public void xsetSpt(final XmlFloat spt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTShapeImpl.SPT$136);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_attribute_user(CTShapeImpl.SPT$136);
            }
            target.set(spt);
        }
    }
    
    @Override
    public void unsetSpt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.SPT$136);
        }
    }
    
    @Override
    public STConnectorType.Enum getConnectortype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CONNECTORTYPE$138);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTShapeImpl.CONNECTORTYPE$138);
            }
            if (target == null) {
                return null;
            }
            return (STConnectorType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STConnectorType xgetConnectortype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConnectorType target = null;
            target = (STConnectorType)this.get_store().find_attribute_user(CTShapeImpl.CONNECTORTYPE$138);
            if (target == null) {
                target = (STConnectorType)this.get_default_attribute_value(CTShapeImpl.CONNECTORTYPE$138);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetConnectortype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.CONNECTORTYPE$138) != null;
        }
    }
    
    @Override
    public void setConnectortype(final STConnectorType.Enum connectortype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CONNECTORTYPE$138);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.CONNECTORTYPE$138);
            }
            target.setEnumValue((StringEnumAbstractBase)connectortype);
        }
    }
    
    @Override
    public void xsetConnectortype(final STConnectorType connectortype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConnectorType target = null;
            target = (STConnectorType)this.get_store().find_attribute_user(CTShapeImpl.CONNECTORTYPE$138);
            if (target == null) {
                target = (STConnectorType)this.get_store().add_attribute_user(CTShapeImpl.CONNECTORTYPE$138);
            }
            target.set((XmlObject)connectortype);
        }
    }
    
    @Override
    public void unsetConnectortype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.CONNECTORTYPE$138);
        }
    }
    
    @Override
    public STBWMode.Enum getBwmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BWMODE$140);
            if (target == null) {
                return null;
            }
            return (STBWMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBWMode xgetBwmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTShapeImpl.BWMODE$140);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BWMODE$140) != null;
        }
    }
    
    @Override
    public void setBwmode(final STBWMode.Enum bwmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BWMODE$140);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BWMODE$140);
            }
            target.setEnumValue((StringEnumAbstractBase)bwmode);
        }
    }
    
    @Override
    public void xsetBwmode(final STBWMode bwmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTShapeImpl.BWMODE$140);
            if (target == null) {
                target = (STBWMode)this.get_store().add_attribute_user(CTShapeImpl.BWMODE$140);
            }
            target.set((XmlObject)bwmode);
        }
    }
    
    @Override
    public void unsetBwmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BWMODE$140);
        }
    }
    
    @Override
    public STBWMode.Enum getBwpure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BWPURE$142);
            if (target == null) {
                return null;
            }
            return (STBWMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBWMode xgetBwpure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTShapeImpl.BWPURE$142);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwpure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BWPURE$142) != null;
        }
    }
    
    @Override
    public void setBwpure(final STBWMode.Enum bwpure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BWPURE$142);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BWPURE$142);
            }
            target.setEnumValue((StringEnumAbstractBase)bwpure);
        }
    }
    
    @Override
    public void xsetBwpure(final STBWMode bwpure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTShapeImpl.BWPURE$142);
            if (target == null) {
                target = (STBWMode)this.get_store().add_attribute_user(CTShapeImpl.BWPURE$142);
            }
            target.set((XmlObject)bwpure);
        }
    }
    
    @Override
    public void unsetBwpure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BWPURE$142);
        }
    }
    
    @Override
    public STBWMode.Enum getBwnormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BWNORMAL$144);
            if (target == null) {
                return null;
            }
            return (STBWMode.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STBWMode xgetBwnormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTShapeImpl.BWNORMAL$144);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwnormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.BWNORMAL$144) != null;
        }
    }
    
    @Override
    public void setBwnormal(final STBWMode.Enum bwnormal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.BWNORMAL$144);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.BWNORMAL$144);
            }
            target.setEnumValue((StringEnumAbstractBase)bwnormal);
        }
    }
    
    @Override
    public void xsetBwnormal(final STBWMode bwnormal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTShapeImpl.BWNORMAL$144);
            if (target == null) {
                target = (STBWMode)this.get_store().add_attribute_user(CTShapeImpl.BWNORMAL$144);
            }
            target.set((XmlObject)bwnormal);
        }
    }
    
    @Override
    public void unsetBwnormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.BWNORMAL$144);
        }
    }
    
    @Override
    public STTrueFalse.Enum getForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FORCEDASH$146);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.FORCEDASH$146);
            return target;
        }
    }
    
    @Override
    public boolean isSetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.FORCEDASH$146) != null;
        }
    }
    
    @Override
    public void setForcedash(final STTrueFalse.Enum forcedash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.FORCEDASH$146);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.FORCEDASH$146);
            }
            target.setEnumValue(forcedash);
        }
    }
    
    @Override
    public void xsetForcedash(final STTrueFalse forcedash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.FORCEDASH$146);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.FORCEDASH$146);
            }
            target.set(forcedash);
        }
    }
    
    @Override
    public void unsetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.FORCEDASH$146);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOleicon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.OLEICON$148);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetOleicon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.OLEICON$148);
            return target;
        }
    }
    
    @Override
    public boolean isSetOleicon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.OLEICON$148) != null;
        }
    }
    
    @Override
    public void setOleicon(final STTrueFalse.Enum oleicon) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.OLEICON$148);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.OLEICON$148);
            }
            target.setEnumValue(oleicon);
        }
    }
    
    @Override
    public void xsetOleicon(final STTrueFalse oleicon) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.OLEICON$148);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.OLEICON$148);
            }
            target.set(oleicon);
        }
    }
    
    @Override
    public void unsetOleicon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.OLEICON$148);
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum getOle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.OLE$150);
            if (target == null) {
                return null;
            }
            return (STTrueFalseBlank.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalseBlank xgetOle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_attribute_user(CTShapeImpl.OLE$150);
            return target;
        }
    }
    
    @Override
    public boolean isSetOle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.OLE$150) != null;
        }
    }
    
    @Override
    public void setOle(final STTrueFalseBlank.Enum ole) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.OLE$150);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.OLE$150);
            }
            target.setEnumValue(ole);
        }
    }
    
    @Override
    public void xsetOle(final STTrueFalseBlank ole) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_attribute_user(CTShapeImpl.OLE$150);
            if (target == null) {
                target = (STTrueFalseBlank)this.get_store().add_attribute_user(CTShapeImpl.OLE$150);
            }
            target.set(ole);
        }
    }
    
    @Override
    public void unsetOle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.OLE$150);
        }
    }
    
    @Override
    public STTrueFalse.Enum getPreferrelative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.PREFERRELATIVE$152);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetPreferrelative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.PREFERRELATIVE$152);
            return target;
        }
    }
    
    @Override
    public boolean isSetPreferrelative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.PREFERRELATIVE$152) != null;
        }
    }
    
    @Override
    public void setPreferrelative(final STTrueFalse.Enum preferrelative) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.PREFERRELATIVE$152);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.PREFERRELATIVE$152);
            }
            target.setEnumValue(preferrelative);
        }
    }
    
    @Override
    public void xsetPreferrelative(final STTrueFalse preferrelative) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.PREFERRELATIVE$152);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.PREFERRELATIVE$152);
            }
            target.set(preferrelative);
        }
    }
    
    @Override
    public void unsetPreferrelative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.PREFERRELATIVE$152);
        }
    }
    
    @Override
    public STTrueFalse.Enum getCliptowrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CLIPTOWRAP$154);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetCliptowrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.CLIPTOWRAP$154);
            return target;
        }
    }
    
    @Override
    public boolean isSetCliptowrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.CLIPTOWRAP$154) != null;
        }
    }
    
    @Override
    public void setCliptowrap(final STTrueFalse.Enum cliptowrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CLIPTOWRAP$154);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.CLIPTOWRAP$154);
            }
            target.setEnumValue(cliptowrap);
        }
    }
    
    @Override
    public void xsetCliptowrap(final STTrueFalse cliptowrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.CLIPTOWRAP$154);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.CLIPTOWRAP$154);
            }
            target.set(cliptowrap);
        }
    }
    
    @Override
    public void unsetCliptowrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.CLIPTOWRAP$154);
        }
    }
    
    @Override
    public STTrueFalse.Enum getClip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CLIP$156);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetClip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.CLIP$156);
            return target;
        }
    }
    
    @Override
    public boolean isSetClip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.CLIP$156) != null;
        }
    }
    
    @Override
    public void setClip(final STTrueFalse.Enum clip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.CLIP$156);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.CLIP$156);
            }
            target.setEnumValue(clip);
        }
    }
    
    @Override
    public void xsetClip(final STTrueFalse clip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTShapeImpl.CLIP$156);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTShapeImpl.CLIP$156);
            }
            target.set(clip);
        }
    }
    
    @Override
    public void unsetClip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.CLIP$156);
        }
    }
    
    @Override
    public String getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TYPE$158);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TYPE$158);
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.TYPE$158) != null;
        }
    }
    
    @Override
    public void setType(final String type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.TYPE$158);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.TYPE$158);
            }
            target.setStringValue(type);
        }
    }
    
    @Override
    public void xsetType(final XmlString type) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.TYPE$158);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.TYPE$158);
            }
            target.set(type);
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.TYPE$158);
        }
    }
    
    @Override
    public String getAdj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ADJ$160);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetAdj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.ADJ$160);
            return target;
        }
    }
    
    @Override
    public boolean isSetAdj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.ADJ$160) != null;
        }
    }
    
    @Override
    public void setAdj(final String adj) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.ADJ$160);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.ADJ$160);
            }
            target.setStringValue(adj);
        }
    }
    
    @Override
    public void xsetAdj(final XmlString adj) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.ADJ$160);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.ADJ$160);
            }
            target.set(adj);
        }
    }
    
    @Override
    public void unsetAdj() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.ADJ$160);
        }
    }
    
    @Override
    public String getPath2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.PATH2$162);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetPath2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.PATH2$162);
            return target;
        }
    }
    
    @Override
    public boolean isSetPath2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.PATH2$162) != null;
        }
    }
    
    @Override
    public void setPath2(final String path2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.PATH2$162);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.PATH2$162);
            }
            target.setStringValue(path2);
        }
    }
    
    @Override
    public void xsetPath2(final XmlString path2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.PATH2$162);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.PATH2$162);
            }
            target.set(path2);
        }
    }
    
    @Override
    public void unsetPath2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.PATH2$162);
        }
    }
    
    @Override
    public byte[] getGfxdata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.GFXDATA$164);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public XmlBase64Binary xgetGfxdata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTShapeImpl.GFXDATA$164);
            return target;
        }
    }
    
    @Override
    public boolean isSetGfxdata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.GFXDATA$164) != null;
        }
    }
    
    @Override
    public void setGfxdata(final byte[] gfxdata) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.GFXDATA$164);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.GFXDATA$164);
            }
            target.setByteArrayValue(gfxdata);
        }
    }
    
    @Override
    public void xsetGfxdata(final XmlBase64Binary gfxdata) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBase64Binary target = null;
            target = (XmlBase64Binary)this.get_store().find_attribute_user(CTShapeImpl.GFXDATA$164);
            if (target == null) {
                target = (XmlBase64Binary)this.get_store().add_attribute_user(CTShapeImpl.GFXDATA$164);
            }
            target.set(gfxdata);
        }
    }
    
    @Override
    public void unsetGfxdata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.GFXDATA$164);
        }
    }
    
    @Override
    public String getEquationxml2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.EQUATIONXML2$166);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetEquationxml2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.EQUATIONXML2$166);
            return target;
        }
    }
    
    @Override
    public boolean isSetEquationxml2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTShapeImpl.EQUATIONXML2$166) != null;
        }
    }
    
    @Override
    public void setEquationxml2(final String equationxml2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTShapeImpl.EQUATIONXML2$166);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTShapeImpl.EQUATIONXML2$166);
            }
            target.setStringValue(equationxml2);
        }
    }
    
    @Override
    public void xsetEquationxml2(final XmlString equationxml2) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTShapeImpl.EQUATIONXML2$166);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTShapeImpl.EQUATIONXML2$166);
            }
            target.set(equationxml2);
        }
    }
    
    @Override
    public void unsetEquationxml2() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTShapeImpl.EQUATIONXML2$166);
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
        INK$46 = new QName("urn:schemas-microsoft-com:office:office", "ink");
        ISCOMMENT$48 = new QName("urn:schemas-microsoft-com:office:powerpoint", "iscomment");
        EQUATIONXML$50 = new QName("urn:schemas-microsoft-com:office:office", "equationxml");
        ID$52 = new QName("", "id");
        STYLE$54 = new QName("", "style");
        HREF$56 = new QName("", "href");
        TARGET$58 = new QName("", "target");
        CLASS1$60 = new QName("", "class");
        TITLE$62 = new QName("", "title");
        ALT$64 = new QName("", "alt");
        COORDSIZE$66 = new QName("", "coordsize");
        COORDORIGIN$68 = new QName("", "coordorigin");
        WRAPCOORDS$70 = new QName("", "wrapcoords");
        PRINT$72 = new QName("", "print");
        SPID$74 = new QName("urn:schemas-microsoft-com:office:office", "spid");
        ONED$76 = new QName("urn:schemas-microsoft-com:office:office", "oned");
        REGROUPID$78 = new QName("urn:schemas-microsoft-com:office:office", "regroupid");
        DOUBLECLICKNOTIFY$80 = new QName("urn:schemas-microsoft-com:office:office", "doubleclicknotify");
        BUTTON$82 = new QName("urn:schemas-microsoft-com:office:office", "button");
        USERHIDDEN$84 = new QName("urn:schemas-microsoft-com:office:office", "userhidden");
        BULLET$86 = new QName("urn:schemas-microsoft-com:office:office", "bullet");
        HR$88 = new QName("urn:schemas-microsoft-com:office:office", "hr");
        HRSTD$90 = new QName("urn:schemas-microsoft-com:office:office", "hrstd");
        HRNOSHADE$92 = new QName("urn:schemas-microsoft-com:office:office", "hrnoshade");
        HRPCT$94 = new QName("urn:schemas-microsoft-com:office:office", "hrpct");
        HRALIGN$96 = new QName("urn:schemas-microsoft-com:office:office", "hralign");
        ALLOWINCELL$98 = new QName("urn:schemas-microsoft-com:office:office", "allowincell");
        ALLOWOVERLAP$100 = new QName("urn:schemas-microsoft-com:office:office", "allowoverlap");
        USERDRAWN$102 = new QName("urn:schemas-microsoft-com:office:office", "userdrawn");
        BORDERTOPCOLOR$104 = new QName("urn:schemas-microsoft-com:office:office", "bordertopcolor");
        BORDERLEFTCOLOR$106 = new QName("urn:schemas-microsoft-com:office:office", "borderleftcolor");
        BORDERBOTTOMCOLOR$108 = new QName("urn:schemas-microsoft-com:office:office", "borderbottomcolor");
        BORDERRIGHTCOLOR$110 = new QName("urn:schemas-microsoft-com:office:office", "borderrightcolor");
        DGMLAYOUT$112 = new QName("urn:schemas-microsoft-com:office:office", "dgmlayout");
        DGMNODEKIND$114 = new QName("urn:schemas-microsoft-com:office:office", "dgmnodekind");
        DGMLAYOUTMRU$116 = new QName("urn:schemas-microsoft-com:office:office", "dgmlayoutmru");
        INSETMODE$118 = new QName("urn:schemas-microsoft-com:office:office", "insetmode");
        CHROMAKEY$120 = new QName("", "chromakey");
        FILLED$122 = new QName("", "filled");
        FILLCOLOR$124 = new QName("", "fillcolor");
        OPACITY$126 = new QName("", "opacity");
        STROKED$128 = new QName("", "stroked");
        STROKECOLOR$130 = new QName("", "strokecolor");
        STROKEWEIGHT$132 = new QName("", "strokeweight");
        INSETPEN$134 = new QName("", "insetpen");
        SPT$136 = new QName("urn:schemas-microsoft-com:office:office", "spt");
        CONNECTORTYPE$138 = new QName("urn:schemas-microsoft-com:office:office", "connectortype");
        BWMODE$140 = new QName("urn:schemas-microsoft-com:office:office", "bwmode");
        BWPURE$142 = new QName("urn:schemas-microsoft-com:office:office", "bwpure");
        BWNORMAL$144 = new QName("urn:schemas-microsoft-com:office:office", "bwnormal");
        FORCEDASH$146 = new QName("urn:schemas-microsoft-com:office:office", "forcedash");
        OLEICON$148 = new QName("urn:schemas-microsoft-com:office:office", "oleicon");
        OLE$150 = new QName("urn:schemas-microsoft-com:office:office", "ole");
        PREFERRELATIVE$152 = new QName("urn:schemas-microsoft-com:office:office", "preferrelative");
        CLIPTOWRAP$154 = new QName("urn:schemas-microsoft-com:office:office", "cliptowrap");
        CLIP$156 = new QName("urn:schemas-microsoft-com:office:office", "clip");
        TYPE$158 = new QName("", "type");
        ADJ$160 = new QName("", "adj");
        PATH2$162 = new QName("", "path");
        GFXDATA$164 = new QName("urn:schemas-microsoft-com:office:office", "gfxdata");
        EQUATIONXML2$166 = new QName("", "equationxml");
    }
}
