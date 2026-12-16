// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STLongHexNumber;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPTab;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDrawing;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTMarkup;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFtnEdnRef;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRuby;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFldChar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPicture;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSym;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEmpty;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRel;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBr;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRImpl extends XmlComplexContentImpl implements CTR
{
    private static final long serialVersionUID = 1L;
    private static final QName RPR$0;
    private static final QName BR$2;
    private static final QName T$4;
    private static final QName CONTENTPART$6;
    private static final QName DELTEXT$8;
    private static final QName INSTRTEXT$10;
    private static final QName DELINSTRTEXT$12;
    private static final QName NOBREAKHYPHEN$14;
    private static final QName SOFTHYPHEN$16;
    private static final QName DAYSHORT$18;
    private static final QName MONTHSHORT$20;
    private static final QName YEARSHORT$22;
    private static final QName DAYLONG$24;
    private static final QName MONTHLONG$26;
    private static final QName YEARLONG$28;
    private static final QName ANNOTATIONREF$30;
    private static final QName FOOTNOTEREF$32;
    private static final QName ENDNOTEREF$34;
    private static final QName SEPARATOR$36;
    private static final QName CONTINUATIONSEPARATOR$38;
    private static final QName SYM$40;
    private static final QName PGNUM$42;
    private static final QName CR$44;
    private static final QName TAB$46;
    private static final QName OBJECT$48;
    private static final QName PICT$50;
    private static final QName FLDCHAR$52;
    private static final QName RUBY$54;
    private static final QName FOOTNOTEREFERENCE$56;
    private static final QName ENDNOTEREFERENCE$58;
    private static final QName COMMENTREFERENCE$60;
    private static final QName DRAWING$62;
    private static final QName PTAB$64;
    private static final QName LASTRENDEREDPAGEBREAK$66;
    private static final QName RSIDRPR$68;
    private static final QName RSIDDEL$70;
    private static final QName RSIDR$72;
    
    public CTRImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTRPr getRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().find_element_user(CTRImpl.RPR$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.RPR$0) != 0;
        }
    }
    
    @Override
    public void setRPr(final CTRPr rPr) {
        this.generatedSetterHelperImpl(rPr, CTRImpl.RPR$0, 0, (short)1);
    }
    
    @Override
    public CTRPr addNewRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPr target = null;
            target = (CTRPr)this.get_store().add_element_user(CTRImpl.RPR$0);
            return target;
        }
    }
    
    @Override
    public void unsetRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.RPR$0, 0);
        }
    }
    
    @Override
    public List<CTBr> getBrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BrList extends AbstractList<CTBr>
            {
                @Override
                public CTBr get(final int i) {
                    return CTRImpl.this.getBrArray(i);
                }
                
                @Override
                public CTBr set(final int i, final CTBr o) {
                    final CTBr old = CTRImpl.this.getBrArray(i);
                    CTRImpl.this.setBrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBr o) {
                    CTRImpl.this.insertNewBr(i).set(o);
                }
                
                @Override
                public CTBr remove(final int i) {
                    final CTBr old = CTRImpl.this.getBrArray(i);
                    CTRImpl.this.removeBr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfBrArray();
                }
            }
            return new BrList();
        }
    }
    
    @Override
    public CTBr[] getBrArray() {
        return this.getXmlObjectArray(CTRImpl.BR$2, new CTBr[0]);
    }
    
    @Override
    public CTBr getBrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBr target = null;
            target = (CTBr)this.get_store().find_element_user(CTRImpl.BR$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.BR$2);
        }
    }
    
    @Override
    public void setBrArray(final CTBr[] brArray) {
        this.check_orphaned();
        this.arraySetterHelper(brArray, CTRImpl.BR$2);
    }
    
    @Override
    public void setBrArray(final int i, final CTBr br) {
        this.generatedSetterHelperImpl(br, CTRImpl.BR$2, i, (short)2);
    }
    
    @Override
    public CTBr insertNewBr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBr target = null;
            target = (CTBr)this.get_store().insert_element_user(CTRImpl.BR$2, i);
            return target;
        }
    }
    
    @Override
    public CTBr addNewBr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBr target = null;
            target = (CTBr)this.get_store().add_element_user(CTRImpl.BR$2);
            return target;
        }
    }
    
    @Override
    public void removeBr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.BR$2, i);
        }
    }
    
    @Override
    public List<CTText> getTList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TList extends AbstractList<CTText>
            {
                @Override
                public CTText get(final int i) {
                    return CTRImpl.this.getTArray(i);
                }
                
                @Override
                public CTText set(final int i, final CTText o) {
                    final CTText old = CTRImpl.this.getTArray(i);
                    CTRImpl.this.setTArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTText o) {
                    CTRImpl.this.insertNewT(i).set(o);
                }
                
                @Override
                public CTText remove(final int i) {
                    final CTText old = CTRImpl.this.getTArray(i);
                    CTRImpl.this.removeT(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfTArray();
                }
            }
            return new TList();
        }
    }
    
    @Override
    public CTText[] getTArray() {
        return this.getXmlObjectArray(CTRImpl.T$4, new CTText[0]);
    }
    
    @Override
    public CTText getTArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().find_element_user(CTRImpl.T$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.T$4);
        }
    }
    
    @Override
    public void setTArray(final CTText[] tArray) {
        this.check_orphaned();
        this.arraySetterHelper(tArray, CTRImpl.T$4);
    }
    
    @Override
    public void setTArray(final int i, final CTText t) {
        this.generatedSetterHelperImpl(t, CTRImpl.T$4, i, (short)2);
    }
    
    @Override
    public CTText insertNewT(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().insert_element_user(CTRImpl.T$4, i);
            return target;
        }
    }
    
    @Override
    public CTText addNewT() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().add_element_user(CTRImpl.T$4);
            return target;
        }
    }
    
    @Override
    public void removeT(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.T$4, i);
        }
    }
    
    @Override
    public List<CTRel> getContentPartList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ContentPartList extends AbstractList<CTRel>
            {
                @Override
                public CTRel get(final int i) {
                    return CTRImpl.this.getContentPartArray(i);
                }
                
                @Override
                public CTRel set(final int i, final CTRel o) {
                    final CTRel old = CTRImpl.this.getContentPartArray(i);
                    CTRImpl.this.setContentPartArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRel o) {
                    CTRImpl.this.insertNewContentPart(i).set(o);
                }
                
                @Override
                public CTRel remove(final int i) {
                    final CTRel old = CTRImpl.this.getContentPartArray(i);
                    CTRImpl.this.removeContentPart(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfContentPartArray();
                }
            }
            return new ContentPartList();
        }
    }
    
    @Override
    public CTRel[] getContentPartArray() {
        return this.getXmlObjectArray(CTRImpl.CONTENTPART$6, new CTRel[0]);
    }
    
    @Override
    public CTRel getContentPartArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTRImpl.CONTENTPART$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfContentPartArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.CONTENTPART$6);
        }
    }
    
    @Override
    public void setContentPartArray(final CTRel[] contentPartArray) {
        this.check_orphaned();
        this.arraySetterHelper(contentPartArray, CTRImpl.CONTENTPART$6);
    }
    
    @Override
    public void setContentPartArray(final int i, final CTRel contentPart) {
        this.generatedSetterHelperImpl(contentPart, CTRImpl.CONTENTPART$6, i, (short)2);
    }
    
    @Override
    public CTRel insertNewContentPart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().insert_element_user(CTRImpl.CONTENTPART$6, i);
            return target;
        }
    }
    
    @Override
    public CTRel addNewContentPart() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTRImpl.CONTENTPART$6);
            return target;
        }
    }
    
    @Override
    public void removeContentPart(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.CONTENTPART$6, i);
        }
    }
    
    @Override
    public List<CTText> getDelTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DelTextList extends AbstractList<CTText>
            {
                @Override
                public CTText get(final int i) {
                    return CTRImpl.this.getDelTextArray(i);
                }
                
                @Override
                public CTText set(final int i, final CTText o) {
                    final CTText old = CTRImpl.this.getDelTextArray(i);
                    CTRImpl.this.setDelTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTText o) {
                    CTRImpl.this.insertNewDelText(i).set(o);
                }
                
                @Override
                public CTText remove(final int i) {
                    final CTText old = CTRImpl.this.getDelTextArray(i);
                    CTRImpl.this.removeDelText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfDelTextArray();
                }
            }
            return new DelTextList();
        }
    }
    
    @Override
    public CTText[] getDelTextArray() {
        return this.getXmlObjectArray(CTRImpl.DELTEXT$8, new CTText[0]);
    }
    
    @Override
    public CTText getDelTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().find_element_user(CTRImpl.DELTEXT$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDelTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.DELTEXT$8);
        }
    }
    
    @Override
    public void setDelTextArray(final CTText[] delTextArray) {
        this.check_orphaned();
        this.arraySetterHelper(delTextArray, CTRImpl.DELTEXT$8);
    }
    
    @Override
    public void setDelTextArray(final int i, final CTText delText) {
        this.generatedSetterHelperImpl(delText, CTRImpl.DELTEXT$8, i, (short)2);
    }
    
    @Override
    public CTText insertNewDelText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().insert_element_user(CTRImpl.DELTEXT$8, i);
            return target;
        }
    }
    
    @Override
    public CTText addNewDelText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().add_element_user(CTRImpl.DELTEXT$8);
            return target;
        }
    }
    
    @Override
    public void removeDelText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.DELTEXT$8, i);
        }
    }
    
    @Override
    public List<CTText> getInstrTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class InstrTextList extends AbstractList<CTText>
            {
                @Override
                public CTText get(final int i) {
                    return CTRImpl.this.getInstrTextArray(i);
                }
                
                @Override
                public CTText set(final int i, final CTText o) {
                    final CTText old = CTRImpl.this.getInstrTextArray(i);
                    CTRImpl.this.setInstrTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTText o) {
                    CTRImpl.this.insertNewInstrText(i).set(o);
                }
                
                @Override
                public CTText remove(final int i) {
                    final CTText old = CTRImpl.this.getInstrTextArray(i);
                    CTRImpl.this.removeInstrText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfInstrTextArray();
                }
            }
            return new InstrTextList();
        }
    }
    
    @Override
    public CTText[] getInstrTextArray() {
        return this.getXmlObjectArray(CTRImpl.INSTRTEXT$10, new CTText[0]);
    }
    
    @Override
    public CTText getInstrTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().find_element_user(CTRImpl.INSTRTEXT$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfInstrTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.INSTRTEXT$10);
        }
    }
    
    @Override
    public void setInstrTextArray(final CTText[] instrTextArray) {
        this.check_orphaned();
        this.arraySetterHelper(instrTextArray, CTRImpl.INSTRTEXT$10);
    }
    
    @Override
    public void setInstrTextArray(final int i, final CTText instrText) {
        this.generatedSetterHelperImpl(instrText, CTRImpl.INSTRTEXT$10, i, (short)2);
    }
    
    @Override
    public CTText insertNewInstrText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().insert_element_user(CTRImpl.INSTRTEXT$10, i);
            return target;
        }
    }
    
    @Override
    public CTText addNewInstrText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().add_element_user(CTRImpl.INSTRTEXT$10);
            return target;
        }
    }
    
    @Override
    public void removeInstrText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.INSTRTEXT$10, i);
        }
    }
    
    @Override
    public List<CTText> getDelInstrTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DelInstrTextList extends AbstractList<CTText>
            {
                @Override
                public CTText get(final int i) {
                    return CTRImpl.this.getDelInstrTextArray(i);
                }
                
                @Override
                public CTText set(final int i, final CTText o) {
                    final CTText old = CTRImpl.this.getDelInstrTextArray(i);
                    CTRImpl.this.setDelInstrTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTText o) {
                    CTRImpl.this.insertNewDelInstrText(i).set(o);
                }
                
                @Override
                public CTText remove(final int i) {
                    final CTText old = CTRImpl.this.getDelInstrTextArray(i);
                    CTRImpl.this.removeDelInstrText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfDelInstrTextArray();
                }
            }
            return new DelInstrTextList();
        }
    }
    
    @Override
    public CTText[] getDelInstrTextArray() {
        return this.getXmlObjectArray(CTRImpl.DELINSTRTEXT$12, new CTText[0]);
    }
    
    @Override
    public CTText getDelInstrTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().find_element_user(CTRImpl.DELINSTRTEXT$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDelInstrTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.DELINSTRTEXT$12);
        }
    }
    
    @Override
    public void setDelInstrTextArray(final CTText[] delInstrTextArray) {
        this.check_orphaned();
        this.arraySetterHelper(delInstrTextArray, CTRImpl.DELINSTRTEXT$12);
    }
    
    @Override
    public void setDelInstrTextArray(final int i, final CTText delInstrText) {
        this.generatedSetterHelperImpl(delInstrText, CTRImpl.DELINSTRTEXT$12, i, (short)2);
    }
    
    @Override
    public CTText insertNewDelInstrText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().insert_element_user(CTRImpl.DELINSTRTEXT$12, i);
            return target;
        }
    }
    
    @Override
    public CTText addNewDelInstrText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTText target = null;
            target = (CTText)this.get_store().add_element_user(CTRImpl.DELINSTRTEXT$12);
            return target;
        }
    }
    
    @Override
    public void removeDelInstrText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.DELINSTRTEXT$12, i);
        }
    }
    
    @Override
    public List<CTEmpty> getNoBreakHyphenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NoBreakHyphenList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getNoBreakHyphenArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getNoBreakHyphenArray(i);
                    CTRImpl.this.setNoBreakHyphenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewNoBreakHyphen(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getNoBreakHyphenArray(i);
                    CTRImpl.this.removeNoBreakHyphen(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfNoBreakHyphenArray();
                }
            }
            return new NoBreakHyphenList();
        }
    }
    
    @Override
    public CTEmpty[] getNoBreakHyphenArray() {
        return this.getXmlObjectArray(CTRImpl.NOBREAKHYPHEN$14, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getNoBreakHyphenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.NOBREAKHYPHEN$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNoBreakHyphenArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.NOBREAKHYPHEN$14);
        }
    }
    
    @Override
    public void setNoBreakHyphenArray(final CTEmpty[] noBreakHyphenArray) {
        this.check_orphaned();
        this.arraySetterHelper(noBreakHyphenArray, CTRImpl.NOBREAKHYPHEN$14);
    }
    
    @Override
    public void setNoBreakHyphenArray(final int i, final CTEmpty noBreakHyphen) {
        this.generatedSetterHelperImpl(noBreakHyphen, CTRImpl.NOBREAKHYPHEN$14, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewNoBreakHyphen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.NOBREAKHYPHEN$14, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewNoBreakHyphen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.NOBREAKHYPHEN$14);
            return target;
        }
    }
    
    @Override
    public void removeNoBreakHyphen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.NOBREAKHYPHEN$14, i);
        }
    }
    
    @Override
    public List<CTEmpty> getSoftHyphenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SoftHyphenList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getSoftHyphenArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getSoftHyphenArray(i);
                    CTRImpl.this.setSoftHyphenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewSoftHyphen(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getSoftHyphenArray(i);
                    CTRImpl.this.removeSoftHyphen(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfSoftHyphenArray();
                }
            }
            return new SoftHyphenList();
        }
    }
    
    @Override
    public CTEmpty[] getSoftHyphenArray() {
        return this.getXmlObjectArray(CTRImpl.SOFTHYPHEN$16, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getSoftHyphenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.SOFTHYPHEN$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSoftHyphenArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.SOFTHYPHEN$16);
        }
    }
    
    @Override
    public void setSoftHyphenArray(final CTEmpty[] softHyphenArray) {
        this.check_orphaned();
        this.arraySetterHelper(softHyphenArray, CTRImpl.SOFTHYPHEN$16);
    }
    
    @Override
    public void setSoftHyphenArray(final int i, final CTEmpty softHyphen) {
        this.generatedSetterHelperImpl(softHyphen, CTRImpl.SOFTHYPHEN$16, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewSoftHyphen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.SOFTHYPHEN$16, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewSoftHyphen() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.SOFTHYPHEN$16);
            return target;
        }
    }
    
    @Override
    public void removeSoftHyphen(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.SOFTHYPHEN$16, i);
        }
    }
    
    @Override
    public List<CTEmpty> getDayShortList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DayShortList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getDayShortArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getDayShortArray(i);
                    CTRImpl.this.setDayShortArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewDayShort(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getDayShortArray(i);
                    CTRImpl.this.removeDayShort(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfDayShortArray();
                }
            }
            return new DayShortList();
        }
    }
    
    @Override
    public CTEmpty[] getDayShortArray() {
        return this.getXmlObjectArray(CTRImpl.DAYSHORT$18, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getDayShortArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.DAYSHORT$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDayShortArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.DAYSHORT$18);
        }
    }
    
    @Override
    public void setDayShortArray(final CTEmpty[] dayShortArray) {
        this.check_orphaned();
        this.arraySetterHelper(dayShortArray, CTRImpl.DAYSHORT$18);
    }
    
    @Override
    public void setDayShortArray(final int i, final CTEmpty dayShort) {
        this.generatedSetterHelperImpl(dayShort, CTRImpl.DAYSHORT$18, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewDayShort(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.DAYSHORT$18, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewDayShort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.DAYSHORT$18);
            return target;
        }
    }
    
    @Override
    public void removeDayShort(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.DAYSHORT$18, i);
        }
    }
    
    @Override
    public List<CTEmpty> getMonthShortList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MonthShortList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getMonthShortArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getMonthShortArray(i);
                    CTRImpl.this.setMonthShortArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewMonthShort(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getMonthShortArray(i);
                    CTRImpl.this.removeMonthShort(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfMonthShortArray();
                }
            }
            return new MonthShortList();
        }
    }
    
    @Override
    public CTEmpty[] getMonthShortArray() {
        return this.getXmlObjectArray(CTRImpl.MONTHSHORT$20, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getMonthShortArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.MONTHSHORT$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMonthShortArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.MONTHSHORT$20);
        }
    }
    
    @Override
    public void setMonthShortArray(final CTEmpty[] monthShortArray) {
        this.check_orphaned();
        this.arraySetterHelper(monthShortArray, CTRImpl.MONTHSHORT$20);
    }
    
    @Override
    public void setMonthShortArray(final int i, final CTEmpty monthShort) {
        this.generatedSetterHelperImpl(monthShort, CTRImpl.MONTHSHORT$20, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewMonthShort(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.MONTHSHORT$20, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewMonthShort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.MONTHSHORT$20);
            return target;
        }
    }
    
    @Override
    public void removeMonthShort(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.MONTHSHORT$20, i);
        }
    }
    
    @Override
    public List<CTEmpty> getYearShortList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class YearShortList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getYearShortArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getYearShortArray(i);
                    CTRImpl.this.setYearShortArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewYearShort(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getYearShortArray(i);
                    CTRImpl.this.removeYearShort(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfYearShortArray();
                }
            }
            return new YearShortList();
        }
    }
    
    @Override
    public CTEmpty[] getYearShortArray() {
        return this.getXmlObjectArray(CTRImpl.YEARSHORT$22, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getYearShortArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.YEARSHORT$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfYearShortArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.YEARSHORT$22);
        }
    }
    
    @Override
    public void setYearShortArray(final CTEmpty[] yearShortArray) {
        this.check_orphaned();
        this.arraySetterHelper(yearShortArray, CTRImpl.YEARSHORT$22);
    }
    
    @Override
    public void setYearShortArray(final int i, final CTEmpty yearShort) {
        this.generatedSetterHelperImpl(yearShort, CTRImpl.YEARSHORT$22, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewYearShort(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.YEARSHORT$22, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewYearShort() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.YEARSHORT$22);
            return target;
        }
    }
    
    @Override
    public void removeYearShort(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.YEARSHORT$22, i);
        }
    }
    
    @Override
    public List<CTEmpty> getDayLongList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DayLongList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getDayLongArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getDayLongArray(i);
                    CTRImpl.this.setDayLongArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewDayLong(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getDayLongArray(i);
                    CTRImpl.this.removeDayLong(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfDayLongArray();
                }
            }
            return new DayLongList();
        }
    }
    
    @Override
    public CTEmpty[] getDayLongArray() {
        return this.getXmlObjectArray(CTRImpl.DAYLONG$24, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getDayLongArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.DAYLONG$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDayLongArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.DAYLONG$24);
        }
    }
    
    @Override
    public void setDayLongArray(final CTEmpty[] dayLongArray) {
        this.check_orphaned();
        this.arraySetterHelper(dayLongArray, CTRImpl.DAYLONG$24);
    }
    
    @Override
    public void setDayLongArray(final int i, final CTEmpty dayLong) {
        this.generatedSetterHelperImpl(dayLong, CTRImpl.DAYLONG$24, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewDayLong(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.DAYLONG$24, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewDayLong() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.DAYLONG$24);
            return target;
        }
    }
    
    @Override
    public void removeDayLong(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.DAYLONG$24, i);
        }
    }
    
    @Override
    public List<CTEmpty> getMonthLongList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class MonthLongList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getMonthLongArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getMonthLongArray(i);
                    CTRImpl.this.setMonthLongArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewMonthLong(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getMonthLongArray(i);
                    CTRImpl.this.removeMonthLong(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfMonthLongArray();
                }
            }
            return new MonthLongList();
        }
    }
    
    @Override
    public CTEmpty[] getMonthLongArray() {
        return this.getXmlObjectArray(CTRImpl.MONTHLONG$26, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getMonthLongArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.MONTHLONG$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfMonthLongArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.MONTHLONG$26);
        }
    }
    
    @Override
    public void setMonthLongArray(final CTEmpty[] monthLongArray) {
        this.check_orphaned();
        this.arraySetterHelper(monthLongArray, CTRImpl.MONTHLONG$26);
    }
    
    @Override
    public void setMonthLongArray(final int i, final CTEmpty monthLong) {
        this.generatedSetterHelperImpl(monthLong, CTRImpl.MONTHLONG$26, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewMonthLong(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.MONTHLONG$26, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewMonthLong() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.MONTHLONG$26);
            return target;
        }
    }
    
    @Override
    public void removeMonthLong(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.MONTHLONG$26, i);
        }
    }
    
    @Override
    public List<CTEmpty> getYearLongList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class YearLongList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getYearLongArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getYearLongArray(i);
                    CTRImpl.this.setYearLongArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewYearLong(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getYearLongArray(i);
                    CTRImpl.this.removeYearLong(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfYearLongArray();
                }
            }
            return new YearLongList();
        }
    }
    
    @Override
    public CTEmpty[] getYearLongArray() {
        return this.getXmlObjectArray(CTRImpl.YEARLONG$28, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getYearLongArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.YEARLONG$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfYearLongArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.YEARLONG$28);
        }
    }
    
    @Override
    public void setYearLongArray(final CTEmpty[] yearLongArray) {
        this.check_orphaned();
        this.arraySetterHelper(yearLongArray, CTRImpl.YEARLONG$28);
    }
    
    @Override
    public void setYearLongArray(final int i, final CTEmpty yearLong) {
        this.generatedSetterHelperImpl(yearLong, CTRImpl.YEARLONG$28, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewYearLong(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.YEARLONG$28, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewYearLong() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.YEARLONG$28);
            return target;
        }
    }
    
    @Override
    public void removeYearLong(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.YEARLONG$28, i);
        }
    }
    
    @Override
    public List<CTEmpty> getAnnotationRefList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnnotationRefList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getAnnotationRefArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getAnnotationRefArray(i);
                    CTRImpl.this.setAnnotationRefArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewAnnotationRef(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getAnnotationRefArray(i);
                    CTRImpl.this.removeAnnotationRef(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfAnnotationRefArray();
                }
            }
            return new AnnotationRefList();
        }
    }
    
    @Override
    public CTEmpty[] getAnnotationRefArray() {
        return this.getXmlObjectArray(CTRImpl.ANNOTATIONREF$30, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getAnnotationRefArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.ANNOTATIONREF$30, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnnotationRefArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.ANNOTATIONREF$30);
        }
    }
    
    @Override
    public void setAnnotationRefArray(final CTEmpty[] annotationRefArray) {
        this.check_orphaned();
        this.arraySetterHelper(annotationRefArray, CTRImpl.ANNOTATIONREF$30);
    }
    
    @Override
    public void setAnnotationRefArray(final int i, final CTEmpty annotationRef) {
        this.generatedSetterHelperImpl(annotationRef, CTRImpl.ANNOTATIONREF$30, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewAnnotationRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.ANNOTATIONREF$30, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewAnnotationRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.ANNOTATIONREF$30);
            return target;
        }
    }
    
    @Override
    public void removeAnnotationRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.ANNOTATIONREF$30, i);
        }
    }
    
    @Override
    public List<CTEmpty> getFootnoteRefList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FootnoteRefList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getFootnoteRefArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getFootnoteRefArray(i);
                    CTRImpl.this.setFootnoteRefArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewFootnoteRef(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getFootnoteRefArray(i);
                    CTRImpl.this.removeFootnoteRef(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfFootnoteRefArray();
                }
            }
            return new FootnoteRefList();
        }
    }
    
    @Override
    public CTEmpty[] getFootnoteRefArray() {
        return this.getXmlObjectArray(CTRImpl.FOOTNOTEREF$32, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getFootnoteRefArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.FOOTNOTEREF$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFootnoteRefArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.FOOTNOTEREF$32);
        }
    }
    
    @Override
    public void setFootnoteRefArray(final CTEmpty[] footnoteRefArray) {
        this.check_orphaned();
        this.arraySetterHelper(footnoteRefArray, CTRImpl.FOOTNOTEREF$32);
    }
    
    @Override
    public void setFootnoteRefArray(final int i, final CTEmpty footnoteRef) {
        this.generatedSetterHelperImpl(footnoteRef, CTRImpl.FOOTNOTEREF$32, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewFootnoteRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.FOOTNOTEREF$32, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewFootnoteRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.FOOTNOTEREF$32);
            return target;
        }
    }
    
    @Override
    public void removeFootnoteRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.FOOTNOTEREF$32, i);
        }
    }
    
    @Override
    public List<CTEmpty> getEndnoteRefList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EndnoteRefList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getEndnoteRefArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getEndnoteRefArray(i);
                    CTRImpl.this.setEndnoteRefArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewEndnoteRef(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getEndnoteRefArray(i);
                    CTRImpl.this.removeEndnoteRef(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfEndnoteRefArray();
                }
            }
            return new EndnoteRefList();
        }
    }
    
    @Override
    public CTEmpty[] getEndnoteRefArray() {
        return this.getXmlObjectArray(CTRImpl.ENDNOTEREF$34, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getEndnoteRefArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.ENDNOTEREF$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEndnoteRefArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.ENDNOTEREF$34);
        }
    }
    
    @Override
    public void setEndnoteRefArray(final CTEmpty[] endnoteRefArray) {
        this.check_orphaned();
        this.arraySetterHelper(endnoteRefArray, CTRImpl.ENDNOTEREF$34);
    }
    
    @Override
    public void setEndnoteRefArray(final int i, final CTEmpty endnoteRef) {
        this.generatedSetterHelperImpl(endnoteRef, CTRImpl.ENDNOTEREF$34, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewEndnoteRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.ENDNOTEREF$34, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewEndnoteRef() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.ENDNOTEREF$34);
            return target;
        }
    }
    
    @Override
    public void removeEndnoteRef(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.ENDNOTEREF$34, i);
        }
    }
    
    @Override
    public List<CTEmpty> getSeparatorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SeparatorList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getSeparatorArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getSeparatorArray(i);
                    CTRImpl.this.setSeparatorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewSeparator(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getSeparatorArray(i);
                    CTRImpl.this.removeSeparator(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfSeparatorArray();
                }
            }
            return new SeparatorList();
        }
    }
    
    @Override
    public CTEmpty[] getSeparatorArray() {
        return this.getXmlObjectArray(CTRImpl.SEPARATOR$36, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getSeparatorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.SEPARATOR$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSeparatorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.SEPARATOR$36);
        }
    }
    
    @Override
    public void setSeparatorArray(final CTEmpty[] separatorArray) {
        this.check_orphaned();
        this.arraySetterHelper(separatorArray, CTRImpl.SEPARATOR$36);
    }
    
    @Override
    public void setSeparatorArray(final int i, final CTEmpty separator) {
        this.generatedSetterHelperImpl(separator, CTRImpl.SEPARATOR$36, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewSeparator(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.SEPARATOR$36, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.SEPARATOR$36);
            return target;
        }
    }
    
    @Override
    public void removeSeparator(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.SEPARATOR$36, i);
        }
    }
    
    @Override
    public List<CTEmpty> getContinuationSeparatorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ContinuationSeparatorList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getContinuationSeparatorArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getContinuationSeparatorArray(i);
                    CTRImpl.this.setContinuationSeparatorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewContinuationSeparator(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getContinuationSeparatorArray(i);
                    CTRImpl.this.removeContinuationSeparator(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfContinuationSeparatorArray();
                }
            }
            return new ContinuationSeparatorList();
        }
    }
    
    @Override
    public CTEmpty[] getContinuationSeparatorArray() {
        return this.getXmlObjectArray(CTRImpl.CONTINUATIONSEPARATOR$38, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getContinuationSeparatorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.CONTINUATIONSEPARATOR$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfContinuationSeparatorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.CONTINUATIONSEPARATOR$38);
        }
    }
    
    @Override
    public void setContinuationSeparatorArray(final CTEmpty[] continuationSeparatorArray) {
        this.check_orphaned();
        this.arraySetterHelper(continuationSeparatorArray, CTRImpl.CONTINUATIONSEPARATOR$38);
    }
    
    @Override
    public void setContinuationSeparatorArray(final int i, final CTEmpty continuationSeparator) {
        this.generatedSetterHelperImpl(continuationSeparator, CTRImpl.CONTINUATIONSEPARATOR$38, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewContinuationSeparator(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.CONTINUATIONSEPARATOR$38, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewContinuationSeparator() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.CONTINUATIONSEPARATOR$38);
            return target;
        }
    }
    
    @Override
    public void removeContinuationSeparator(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.CONTINUATIONSEPARATOR$38, i);
        }
    }
    
    @Override
    public List<CTSym> getSymList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SymList extends AbstractList<CTSym>
            {
                @Override
                public CTSym get(final int i) {
                    return CTRImpl.this.getSymArray(i);
                }
                
                @Override
                public CTSym set(final int i, final CTSym o) {
                    final CTSym old = CTRImpl.this.getSymArray(i);
                    CTRImpl.this.setSymArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSym o) {
                    CTRImpl.this.insertNewSym(i).set(o);
                }
                
                @Override
                public CTSym remove(final int i) {
                    final CTSym old = CTRImpl.this.getSymArray(i);
                    CTRImpl.this.removeSym(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfSymArray();
                }
            }
            return new SymList();
        }
    }
    
    @Override
    public CTSym[] getSymArray() {
        return this.getXmlObjectArray(CTRImpl.SYM$40, new CTSym[0]);
    }
    
    @Override
    public CTSym getSymArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSym target = null;
            target = (CTSym)this.get_store().find_element_user(CTRImpl.SYM$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSymArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.SYM$40);
        }
    }
    
    @Override
    public void setSymArray(final CTSym[] symArray) {
        this.check_orphaned();
        this.arraySetterHelper(symArray, CTRImpl.SYM$40);
    }
    
    @Override
    public void setSymArray(final int i, final CTSym sym) {
        this.generatedSetterHelperImpl(sym, CTRImpl.SYM$40, i, (short)2);
    }
    
    @Override
    public CTSym insertNewSym(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSym target = null;
            target = (CTSym)this.get_store().insert_element_user(CTRImpl.SYM$40, i);
            return target;
        }
    }
    
    @Override
    public CTSym addNewSym() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSym target = null;
            target = (CTSym)this.get_store().add_element_user(CTRImpl.SYM$40);
            return target;
        }
    }
    
    @Override
    public void removeSym(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.SYM$40, i);
        }
    }
    
    @Override
    public List<CTEmpty> getPgNumList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PgNumList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getPgNumArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getPgNumArray(i);
                    CTRImpl.this.setPgNumArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewPgNum(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getPgNumArray(i);
                    CTRImpl.this.removePgNum(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfPgNumArray();
                }
            }
            return new PgNumList();
        }
    }
    
    @Override
    public CTEmpty[] getPgNumArray() {
        return this.getXmlObjectArray(CTRImpl.PGNUM$42, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getPgNumArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.PGNUM$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPgNumArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.PGNUM$42);
        }
    }
    
    @Override
    public void setPgNumArray(final CTEmpty[] pgNumArray) {
        this.check_orphaned();
        this.arraySetterHelper(pgNumArray, CTRImpl.PGNUM$42);
    }
    
    @Override
    public void setPgNumArray(final int i, final CTEmpty pgNum) {
        this.generatedSetterHelperImpl(pgNum, CTRImpl.PGNUM$42, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewPgNum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.PGNUM$42, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewPgNum() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.PGNUM$42);
            return target;
        }
    }
    
    @Override
    public void removePgNum(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.PGNUM$42, i);
        }
    }
    
    @Override
    public List<CTEmpty> getCrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CrList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getCrArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getCrArray(i);
                    CTRImpl.this.setCrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewCr(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getCrArray(i);
                    CTRImpl.this.removeCr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfCrArray();
                }
            }
            return new CrList();
        }
    }
    
    @Override
    public CTEmpty[] getCrArray() {
        return this.getXmlObjectArray(CTRImpl.CR$44, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getCrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.CR$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.CR$44);
        }
    }
    
    @Override
    public void setCrArray(final CTEmpty[] crArray) {
        this.check_orphaned();
        this.arraySetterHelper(crArray, CTRImpl.CR$44);
    }
    
    @Override
    public void setCrArray(final int i, final CTEmpty cr) {
        this.generatedSetterHelperImpl(cr, CTRImpl.CR$44, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewCr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.CR$44, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewCr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.CR$44);
            return target;
        }
    }
    
    @Override
    public void removeCr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.CR$44, i);
        }
    }
    
    @Override
    public List<CTEmpty> getTabList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TabList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getTabArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getTabArray(i);
                    CTRImpl.this.setTabArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewTab(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getTabArray(i);
                    CTRImpl.this.removeTab(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfTabArray();
                }
            }
            return new TabList();
        }
    }
    
    @Override
    public CTEmpty[] getTabArray() {
        return this.getXmlObjectArray(CTRImpl.TAB$46, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getTabArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.TAB$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTabArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.TAB$46);
        }
    }
    
    @Override
    public void setTabArray(final CTEmpty[] tabArray) {
        this.check_orphaned();
        this.arraySetterHelper(tabArray, CTRImpl.TAB$46);
    }
    
    @Override
    public void setTabArray(final int i, final CTEmpty tab) {
        this.generatedSetterHelperImpl(tab, CTRImpl.TAB$46, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewTab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.TAB$46, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewTab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.TAB$46);
            return target;
        }
    }
    
    @Override
    public void removeTab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.TAB$46, i);
        }
    }
    
    @Override
    public List<CTObject> getObjectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ObjectList extends AbstractList<CTObject>
            {
                @Override
                public CTObject get(final int i) {
                    return CTRImpl.this.getObjectArray(i);
                }
                
                @Override
                public CTObject set(final int i, final CTObject o) {
                    final CTObject old = CTRImpl.this.getObjectArray(i);
                    CTRImpl.this.setObjectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTObject o) {
                    CTRImpl.this.insertNewObject(i).set(o);
                }
                
                @Override
                public CTObject remove(final int i) {
                    final CTObject old = CTRImpl.this.getObjectArray(i);
                    CTRImpl.this.removeObject(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfObjectArray();
                }
            }
            return new ObjectList();
        }
    }
    
    @Override
    public CTObject[] getObjectArray() {
        return this.getXmlObjectArray(CTRImpl.OBJECT$48, new CTObject[0]);
    }
    
    @Override
    public CTObject getObjectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObject target = null;
            target = (CTObject)this.get_store().find_element_user(CTRImpl.OBJECT$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfObjectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.OBJECT$48);
        }
    }
    
    @Override
    public void setObjectArray(final CTObject[] objectArray) {
        this.check_orphaned();
        this.arraySetterHelper(objectArray, CTRImpl.OBJECT$48);
    }
    
    @Override
    public void setObjectArray(final int i, final CTObject object) {
        this.generatedSetterHelperImpl(object, CTRImpl.OBJECT$48, i, (short)2);
    }
    
    @Override
    public CTObject insertNewObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObject target = null;
            target = (CTObject)this.get_store().insert_element_user(CTRImpl.OBJECT$48, i);
            return target;
        }
    }
    
    @Override
    public CTObject addNewObject() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObject target = null;
            target = (CTObject)this.get_store().add_element_user(CTRImpl.OBJECT$48);
            return target;
        }
    }
    
    @Override
    public void removeObject(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.OBJECT$48, i);
        }
    }
    
    @Override
    public List<CTPicture> getPictList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PictList extends AbstractList<CTPicture>
            {
                @Override
                public CTPicture get(final int i) {
                    return CTRImpl.this.getPictArray(i);
                }
                
                @Override
                public CTPicture set(final int i, final CTPicture o) {
                    final CTPicture old = CTRImpl.this.getPictArray(i);
                    CTRImpl.this.setPictArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPicture o) {
                    CTRImpl.this.insertNewPict(i).set(o);
                }
                
                @Override
                public CTPicture remove(final int i) {
                    final CTPicture old = CTRImpl.this.getPictArray(i);
                    CTRImpl.this.removePict(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfPictArray();
                }
            }
            return new PictList();
        }
    }
    
    @Override
    public CTPicture[] getPictArray() {
        return this.getXmlObjectArray(CTRImpl.PICT$50, new CTPicture[0]);
    }
    
    @Override
    public CTPicture getPictArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().find_element_user(CTRImpl.PICT$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPictArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.PICT$50);
        }
    }
    
    @Override
    public void setPictArray(final CTPicture[] pictArray) {
        this.check_orphaned();
        this.arraySetterHelper(pictArray, CTRImpl.PICT$50);
    }
    
    @Override
    public void setPictArray(final int i, final CTPicture pict) {
        this.generatedSetterHelperImpl(pict, CTRImpl.PICT$50, i, (short)2);
    }
    
    @Override
    public CTPicture insertNewPict(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().insert_element_user(CTRImpl.PICT$50, i);
            return target;
        }
    }
    
    @Override
    public CTPicture addNewPict() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPicture target = null;
            target = (CTPicture)this.get_store().add_element_user(CTRImpl.PICT$50);
            return target;
        }
    }
    
    @Override
    public void removePict(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.PICT$50, i);
        }
    }
    
    @Override
    public List<CTFldChar> getFldCharList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FldCharList extends AbstractList<CTFldChar>
            {
                @Override
                public CTFldChar get(final int i) {
                    return CTRImpl.this.getFldCharArray(i);
                }
                
                @Override
                public CTFldChar set(final int i, final CTFldChar o) {
                    final CTFldChar old = CTRImpl.this.getFldCharArray(i);
                    CTRImpl.this.setFldCharArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFldChar o) {
                    CTRImpl.this.insertNewFldChar(i).set(o);
                }
                
                @Override
                public CTFldChar remove(final int i) {
                    final CTFldChar old = CTRImpl.this.getFldCharArray(i);
                    CTRImpl.this.removeFldChar(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfFldCharArray();
                }
            }
            return new FldCharList();
        }
    }
    
    @Override
    public CTFldChar[] getFldCharArray() {
        return this.getXmlObjectArray(CTRImpl.FLDCHAR$52, new CTFldChar[0]);
    }
    
    @Override
    public CTFldChar getFldCharArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFldChar target = null;
            target = (CTFldChar)this.get_store().find_element_user(CTRImpl.FLDCHAR$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFldCharArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.FLDCHAR$52);
        }
    }
    
    @Override
    public void setFldCharArray(final CTFldChar[] fldCharArray) {
        this.check_orphaned();
        this.arraySetterHelper(fldCharArray, CTRImpl.FLDCHAR$52);
    }
    
    @Override
    public void setFldCharArray(final int i, final CTFldChar fldChar) {
        this.generatedSetterHelperImpl(fldChar, CTRImpl.FLDCHAR$52, i, (short)2);
    }
    
    @Override
    public CTFldChar insertNewFldChar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFldChar target = null;
            target = (CTFldChar)this.get_store().insert_element_user(CTRImpl.FLDCHAR$52, i);
            return target;
        }
    }
    
    @Override
    public CTFldChar addNewFldChar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFldChar target = null;
            target = (CTFldChar)this.get_store().add_element_user(CTRImpl.FLDCHAR$52);
            return target;
        }
    }
    
    @Override
    public void removeFldChar(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.FLDCHAR$52, i);
        }
    }
    
    @Override
    public List<CTRuby> getRubyList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RubyList extends AbstractList<CTRuby>
            {
                @Override
                public CTRuby get(final int i) {
                    return CTRImpl.this.getRubyArray(i);
                }
                
                @Override
                public CTRuby set(final int i, final CTRuby o) {
                    final CTRuby old = CTRImpl.this.getRubyArray(i);
                    CTRImpl.this.setRubyArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTRuby o) {
                    CTRImpl.this.insertNewRuby(i).set(o);
                }
                
                @Override
                public CTRuby remove(final int i) {
                    final CTRuby old = CTRImpl.this.getRubyArray(i);
                    CTRImpl.this.removeRuby(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfRubyArray();
                }
            }
            return new RubyList();
        }
    }
    
    @Override
    public CTRuby[] getRubyArray() {
        return this.getXmlObjectArray(CTRImpl.RUBY$54, new CTRuby[0]);
    }
    
    @Override
    public CTRuby getRubyArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRuby target = null;
            target = (CTRuby)this.get_store().find_element_user(CTRImpl.RUBY$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRubyArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.RUBY$54);
        }
    }
    
    @Override
    public void setRubyArray(final CTRuby[] rubyArray) {
        this.check_orphaned();
        this.arraySetterHelper(rubyArray, CTRImpl.RUBY$54);
    }
    
    @Override
    public void setRubyArray(final int i, final CTRuby ruby) {
        this.generatedSetterHelperImpl(ruby, CTRImpl.RUBY$54, i, (short)2);
    }
    
    @Override
    public CTRuby insertNewRuby(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRuby target = null;
            target = (CTRuby)this.get_store().insert_element_user(CTRImpl.RUBY$54, i);
            return target;
        }
    }
    
    @Override
    public CTRuby addNewRuby() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRuby target = null;
            target = (CTRuby)this.get_store().add_element_user(CTRImpl.RUBY$54);
            return target;
        }
    }
    
    @Override
    public void removeRuby(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.RUBY$54, i);
        }
    }
    
    @Override
    public List<CTFtnEdnRef> getFootnoteReferenceList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FootnoteReferenceList extends AbstractList<CTFtnEdnRef>
            {
                @Override
                public CTFtnEdnRef get(final int i) {
                    return CTRImpl.this.getFootnoteReferenceArray(i);
                }
                
                @Override
                public CTFtnEdnRef set(final int i, final CTFtnEdnRef o) {
                    final CTFtnEdnRef old = CTRImpl.this.getFootnoteReferenceArray(i);
                    CTRImpl.this.setFootnoteReferenceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFtnEdnRef o) {
                    CTRImpl.this.insertNewFootnoteReference(i).set(o);
                }
                
                @Override
                public CTFtnEdnRef remove(final int i) {
                    final CTFtnEdnRef old = CTRImpl.this.getFootnoteReferenceArray(i);
                    CTRImpl.this.removeFootnoteReference(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfFootnoteReferenceArray();
                }
            }
            return new FootnoteReferenceList();
        }
    }
    
    @Override
    public CTFtnEdnRef[] getFootnoteReferenceArray() {
        return this.getXmlObjectArray(CTRImpl.FOOTNOTEREFERENCE$56, new CTFtnEdnRef[0]);
    }
    
    @Override
    public CTFtnEdnRef getFootnoteReferenceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdnRef target = null;
            target = (CTFtnEdnRef)this.get_store().find_element_user(CTRImpl.FOOTNOTEREFERENCE$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFootnoteReferenceArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.FOOTNOTEREFERENCE$56);
        }
    }
    
    @Override
    public void setFootnoteReferenceArray(final CTFtnEdnRef[] footnoteReferenceArray) {
        this.check_orphaned();
        this.arraySetterHelper(footnoteReferenceArray, CTRImpl.FOOTNOTEREFERENCE$56);
    }
    
    @Override
    public void setFootnoteReferenceArray(final int i, final CTFtnEdnRef footnoteReference) {
        this.generatedSetterHelperImpl(footnoteReference, CTRImpl.FOOTNOTEREFERENCE$56, i, (short)2);
    }
    
    @Override
    public CTFtnEdnRef insertNewFootnoteReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdnRef target = null;
            target = (CTFtnEdnRef)this.get_store().insert_element_user(CTRImpl.FOOTNOTEREFERENCE$56, i);
            return target;
        }
    }
    
    @Override
    public CTFtnEdnRef addNewFootnoteReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdnRef target = null;
            target = (CTFtnEdnRef)this.get_store().add_element_user(CTRImpl.FOOTNOTEREFERENCE$56);
            return target;
        }
    }
    
    @Override
    public void removeFootnoteReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.FOOTNOTEREFERENCE$56, i);
        }
    }
    
    @Override
    public List<CTFtnEdnRef> getEndnoteReferenceList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EndnoteReferenceList extends AbstractList<CTFtnEdnRef>
            {
                @Override
                public CTFtnEdnRef get(final int i) {
                    return CTRImpl.this.getEndnoteReferenceArray(i);
                }
                
                @Override
                public CTFtnEdnRef set(final int i, final CTFtnEdnRef o) {
                    final CTFtnEdnRef old = CTRImpl.this.getEndnoteReferenceArray(i);
                    CTRImpl.this.setEndnoteReferenceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFtnEdnRef o) {
                    CTRImpl.this.insertNewEndnoteReference(i).set(o);
                }
                
                @Override
                public CTFtnEdnRef remove(final int i) {
                    final CTFtnEdnRef old = CTRImpl.this.getEndnoteReferenceArray(i);
                    CTRImpl.this.removeEndnoteReference(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfEndnoteReferenceArray();
                }
            }
            return new EndnoteReferenceList();
        }
    }
    
    @Override
    public CTFtnEdnRef[] getEndnoteReferenceArray() {
        return this.getXmlObjectArray(CTRImpl.ENDNOTEREFERENCE$58, new CTFtnEdnRef[0]);
    }
    
    @Override
    public CTFtnEdnRef getEndnoteReferenceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdnRef target = null;
            target = (CTFtnEdnRef)this.get_store().find_element_user(CTRImpl.ENDNOTEREFERENCE$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEndnoteReferenceArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.ENDNOTEREFERENCE$58);
        }
    }
    
    @Override
    public void setEndnoteReferenceArray(final CTFtnEdnRef[] endnoteReferenceArray) {
        this.check_orphaned();
        this.arraySetterHelper(endnoteReferenceArray, CTRImpl.ENDNOTEREFERENCE$58);
    }
    
    @Override
    public void setEndnoteReferenceArray(final int i, final CTFtnEdnRef endnoteReference) {
        this.generatedSetterHelperImpl(endnoteReference, CTRImpl.ENDNOTEREFERENCE$58, i, (short)2);
    }
    
    @Override
    public CTFtnEdnRef insertNewEndnoteReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdnRef target = null;
            target = (CTFtnEdnRef)this.get_store().insert_element_user(CTRImpl.ENDNOTEREFERENCE$58, i);
            return target;
        }
    }
    
    @Override
    public CTFtnEdnRef addNewEndnoteReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnEdnRef target = null;
            target = (CTFtnEdnRef)this.get_store().add_element_user(CTRImpl.ENDNOTEREFERENCE$58);
            return target;
        }
    }
    
    @Override
    public void removeEndnoteReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.ENDNOTEREFERENCE$58, i);
        }
    }
    
    @Override
    public List<CTMarkup> getCommentReferenceList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CommentReferenceList extends AbstractList<CTMarkup>
            {
                @Override
                public CTMarkup get(final int i) {
                    return CTRImpl.this.getCommentReferenceArray(i);
                }
                
                @Override
                public CTMarkup set(final int i, final CTMarkup o) {
                    final CTMarkup old = CTRImpl.this.getCommentReferenceArray(i);
                    CTRImpl.this.setCommentReferenceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTMarkup o) {
                    CTRImpl.this.insertNewCommentReference(i).set(o);
                }
                
                @Override
                public CTMarkup remove(final int i) {
                    final CTMarkup old = CTRImpl.this.getCommentReferenceArray(i);
                    CTRImpl.this.removeCommentReference(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfCommentReferenceArray();
                }
            }
            return new CommentReferenceList();
        }
    }
    
    @Override
    public CTMarkup[] getCommentReferenceArray() {
        return this.getXmlObjectArray(CTRImpl.COMMENTREFERENCE$60, new CTMarkup[0]);
    }
    
    @Override
    public CTMarkup getCommentReferenceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().find_element_user(CTRImpl.COMMENTREFERENCE$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCommentReferenceArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.COMMENTREFERENCE$60);
        }
    }
    
    @Override
    public void setCommentReferenceArray(final CTMarkup[] commentReferenceArray) {
        this.check_orphaned();
        this.arraySetterHelper(commentReferenceArray, CTRImpl.COMMENTREFERENCE$60);
    }
    
    @Override
    public void setCommentReferenceArray(final int i, final CTMarkup commentReference) {
        this.generatedSetterHelperImpl(commentReference, CTRImpl.COMMENTREFERENCE$60, i, (short)2);
    }
    
    @Override
    public CTMarkup insertNewCommentReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().insert_element_user(CTRImpl.COMMENTREFERENCE$60, i);
            return target;
        }
    }
    
    @Override
    public CTMarkup addNewCommentReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTMarkup target = null;
            target = (CTMarkup)this.get_store().add_element_user(CTRImpl.COMMENTREFERENCE$60);
            return target;
        }
    }
    
    @Override
    public void removeCommentReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.COMMENTREFERENCE$60, i);
        }
    }
    
    @Override
    public List<CTDrawing> getDrawingList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DrawingList extends AbstractList<CTDrawing>
            {
                @Override
                public CTDrawing get(final int i) {
                    return CTRImpl.this.getDrawingArray(i);
                }
                
                @Override
                public CTDrawing set(final int i, final CTDrawing o) {
                    final CTDrawing old = CTRImpl.this.getDrawingArray(i);
                    CTRImpl.this.setDrawingArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTDrawing o) {
                    CTRImpl.this.insertNewDrawing(i).set(o);
                }
                
                @Override
                public CTDrawing remove(final int i) {
                    final CTDrawing old = CTRImpl.this.getDrawingArray(i);
                    CTRImpl.this.removeDrawing(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfDrawingArray();
                }
            }
            return new DrawingList();
        }
    }
    
    @Override
    public CTDrawing[] getDrawingArray() {
        return this.getXmlObjectArray(CTRImpl.DRAWING$62, new CTDrawing[0]);
    }
    
    @Override
    public CTDrawing getDrawingArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().find_element_user(CTRImpl.DRAWING$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDrawingArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.DRAWING$62);
        }
    }
    
    @Override
    public void setDrawingArray(final CTDrawing[] drawingArray) {
        this.check_orphaned();
        this.arraySetterHelper(drawingArray, CTRImpl.DRAWING$62);
    }
    
    @Override
    public void setDrawingArray(final int i, final CTDrawing drawing) {
        this.generatedSetterHelperImpl(drawing, CTRImpl.DRAWING$62, i, (short)2);
    }
    
    @Override
    public CTDrawing insertNewDrawing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().insert_element_user(CTRImpl.DRAWING$62, i);
            return target;
        }
    }
    
    @Override
    public CTDrawing addNewDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().add_element_user(CTRImpl.DRAWING$62);
            return target;
        }
    }
    
    @Override
    public void removeDrawing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.DRAWING$62, i);
        }
    }
    
    @Override
    public List<CTPTab> getPtabList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PtabList extends AbstractList<CTPTab>
            {
                @Override
                public CTPTab get(final int i) {
                    return CTRImpl.this.getPtabArray(i);
                }
                
                @Override
                public CTPTab set(final int i, final CTPTab o) {
                    final CTPTab old = CTRImpl.this.getPtabArray(i);
                    CTRImpl.this.setPtabArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTPTab o) {
                    CTRImpl.this.insertNewPtab(i).set(o);
                }
                
                @Override
                public CTPTab remove(final int i) {
                    final CTPTab old = CTRImpl.this.getPtabArray(i);
                    CTRImpl.this.removePtab(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfPtabArray();
                }
            }
            return new PtabList();
        }
    }
    
    @Override
    public CTPTab[] getPtabArray() {
        return this.getXmlObjectArray(CTRImpl.PTAB$64, new CTPTab[0]);
    }
    
    @Override
    public CTPTab getPtabArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPTab target = null;
            target = (CTPTab)this.get_store().find_element_user(CTRImpl.PTAB$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPtabArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.PTAB$64);
        }
    }
    
    @Override
    public void setPtabArray(final CTPTab[] ptabArray) {
        this.check_orphaned();
        this.arraySetterHelper(ptabArray, CTRImpl.PTAB$64);
    }
    
    @Override
    public void setPtabArray(final int i, final CTPTab ptab) {
        this.generatedSetterHelperImpl(ptab, CTRImpl.PTAB$64, i, (short)2);
    }
    
    @Override
    public CTPTab insertNewPtab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPTab target = null;
            target = (CTPTab)this.get_store().insert_element_user(CTRImpl.PTAB$64, i);
            return target;
        }
    }
    
    @Override
    public CTPTab addNewPtab() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPTab target = null;
            target = (CTPTab)this.get_store().add_element_user(CTRImpl.PTAB$64);
            return target;
        }
    }
    
    @Override
    public void removePtab(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.PTAB$64, i);
        }
    }
    
    @Override
    public List<CTEmpty> getLastRenderedPageBreakList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LastRenderedPageBreakList extends AbstractList<CTEmpty>
            {
                @Override
                public CTEmpty get(final int i) {
                    return CTRImpl.this.getLastRenderedPageBreakArray(i);
                }
                
                @Override
                public CTEmpty set(final int i, final CTEmpty o) {
                    final CTEmpty old = CTRImpl.this.getLastRenderedPageBreakArray(i);
                    CTRImpl.this.setLastRenderedPageBreakArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmpty o) {
                    CTRImpl.this.insertNewLastRenderedPageBreak(i).set(o);
                }
                
                @Override
                public CTEmpty remove(final int i) {
                    final CTEmpty old = CTRImpl.this.getLastRenderedPageBreakArray(i);
                    CTRImpl.this.removeLastRenderedPageBreak(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRImpl.this.sizeOfLastRenderedPageBreakArray();
                }
            }
            return new LastRenderedPageBreakList();
        }
    }
    
    @Override
    public CTEmpty[] getLastRenderedPageBreakArray() {
        return this.getXmlObjectArray(CTRImpl.LASTRENDEREDPAGEBREAK$66, new CTEmpty[0]);
    }
    
    @Override
    public CTEmpty getLastRenderedPageBreakArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTRImpl.LASTRENDEREDPAGEBREAK$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLastRenderedPageBreakArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRImpl.LASTRENDEREDPAGEBREAK$66);
        }
    }
    
    @Override
    public void setLastRenderedPageBreakArray(final CTEmpty[] lastRenderedPageBreakArray) {
        this.check_orphaned();
        this.arraySetterHelper(lastRenderedPageBreakArray, CTRImpl.LASTRENDEREDPAGEBREAK$66);
    }
    
    @Override
    public void setLastRenderedPageBreakArray(final int i, final CTEmpty lastRenderedPageBreak) {
        this.generatedSetterHelperImpl(lastRenderedPageBreak, CTRImpl.LASTRENDEREDPAGEBREAK$66, i, (short)2);
    }
    
    @Override
    public CTEmpty insertNewLastRenderedPageBreak(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().insert_element_user(CTRImpl.LASTRENDEREDPAGEBREAK$66, i);
            return target;
        }
    }
    
    @Override
    public CTEmpty addNewLastRenderedPageBreak() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTRImpl.LASTRENDEREDPAGEBREAK$66);
            return target;
        }
    }
    
    @Override
    public void removeLastRenderedPageBreak(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRImpl.LASTRENDEREDPAGEBREAK$66, i);
        }
    }
    
    @Override
    public byte[] getRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRImpl.RSIDRPR$68);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTRImpl.RSIDRPR$68);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRImpl.RSIDRPR$68) != null;
        }
    }
    
    @Override
    public void setRsidRPr(final byte[] rsidRPr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRImpl.RSIDRPR$68);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRImpl.RSIDRPR$68);
            }
            target.setByteArrayValue(rsidRPr);
        }
    }
    
    @Override
    public void xsetRsidRPr(final STLongHexNumber rsidRPr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTRImpl.RSIDRPR$68);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTRImpl.RSIDRPR$68);
            }
            target.set(rsidRPr);
        }
    }
    
    @Override
    public void unsetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRImpl.RSIDRPR$68);
        }
    }
    
    @Override
    public byte[] getRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRImpl.RSIDDEL$70);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTRImpl.RSIDDEL$70);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRImpl.RSIDDEL$70) != null;
        }
    }
    
    @Override
    public void setRsidDel(final byte[] rsidDel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRImpl.RSIDDEL$70);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRImpl.RSIDDEL$70);
            }
            target.setByteArrayValue(rsidDel);
        }
    }
    
    @Override
    public void xsetRsidDel(final STLongHexNumber rsidDel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTRImpl.RSIDDEL$70);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTRImpl.RSIDDEL$70);
            }
            target.set(rsidDel);
        }
    }
    
    @Override
    public void unsetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRImpl.RSIDDEL$70);
        }
    }
    
    @Override
    public byte[] getRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRImpl.RSIDR$72);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTRImpl.RSIDR$72);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTRImpl.RSIDR$72) != null;
        }
    }
    
    @Override
    public void setRsidR(final byte[] rsidR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTRImpl.RSIDR$72);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTRImpl.RSIDR$72);
            }
            target.setByteArrayValue(rsidR);
        }
    }
    
    @Override
    public void xsetRsidR(final STLongHexNumber rsidR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTRImpl.RSIDR$72);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTRImpl.RSIDR$72);
            }
            target.set(rsidR);
        }
    }
    
    @Override
    public void unsetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTRImpl.RSIDR$72);
        }
    }
    
    static {
        RPR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPr");
        BR$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "br");
        T$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "t");
        CONTENTPART$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "contentPart");
        DELTEXT$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "delText");
        INSTRTEXT$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "instrText");
        DELINSTRTEXT$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "delInstrText");
        NOBREAKHYPHEN$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noBreakHyphen");
        SOFTHYPHEN$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "softHyphen");
        DAYSHORT$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dayShort");
        MONTHSHORT$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "monthShort");
        YEARSHORT$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "yearShort");
        DAYLONG$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dayLong");
        MONTHLONG$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "monthLong");
        YEARLONG$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "yearLong");
        ANNOTATIONREF$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "annotationRef");
        FOOTNOTEREF$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footnoteRef");
        ENDNOTEREF$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endnoteRef");
        SEPARATOR$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "separator");
        CONTINUATIONSEPARATOR$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "continuationSeparator");
        SYM$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sym");
        PGNUM$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pgNum");
        CR$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cr");
        TAB$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tab");
        OBJECT$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "object");
        PICT$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pict");
        FLDCHAR$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fldChar");
        RUBY$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ruby");
        FOOTNOTEREFERENCE$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footnoteReference");
        ENDNOTEREFERENCE$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endnoteReference");
        COMMENTREFERENCE$60 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "commentReference");
        DRAWING$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "drawing");
        PTAB$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ptab");
        LASTRENDEREDPAGEBREAK$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lastRenderedPageBreak");
        RSIDRPR$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidRPr");
        RSIDDEL$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidDel");
        RSIDR$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidR");
    }
}
