// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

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
import com.microsoft.schemas.vml.CTRoundRect;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRoundRectImpl extends XmlComplexContentImpl implements CTRoundRect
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
    private static final QName ID$46;
    private static final QName STYLE$48;
    private static final QName HREF$50;
    private static final QName TARGET$52;
    private static final QName CLASS1$54;
    private static final QName TITLE$56;
    private static final QName ALT$58;
    private static final QName COORDSIZE$60;
    private static final QName COORDORIGIN$62;
    private static final QName WRAPCOORDS$64;
    private static final QName PRINT$66;
    private static final QName SPID$68;
    private static final QName ONED$70;
    private static final QName REGROUPID$72;
    private static final QName DOUBLECLICKNOTIFY$74;
    private static final QName BUTTON$76;
    private static final QName USERHIDDEN$78;
    private static final QName BULLET$80;
    private static final QName HR$82;
    private static final QName HRSTD$84;
    private static final QName HRNOSHADE$86;
    private static final QName HRPCT$88;
    private static final QName HRALIGN$90;
    private static final QName ALLOWINCELL$92;
    private static final QName ALLOWOVERLAP$94;
    private static final QName USERDRAWN$96;
    private static final QName BORDERTOPCOLOR$98;
    private static final QName BORDERLEFTCOLOR$100;
    private static final QName BORDERBOTTOMCOLOR$102;
    private static final QName BORDERRIGHTCOLOR$104;
    private static final QName DGMLAYOUT$106;
    private static final QName DGMNODEKIND$108;
    private static final QName DGMLAYOUTMRU$110;
    private static final QName INSETMODE$112;
    private static final QName CHROMAKEY$114;
    private static final QName FILLED$116;
    private static final QName FILLCOLOR$118;
    private static final QName OPACITY$120;
    private static final QName STROKED$122;
    private static final QName STROKECOLOR$124;
    private static final QName STROKEWEIGHT$126;
    private static final QName INSETPEN$128;
    private static final QName SPT$130;
    private static final QName CONNECTORTYPE$132;
    private static final QName BWMODE$134;
    private static final QName BWPURE$136;
    private static final QName BWNORMAL$138;
    private static final QName FORCEDASH$140;
    private static final QName OLEICON$142;
    private static final QName OLE$144;
    private static final QName PREFERRELATIVE$146;
    private static final QName CLIPTOWRAP$148;
    private static final QName CLIP$150;
    private static final QName ARCSIZE$152;
    
    public CTRoundRectImpl(final SchemaType sType) {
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
                    return CTRoundRectImpl.this.getPathArray(i);
                }
                
                @Override
                public CTPath set(final int i, final CTPath o) {
                    final CTPath old = CTRoundRectImpl.this.getPathArray(i);
                    CTRoundRectImpl.this.setPathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPath o) {
                    CTRoundRectImpl.this.insertNewPath(i).set(o);
                }
                
                @Override
                public CTPath remove(final int i) {
                    final CTPath old = CTRoundRectImpl.this.getPathArray(i);
                    CTRoundRectImpl.this.removePath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfPathArray();
                }
            }
            return new PathList();
        }
    }
    
    @Override
    public CTPath[] getPathArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.PATH$0, new CTPath[0]);
    }
    
    @Override
    public CTPath getPathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().find_element_user(CTRoundRectImpl.PATH$0, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.PATH$0);
        }
    }
    
    @Override
    public void setPathArray(final CTPath[] pathArray) {
        this.check_orphaned();
        this.arraySetterHelper(pathArray, CTRoundRectImpl.PATH$0);
    }
    
    @Override
    public void setPathArray(final int i, final CTPath path) {
        this.generatedSetterHelperImpl(path, CTRoundRectImpl.PATH$0, i, (short)2);
    }
    
    @Override
    public CTPath insertNewPath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().insert_element_user(CTRoundRectImpl.PATH$0, i);
            return target;
        }
    }
    
    @Override
    public CTPath addNewPath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPath target = null;
            target = (CTPath)this.get_store().add_element_user(CTRoundRectImpl.PATH$0);
            return target;
        }
    }
    
    @Override
    public void removePath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.PATH$0, i);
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
                    return CTRoundRectImpl.this.getFormulasArray(i);
                }
                
                @Override
                public CTFormulas set(final int i, final CTFormulas o) {
                    final CTFormulas old = CTRoundRectImpl.this.getFormulasArray(i);
                    CTRoundRectImpl.this.setFormulasArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFormulas o) {
                    CTRoundRectImpl.this.insertNewFormulas(i).set(o);
                }
                
                @Override
                public CTFormulas remove(final int i) {
                    final CTFormulas old = CTRoundRectImpl.this.getFormulasArray(i);
                    CTRoundRectImpl.this.removeFormulas(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfFormulasArray();
                }
            }
            return new FormulasList();
        }
    }
    
    @Override
    public CTFormulas[] getFormulasArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.FORMULAS$2, new CTFormulas[0]);
    }
    
    @Override
    public CTFormulas getFormulasArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().find_element_user(CTRoundRectImpl.FORMULAS$2, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.FORMULAS$2);
        }
    }
    
    @Override
    public void setFormulasArray(final CTFormulas[] formulasArray) {
        this.check_orphaned();
        this.arraySetterHelper(formulasArray, CTRoundRectImpl.FORMULAS$2);
    }
    
    @Override
    public void setFormulasArray(final int i, final CTFormulas formulas) {
        this.generatedSetterHelperImpl(formulas, CTRoundRectImpl.FORMULAS$2, i, (short)2);
    }
    
    @Override
    public CTFormulas insertNewFormulas(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().insert_element_user(CTRoundRectImpl.FORMULAS$2, i);
            return target;
        }
    }
    
    @Override
    public CTFormulas addNewFormulas() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFormulas target = null;
            target = (CTFormulas)this.get_store().add_element_user(CTRoundRectImpl.FORMULAS$2);
            return target;
        }
    }
    
    @Override
    public void removeFormulas(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.FORMULAS$2, i);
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
                    return CTRoundRectImpl.this.getHandlesArray(i);
                }
                
                @Override
                public CTHandles set(final int i, final CTHandles o) {
                    final CTHandles old = CTRoundRectImpl.this.getHandlesArray(i);
                    CTRoundRectImpl.this.setHandlesArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHandles o) {
                    CTRoundRectImpl.this.insertNewHandles(i).set(o);
                }
                
                @Override
                public CTHandles remove(final int i) {
                    final CTHandles old = CTRoundRectImpl.this.getHandlesArray(i);
                    CTRoundRectImpl.this.removeHandles(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfHandlesArray();
                }
            }
            return new HandlesList();
        }
    }
    
    @Override
    public CTHandles[] getHandlesArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.HANDLES$4, new CTHandles[0]);
    }
    
    @Override
    public CTHandles getHandlesArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().find_element_user(CTRoundRectImpl.HANDLES$4, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.HANDLES$4);
        }
    }
    
    @Override
    public void setHandlesArray(final CTHandles[] handlesArray) {
        this.check_orphaned();
        this.arraySetterHelper(handlesArray, CTRoundRectImpl.HANDLES$4);
    }
    
    @Override
    public void setHandlesArray(final int i, final CTHandles handles) {
        this.generatedSetterHelperImpl(handles, CTRoundRectImpl.HANDLES$4, i, (short)2);
    }
    
    @Override
    public CTHandles insertNewHandles(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().insert_element_user(CTRoundRectImpl.HANDLES$4, i);
            return target;
        }
    }
    
    @Override
    public CTHandles addNewHandles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHandles target = null;
            target = (CTHandles)this.get_store().add_element_user(CTRoundRectImpl.HANDLES$4);
            return target;
        }
    }
    
    @Override
    public void removeHandles(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.HANDLES$4, i);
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
                    return CTRoundRectImpl.this.getFillArray(i);
                }
                
                @Override
                public CTFill set(final int i, final CTFill o) {
                    final CTFill old = CTRoundRectImpl.this.getFillArray(i);
                    CTRoundRectImpl.this.setFillArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFill o) {
                    CTRoundRectImpl.this.insertNewFill(i).set(o);
                }
                
                @Override
                public CTFill remove(final int i) {
                    final CTFill old = CTRoundRectImpl.this.getFillArray(i);
                    CTRoundRectImpl.this.removeFill(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfFillArray();
                }
            }
            return new FillList();
        }
    }
    
    @Override
    public CTFill[] getFillArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.FILL$6, new CTFill[0]);
    }
    
    @Override
    public CTFill getFillArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().find_element_user(CTRoundRectImpl.FILL$6, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.FILL$6);
        }
    }
    
    @Override
    public void setFillArray(final CTFill[] fillArray) {
        this.check_orphaned();
        this.arraySetterHelper(fillArray, CTRoundRectImpl.FILL$6);
    }
    
    @Override
    public void setFillArray(final int i, final CTFill fill) {
        this.generatedSetterHelperImpl(fill, CTRoundRectImpl.FILL$6, i, (short)2);
    }
    
    @Override
    public CTFill insertNewFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().insert_element_user(CTRoundRectImpl.FILL$6, i);
            return target;
        }
    }
    
    @Override
    public CTFill addNewFill() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFill target = null;
            target = (CTFill)this.get_store().add_element_user(CTRoundRectImpl.FILL$6);
            return target;
        }
    }
    
    @Override
    public void removeFill(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.FILL$6, i);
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
                    return CTRoundRectImpl.this.getStrokeArray(i);
                }
                
                @Override
                public CTStroke set(final int i, final CTStroke o) {
                    final CTStroke old = CTRoundRectImpl.this.getStrokeArray(i);
                    CTRoundRectImpl.this.setStrokeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTStroke o) {
                    CTRoundRectImpl.this.insertNewStroke(i).set(o);
                }
                
                @Override
                public CTStroke remove(final int i) {
                    final CTStroke old = CTRoundRectImpl.this.getStrokeArray(i);
                    CTRoundRectImpl.this.removeStroke(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfStrokeArray();
                }
            }
            return new StrokeList();
        }
    }
    
    @Override
    public CTStroke[] getStrokeArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.STROKE$8, new CTStroke[0]);
    }
    
    @Override
    public CTStroke getStrokeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().find_element_user(CTRoundRectImpl.STROKE$8, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.STROKE$8);
        }
    }
    
    @Override
    public void setStrokeArray(final CTStroke[] strokeArray) {
        this.check_orphaned();
        this.arraySetterHelper(strokeArray, CTRoundRectImpl.STROKE$8);
    }
    
    @Override
    public void setStrokeArray(final int i, final CTStroke stroke) {
        this.generatedSetterHelperImpl(stroke, CTRoundRectImpl.STROKE$8, i, (short)2);
    }
    
    @Override
    public CTStroke insertNewStroke(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().insert_element_user(CTRoundRectImpl.STROKE$8, i);
            return target;
        }
    }
    
    @Override
    public CTStroke addNewStroke() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTStroke target = null;
            target = (CTStroke)this.get_store().add_element_user(CTRoundRectImpl.STROKE$8);
            return target;
        }
    }
    
    @Override
    public void removeStroke(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.STROKE$8, i);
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
                    return CTRoundRectImpl.this.getShadowArray(i);
                }
                
                @Override
                public CTShadow set(final int i, final CTShadow o) {
                    final CTShadow old = CTRoundRectImpl.this.getShadowArray(i);
                    CTRoundRectImpl.this.setShadowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShadow o) {
                    CTRoundRectImpl.this.insertNewShadow(i).set(o);
                }
                
                @Override
                public CTShadow remove(final int i) {
                    final CTShadow old = CTRoundRectImpl.this.getShadowArray(i);
                    CTRoundRectImpl.this.removeShadow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfShadowArray();
                }
            }
            return new ShadowList();
        }
    }
    
    @Override
    public CTShadow[] getShadowArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.SHADOW$10, new CTShadow[0]);
    }
    
    @Override
    public CTShadow getShadowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().find_element_user(CTRoundRectImpl.SHADOW$10, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.SHADOW$10);
        }
    }
    
    @Override
    public void setShadowArray(final CTShadow[] shadowArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadowArray, CTRoundRectImpl.SHADOW$10);
    }
    
    @Override
    public void setShadowArray(final int i, final CTShadow shadow) {
        this.generatedSetterHelperImpl(shadow, CTRoundRectImpl.SHADOW$10, i, (short)2);
    }
    
    @Override
    public CTShadow insertNewShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().insert_element_user(CTRoundRectImpl.SHADOW$10, i);
            return target;
        }
    }
    
    @Override
    public CTShadow addNewShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShadow target = null;
            target = (CTShadow)this.get_store().add_element_user(CTRoundRectImpl.SHADOW$10);
            return target;
        }
    }
    
    @Override
    public void removeShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.SHADOW$10, i);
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
                    return CTRoundRectImpl.this.getTextboxArray(i);
                }
                
                @Override
                public CTTextbox set(final int i, final CTTextbox o) {
                    final CTTextbox old = CTRoundRectImpl.this.getTextboxArray(i);
                    CTRoundRectImpl.this.setTextboxArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextbox o) {
                    CTRoundRectImpl.this.insertNewTextbox(i).set(o);
                }
                
                @Override
                public CTTextbox remove(final int i) {
                    final CTTextbox old = CTRoundRectImpl.this.getTextboxArray(i);
                    CTRoundRectImpl.this.removeTextbox(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfTextboxArray();
                }
            }
            return new TextboxList();
        }
    }
    
    @Override
    public CTTextbox[] getTextboxArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.TEXTBOX$12, new CTTextbox[0]);
    }
    
    @Override
    public CTTextbox getTextboxArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().find_element_user(CTRoundRectImpl.TEXTBOX$12, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.TEXTBOX$12);
        }
    }
    
    @Override
    public void setTextboxArray(final CTTextbox[] textboxArray) {
        this.check_orphaned();
        this.arraySetterHelper(textboxArray, CTRoundRectImpl.TEXTBOX$12);
    }
    
    @Override
    public void setTextboxArray(final int i, final CTTextbox textbox) {
        this.generatedSetterHelperImpl(textbox, CTRoundRectImpl.TEXTBOX$12, i, (short)2);
    }
    
    @Override
    public CTTextbox insertNewTextbox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().insert_element_user(CTRoundRectImpl.TEXTBOX$12, i);
            return target;
        }
    }
    
    @Override
    public CTTextbox addNewTextbox() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextbox target = null;
            target = (CTTextbox)this.get_store().add_element_user(CTRoundRectImpl.TEXTBOX$12);
            return target;
        }
    }
    
    @Override
    public void removeTextbox(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.TEXTBOX$12, i);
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
                    return CTRoundRectImpl.this.getTextpathArray(i);
                }
                
                @Override
                public CTTextPath set(final int i, final CTTextPath o) {
                    final CTTextPath old = CTRoundRectImpl.this.getTextpathArray(i);
                    CTRoundRectImpl.this.setTextpathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextPath o) {
                    CTRoundRectImpl.this.insertNewTextpath(i).set(o);
                }
                
                @Override
                public CTTextPath remove(final int i) {
                    final CTTextPath old = CTRoundRectImpl.this.getTextpathArray(i);
                    CTRoundRectImpl.this.removeTextpath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfTextpathArray();
                }
            }
            return new TextpathList();
        }
    }
    
    @Override
    public CTTextPath[] getTextpathArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.TEXTPATH$14, new CTTextPath[0]);
    }
    
    @Override
    public CTTextPath getTextpathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().find_element_user(CTRoundRectImpl.TEXTPATH$14, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.TEXTPATH$14);
        }
    }
    
    @Override
    public void setTextpathArray(final CTTextPath[] textpathArray) {
        this.check_orphaned();
        this.arraySetterHelper(textpathArray, CTRoundRectImpl.TEXTPATH$14);
    }
    
    @Override
    public void setTextpathArray(final int i, final CTTextPath textpath) {
        this.generatedSetterHelperImpl(textpath, CTRoundRectImpl.TEXTPATH$14, i, (short)2);
    }
    
    @Override
    public CTTextPath insertNewTextpath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().insert_element_user(CTRoundRectImpl.TEXTPATH$14, i);
            return target;
        }
    }
    
    @Override
    public CTTextPath addNewTextpath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextPath target = null;
            target = (CTTextPath)this.get_store().add_element_user(CTRoundRectImpl.TEXTPATH$14);
            return target;
        }
    }
    
    @Override
    public void removeTextpath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.TEXTPATH$14, i);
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
                    return CTRoundRectImpl.this.getImagedataArray(i);
                }
                
                @Override
                public CTImageData set(final int i, final CTImageData o) {
                    final CTImageData old = CTRoundRectImpl.this.getImagedataArray(i);
                    CTRoundRectImpl.this.setImagedataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTImageData o) {
                    CTRoundRectImpl.this.insertNewImagedata(i).set(o);
                }
                
                @Override
                public CTImageData remove(final int i) {
                    final CTImageData old = CTRoundRectImpl.this.getImagedataArray(i);
                    CTRoundRectImpl.this.removeImagedata(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfImagedataArray();
                }
            }
            return new ImagedataList();
        }
    }
    
    @Override
    public CTImageData[] getImagedataArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.IMAGEDATA$16, new CTImageData[0]);
    }
    
    @Override
    public CTImageData getImagedataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().find_element_user(CTRoundRectImpl.IMAGEDATA$16, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.IMAGEDATA$16);
        }
    }
    
    @Override
    public void setImagedataArray(final CTImageData[] imagedataArray) {
        this.check_orphaned();
        this.arraySetterHelper(imagedataArray, CTRoundRectImpl.IMAGEDATA$16);
    }
    
    @Override
    public void setImagedataArray(final int i, final CTImageData imagedata) {
        this.generatedSetterHelperImpl(imagedata, CTRoundRectImpl.IMAGEDATA$16, i, (short)2);
    }
    
    @Override
    public CTImageData insertNewImagedata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().insert_element_user(CTRoundRectImpl.IMAGEDATA$16, i);
            return target;
        }
    }
    
    @Override
    public CTImageData addNewImagedata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTImageData target = null;
            target = (CTImageData)this.get_store().add_element_user(CTRoundRectImpl.IMAGEDATA$16);
            return target;
        }
    }
    
    @Override
    public void removeImagedata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.IMAGEDATA$16, i);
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
                    return CTRoundRectImpl.this.getSkewArray(i);
                }
                
                @Override
                public CTSkew set(final int i, final CTSkew o) {
                    final CTSkew old = CTRoundRectImpl.this.getSkewArray(i);
                    CTRoundRectImpl.this.setSkewArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSkew o) {
                    CTRoundRectImpl.this.insertNewSkew(i).set((XmlObject)o);
                }
                
                @Override
                public CTSkew remove(final int i) {
                    final CTSkew old = CTRoundRectImpl.this.getSkewArray(i);
                    CTRoundRectImpl.this.removeSkew(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfSkewArray();
                }
            }
            return new SkewList();
        }
    }
    
    @Override
    public CTSkew[] getSkewArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.SKEW$18, new CTSkew[0]);
    }
    
    @Override
    public CTSkew getSkewArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().find_element_user(CTRoundRectImpl.SKEW$18, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.SKEW$18);
        }
    }
    
    @Override
    public void setSkewArray(final CTSkew[] skewArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])skewArray, CTRoundRectImpl.SKEW$18);
    }
    
    @Override
    public void setSkewArray(final int i, final CTSkew skew) {
        this.generatedSetterHelperImpl((XmlObject)skew, CTRoundRectImpl.SKEW$18, i, (short)2);
    }
    
    @Override
    public CTSkew insertNewSkew(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().insert_element_user(CTRoundRectImpl.SKEW$18, i);
            return target;
        }
    }
    
    @Override
    public CTSkew addNewSkew() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSkew target = null;
            target = (CTSkew)this.get_store().add_element_user(CTRoundRectImpl.SKEW$18);
            return target;
        }
    }
    
    @Override
    public void removeSkew(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.SKEW$18, i);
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
                    return CTRoundRectImpl.this.getExtrusionArray(i);
                }
                
                @Override
                public CTExtrusion set(final int i, final CTExtrusion o) {
                    final CTExtrusion old = CTRoundRectImpl.this.getExtrusionArray(i);
                    CTRoundRectImpl.this.setExtrusionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTExtrusion o) {
                    CTRoundRectImpl.this.insertNewExtrusion(i).set((XmlObject)o);
                }
                
                @Override
                public CTExtrusion remove(final int i) {
                    final CTExtrusion old = CTRoundRectImpl.this.getExtrusionArray(i);
                    CTRoundRectImpl.this.removeExtrusion(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfExtrusionArray();
                }
            }
            return new ExtrusionList();
        }
    }
    
    @Override
    public CTExtrusion[] getExtrusionArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.EXTRUSION$20, new CTExtrusion[0]);
    }
    
    @Override
    public CTExtrusion getExtrusionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().find_element_user(CTRoundRectImpl.EXTRUSION$20, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.EXTRUSION$20);
        }
    }
    
    @Override
    public void setExtrusionArray(final CTExtrusion[] extrusionArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])extrusionArray, CTRoundRectImpl.EXTRUSION$20);
    }
    
    @Override
    public void setExtrusionArray(final int i, final CTExtrusion extrusion) {
        this.generatedSetterHelperImpl((XmlObject)extrusion, CTRoundRectImpl.EXTRUSION$20, i, (short)2);
    }
    
    @Override
    public CTExtrusion insertNewExtrusion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().insert_element_user(CTRoundRectImpl.EXTRUSION$20, i);
            return target;
        }
    }
    
    @Override
    public CTExtrusion addNewExtrusion() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtrusion target = null;
            target = (CTExtrusion)this.get_store().add_element_user(CTRoundRectImpl.EXTRUSION$20);
            return target;
        }
    }
    
    @Override
    public void removeExtrusion(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.EXTRUSION$20, i);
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
                    return CTRoundRectImpl.this.getCalloutArray(i);
                }
                
                @Override
                public CTCallout set(final int i, final CTCallout o) {
                    final CTCallout old = CTRoundRectImpl.this.getCalloutArray(i);
                    CTRoundRectImpl.this.setCalloutArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTCallout o) {
                    CTRoundRectImpl.this.insertNewCallout(i).set((XmlObject)o);
                }
                
                @Override
                public CTCallout remove(final int i) {
                    final CTCallout old = CTRoundRectImpl.this.getCalloutArray(i);
                    CTRoundRectImpl.this.removeCallout(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfCalloutArray();
                }
            }
            return new CalloutList();
        }
    }
    
    @Override
    public CTCallout[] getCalloutArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.CALLOUT$22, new CTCallout[0]);
    }
    
    @Override
    public CTCallout getCalloutArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().find_element_user(CTRoundRectImpl.CALLOUT$22, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.CALLOUT$22);
        }
    }
    
    @Override
    public void setCalloutArray(final CTCallout[] calloutArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])calloutArray, CTRoundRectImpl.CALLOUT$22);
    }
    
    @Override
    public void setCalloutArray(final int i, final CTCallout callout) {
        this.generatedSetterHelperImpl((XmlObject)callout, CTRoundRectImpl.CALLOUT$22, i, (short)2);
    }
    
    @Override
    public CTCallout insertNewCallout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().insert_element_user(CTRoundRectImpl.CALLOUT$22, i);
            return target;
        }
    }
    
    @Override
    public CTCallout addNewCallout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCallout target = null;
            target = (CTCallout)this.get_store().add_element_user(CTRoundRectImpl.CALLOUT$22);
            return target;
        }
    }
    
    @Override
    public void removeCallout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.CALLOUT$22, i);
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
                    return CTRoundRectImpl.this.getLockArray(i);
                }
                
                @Override
                public CTLock set(final int i, final CTLock o) {
                    final CTLock old = CTRoundRectImpl.this.getLockArray(i);
                    CTRoundRectImpl.this.setLockArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLock o) {
                    CTRoundRectImpl.this.insertNewLock(i).set(o);
                }
                
                @Override
                public CTLock remove(final int i) {
                    final CTLock old = CTRoundRectImpl.this.getLockArray(i);
                    CTRoundRectImpl.this.removeLock(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfLockArray();
                }
            }
            return new LockList();
        }
    }
    
    @Override
    public CTLock[] getLockArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.LOCK$24, new CTLock[0]);
    }
    
    @Override
    public CTLock getLockArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().find_element_user(CTRoundRectImpl.LOCK$24, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.LOCK$24);
        }
    }
    
    @Override
    public void setLockArray(final CTLock[] lockArray) {
        this.check_orphaned();
        this.arraySetterHelper(lockArray, CTRoundRectImpl.LOCK$24);
    }
    
    @Override
    public void setLockArray(final int i, final CTLock lock) {
        this.generatedSetterHelperImpl(lock, CTRoundRectImpl.LOCK$24, i, (short)2);
    }
    
    @Override
    public CTLock insertNewLock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().insert_element_user(CTRoundRectImpl.LOCK$24, i);
            return target;
        }
    }
    
    @Override
    public CTLock addNewLock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLock target = null;
            target = (CTLock)this.get_store().add_element_user(CTRoundRectImpl.LOCK$24);
            return target;
        }
    }
    
    @Override
    public void removeLock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.LOCK$24, i);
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
                    return CTRoundRectImpl.this.getClippathArray(i);
                }
                
                @Override
                public CTClipPath set(final int i, final CTClipPath o) {
                    final CTClipPath old = CTRoundRectImpl.this.getClippathArray(i);
                    CTRoundRectImpl.this.setClippathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTClipPath o) {
                    CTRoundRectImpl.this.insertNewClippath(i).set((XmlObject)o);
                }
                
                @Override
                public CTClipPath remove(final int i) {
                    final CTClipPath old = CTRoundRectImpl.this.getClippathArray(i);
                    CTRoundRectImpl.this.removeClippath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfClippathArray();
                }
            }
            return new ClippathList();
        }
    }
    
    @Override
    public CTClipPath[] getClippathArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.CLIPPATH$26, new CTClipPath[0]);
    }
    
    @Override
    public CTClipPath getClippathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().find_element_user(CTRoundRectImpl.CLIPPATH$26, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.CLIPPATH$26);
        }
    }
    
    @Override
    public void setClippathArray(final CTClipPath[] clippathArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])clippathArray, CTRoundRectImpl.CLIPPATH$26);
    }
    
    @Override
    public void setClippathArray(final int i, final CTClipPath clippath) {
        this.generatedSetterHelperImpl((XmlObject)clippath, CTRoundRectImpl.CLIPPATH$26, i, (short)2);
    }
    
    @Override
    public CTClipPath insertNewClippath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().insert_element_user(CTRoundRectImpl.CLIPPATH$26, i);
            return target;
        }
    }
    
    @Override
    public CTClipPath addNewClippath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClipPath target = null;
            target = (CTClipPath)this.get_store().add_element_user(CTRoundRectImpl.CLIPPATH$26);
            return target;
        }
    }
    
    @Override
    public void removeClippath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.CLIPPATH$26, i);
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
                    return CTRoundRectImpl.this.getSignaturelineArray(i);
                }
                
                @Override
                public CTSignatureLine set(final int i, final CTSignatureLine o) {
                    final CTSignatureLine old = CTRoundRectImpl.this.getSignaturelineArray(i);
                    CTRoundRectImpl.this.setSignaturelineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSignatureLine o) {
                    CTRoundRectImpl.this.insertNewSignatureline(i).set(o);
                }
                
                @Override
                public CTSignatureLine remove(final int i) {
                    final CTSignatureLine old = CTRoundRectImpl.this.getSignaturelineArray(i);
                    CTRoundRectImpl.this.removeSignatureline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfSignaturelineArray();
                }
            }
            return new SignaturelineList();
        }
    }
    
    @Override
    public CTSignatureLine[] getSignaturelineArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.SIGNATURELINE$28, new CTSignatureLine[0]);
    }
    
    @Override
    public CTSignatureLine getSignaturelineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().find_element_user(CTRoundRectImpl.SIGNATURELINE$28, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.SIGNATURELINE$28);
        }
    }
    
    @Override
    public void setSignaturelineArray(final CTSignatureLine[] signaturelineArray) {
        this.check_orphaned();
        this.arraySetterHelper(signaturelineArray, CTRoundRectImpl.SIGNATURELINE$28);
    }
    
    @Override
    public void setSignaturelineArray(final int i, final CTSignatureLine signatureline) {
        this.generatedSetterHelperImpl(signatureline, CTRoundRectImpl.SIGNATURELINE$28, i, (short)2);
    }
    
    @Override
    public CTSignatureLine insertNewSignatureline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().insert_element_user(CTRoundRectImpl.SIGNATURELINE$28, i);
            return target;
        }
    }
    
    @Override
    public CTSignatureLine addNewSignatureline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignatureLine target = null;
            target = (CTSignatureLine)this.get_store().add_element_user(CTRoundRectImpl.SIGNATURELINE$28);
            return target;
        }
    }
    
    @Override
    public void removeSignatureline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.SIGNATURELINE$28, i);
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
                    return CTRoundRectImpl.this.getWrapArray(i);
                }
                
                @Override
                public CTWrap set(final int i, final CTWrap o) {
                    final CTWrap old = CTRoundRectImpl.this.getWrapArray(i);
                    CTRoundRectImpl.this.setWrapArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTWrap o) {
                    CTRoundRectImpl.this.insertNewWrap(i).set((XmlObject)o);
                }
                
                @Override
                public CTWrap remove(final int i) {
                    final CTWrap old = CTRoundRectImpl.this.getWrapArray(i);
                    CTRoundRectImpl.this.removeWrap(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfWrapArray();
                }
            }
            return new WrapList();
        }
    }
    
    @Override
    public CTWrap[] getWrapArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.WRAP$30, new CTWrap[0]);
    }
    
    @Override
    public CTWrap getWrapArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().find_element_user(CTRoundRectImpl.WRAP$30, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.WRAP$30);
        }
    }
    
    @Override
    public void setWrapArray(final CTWrap[] wrapArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])wrapArray, CTRoundRectImpl.WRAP$30);
    }
    
    @Override
    public void setWrapArray(final int i, final CTWrap wrap) {
        this.generatedSetterHelperImpl((XmlObject)wrap, CTRoundRectImpl.WRAP$30, i, (short)2);
    }
    
    @Override
    public CTWrap insertNewWrap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().insert_element_user(CTRoundRectImpl.WRAP$30, i);
            return target;
        }
    }
    
    @Override
    public CTWrap addNewWrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTWrap target = null;
            target = (CTWrap)this.get_store().add_element_user(CTRoundRectImpl.WRAP$30);
            return target;
        }
    }
    
    @Override
    public void removeWrap(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.WRAP$30, i);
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
                    return CTRoundRectImpl.this.getAnchorlockArray(i);
                }
                
                @Override
                public CTAnchorLock set(final int i, final CTAnchorLock o) {
                    final CTAnchorLock old = CTRoundRectImpl.this.getAnchorlockArray(i);
                    CTRoundRectImpl.this.setAnchorlockArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAnchorLock o) {
                    CTRoundRectImpl.this.insertNewAnchorlock(i).set((XmlObject)o);
                }
                
                @Override
                public CTAnchorLock remove(final int i) {
                    final CTAnchorLock old = CTRoundRectImpl.this.getAnchorlockArray(i);
                    CTRoundRectImpl.this.removeAnchorlock(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfAnchorlockArray();
                }
            }
            return new AnchorlockList();
        }
    }
    
    @Override
    public CTAnchorLock[] getAnchorlockArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.ANCHORLOCK$32, new CTAnchorLock[0]);
    }
    
    @Override
    public CTAnchorLock getAnchorlockArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().find_element_user(CTRoundRectImpl.ANCHORLOCK$32, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.ANCHORLOCK$32);
        }
    }
    
    @Override
    public void setAnchorlockArray(final CTAnchorLock[] anchorlockArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])anchorlockArray, CTRoundRectImpl.ANCHORLOCK$32);
    }
    
    @Override
    public void setAnchorlockArray(final int i, final CTAnchorLock anchorlock) {
        this.generatedSetterHelperImpl((XmlObject)anchorlock, CTRoundRectImpl.ANCHORLOCK$32, i, (short)2);
    }
    
    @Override
    public CTAnchorLock insertNewAnchorlock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().insert_element_user(CTRoundRectImpl.ANCHORLOCK$32, i);
            return target;
        }
    }
    
    @Override
    public CTAnchorLock addNewAnchorlock() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchorLock target = null;
            target = (CTAnchorLock)this.get_store().add_element_user(CTRoundRectImpl.ANCHORLOCK$32);
            return target;
        }
    }
    
    @Override
    public void removeAnchorlock(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.ANCHORLOCK$32, i);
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
                    return CTRoundRectImpl.this.getBordertopArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTRoundRectImpl.this.getBordertopArray(i);
                    CTRoundRectImpl.this.setBordertopArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTRoundRectImpl.this.insertNewBordertop(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTRoundRectImpl.this.getBordertopArray(i);
                    CTRoundRectImpl.this.removeBordertop(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfBordertopArray();
                }
            }
            return new BordertopList();
        }
    }
    
    @Override
    public CTBorder[] getBordertopArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.BORDERTOP$34, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBordertopArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTRoundRectImpl.BORDERTOP$34, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.BORDERTOP$34);
        }
    }
    
    @Override
    public void setBordertopArray(final CTBorder[] bordertopArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])bordertopArray, CTRoundRectImpl.BORDERTOP$34);
    }
    
    @Override
    public void setBordertopArray(final int i, final CTBorder bordertop) {
        this.generatedSetterHelperImpl((XmlObject)bordertop, CTRoundRectImpl.BORDERTOP$34, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBordertop(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTRoundRectImpl.BORDERTOP$34, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBordertop() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTRoundRectImpl.BORDERTOP$34);
            return target;
        }
    }
    
    @Override
    public void removeBordertop(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.BORDERTOP$34, i);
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
                    return CTRoundRectImpl.this.getBorderbottomArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTRoundRectImpl.this.getBorderbottomArray(i);
                    CTRoundRectImpl.this.setBorderbottomArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTRoundRectImpl.this.insertNewBorderbottom(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTRoundRectImpl.this.getBorderbottomArray(i);
                    CTRoundRectImpl.this.removeBorderbottom(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfBorderbottomArray();
                }
            }
            return new BorderbottomList();
        }
    }
    
    @Override
    public CTBorder[] getBorderbottomArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.BORDERBOTTOM$36, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderbottomArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTRoundRectImpl.BORDERBOTTOM$36, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.BORDERBOTTOM$36);
        }
    }
    
    @Override
    public void setBorderbottomArray(final CTBorder[] borderbottomArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderbottomArray, CTRoundRectImpl.BORDERBOTTOM$36);
    }
    
    @Override
    public void setBorderbottomArray(final int i, final CTBorder borderbottom) {
        this.generatedSetterHelperImpl((XmlObject)borderbottom, CTRoundRectImpl.BORDERBOTTOM$36, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderbottom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTRoundRectImpl.BORDERBOTTOM$36, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderbottom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTRoundRectImpl.BORDERBOTTOM$36);
            return target;
        }
    }
    
    @Override
    public void removeBorderbottom(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.BORDERBOTTOM$36, i);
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
                    return CTRoundRectImpl.this.getBorderleftArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTRoundRectImpl.this.getBorderleftArray(i);
                    CTRoundRectImpl.this.setBorderleftArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTRoundRectImpl.this.insertNewBorderleft(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTRoundRectImpl.this.getBorderleftArray(i);
                    CTRoundRectImpl.this.removeBorderleft(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfBorderleftArray();
                }
            }
            return new BorderleftList();
        }
    }
    
    @Override
    public CTBorder[] getBorderleftArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.BORDERLEFT$38, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderleftArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTRoundRectImpl.BORDERLEFT$38, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.BORDERLEFT$38);
        }
    }
    
    @Override
    public void setBorderleftArray(final CTBorder[] borderleftArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderleftArray, CTRoundRectImpl.BORDERLEFT$38);
    }
    
    @Override
    public void setBorderleftArray(final int i, final CTBorder borderleft) {
        this.generatedSetterHelperImpl((XmlObject)borderleft, CTRoundRectImpl.BORDERLEFT$38, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderleft(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTRoundRectImpl.BORDERLEFT$38, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderleft() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTRoundRectImpl.BORDERLEFT$38);
            return target;
        }
    }
    
    @Override
    public void removeBorderleft(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.BORDERLEFT$38, i);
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
                    return CTRoundRectImpl.this.getBorderrightArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTRoundRectImpl.this.getBorderrightArray(i);
                    CTRoundRectImpl.this.setBorderrightArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTRoundRectImpl.this.insertNewBorderright(i).set((XmlObject)o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTRoundRectImpl.this.getBorderrightArray(i);
                    CTRoundRectImpl.this.removeBorderright(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfBorderrightArray();
                }
            }
            return new BorderrightList();
        }
    }
    
    @Override
    public CTBorder[] getBorderrightArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.BORDERRIGHT$40, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBorderrightArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTRoundRectImpl.BORDERRIGHT$40, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.BORDERRIGHT$40);
        }
    }
    
    @Override
    public void setBorderrightArray(final CTBorder[] borderrightArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])borderrightArray, CTRoundRectImpl.BORDERRIGHT$40);
    }
    
    @Override
    public void setBorderrightArray(final int i, final CTBorder borderright) {
        this.generatedSetterHelperImpl((XmlObject)borderright, CTRoundRectImpl.BORDERRIGHT$40, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBorderright(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTRoundRectImpl.BORDERRIGHT$40, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBorderright() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTRoundRectImpl.BORDERRIGHT$40);
            return target;
        }
    }
    
    @Override
    public void removeBorderright(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.BORDERRIGHT$40, i);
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
                    return CTRoundRectImpl.this.getClientDataArray(i);
                }
                
                @Override
                public CTClientData set(final int i, final CTClientData o) {
                    final CTClientData old = CTRoundRectImpl.this.getClientDataArray(i);
                    CTRoundRectImpl.this.setClientDataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTClientData o) {
                    CTRoundRectImpl.this.insertNewClientData(i).set(o);
                }
                
                @Override
                public CTClientData remove(final int i) {
                    final CTClientData old = CTRoundRectImpl.this.getClientDataArray(i);
                    CTRoundRectImpl.this.removeClientData(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfClientDataArray();
                }
            }
            return new ClientDataList();
        }
    }
    
    @Override
    public CTClientData[] getClientDataArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.CLIENTDATA$42, new CTClientData[0]);
    }
    
    @Override
    public CTClientData getClientDataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().find_element_user(CTRoundRectImpl.CLIENTDATA$42, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.CLIENTDATA$42);
        }
    }
    
    @Override
    public void setClientDataArray(final CTClientData[] clientDataArray) {
        this.check_orphaned();
        this.arraySetterHelper(clientDataArray, CTRoundRectImpl.CLIENTDATA$42);
    }
    
    @Override
    public void setClientDataArray(final int i, final CTClientData clientData) {
        this.generatedSetterHelperImpl(clientData, CTRoundRectImpl.CLIENTDATA$42, i, (short)2);
    }
    
    @Override
    public CTClientData insertNewClientData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().insert_element_user(CTRoundRectImpl.CLIENTDATA$42, i);
            return target;
        }
    }
    
    @Override
    public CTClientData addNewClientData() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTClientData target = null;
            target = (CTClientData)this.get_store().add_element_user(CTRoundRectImpl.CLIENTDATA$42);
            return target;
        }
    }
    
    @Override
    public void removeClientData(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.CLIENTDATA$42, i);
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
                    return CTRoundRectImpl.this.getTextdataArray(i);
                }
                
                @Override
                public CTRel set(final int i, final CTRel o) {
                    final CTRel old = CTRoundRectImpl.this.getTextdataArray(i);
                    CTRoundRectImpl.this.setTextdataArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRel o) {
                    CTRoundRectImpl.this.insertNewTextdata(i).set((XmlObject)o);
                }
                
                @Override
                public CTRel remove(final int i) {
                    final CTRel old = CTRoundRectImpl.this.getTextdataArray(i);
                    CTRoundRectImpl.this.removeTextdata(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRoundRectImpl.this.sizeOfTextdataArray();
                }
            }
            return new TextdataList();
        }
    }
    
    @Override
    public CTRel[] getTextdataArray() {
        return this.getXmlObjectArray(CTRoundRectImpl.TEXTDATA$44, new CTRel[0]);
    }
    
    @Override
    public CTRel getTextdataArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTRoundRectImpl.TEXTDATA$44, i);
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
            return this.get_store().count_elements(CTRoundRectImpl.TEXTDATA$44);
        }
    }
    
    @Override
    public void setTextdataArray(final CTRel[] textdataArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])textdataArray, CTRoundRectImpl.TEXTDATA$44);
    }
    
    @Override
    public void setTextdataArray(final int i, final CTRel textdata) {
        this.generatedSetterHelperImpl((XmlObject)textdata, CTRoundRectImpl.TEXTDATA$44, i, (short)2);
    }
    
    @Override
    public CTRel insertNewTextdata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().insert_element_user(CTRoundRectImpl.TEXTDATA$44, i);
            return target;
        }
    }
    
    @Override
    public CTRel addNewTextdata() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTRoundRectImpl.TEXTDATA$44);
            return target;
        }
    }
    
    @Override
    public void removeTextdata(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRoundRectImpl.TEXTDATA$44, i);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ID$46);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.ID$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.ID$46) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ID$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.ID$46);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.ID$46);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.ID$46);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.ID$46);
        }
    }
    
    @Override
    public String getStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STYLE$48);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.STYLE$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.STYLE$48) != null;
        }
    }
    
    @Override
    public void setStyle(final String style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STYLE$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.STYLE$48);
            }
            target.setStringValue(style);
        }
    }
    
    @Override
    public void xsetStyle(final XmlString style) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.STYLE$48);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.STYLE$48);
            }
            target.set(style);
        }
    }
    
    @Override
    public void unsetStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.STYLE$48);
        }
    }
    
    @Override
    public String getHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HREF$50);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.HREF$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.HREF$50) != null;
        }
    }
    
    @Override
    public void setHref(final String href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HREF$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.HREF$50);
            }
            target.setStringValue(href);
        }
    }
    
    @Override
    public void xsetHref(final XmlString href) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.HREF$50);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.HREF$50);
            }
            target.set(href);
        }
    }
    
    @Override
    public void unsetHref() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.HREF$50);
        }
    }
    
    @Override
    public String getTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.TARGET$52);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.TARGET$52);
            return target;
        }
    }
    
    @Override
    public boolean isSetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.TARGET$52) != null;
        }
    }
    
    @Override
    public void setTarget(final String targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.TARGET$52);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.TARGET$52);
            }
            target.setStringValue(targetValue);
        }
    }
    
    @Override
    public void xsetTarget(final XmlString targetValue) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.TARGET$52);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.TARGET$52);
            }
            target.set(targetValue);
        }
    }
    
    @Override
    public void unsetTarget() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.TARGET$52);
        }
    }
    
    @Override
    public String getClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CLASS1$54);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.CLASS1$54);
            return target;
        }
    }
    
    @Override
    public boolean isSetClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.CLASS1$54) != null;
        }
    }
    
    @Override
    public void setClass1(final String class1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CLASS1$54);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.CLASS1$54);
            }
            target.setStringValue(class1);
        }
    }
    
    @Override
    public void xsetClass1(final XmlString class1) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.CLASS1$54);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.CLASS1$54);
            }
            target.set(class1);
        }
    }
    
    @Override
    public void unsetClass1() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.CLASS1$54);
        }
    }
    
    @Override
    public String getTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.TITLE$56);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.TITLE$56);
            return target;
        }
    }
    
    @Override
    public boolean isSetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.TITLE$56) != null;
        }
    }
    
    @Override
    public void setTitle(final String title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.TITLE$56);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.TITLE$56);
            }
            target.setStringValue(title);
        }
    }
    
    @Override
    public void xsetTitle(final XmlString title) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.TITLE$56);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.TITLE$56);
            }
            target.set(title);
        }
    }
    
    @Override
    public void unsetTitle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.TITLE$56);
        }
    }
    
    @Override
    public String getAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ALT$58);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.ALT$58);
            return target;
        }
    }
    
    @Override
    public boolean isSetAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.ALT$58) != null;
        }
    }
    
    @Override
    public void setAlt(final String alt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ALT$58);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.ALT$58);
            }
            target.setStringValue(alt);
        }
    }
    
    @Override
    public void xsetAlt(final XmlString alt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.ALT$58);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.ALT$58);
            }
            target.set(alt);
        }
    }
    
    @Override
    public void unsetAlt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.ALT$58);
        }
    }
    
    @Override
    public String getCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.COORDSIZE$60);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.COORDSIZE$60);
            return target;
        }
    }
    
    @Override
    public boolean isSetCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.COORDSIZE$60) != null;
        }
    }
    
    @Override
    public void setCoordsize(final String coordsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.COORDSIZE$60);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.COORDSIZE$60);
            }
            target.setStringValue(coordsize);
        }
    }
    
    @Override
    public void xsetCoordsize(final XmlString coordsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.COORDSIZE$60);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.COORDSIZE$60);
            }
            target.set(coordsize);
        }
    }
    
    @Override
    public void unsetCoordsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.COORDSIZE$60);
        }
    }
    
    @Override
    public String getCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.COORDORIGIN$62);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.COORDORIGIN$62);
            return target;
        }
    }
    
    @Override
    public boolean isSetCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.COORDORIGIN$62) != null;
        }
    }
    
    @Override
    public void setCoordorigin(final String coordorigin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.COORDORIGIN$62);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.COORDORIGIN$62);
            }
            target.setStringValue(coordorigin);
        }
    }
    
    @Override
    public void xsetCoordorigin(final XmlString coordorigin) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.COORDORIGIN$62);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.COORDORIGIN$62);
            }
            target.set(coordorigin);
        }
    }
    
    @Override
    public void unsetCoordorigin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.COORDORIGIN$62);
        }
    }
    
    @Override
    public String getWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.WRAPCOORDS$64);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.WRAPCOORDS$64);
            return target;
        }
    }
    
    @Override
    public boolean isSetWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.WRAPCOORDS$64) != null;
        }
    }
    
    @Override
    public void setWrapcoords(final String wrapcoords) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.WRAPCOORDS$64);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.WRAPCOORDS$64);
            }
            target.setStringValue(wrapcoords);
        }
    }
    
    @Override
    public void xsetWrapcoords(final XmlString wrapcoords) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.WRAPCOORDS$64);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.WRAPCOORDS$64);
            }
            target.set(wrapcoords);
        }
    }
    
    @Override
    public void unsetWrapcoords() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.WRAPCOORDS$64);
        }
    }
    
    @Override
    public STTrueFalse.Enum getPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.PRINT$66);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.PRINT$66);
            return target;
        }
    }
    
    @Override
    public boolean isSetPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.PRINT$66) != null;
        }
    }
    
    @Override
    public void setPrint(final STTrueFalse.Enum print) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.PRINT$66);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.PRINT$66);
            }
            target.setEnumValue(print);
        }
    }
    
    @Override
    public void xsetPrint(final STTrueFalse print) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.PRINT$66);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.PRINT$66);
            }
            target.set(print);
        }
    }
    
    @Override
    public void unsetPrint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.PRINT$66);
        }
    }
    
    @Override
    public String getSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.SPID$68);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.SPID$68);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.SPID$68) != null;
        }
    }
    
    @Override
    public void setSpid(final String spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.SPID$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.SPID$68);
            }
            target.setStringValue(spid);
        }
    }
    
    @Override
    public void xsetSpid(final XmlString spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.SPID$68);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.SPID$68);
            }
            target.set(spid);
        }
    }
    
    @Override
    public void unsetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.SPID$68);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ONED$70);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.ONED$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.ONED$70) != null;
        }
    }
    
    @Override
    public void setOned(final STTrueFalse.Enum oned) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ONED$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.ONED$70);
            }
            target.setEnumValue(oned);
        }
    }
    
    @Override
    public void xsetOned(final STTrueFalse oned) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.ONED$70);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.ONED$70);
            }
            target.set(oned);
        }
    }
    
    @Override
    public void unsetOned() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.ONED$70);
        }
    }
    
    @Override
    public BigInteger getRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.REGROUPID$72);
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
            target = (XmlInteger)this.get_store().find_attribute_user(CTRoundRectImpl.REGROUPID$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.REGROUPID$72) != null;
        }
    }
    
    @Override
    public void setRegroupid(final BigInteger regroupid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.REGROUPID$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.REGROUPID$72);
            }
            target.setBigIntegerValue(regroupid);
        }
    }
    
    @Override
    public void xsetRegroupid(final XmlInteger regroupid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTRoundRectImpl.REGROUPID$72);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_attribute_user(CTRoundRectImpl.REGROUPID$72);
            }
            target.set(regroupid);
        }
    }
    
    @Override
    public void unsetRegroupid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.REGROUPID$72);
        }
    }
    
    @Override
    public STTrueFalse.Enum getDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DOUBLECLICKNOTIFY$74);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.DOUBLECLICKNOTIFY$74);
            return target;
        }
    }
    
    @Override
    public boolean isSetDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.DOUBLECLICKNOTIFY$74) != null;
        }
    }
    
    @Override
    public void setDoubleclicknotify(final STTrueFalse.Enum doubleclicknotify) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DOUBLECLICKNOTIFY$74);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.DOUBLECLICKNOTIFY$74);
            }
            target.setEnumValue(doubleclicknotify);
        }
    }
    
    @Override
    public void xsetDoubleclicknotify(final STTrueFalse doubleclicknotify) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.DOUBLECLICKNOTIFY$74);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.DOUBLECLICKNOTIFY$74);
            }
            target.set(doubleclicknotify);
        }
    }
    
    @Override
    public void unsetDoubleclicknotify() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.DOUBLECLICKNOTIFY$74);
        }
    }
    
    @Override
    public STTrueFalse.Enum getButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BUTTON$76);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.BUTTON$76);
            return target;
        }
    }
    
    @Override
    public boolean isSetButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BUTTON$76) != null;
        }
    }
    
    @Override
    public void setButton(final STTrueFalse.Enum button) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BUTTON$76);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BUTTON$76);
            }
            target.setEnumValue(button);
        }
    }
    
    @Override
    public void xsetButton(final STTrueFalse button) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.BUTTON$76);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.BUTTON$76);
            }
            target.set(button);
        }
    }
    
    @Override
    public void unsetButton() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BUTTON$76);
        }
    }
    
    @Override
    public STTrueFalse.Enum getUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.USERHIDDEN$78);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.USERHIDDEN$78);
            return target;
        }
    }
    
    @Override
    public boolean isSetUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.USERHIDDEN$78) != null;
        }
    }
    
    @Override
    public void setUserhidden(final STTrueFalse.Enum userhidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.USERHIDDEN$78);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.USERHIDDEN$78);
            }
            target.setEnumValue(userhidden);
        }
    }
    
    @Override
    public void xsetUserhidden(final STTrueFalse userhidden) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.USERHIDDEN$78);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.USERHIDDEN$78);
            }
            target.set(userhidden);
        }
    }
    
    @Override
    public void unsetUserhidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.USERHIDDEN$78);
        }
    }
    
    @Override
    public STTrueFalse.Enum getBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BULLET$80);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.BULLET$80);
            return target;
        }
    }
    
    @Override
    public boolean isSetBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BULLET$80) != null;
        }
    }
    
    @Override
    public void setBullet(final STTrueFalse.Enum bullet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BULLET$80);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BULLET$80);
            }
            target.setEnumValue(bullet);
        }
    }
    
    @Override
    public void xsetBullet(final STTrueFalse bullet) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.BULLET$80);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.BULLET$80);
            }
            target.set(bullet);
        }
    }
    
    @Override
    public void unsetBullet() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BULLET$80);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HR$82);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.HR$82);
            return target;
        }
    }
    
    @Override
    public boolean isSetHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.HR$82) != null;
        }
    }
    
    @Override
    public void setHr(final STTrueFalse.Enum hr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HR$82);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.HR$82);
            }
            target.setEnumValue(hr);
        }
    }
    
    @Override
    public void xsetHr(final STTrueFalse hr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.HR$82);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.HR$82);
            }
            target.set(hr);
        }
    }
    
    @Override
    public void unsetHr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.HR$82);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRSTD$84);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.HRSTD$84);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.HRSTD$84) != null;
        }
    }
    
    @Override
    public void setHrstd(final STTrueFalse.Enum hrstd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRSTD$84);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.HRSTD$84);
            }
            target.setEnumValue(hrstd);
        }
    }
    
    @Override
    public void xsetHrstd(final STTrueFalse hrstd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.HRSTD$84);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.HRSTD$84);
            }
            target.set(hrstd);
        }
    }
    
    @Override
    public void unsetHrstd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.HRSTD$84);
        }
    }
    
    @Override
    public STTrueFalse.Enum getHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRNOSHADE$86);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.HRNOSHADE$86);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.HRNOSHADE$86) != null;
        }
    }
    
    @Override
    public void setHrnoshade(final STTrueFalse.Enum hrnoshade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRNOSHADE$86);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.HRNOSHADE$86);
            }
            target.setEnumValue(hrnoshade);
        }
    }
    
    @Override
    public void xsetHrnoshade(final STTrueFalse hrnoshade) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.HRNOSHADE$86);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.HRNOSHADE$86);
            }
            target.set(hrnoshade);
        }
    }
    
    @Override
    public void unsetHrnoshade() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.HRNOSHADE$86);
        }
    }
    
    @Override
    public float getHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRPCT$88);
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
            target = (XmlFloat)this.get_store().find_attribute_user(CTRoundRectImpl.HRPCT$88);
            return target;
        }
    }
    
    @Override
    public boolean isSetHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.HRPCT$88) != null;
        }
    }
    
    @Override
    public void setHrpct(final float hrpct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRPCT$88);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.HRPCT$88);
            }
            target.setFloatValue(hrpct);
        }
    }
    
    @Override
    public void xsetHrpct(final XmlFloat hrpct) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTRoundRectImpl.HRPCT$88);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_attribute_user(CTRoundRectImpl.HRPCT$88);
            }
            target.set(hrpct);
        }
    }
    
    @Override
    public void unsetHrpct() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.HRPCT$88);
        }
    }
    
    @Override
    public STHrAlign.Enum getHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRALIGN$90);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRoundRectImpl.HRALIGN$90);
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
            target = (STHrAlign)this.get_store().find_attribute_user(CTRoundRectImpl.HRALIGN$90);
            if (target == null) {
                target = (STHrAlign)this.get_default_attribute_value(CTRoundRectImpl.HRALIGN$90);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.HRALIGN$90) != null;
        }
    }
    
    @Override
    public void setHralign(final STHrAlign.Enum hralign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.HRALIGN$90);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.HRALIGN$90);
            }
            target.setEnumValue((StringEnumAbstractBase)hralign);
        }
    }
    
    @Override
    public void xsetHralign(final STHrAlign hralign) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STHrAlign target = null;
            target = (STHrAlign)this.get_store().find_attribute_user(CTRoundRectImpl.HRALIGN$90);
            if (target == null) {
                target = (STHrAlign)this.get_store().add_attribute_user(CTRoundRectImpl.HRALIGN$90);
            }
            target.set((XmlObject)hralign);
        }
    }
    
    @Override
    public void unsetHralign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.HRALIGN$90);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWINCELL$92);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWINCELL$92);
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWINCELL$92) != null;
        }
    }
    
    @Override
    public void setAllowincell(final STTrueFalse.Enum allowincell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWINCELL$92);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.ALLOWINCELL$92);
            }
            target.setEnumValue(allowincell);
        }
    }
    
    @Override
    public void xsetAllowincell(final STTrueFalse allowincell) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWINCELL$92);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.ALLOWINCELL$92);
            }
            target.set(allowincell);
        }
    }
    
    @Override
    public void unsetAllowincell() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.ALLOWINCELL$92);
        }
    }
    
    @Override
    public STTrueFalse.Enum getAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWOVERLAP$94);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWOVERLAP$94);
            return target;
        }
    }
    
    @Override
    public boolean isSetAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWOVERLAP$94) != null;
        }
    }
    
    @Override
    public void setAllowoverlap(final STTrueFalse.Enum allowoverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWOVERLAP$94);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.ALLOWOVERLAP$94);
            }
            target.setEnumValue(allowoverlap);
        }
    }
    
    @Override
    public void xsetAllowoverlap(final STTrueFalse allowoverlap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.ALLOWOVERLAP$94);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.ALLOWOVERLAP$94);
            }
            target.set(allowoverlap);
        }
    }
    
    @Override
    public void unsetAllowoverlap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.ALLOWOVERLAP$94);
        }
    }
    
    @Override
    public STTrueFalse.Enum getUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.USERDRAWN$96);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.USERDRAWN$96);
            return target;
        }
    }
    
    @Override
    public boolean isSetUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.USERDRAWN$96) != null;
        }
    }
    
    @Override
    public void setUserdrawn(final STTrueFalse.Enum userdrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.USERDRAWN$96);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.USERDRAWN$96);
            }
            target.setEnumValue(userdrawn);
        }
    }
    
    @Override
    public void xsetUserdrawn(final STTrueFalse userdrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.USERDRAWN$96);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.USERDRAWN$96);
            }
            target.set(userdrawn);
        }
    }
    
    @Override
    public void unsetUserdrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.USERDRAWN$96);
        }
    }
    
    @Override
    public String getBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERTOPCOLOR$98);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERTOPCOLOR$98);
            return target;
        }
    }
    
    @Override
    public boolean isSetBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BORDERTOPCOLOR$98) != null;
        }
    }
    
    @Override
    public void setBordertopcolor(final String bordertopcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERTOPCOLOR$98);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERTOPCOLOR$98);
            }
            target.setStringValue(bordertopcolor);
        }
    }
    
    @Override
    public void xsetBordertopcolor(final XmlString bordertopcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERTOPCOLOR$98);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERTOPCOLOR$98);
            }
            target.set(bordertopcolor);
        }
    }
    
    @Override
    public void unsetBordertopcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BORDERTOPCOLOR$98);
        }
    }
    
    @Override
    public String getBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERLEFTCOLOR$100);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERLEFTCOLOR$100);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BORDERLEFTCOLOR$100) != null;
        }
    }
    
    @Override
    public void setBorderleftcolor(final String borderleftcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERLEFTCOLOR$100);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERLEFTCOLOR$100);
            }
            target.setStringValue(borderleftcolor);
        }
    }
    
    @Override
    public void xsetBorderleftcolor(final XmlString borderleftcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERLEFTCOLOR$100);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERLEFTCOLOR$100);
            }
            target.set(borderleftcolor);
        }
    }
    
    @Override
    public void unsetBorderleftcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BORDERLEFTCOLOR$100);
        }
    }
    
    @Override
    public String getBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERBOTTOMCOLOR$102);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERBOTTOMCOLOR$102);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BORDERBOTTOMCOLOR$102) != null;
        }
    }
    
    @Override
    public void setBorderbottomcolor(final String borderbottomcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERBOTTOMCOLOR$102);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERBOTTOMCOLOR$102);
            }
            target.setStringValue(borderbottomcolor);
        }
    }
    
    @Override
    public void xsetBorderbottomcolor(final XmlString borderbottomcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERBOTTOMCOLOR$102);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERBOTTOMCOLOR$102);
            }
            target.set(borderbottomcolor);
        }
    }
    
    @Override
    public void unsetBorderbottomcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BORDERBOTTOMCOLOR$102);
        }
    }
    
    @Override
    public String getBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERRIGHTCOLOR$104);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERRIGHTCOLOR$104);
            return target;
        }
    }
    
    @Override
    public boolean isSetBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BORDERRIGHTCOLOR$104) != null;
        }
    }
    
    @Override
    public void setBorderrightcolor(final String borderrightcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERRIGHTCOLOR$104);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERRIGHTCOLOR$104);
            }
            target.setStringValue(borderrightcolor);
        }
    }
    
    @Override
    public void xsetBorderrightcolor(final XmlString borderrightcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.BORDERRIGHTCOLOR$104);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.BORDERRIGHTCOLOR$104);
            }
            target.set(borderrightcolor);
        }
    }
    
    @Override
    public void unsetBorderrightcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BORDERRIGHTCOLOR$104);
        }
    }
    
    @Override
    public BigInteger getDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUT$106);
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
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUT$106);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUT$106) != null;
        }
    }
    
    @Override
    public void setDgmlayout(final BigInteger dgmlayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUT$106);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.DGMLAYOUT$106);
            }
            target.setBigIntegerValue(dgmlayout);
        }
    }
    
    @Override
    public void xsetDgmlayout(final STDiagramLayout dgmlayout) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUT$106);
            if (target == null) {
                target = (STDiagramLayout)this.get_store().add_attribute_user(CTRoundRectImpl.DGMLAYOUT$106);
            }
            target.set((XmlObject)dgmlayout);
        }
    }
    
    @Override
    public void unsetDgmlayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.DGMLAYOUT$106);
        }
    }
    
    @Override
    public BigInteger getDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DGMNODEKIND$108);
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
            target = (XmlInteger)this.get_store().find_attribute_user(CTRoundRectImpl.DGMNODEKIND$108);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.DGMNODEKIND$108) != null;
        }
    }
    
    @Override
    public void setDgmnodekind(final BigInteger dgmnodekind) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DGMNODEKIND$108);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.DGMNODEKIND$108);
            }
            target.setBigIntegerValue(dgmnodekind);
        }
    }
    
    @Override
    public void xsetDgmnodekind(final XmlInteger dgmnodekind) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlInteger target = null;
            target = (XmlInteger)this.get_store().find_attribute_user(CTRoundRectImpl.DGMNODEKIND$108);
            if (target == null) {
                target = (XmlInteger)this.get_store().add_attribute_user(CTRoundRectImpl.DGMNODEKIND$108);
            }
            target.set(dgmnodekind);
        }
    }
    
    @Override
    public void unsetDgmnodekind() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.DGMNODEKIND$108);
        }
    }
    
    @Override
    public BigInteger getDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUTMRU$110);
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
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUTMRU$110);
            return target;
        }
    }
    
    @Override
    public boolean isSetDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUTMRU$110) != null;
        }
    }
    
    @Override
    public void setDgmlayoutmru(final BigInteger dgmlayoutmru) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUTMRU$110);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.DGMLAYOUTMRU$110);
            }
            target.setBigIntegerValue(dgmlayoutmru);
        }
    }
    
    @Override
    public void xsetDgmlayoutmru(final STDiagramLayout dgmlayoutmru) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDiagramLayout target = null;
            target = (STDiagramLayout)this.get_store().find_attribute_user(CTRoundRectImpl.DGMLAYOUTMRU$110);
            if (target == null) {
                target = (STDiagramLayout)this.get_store().add_attribute_user(CTRoundRectImpl.DGMLAYOUTMRU$110);
            }
            target.set((XmlObject)dgmlayoutmru);
        }
    }
    
    @Override
    public void unsetDgmlayoutmru() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.DGMLAYOUTMRU$110);
        }
    }
    
    @Override
    public STInsetMode.Enum getInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.INSETMODE$112);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRoundRectImpl.INSETMODE$112);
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
            target = (STInsetMode)this.get_store().find_attribute_user(CTRoundRectImpl.INSETMODE$112);
            if (target == null) {
                target = (STInsetMode)this.get_default_attribute_value(CTRoundRectImpl.INSETMODE$112);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.INSETMODE$112) != null;
        }
    }
    
    @Override
    public void setInsetmode(final STInsetMode.Enum insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.INSETMODE$112);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.INSETMODE$112);
            }
            target.setEnumValue(insetmode);
        }
    }
    
    @Override
    public void xsetInsetmode(final STInsetMode insetmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STInsetMode target = null;
            target = (STInsetMode)this.get_store().find_attribute_user(CTRoundRectImpl.INSETMODE$112);
            if (target == null) {
                target = (STInsetMode)this.get_store().add_attribute_user(CTRoundRectImpl.INSETMODE$112);
            }
            target.set(insetmode);
        }
    }
    
    @Override
    public void unsetInsetmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.INSETMODE$112);
        }
    }
    
    @Override
    public String getChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CHROMAKEY$114);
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
            target = (STColorType)this.get_store().find_attribute_user(CTRoundRectImpl.CHROMAKEY$114);
            return target;
        }
    }
    
    @Override
    public boolean isSetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.CHROMAKEY$114) != null;
        }
    }
    
    @Override
    public void setChromakey(final String chromakey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CHROMAKEY$114);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.CHROMAKEY$114);
            }
            target.setStringValue(chromakey);
        }
    }
    
    @Override
    public void xsetChromakey(final STColorType chromakey) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTRoundRectImpl.CHROMAKEY$114);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTRoundRectImpl.CHROMAKEY$114);
            }
            target.set(chromakey);
        }
    }
    
    @Override
    public void unsetChromakey() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.CHROMAKEY$114);
        }
    }
    
    @Override
    public STTrueFalse.Enum getFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.FILLED$116);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.FILLED$116);
            return target;
        }
    }
    
    @Override
    public boolean isSetFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.FILLED$116) != null;
        }
    }
    
    @Override
    public void setFilled(final STTrueFalse.Enum filled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.FILLED$116);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.FILLED$116);
            }
            target.setEnumValue(filled);
        }
    }
    
    @Override
    public void xsetFilled(final STTrueFalse filled) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.FILLED$116);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.FILLED$116);
            }
            target.set(filled);
        }
    }
    
    @Override
    public void unsetFilled() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.FILLED$116);
        }
    }
    
    @Override
    public String getFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.FILLCOLOR$118);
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
            target = (STColorType)this.get_store().find_attribute_user(CTRoundRectImpl.FILLCOLOR$118);
            return target;
        }
    }
    
    @Override
    public boolean isSetFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.FILLCOLOR$118) != null;
        }
    }
    
    @Override
    public void setFillcolor(final String fillcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.FILLCOLOR$118);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.FILLCOLOR$118);
            }
            target.setStringValue(fillcolor);
        }
    }
    
    @Override
    public void xsetFillcolor(final STColorType fillcolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTRoundRectImpl.FILLCOLOR$118);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTRoundRectImpl.FILLCOLOR$118);
            }
            target.set(fillcolor);
        }
    }
    
    @Override
    public void unsetFillcolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.FILLCOLOR$118);
        }
    }
    
    @Override
    public String getOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.OPACITY$120);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.OPACITY$120);
            return target;
        }
    }
    
    @Override
    public boolean isSetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.OPACITY$120) != null;
        }
    }
    
    @Override
    public void setOpacity(final String opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.OPACITY$120);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.OPACITY$120);
            }
            target.setStringValue(opacity);
        }
    }
    
    @Override
    public void xsetOpacity(final XmlString opacity) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.OPACITY$120);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.OPACITY$120);
            }
            target.set(opacity);
        }
    }
    
    @Override
    public void unsetOpacity() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.OPACITY$120);
        }
    }
    
    @Override
    public STTrueFalse.Enum getStroked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STROKED$122);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.STROKED$122);
            return target;
        }
    }
    
    @Override
    public boolean isSetStroked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.STROKED$122) != null;
        }
    }
    
    @Override
    public void setStroked(final STTrueFalse.Enum stroked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STROKED$122);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.STROKED$122);
            }
            target.setEnumValue(stroked);
        }
    }
    
    @Override
    public void xsetStroked(final STTrueFalse stroked) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.STROKED$122);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.STROKED$122);
            }
            target.set(stroked);
        }
    }
    
    @Override
    public void unsetStroked() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.STROKED$122);
        }
    }
    
    @Override
    public String getStrokecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STROKECOLOR$124);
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
            target = (STColorType)this.get_store().find_attribute_user(CTRoundRectImpl.STROKECOLOR$124);
            return target;
        }
    }
    
    @Override
    public boolean isSetStrokecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.STROKECOLOR$124) != null;
        }
    }
    
    @Override
    public void setStrokecolor(final String strokecolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STROKECOLOR$124);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.STROKECOLOR$124);
            }
            target.setStringValue(strokecolor);
        }
    }
    
    @Override
    public void xsetStrokecolor(final STColorType strokecolor) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STColorType target = null;
            target = (STColorType)this.get_store().find_attribute_user(CTRoundRectImpl.STROKECOLOR$124);
            if (target == null) {
                target = (STColorType)this.get_store().add_attribute_user(CTRoundRectImpl.STROKECOLOR$124);
            }
            target.set(strokecolor);
        }
    }
    
    @Override
    public void unsetStrokecolor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.STROKECOLOR$124);
        }
    }
    
    @Override
    public String getStrokeweight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STROKEWEIGHT$126);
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
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.STROKEWEIGHT$126);
            return target;
        }
    }
    
    @Override
    public boolean isSetStrokeweight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.STROKEWEIGHT$126) != null;
        }
    }
    
    @Override
    public void setStrokeweight(final String strokeweight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.STROKEWEIGHT$126);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.STROKEWEIGHT$126);
            }
            target.setStringValue(strokeweight);
        }
    }
    
    @Override
    public void xsetStrokeweight(final XmlString strokeweight) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.STROKEWEIGHT$126);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.STROKEWEIGHT$126);
            }
            target.set(strokeweight);
        }
    }
    
    @Override
    public void unsetStrokeweight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.STROKEWEIGHT$126);
        }
    }
    
    @Override
    public STTrueFalse.Enum getInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.INSETPEN$128);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.INSETPEN$128);
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.INSETPEN$128) != null;
        }
    }
    
    @Override
    public void setInsetpen(final STTrueFalse.Enum insetpen) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.INSETPEN$128);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.INSETPEN$128);
            }
            target.setEnumValue(insetpen);
        }
    }
    
    @Override
    public void xsetInsetpen(final STTrueFalse insetpen) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.INSETPEN$128);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.INSETPEN$128);
            }
            target.set(insetpen);
        }
    }
    
    @Override
    public void unsetInsetpen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.INSETPEN$128);
        }
    }
    
    @Override
    public float getSpt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.SPT$130);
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
            target = (XmlFloat)this.get_store().find_attribute_user(CTRoundRectImpl.SPT$130);
            return target;
        }
    }
    
    @Override
    public boolean isSetSpt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.SPT$130) != null;
        }
    }
    
    @Override
    public void setSpt(final float spt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.SPT$130);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.SPT$130);
            }
            target.setFloatValue(spt);
        }
    }
    
    @Override
    public void xsetSpt(final XmlFloat spt) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlFloat target = null;
            target = (XmlFloat)this.get_store().find_attribute_user(CTRoundRectImpl.SPT$130);
            if (target == null) {
                target = (XmlFloat)this.get_store().add_attribute_user(CTRoundRectImpl.SPT$130);
            }
            target.set(spt);
        }
    }
    
    @Override
    public void unsetSpt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.SPT$130);
        }
    }
    
    @Override
    public STConnectorType.Enum getConnectortype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CONNECTORTYPE$132);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTRoundRectImpl.CONNECTORTYPE$132);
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
            target = (STConnectorType)this.get_store().find_attribute_user(CTRoundRectImpl.CONNECTORTYPE$132);
            if (target == null) {
                target = (STConnectorType)this.get_default_attribute_value(CTRoundRectImpl.CONNECTORTYPE$132);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetConnectortype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.CONNECTORTYPE$132) != null;
        }
    }
    
    @Override
    public void setConnectortype(final STConnectorType.Enum connectortype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CONNECTORTYPE$132);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.CONNECTORTYPE$132);
            }
            target.setEnumValue((StringEnumAbstractBase)connectortype);
        }
    }
    
    @Override
    public void xsetConnectortype(final STConnectorType connectortype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConnectorType target = null;
            target = (STConnectorType)this.get_store().find_attribute_user(CTRoundRectImpl.CONNECTORTYPE$132);
            if (target == null) {
                target = (STConnectorType)this.get_store().add_attribute_user(CTRoundRectImpl.CONNECTORTYPE$132);
            }
            target.set((XmlObject)connectortype);
        }
    }
    
    @Override
    public void unsetConnectortype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.CONNECTORTYPE$132);
        }
    }
    
    @Override
    public STBWMode.Enum getBwmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BWMODE$134);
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
            target = (STBWMode)this.get_store().find_attribute_user(CTRoundRectImpl.BWMODE$134);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BWMODE$134) != null;
        }
    }
    
    @Override
    public void setBwmode(final STBWMode.Enum bwmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BWMODE$134);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BWMODE$134);
            }
            target.setEnumValue((StringEnumAbstractBase)bwmode);
        }
    }
    
    @Override
    public void xsetBwmode(final STBWMode bwmode) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTRoundRectImpl.BWMODE$134);
            if (target == null) {
                target = (STBWMode)this.get_store().add_attribute_user(CTRoundRectImpl.BWMODE$134);
            }
            target.set((XmlObject)bwmode);
        }
    }
    
    @Override
    public void unsetBwmode() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BWMODE$134);
        }
    }
    
    @Override
    public STBWMode.Enum getBwpure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BWPURE$136);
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
            target = (STBWMode)this.get_store().find_attribute_user(CTRoundRectImpl.BWPURE$136);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwpure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BWPURE$136) != null;
        }
    }
    
    @Override
    public void setBwpure(final STBWMode.Enum bwpure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BWPURE$136);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BWPURE$136);
            }
            target.setEnumValue((StringEnumAbstractBase)bwpure);
        }
    }
    
    @Override
    public void xsetBwpure(final STBWMode bwpure) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTRoundRectImpl.BWPURE$136);
            if (target == null) {
                target = (STBWMode)this.get_store().add_attribute_user(CTRoundRectImpl.BWPURE$136);
            }
            target.set((XmlObject)bwpure);
        }
    }
    
    @Override
    public void unsetBwpure() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BWPURE$136);
        }
    }
    
    @Override
    public STBWMode.Enum getBwnormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BWNORMAL$138);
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
            target = (STBWMode)this.get_store().find_attribute_user(CTRoundRectImpl.BWNORMAL$138);
            return target;
        }
    }
    
    @Override
    public boolean isSetBwnormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.BWNORMAL$138) != null;
        }
    }
    
    @Override
    public void setBwnormal(final STBWMode.Enum bwnormal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.BWNORMAL$138);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.BWNORMAL$138);
            }
            target.setEnumValue((StringEnumAbstractBase)bwnormal);
        }
    }
    
    @Override
    public void xsetBwnormal(final STBWMode bwnormal) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STBWMode target = null;
            target = (STBWMode)this.get_store().find_attribute_user(CTRoundRectImpl.BWNORMAL$138);
            if (target == null) {
                target = (STBWMode)this.get_store().add_attribute_user(CTRoundRectImpl.BWNORMAL$138);
            }
            target.set((XmlObject)bwnormal);
        }
    }
    
    @Override
    public void unsetBwnormal() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.BWNORMAL$138);
        }
    }
    
    @Override
    public STTrueFalse.Enum getForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.FORCEDASH$140);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.FORCEDASH$140);
            return target;
        }
    }
    
    @Override
    public boolean isSetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.FORCEDASH$140) != null;
        }
    }
    
    @Override
    public void setForcedash(final STTrueFalse.Enum forcedash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.FORCEDASH$140);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.FORCEDASH$140);
            }
            target.setEnumValue(forcedash);
        }
    }
    
    @Override
    public void xsetForcedash(final STTrueFalse forcedash) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.FORCEDASH$140);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.FORCEDASH$140);
            }
            target.set(forcedash);
        }
    }
    
    @Override
    public void unsetForcedash() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.FORCEDASH$140);
        }
    }
    
    @Override
    public STTrueFalse.Enum getOleicon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.OLEICON$142);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.OLEICON$142);
            return target;
        }
    }
    
    @Override
    public boolean isSetOleicon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.OLEICON$142) != null;
        }
    }
    
    @Override
    public void setOleicon(final STTrueFalse.Enum oleicon) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.OLEICON$142);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.OLEICON$142);
            }
            target.setEnumValue(oleicon);
        }
    }
    
    @Override
    public void xsetOleicon(final STTrueFalse oleicon) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.OLEICON$142);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.OLEICON$142);
            }
            target.set(oleicon);
        }
    }
    
    @Override
    public void unsetOleicon() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.OLEICON$142);
        }
    }
    
    @Override
    public STTrueFalseBlank.Enum getOle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.OLE$144);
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
            target = (STTrueFalseBlank)this.get_store().find_attribute_user(CTRoundRectImpl.OLE$144);
            return target;
        }
    }
    
    @Override
    public boolean isSetOle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.OLE$144) != null;
        }
    }
    
    @Override
    public void setOle(final STTrueFalseBlank.Enum ole) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.OLE$144);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.OLE$144);
            }
            target.setEnumValue(ole);
        }
    }
    
    @Override
    public void xsetOle(final STTrueFalseBlank ole) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalseBlank target = null;
            target = (STTrueFalseBlank)this.get_store().find_attribute_user(CTRoundRectImpl.OLE$144);
            if (target == null) {
                target = (STTrueFalseBlank)this.get_store().add_attribute_user(CTRoundRectImpl.OLE$144);
            }
            target.set(ole);
        }
    }
    
    @Override
    public void unsetOle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.OLE$144);
        }
    }
    
    @Override
    public STTrueFalse.Enum getPreferrelative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.PREFERRELATIVE$146);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.PREFERRELATIVE$146);
            return target;
        }
    }
    
    @Override
    public boolean isSetPreferrelative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.PREFERRELATIVE$146) != null;
        }
    }
    
    @Override
    public void setPreferrelative(final STTrueFalse.Enum preferrelative) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.PREFERRELATIVE$146);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.PREFERRELATIVE$146);
            }
            target.setEnumValue(preferrelative);
        }
    }
    
    @Override
    public void xsetPreferrelative(final STTrueFalse preferrelative) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.PREFERRELATIVE$146);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.PREFERRELATIVE$146);
            }
            target.set(preferrelative);
        }
    }
    
    @Override
    public void unsetPreferrelative() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.PREFERRELATIVE$146);
        }
    }
    
    @Override
    public STTrueFalse.Enum getCliptowrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CLIPTOWRAP$148);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.CLIPTOWRAP$148);
            return target;
        }
    }
    
    @Override
    public boolean isSetCliptowrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.CLIPTOWRAP$148) != null;
        }
    }
    
    @Override
    public void setCliptowrap(final STTrueFalse.Enum cliptowrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CLIPTOWRAP$148);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.CLIPTOWRAP$148);
            }
            target.setEnumValue(cliptowrap);
        }
    }
    
    @Override
    public void xsetCliptowrap(final STTrueFalse cliptowrap) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.CLIPTOWRAP$148);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.CLIPTOWRAP$148);
            }
            target.set(cliptowrap);
        }
    }
    
    @Override
    public void unsetCliptowrap() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.CLIPTOWRAP$148);
        }
    }
    
    @Override
    public STTrueFalse.Enum getClip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CLIP$150);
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
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.CLIP$150);
            return target;
        }
    }
    
    @Override
    public boolean isSetClip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.CLIP$150) != null;
        }
    }
    
    @Override
    public void setClip(final STTrueFalse.Enum clip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.CLIP$150);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.CLIP$150);
            }
            target.setEnumValue(clip);
        }
    }
    
    @Override
    public void xsetClip(final STTrueFalse clip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTRoundRectImpl.CLIP$150);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTRoundRectImpl.CLIP$150);
            }
            target.set(clip);
        }
    }
    
    @Override
    public void unsetClip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.CLIP$150);
        }
    }
    
    @Override
    public String getArcsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ARCSIZE$152);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetArcsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.ARCSIZE$152);
            return target;
        }
    }
    
    @Override
    public boolean isSetArcsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRoundRectImpl.ARCSIZE$152) != null;
        }
    }
    
    @Override
    public void setArcsize(final String arcsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRoundRectImpl.ARCSIZE$152);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRoundRectImpl.ARCSIZE$152);
            }
            target.setStringValue(arcsize);
        }
    }
    
    @Override
    public void xsetArcsize(final XmlString arcsize) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTRoundRectImpl.ARCSIZE$152);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTRoundRectImpl.ARCSIZE$152);
            }
            target.set(arcsize);
        }
    }
    
    @Override
    public void unsetArcsize() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRoundRectImpl.ARCSIZE$152);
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
        ID$46 = new QName("", "id");
        STYLE$48 = new QName("", "style");
        HREF$50 = new QName("", "href");
        TARGET$52 = new QName("", "target");
        CLASS1$54 = new QName("", "class");
        TITLE$56 = new QName("", "title");
        ALT$58 = new QName("", "alt");
        COORDSIZE$60 = new QName("", "coordsize");
        COORDORIGIN$62 = new QName("", "coordorigin");
        WRAPCOORDS$64 = new QName("", "wrapcoords");
        PRINT$66 = new QName("", "print");
        SPID$68 = new QName("urn:schemas-microsoft-com:office:office", "spid");
        ONED$70 = new QName("urn:schemas-microsoft-com:office:office", "oned");
        REGROUPID$72 = new QName("urn:schemas-microsoft-com:office:office", "regroupid");
        DOUBLECLICKNOTIFY$74 = new QName("urn:schemas-microsoft-com:office:office", "doubleclicknotify");
        BUTTON$76 = new QName("urn:schemas-microsoft-com:office:office", "button");
        USERHIDDEN$78 = new QName("urn:schemas-microsoft-com:office:office", "userhidden");
        BULLET$80 = new QName("urn:schemas-microsoft-com:office:office", "bullet");
        HR$82 = new QName("urn:schemas-microsoft-com:office:office", "hr");
        HRSTD$84 = new QName("urn:schemas-microsoft-com:office:office", "hrstd");
        HRNOSHADE$86 = new QName("urn:schemas-microsoft-com:office:office", "hrnoshade");
        HRPCT$88 = new QName("urn:schemas-microsoft-com:office:office", "hrpct");
        HRALIGN$90 = new QName("urn:schemas-microsoft-com:office:office", "hralign");
        ALLOWINCELL$92 = new QName("urn:schemas-microsoft-com:office:office", "allowincell");
        ALLOWOVERLAP$94 = new QName("urn:schemas-microsoft-com:office:office", "allowoverlap");
        USERDRAWN$96 = new QName("urn:schemas-microsoft-com:office:office", "userdrawn");
        BORDERTOPCOLOR$98 = new QName("urn:schemas-microsoft-com:office:office", "bordertopcolor");
        BORDERLEFTCOLOR$100 = new QName("urn:schemas-microsoft-com:office:office", "borderleftcolor");
        BORDERBOTTOMCOLOR$102 = new QName("urn:schemas-microsoft-com:office:office", "borderbottomcolor");
        BORDERRIGHTCOLOR$104 = new QName("urn:schemas-microsoft-com:office:office", "borderrightcolor");
        DGMLAYOUT$106 = new QName("urn:schemas-microsoft-com:office:office", "dgmlayout");
        DGMNODEKIND$108 = new QName("urn:schemas-microsoft-com:office:office", "dgmnodekind");
        DGMLAYOUTMRU$110 = new QName("urn:schemas-microsoft-com:office:office", "dgmlayoutmru");
        INSETMODE$112 = new QName("urn:schemas-microsoft-com:office:office", "insetmode");
        CHROMAKEY$114 = new QName("", "chromakey");
        FILLED$116 = new QName("", "filled");
        FILLCOLOR$118 = new QName("", "fillcolor");
        OPACITY$120 = new QName("", "opacity");
        STROKED$122 = new QName("", "stroked");
        STROKECOLOR$124 = new QName("", "strokecolor");
        STROKEWEIGHT$126 = new QName("", "strokeweight");
        INSETPEN$128 = new QName("", "insetpen");
        SPT$130 = new QName("urn:schemas-microsoft-com:office:office", "spt");
        CONNECTORTYPE$132 = new QName("urn:schemas-microsoft-com:office:office", "connectortype");
        BWMODE$134 = new QName("urn:schemas-microsoft-com:office:office", "bwmode");
        BWPURE$136 = new QName("urn:schemas-microsoft-com:office:office", "bwpure");
        BWNORMAL$138 = new QName("urn:schemas-microsoft-com:office:office", "bwnormal");
        FORCEDASH$140 = new QName("urn:schemas-microsoft-com:office:office", "forcedash");
        OLEICON$142 = new QName("urn:schemas-microsoft-com:office:office", "oleicon");
        OLE$144 = new QName("urn:schemas-microsoft-com:office:office", "ole");
        PREFERRELATIVE$146 = new QName("urn:schemas-microsoft-com:office:office", "preferrelative");
        CLIPTOWRAP$148 = new QName("urn:schemas-microsoft-com:office:office", "cliptowrap");
        CLIP$150 = new QName("urn:schemas-microsoft-com:office:office", "clip");
        ARCSIZE$152 = new QName("", "arcsize");
    }
}
