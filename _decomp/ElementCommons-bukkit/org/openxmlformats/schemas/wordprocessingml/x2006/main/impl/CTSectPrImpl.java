// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.STLongHexNumber;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPrChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRel;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocGrid;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextDirection;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTColumns;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLineNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageBorders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPaperSource;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageSz;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEdnProps;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFtnProps;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHdrFtrRef;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTSectPrImpl extends XmlComplexContentImpl implements CTSectPr
{
    private static final long serialVersionUID = 1L;
    private static final QName HEADERREFERENCE$0;
    private static final QName FOOTERREFERENCE$2;
    private static final QName FOOTNOTEPR$4;
    private static final QName ENDNOTEPR$6;
    private static final QName TYPE$8;
    private static final QName PGSZ$10;
    private static final QName PGMAR$12;
    private static final QName PAPERSRC$14;
    private static final QName PGBORDERS$16;
    private static final QName LNNUMTYPE$18;
    private static final QName PGNUMTYPE$20;
    private static final QName COLS$22;
    private static final QName FORMPROT$24;
    private static final QName VALIGN$26;
    private static final QName NOENDNOTE$28;
    private static final QName TITLEPG$30;
    private static final QName TEXTDIRECTION$32;
    private static final QName BIDI$34;
    private static final QName RTLGUTTER$36;
    private static final QName DOCGRID$38;
    private static final QName PRINTERSETTINGS$40;
    private static final QName SECTPRCHANGE$42;
    private static final QName RSIDRPR$44;
    private static final QName RSIDDEL$46;
    private static final QName RSIDR$48;
    private static final QName RSIDSECT$50;
    
    public CTSectPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTHdrFtrRef> getHeaderReferenceList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HeaderReferenceList extends AbstractList<CTHdrFtrRef>
            {
                @Override
                public CTHdrFtrRef get(final int i) {
                    return CTSectPrImpl.this.getHeaderReferenceArray(i);
                }
                
                @Override
                public CTHdrFtrRef set(final int i, final CTHdrFtrRef o) {
                    final CTHdrFtrRef old = CTSectPrImpl.this.getHeaderReferenceArray(i);
                    CTSectPrImpl.this.setHeaderReferenceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHdrFtrRef o) {
                    CTSectPrImpl.this.insertNewHeaderReference(i).set(o);
                }
                
                @Override
                public CTHdrFtrRef remove(final int i) {
                    final CTHdrFtrRef old = CTSectPrImpl.this.getHeaderReferenceArray(i);
                    CTSectPrImpl.this.removeHeaderReference(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSectPrImpl.this.sizeOfHeaderReferenceArray();
                }
            }
            return new HeaderReferenceList();
        }
    }
    
    @Override
    public CTHdrFtrRef[] getHeaderReferenceArray() {
        return this.getXmlObjectArray(CTSectPrImpl.HEADERREFERENCE$0, new CTHdrFtrRef[0]);
    }
    
    @Override
    public CTHdrFtrRef getHeaderReferenceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtrRef target = null;
            target = (CTHdrFtrRef)this.get_store().find_element_user(CTSectPrImpl.HEADERREFERENCE$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHeaderReferenceArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.HEADERREFERENCE$0);
        }
    }
    
    @Override
    public void setHeaderReferenceArray(final CTHdrFtrRef[] headerReferenceArray) {
        this.check_orphaned();
        this.arraySetterHelper(headerReferenceArray, CTSectPrImpl.HEADERREFERENCE$0);
    }
    
    @Override
    public void setHeaderReferenceArray(final int i, final CTHdrFtrRef headerReference) {
        this.generatedSetterHelperImpl(headerReference, CTSectPrImpl.HEADERREFERENCE$0, i, (short)2);
    }
    
    @Override
    public CTHdrFtrRef insertNewHeaderReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtrRef target = null;
            target = (CTHdrFtrRef)this.get_store().insert_element_user(CTSectPrImpl.HEADERREFERENCE$0, i);
            return target;
        }
    }
    
    @Override
    public CTHdrFtrRef addNewHeaderReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtrRef target = null;
            target = (CTHdrFtrRef)this.get_store().add_element_user(CTSectPrImpl.HEADERREFERENCE$0);
            return target;
        }
    }
    
    @Override
    public void removeHeaderReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.HEADERREFERENCE$0, i);
        }
    }
    
    @Override
    public List<CTHdrFtrRef> getFooterReferenceList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FooterReferenceList extends AbstractList<CTHdrFtrRef>
            {
                @Override
                public CTHdrFtrRef get(final int i) {
                    return CTSectPrImpl.this.getFooterReferenceArray(i);
                }
                
                @Override
                public CTHdrFtrRef set(final int i, final CTHdrFtrRef o) {
                    final CTHdrFtrRef old = CTSectPrImpl.this.getFooterReferenceArray(i);
                    CTSectPrImpl.this.setFooterReferenceArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHdrFtrRef o) {
                    CTSectPrImpl.this.insertNewFooterReference(i).set(o);
                }
                
                @Override
                public CTHdrFtrRef remove(final int i) {
                    final CTHdrFtrRef old = CTSectPrImpl.this.getFooterReferenceArray(i);
                    CTSectPrImpl.this.removeFooterReference(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTSectPrImpl.this.sizeOfFooterReferenceArray();
                }
            }
            return new FooterReferenceList();
        }
    }
    
    @Override
    public CTHdrFtrRef[] getFooterReferenceArray() {
        return this.getXmlObjectArray(CTSectPrImpl.FOOTERREFERENCE$2, new CTHdrFtrRef[0]);
    }
    
    @Override
    public CTHdrFtrRef getFooterReferenceArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtrRef target = null;
            target = (CTHdrFtrRef)this.get_store().find_element_user(CTSectPrImpl.FOOTERREFERENCE$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFooterReferenceArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.FOOTERREFERENCE$2);
        }
    }
    
    @Override
    public void setFooterReferenceArray(final CTHdrFtrRef[] footerReferenceArray) {
        this.check_orphaned();
        this.arraySetterHelper(footerReferenceArray, CTSectPrImpl.FOOTERREFERENCE$2);
    }
    
    @Override
    public void setFooterReferenceArray(final int i, final CTHdrFtrRef footerReference) {
        this.generatedSetterHelperImpl(footerReference, CTSectPrImpl.FOOTERREFERENCE$2, i, (short)2);
    }
    
    @Override
    public CTHdrFtrRef insertNewFooterReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtrRef target = null;
            target = (CTHdrFtrRef)this.get_store().insert_element_user(CTSectPrImpl.FOOTERREFERENCE$2, i);
            return target;
        }
    }
    
    @Override
    public CTHdrFtrRef addNewFooterReference() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHdrFtrRef target = null;
            target = (CTHdrFtrRef)this.get_store().add_element_user(CTSectPrImpl.FOOTERREFERENCE$2);
            return target;
        }
    }
    
    @Override
    public void removeFooterReference(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.FOOTERREFERENCE$2, i);
        }
    }
    
    @Override
    public CTFtnProps getFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnProps target = null;
            target = (CTFtnProps)this.get_store().find_element_user(CTSectPrImpl.FOOTNOTEPR$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.FOOTNOTEPR$4) != 0;
        }
    }
    
    @Override
    public void setFootnotePr(final CTFtnProps footnotePr) {
        this.generatedSetterHelperImpl((XmlObject)footnotePr, CTSectPrImpl.FOOTNOTEPR$4, 0, (short)1);
    }
    
    @Override
    public CTFtnProps addNewFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFtnProps target = null;
            target = (CTFtnProps)this.get_store().add_element_user(CTSectPrImpl.FOOTNOTEPR$4);
            return target;
        }
    }
    
    @Override
    public void unsetFootnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.FOOTNOTEPR$4, 0);
        }
    }
    
    @Override
    public CTEdnProps getEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEdnProps target = null;
            target = (CTEdnProps)this.get_store().find_element_user(CTSectPrImpl.ENDNOTEPR$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.ENDNOTEPR$6) != 0;
        }
    }
    
    @Override
    public void setEndnotePr(final CTEdnProps endnotePr) {
        this.generatedSetterHelperImpl((XmlObject)endnotePr, CTSectPrImpl.ENDNOTEPR$6, 0, (short)1);
    }
    
    @Override
    public CTEdnProps addNewEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEdnProps target = null;
            target = (CTEdnProps)this.get_store().add_element_user(CTSectPrImpl.ENDNOTEPR$6);
            return target;
        }
    }
    
    @Override
    public void unsetEndnotePr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.ENDNOTEPR$6, 0);
        }
    }
    
    @Override
    public CTSectType getType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSectType target = null;
            target = (CTSectType)this.get_store().find_element_user(CTSectPrImpl.TYPE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.TYPE$8) != 0;
        }
    }
    
    @Override
    public void setType(final CTSectType type) {
        this.generatedSetterHelperImpl((XmlObject)type, CTSectPrImpl.TYPE$8, 0, (short)1);
    }
    
    @Override
    public CTSectType addNewType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSectType target = null;
            target = (CTSectType)this.get_store().add_element_user(CTSectPrImpl.TYPE$8);
            return target;
        }
    }
    
    @Override
    public void unsetType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.TYPE$8, 0);
        }
    }
    
    @Override
    public CTPageSz getPgSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSz target = null;
            target = (CTPageSz)this.get_store().find_element_user(CTSectPrImpl.PGSZ$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPgSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.PGSZ$10) != 0;
        }
    }
    
    @Override
    public void setPgSz(final CTPageSz pgSz) {
        this.generatedSetterHelperImpl((XmlObject)pgSz, CTSectPrImpl.PGSZ$10, 0, (short)1);
    }
    
    @Override
    public CTPageSz addNewPgSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageSz target = null;
            target = (CTPageSz)this.get_store().add_element_user(CTSectPrImpl.PGSZ$10);
            return target;
        }
    }
    
    @Override
    public void unsetPgSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.PGSZ$10, 0);
        }
    }
    
    @Override
    public CTPageMar getPgMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMar target = null;
            target = (CTPageMar)this.get_store().find_element_user(CTSectPrImpl.PGMAR$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPgMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.PGMAR$12) != 0;
        }
    }
    
    @Override
    public void setPgMar(final CTPageMar pgMar) {
        this.generatedSetterHelperImpl((XmlObject)pgMar, CTSectPrImpl.PGMAR$12, 0, (short)1);
    }
    
    @Override
    public CTPageMar addNewPgMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageMar target = null;
            target = (CTPageMar)this.get_store().add_element_user(CTSectPrImpl.PGMAR$12);
            return target;
        }
    }
    
    @Override
    public void unsetPgMar() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.PGMAR$12, 0);
        }
    }
    
    @Override
    public CTPaperSource getPaperSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPaperSource target = null;
            target = (CTPaperSource)this.get_store().find_element_user(CTSectPrImpl.PAPERSRC$14, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPaperSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.PAPERSRC$14) != 0;
        }
    }
    
    @Override
    public void setPaperSrc(final CTPaperSource paperSrc) {
        this.generatedSetterHelperImpl((XmlObject)paperSrc, CTSectPrImpl.PAPERSRC$14, 0, (short)1);
    }
    
    @Override
    public CTPaperSource addNewPaperSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPaperSource target = null;
            target = (CTPaperSource)this.get_store().add_element_user(CTSectPrImpl.PAPERSRC$14);
            return target;
        }
    }
    
    @Override
    public void unsetPaperSrc() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.PAPERSRC$14, 0);
        }
    }
    
    @Override
    public CTPageBorders getPgBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageBorders target = null;
            target = (CTPageBorders)this.get_store().find_element_user(CTSectPrImpl.PGBORDERS$16, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPgBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.PGBORDERS$16) != 0;
        }
    }
    
    @Override
    public void setPgBorders(final CTPageBorders pgBorders) {
        this.generatedSetterHelperImpl((XmlObject)pgBorders, CTSectPrImpl.PGBORDERS$16, 0, (short)1);
    }
    
    @Override
    public CTPageBorders addNewPgBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageBorders target = null;
            target = (CTPageBorders)this.get_store().add_element_user(CTSectPrImpl.PGBORDERS$16);
            return target;
        }
    }
    
    @Override
    public void unsetPgBorders() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.PGBORDERS$16, 0);
        }
    }
    
    @Override
    public CTLineNumber getLnNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineNumber target = null;
            target = (CTLineNumber)this.get_store().find_element_user(CTSectPrImpl.LNNUMTYPE$18, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetLnNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.LNNUMTYPE$18) != 0;
        }
    }
    
    @Override
    public void setLnNumType(final CTLineNumber lnNumType) {
        this.generatedSetterHelperImpl((XmlObject)lnNumType, CTSectPrImpl.LNNUMTYPE$18, 0, (short)1);
    }
    
    @Override
    public CTLineNumber addNewLnNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLineNumber target = null;
            target = (CTLineNumber)this.get_store().add_element_user(CTSectPrImpl.LNNUMTYPE$18);
            return target;
        }
    }
    
    @Override
    public void unsetLnNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.LNNUMTYPE$18, 0);
        }
    }
    
    @Override
    public CTPageNumber getPgNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageNumber target = null;
            target = (CTPageNumber)this.get_store().find_element_user(CTSectPrImpl.PGNUMTYPE$20, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPgNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.PGNUMTYPE$20) != 0;
        }
    }
    
    @Override
    public void setPgNumType(final CTPageNumber pgNumType) {
        this.generatedSetterHelperImpl((XmlObject)pgNumType, CTSectPrImpl.PGNUMTYPE$20, 0, (short)1);
    }
    
    @Override
    public CTPageNumber addNewPgNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPageNumber target = null;
            target = (CTPageNumber)this.get_store().add_element_user(CTSectPrImpl.PGNUMTYPE$20);
            return target;
        }
    }
    
    @Override
    public void unsetPgNumType() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.PGNUMTYPE$20, 0);
        }
    }
    
    @Override
    public CTColumns getCols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColumns target = null;
            target = (CTColumns)this.get_store().find_element_user(CTSectPrImpl.COLS$22, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.COLS$22) != 0;
        }
    }
    
    @Override
    public void setCols(final CTColumns cols) {
        this.generatedSetterHelperImpl((XmlObject)cols, CTSectPrImpl.COLS$22, 0, (short)1);
    }
    
    @Override
    public CTColumns addNewCols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColumns target = null;
            target = (CTColumns)this.get_store().add_element_user(CTSectPrImpl.COLS$22);
            return target;
        }
    }
    
    @Override
    public void unsetCols() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.COLS$22, 0);
        }
    }
    
    @Override
    public CTOnOff getFormProt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSectPrImpl.FORMPROT$24, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetFormProt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.FORMPROT$24) != 0;
        }
    }
    
    @Override
    public void setFormProt(final CTOnOff formProt) {
        this.generatedSetterHelperImpl(formProt, CTSectPrImpl.FORMPROT$24, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewFormProt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSectPrImpl.FORMPROT$24);
            return target;
        }
    }
    
    @Override
    public void unsetFormProt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.FORMPROT$24, 0);
        }
    }
    
    @Override
    public CTVerticalJc getVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalJc target = null;
            target = (CTVerticalJc)this.get_store().find_element_user(CTSectPrImpl.VALIGN$26, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.VALIGN$26) != 0;
        }
    }
    
    @Override
    public void setVAlign(final CTVerticalJc vAlign) {
        this.generatedSetterHelperImpl(vAlign, CTSectPrImpl.VALIGN$26, 0, (short)1);
    }
    
    @Override
    public CTVerticalJc addNewVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalJc target = null;
            target = (CTVerticalJc)this.get_store().add_element_user(CTSectPrImpl.VALIGN$26);
            return target;
        }
    }
    
    @Override
    public void unsetVAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.VALIGN$26, 0);
        }
    }
    
    @Override
    public CTOnOff getNoEndnote() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSectPrImpl.NOENDNOTE$28, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetNoEndnote() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.NOENDNOTE$28) != 0;
        }
    }
    
    @Override
    public void setNoEndnote(final CTOnOff noEndnote) {
        this.generatedSetterHelperImpl(noEndnote, CTSectPrImpl.NOENDNOTE$28, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewNoEndnote() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSectPrImpl.NOENDNOTE$28);
            return target;
        }
    }
    
    @Override
    public void unsetNoEndnote() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.NOENDNOTE$28, 0);
        }
    }
    
    @Override
    public CTOnOff getTitlePg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSectPrImpl.TITLEPG$30, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTitlePg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.TITLEPG$30) != 0;
        }
    }
    
    @Override
    public void setTitlePg(final CTOnOff titlePg) {
        this.generatedSetterHelperImpl(titlePg, CTSectPrImpl.TITLEPG$30, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewTitlePg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSectPrImpl.TITLEPG$30);
            return target;
        }
    }
    
    @Override
    public void unsetTitlePg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.TITLEPG$30, 0);
        }
    }
    
    @Override
    public CTTextDirection getTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextDirection target = null;
            target = (CTTextDirection)this.get_store().find_element_user(CTSectPrImpl.TEXTDIRECTION$32, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.TEXTDIRECTION$32) != 0;
        }
    }
    
    @Override
    public void setTextDirection(final CTTextDirection textDirection) {
        this.generatedSetterHelperImpl((XmlObject)textDirection, CTSectPrImpl.TEXTDIRECTION$32, 0, (short)1);
    }
    
    @Override
    public CTTextDirection addNewTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextDirection target = null;
            target = (CTTextDirection)this.get_store().add_element_user(CTSectPrImpl.TEXTDIRECTION$32);
            return target;
        }
    }
    
    @Override
    public void unsetTextDirection() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.TEXTDIRECTION$32, 0);
        }
    }
    
    @Override
    public CTOnOff getBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSectPrImpl.BIDI$34, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.BIDI$34) != 0;
        }
    }
    
    @Override
    public void setBidi(final CTOnOff bidi) {
        this.generatedSetterHelperImpl(bidi, CTSectPrImpl.BIDI$34, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSectPrImpl.BIDI$34);
            return target;
        }
    }
    
    @Override
    public void unsetBidi() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.BIDI$34, 0);
        }
    }
    
    @Override
    public CTOnOff getRtlGutter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTSectPrImpl.RTLGUTTER$36, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRtlGutter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.RTLGUTTER$36) != 0;
        }
    }
    
    @Override
    public void setRtlGutter(final CTOnOff rtlGutter) {
        this.generatedSetterHelperImpl(rtlGutter, CTSectPrImpl.RTLGUTTER$36, 0, (short)1);
    }
    
    @Override
    public CTOnOff addNewRtlGutter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTSectPrImpl.RTLGUTTER$36);
            return target;
        }
    }
    
    @Override
    public void unsetRtlGutter() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.RTLGUTTER$36, 0);
        }
    }
    
    @Override
    public CTDocGrid getDocGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocGrid target = null;
            target = (CTDocGrid)this.get_store().find_element_user(CTSectPrImpl.DOCGRID$38, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDocGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.DOCGRID$38) != 0;
        }
    }
    
    @Override
    public void setDocGrid(final CTDocGrid docGrid) {
        this.generatedSetterHelperImpl((XmlObject)docGrid, CTSectPrImpl.DOCGRID$38, 0, (short)1);
    }
    
    @Override
    public CTDocGrid addNewDocGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDocGrid target = null;
            target = (CTDocGrid)this.get_store().add_element_user(CTSectPrImpl.DOCGRID$38);
            return target;
        }
    }
    
    @Override
    public void unsetDocGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.DOCGRID$38, 0);
        }
    }
    
    @Override
    public CTRel getPrinterSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTSectPrImpl.PRINTERSETTINGS$40, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPrinterSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.PRINTERSETTINGS$40) != 0;
        }
    }
    
    @Override
    public void setPrinterSettings(final CTRel printerSettings) {
        this.generatedSetterHelperImpl(printerSettings, CTSectPrImpl.PRINTERSETTINGS$40, 0, (short)1);
    }
    
    @Override
    public CTRel addNewPrinterSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTSectPrImpl.PRINTERSETTINGS$40);
            return target;
        }
    }
    
    @Override
    public void unsetPrinterSettings() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.PRINTERSETTINGS$40, 0);
        }
    }
    
    @Override
    public CTSectPrChange getSectPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSectPrChange target = null;
            target = (CTSectPrChange)this.get_store().find_element_user(CTSectPrImpl.SECTPRCHANGE$42, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSectPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTSectPrImpl.SECTPRCHANGE$42) != 0;
        }
    }
    
    @Override
    public void setSectPrChange(final CTSectPrChange sectPrChange) {
        this.generatedSetterHelperImpl((XmlObject)sectPrChange, CTSectPrImpl.SECTPRCHANGE$42, 0, (short)1);
    }
    
    @Override
    public CTSectPrChange addNewSectPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSectPrChange target = null;
            target = (CTSectPrChange)this.get_store().add_element_user(CTSectPrImpl.SECTPRCHANGE$42);
            return target;
        }
    }
    
    @Override
    public void unsetSectPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTSectPrImpl.SECTPRCHANGE$42, 0);
        }
    }
    
    @Override
    public byte[] getRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDRPR$44);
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
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDRPR$44);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSectPrImpl.RSIDRPR$44) != null;
        }
    }
    
    @Override
    public void setRsidRPr(final byte[] rsidRPr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDRPR$44);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSectPrImpl.RSIDRPR$44);
            }
            target.setByteArrayValue(rsidRPr);
        }
    }
    
    @Override
    public void xsetRsidRPr(final STLongHexNumber rsidRPr) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDRPR$44);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTSectPrImpl.RSIDRPR$44);
            }
            target.set(rsidRPr);
        }
    }
    
    @Override
    public void unsetRsidRPr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSectPrImpl.RSIDRPR$44);
        }
    }
    
    @Override
    public byte[] getRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDDEL$46);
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
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDDEL$46);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSectPrImpl.RSIDDEL$46) != null;
        }
    }
    
    @Override
    public void setRsidDel(final byte[] rsidDel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDDEL$46);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSectPrImpl.RSIDDEL$46);
            }
            target.setByteArrayValue(rsidDel);
        }
    }
    
    @Override
    public void xsetRsidDel(final STLongHexNumber rsidDel) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDDEL$46);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTSectPrImpl.RSIDDEL$46);
            }
            target.set(rsidDel);
        }
    }
    
    @Override
    public void unsetRsidDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSectPrImpl.RSIDDEL$46);
        }
    }
    
    @Override
    public byte[] getRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDR$48);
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
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDR$48);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSectPrImpl.RSIDR$48) != null;
        }
    }
    
    @Override
    public void setRsidR(final byte[] rsidR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDR$48);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSectPrImpl.RSIDR$48);
            }
            target.setByteArrayValue(rsidR);
        }
    }
    
    @Override
    public void xsetRsidR(final STLongHexNumber rsidR) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDR$48);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTSectPrImpl.RSIDR$48);
            }
            target.set(rsidR);
        }
    }
    
    @Override
    public void unsetRsidR() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSectPrImpl.RSIDR$48);
        }
    }
    
    @Override
    public byte[] getRsidSect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDSECT$50);
            if (target == null) {
                return null;
            }
            return target.getByteArrayValue();
        }
    }
    
    @Override
    public STLongHexNumber xgetRsidSect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDSECT$50);
            return target;
        }
    }
    
    @Override
    public boolean isSetRsidSect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTSectPrImpl.RSIDSECT$50) != null;
        }
    }
    
    @Override
    public void setRsidSect(final byte[] rsidSect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTSectPrImpl.RSIDSECT$50);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTSectPrImpl.RSIDSECT$50);
            }
            target.setByteArrayValue(rsidSect);
        }
    }
    
    @Override
    public void xsetRsidSect(final STLongHexNumber rsidSect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STLongHexNumber target = null;
            target = (STLongHexNumber)this.get_store().find_attribute_user(CTSectPrImpl.RSIDSECT$50);
            if (target == null) {
                target = (STLongHexNumber)this.get_store().add_attribute_user(CTSectPrImpl.RSIDSECT$50);
            }
            target.set(rsidSect);
        }
    }
    
    @Override
    public void unsetRsidSect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTSectPrImpl.RSIDSECT$50);
        }
    }
    
    static {
        HEADERREFERENCE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "headerReference");
        FOOTERREFERENCE$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footerReference");
        FOOTNOTEPR$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "footnotePr");
        ENDNOTEPR$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "endnotePr");
        TYPE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "type");
        PGSZ$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pgSz");
        PGMAR$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pgMar");
        PAPERSRC$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "paperSrc");
        PGBORDERS$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pgBorders");
        LNNUMTYPE$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lnNumType");
        PGNUMTYPE$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "pgNumType");
        COLS$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cols");
        FORMPROT$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "formProt");
        VALIGN$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vAlign");
        NOENDNOTE$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noEndnote");
        TITLEPG$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "titlePg");
        TEXTDIRECTION$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "textDirection");
        BIDI$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bidi");
        RTLGUTTER$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rtlGutter");
        DOCGRID$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "docGrid");
        PRINTERSETTINGS$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "printerSettings");
        SECTPRCHANGE$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sectPrChange");
        RSIDRPR$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidRPr");
        RSIDDEL$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidDel");
        RSIDR$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidR");
        RSIDSECT$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rsidSect");
    }
}
