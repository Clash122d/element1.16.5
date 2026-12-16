// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTParaRPrChange;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEastAsianLayout;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLanguage;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTEm;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalAlignRun;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFitText;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBorder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextEffect;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTUnderline;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHighlight;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedHpsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHpsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTextScale;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSignedTwipsMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTColor;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTOnOff;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTFonts;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTrackChange;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTParaRPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTParaRPrImpl extends XmlComplexContentImpl implements CTParaRPr
{
    private static final long serialVersionUID = 1L;
    private static final QName INS$0;
    private static final QName DEL$2;
    private static final QName MOVEFROM$4;
    private static final QName MOVETO$6;
    private static final QName RSTYLE$8;
    private static final QName RFONTS$10;
    private static final QName B$12;
    private static final QName BCS$14;
    private static final QName I$16;
    private static final QName ICS$18;
    private static final QName CAPS$20;
    private static final QName SMALLCAPS$22;
    private static final QName STRIKE$24;
    private static final QName DSTRIKE$26;
    private static final QName OUTLINE$28;
    private static final QName SHADOW$30;
    private static final QName EMBOSS$32;
    private static final QName IMPRINT$34;
    private static final QName NOPROOF$36;
    private static final QName SNAPTOGRID$38;
    private static final QName VANISH$40;
    private static final QName WEBHIDDEN$42;
    private static final QName COLOR$44;
    private static final QName SPACING$46;
    private static final QName W$48;
    private static final QName KERN$50;
    private static final QName POSITION$52;
    private static final QName SZ$54;
    private static final QName SZCS$56;
    private static final QName HIGHLIGHT$58;
    private static final QName U$60;
    private static final QName EFFECT$62;
    private static final QName BDR$64;
    private static final QName SHD$66;
    private static final QName FITTEXT$68;
    private static final QName VERTALIGN$70;
    private static final QName RTL$72;
    private static final QName CS$74;
    private static final QName EM$76;
    private static final QName LANG$78;
    private static final QName EASTASIANLAYOUT$80;
    private static final QName SPECVANISH$82;
    private static final QName OMATH$84;
    private static final QName RPRCHANGE$86;
    
    public CTParaRPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTrackChange getIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTParaRPrImpl.INS$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.INS$0) != 0;
        }
    }
    
    @Override
    public void setIns(final CTTrackChange ins) {
        this.generatedSetterHelperImpl(ins, CTParaRPrImpl.INS$0, 0, (short)1);
    }
    
    @Override
    public CTTrackChange addNewIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTParaRPrImpl.INS$0);
            return target;
        }
    }
    
    @Override
    public void unsetIns() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.INS$0, 0);
        }
    }
    
    @Override
    public CTTrackChange getDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTParaRPrImpl.DEL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.DEL$2) != 0;
        }
    }
    
    @Override
    public void setDel(final CTTrackChange del) {
        this.generatedSetterHelperImpl(del, CTParaRPrImpl.DEL$2, 0, (short)1);
    }
    
    @Override
    public CTTrackChange addNewDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTParaRPrImpl.DEL$2);
            return target;
        }
    }
    
    @Override
    public void unsetDel() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.DEL$2, 0);
        }
    }
    
    @Override
    public CTTrackChange getMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTParaRPrImpl.MOVEFROM$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.MOVEFROM$4) != 0;
        }
    }
    
    @Override
    public void setMoveFrom(final CTTrackChange moveFrom) {
        this.generatedSetterHelperImpl(moveFrom, CTParaRPrImpl.MOVEFROM$4, 0, (short)1);
    }
    
    @Override
    public CTTrackChange addNewMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTParaRPrImpl.MOVEFROM$4);
            return target;
        }
    }
    
    @Override
    public void unsetMoveFrom() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.MOVEFROM$4, 0);
        }
    }
    
    @Override
    public CTTrackChange getMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().find_element_user(CTParaRPrImpl.MOVETO$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.MOVETO$6) != 0;
        }
    }
    
    @Override
    public void setMoveTo(final CTTrackChange moveTo) {
        this.generatedSetterHelperImpl(moveTo, CTParaRPrImpl.MOVETO$6, 0, (short)1);
    }
    
    @Override
    public CTTrackChange addNewMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTrackChange target = null;
            target = (CTTrackChange)this.get_store().add_element_user(CTParaRPrImpl.MOVETO$6);
            return target;
        }
    }
    
    @Override
    public void unsetMoveTo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.MOVETO$6, 0);
        }
    }
    
    @Override
    public List<CTString> getRStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RStyleList extends AbstractList<CTString>
            {
                @Override
                public CTString get(final int i) {
                    return CTParaRPrImpl.this.getRStyleArray(i);
                }
                
                @Override
                public CTString set(final int i, final CTString o) {
                    final CTString old = CTParaRPrImpl.this.getRStyleArray(i);
                    CTParaRPrImpl.this.setRStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTString o) {
                    CTParaRPrImpl.this.insertNewRStyle(i).set(o);
                }
                
                @Override
                public CTString remove(final int i) {
                    final CTString old = CTParaRPrImpl.this.getRStyleArray(i);
                    CTParaRPrImpl.this.removeRStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfRStyleArray();
                }
            }
            return new RStyleList();
        }
    }
    
    @Override
    public CTString[] getRStyleArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.RSTYLE$8, new CTString[0]);
    }
    
    @Override
    public CTString getRStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTParaRPrImpl.RSTYLE$8, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRStyleArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.RSTYLE$8);
        }
    }
    
    @Override
    public void setRStyleArray(final CTString[] rStyleArray) {
        this.check_orphaned();
        this.arraySetterHelper(rStyleArray, CTParaRPrImpl.RSTYLE$8);
    }
    
    @Override
    public void setRStyleArray(final int i, final CTString rStyle) {
        this.generatedSetterHelperImpl(rStyle, CTParaRPrImpl.RSTYLE$8, i, (short)2);
    }
    
    @Override
    public CTString insertNewRStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().insert_element_user(CTParaRPrImpl.RSTYLE$8, i);
            return target;
        }
    }
    
    @Override
    public CTString addNewRStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTParaRPrImpl.RSTYLE$8);
            return target;
        }
    }
    
    @Override
    public void removeRStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.RSTYLE$8, i);
        }
    }
    
    @Override
    public List<CTFonts> getRFontsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RFontsList extends AbstractList<CTFonts>
            {
                @Override
                public CTFonts get(final int i) {
                    return CTParaRPrImpl.this.getRFontsArray(i);
                }
                
                @Override
                public CTFonts set(final int i, final CTFonts o) {
                    final CTFonts old = CTParaRPrImpl.this.getRFontsArray(i);
                    CTParaRPrImpl.this.setRFontsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFonts o) {
                    CTParaRPrImpl.this.insertNewRFonts(i).set(o);
                }
                
                @Override
                public CTFonts remove(final int i) {
                    final CTFonts old = CTParaRPrImpl.this.getRFontsArray(i);
                    CTParaRPrImpl.this.removeRFonts(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfRFontsArray();
                }
            }
            return new RFontsList();
        }
    }
    
    @Override
    public CTFonts[] getRFontsArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.RFONTS$10, new CTFonts[0]);
    }
    
    @Override
    public CTFonts getRFontsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().find_element_user(CTParaRPrImpl.RFONTS$10, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRFontsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.RFONTS$10);
        }
    }
    
    @Override
    public void setRFontsArray(final CTFonts[] rFontsArray) {
        this.check_orphaned();
        this.arraySetterHelper(rFontsArray, CTParaRPrImpl.RFONTS$10);
    }
    
    @Override
    public void setRFontsArray(final int i, final CTFonts rFonts) {
        this.generatedSetterHelperImpl(rFonts, CTParaRPrImpl.RFONTS$10, i, (short)2);
    }
    
    @Override
    public CTFonts insertNewRFonts(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().insert_element_user(CTParaRPrImpl.RFONTS$10, i);
            return target;
        }
    }
    
    @Override
    public CTFonts addNewRFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().add_element_user(CTParaRPrImpl.RFONTS$10);
            return target;
        }
    }
    
    @Override
    public void removeRFonts(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.RFONTS$10, i);
        }
    }
    
    @Override
    public List<CTOnOff> getBList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getBArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getBArray(i);
                    CTParaRPrImpl.this.setBArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewB(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getBArray(i);
                    CTParaRPrImpl.this.removeB(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfBArray();
                }
            }
            return new BList();
        }
    }
    
    @Override
    public CTOnOff[] getBArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.B$12, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getBArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.B$12, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.B$12);
        }
    }
    
    @Override
    public void setBArray(final CTOnOff[] bArray) {
        this.check_orphaned();
        this.arraySetterHelper(bArray, CTParaRPrImpl.B$12);
    }
    
    @Override
    public void setBArray(final int i, final CTOnOff b) {
        this.generatedSetterHelperImpl(b, CTParaRPrImpl.B$12, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.B$12, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.B$12);
            return target;
        }
    }
    
    @Override
    public void removeB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.B$12, i);
        }
    }
    
    @Override
    public List<CTOnOff> getBCsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BCsList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getBCsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getBCsArray(i);
                    CTParaRPrImpl.this.setBCsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewBCs(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getBCsArray(i);
                    CTParaRPrImpl.this.removeBCs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfBCsArray();
                }
            }
            return new BCsList();
        }
    }
    
    @Override
    public CTOnOff[] getBCsArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.BCS$14, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getBCsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.BCS$14, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBCsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.BCS$14);
        }
    }
    
    @Override
    public void setBCsArray(final CTOnOff[] bCsArray) {
        this.check_orphaned();
        this.arraySetterHelper(bCsArray, CTParaRPrImpl.BCS$14);
    }
    
    @Override
    public void setBCsArray(final int i, final CTOnOff bCs) {
        this.generatedSetterHelperImpl(bCs, CTParaRPrImpl.BCS$14, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewBCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.BCS$14, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewBCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.BCS$14);
            return target;
        }
    }
    
    @Override
    public void removeBCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.BCS$14, i);
        }
    }
    
    @Override
    public List<CTOnOff> getIList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class IList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getIArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getIArray(i);
                    CTParaRPrImpl.this.setIArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewI(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getIArray(i);
                    CTParaRPrImpl.this.removeI(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfIArray();
                }
            }
            return new IList();
        }
    }
    
    @Override
    public CTOnOff[] getIArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.I$16, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getIArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.I$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfIArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.I$16);
        }
    }
    
    @Override
    public void setIArray(final CTOnOff[] iValueArray) {
        this.check_orphaned();
        this.arraySetterHelper(iValueArray, CTParaRPrImpl.I$16);
    }
    
    @Override
    public void setIArray(final int i, final CTOnOff iValue) {
        this.generatedSetterHelperImpl(iValue, CTParaRPrImpl.I$16, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.I$16, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.I$16);
            return target;
        }
    }
    
    @Override
    public void removeI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.I$16, i);
        }
    }
    
    @Override
    public List<CTOnOff> getICsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ICsList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getICsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getICsArray(i);
                    CTParaRPrImpl.this.setICsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewICs(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getICsArray(i);
                    CTParaRPrImpl.this.removeICs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfICsArray();
                }
            }
            return new ICsList();
        }
    }
    
    @Override
    public CTOnOff[] getICsArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.ICS$18, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getICsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.ICS$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfICsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.ICS$18);
        }
    }
    
    @Override
    public void setICsArray(final CTOnOff[] iCsArray) {
        this.check_orphaned();
        this.arraySetterHelper(iCsArray, CTParaRPrImpl.ICS$18);
    }
    
    @Override
    public void setICsArray(final int i, final CTOnOff iCs) {
        this.generatedSetterHelperImpl(iCs, CTParaRPrImpl.ICS$18, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewICs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.ICS$18, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewICs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.ICS$18);
            return target;
        }
    }
    
    @Override
    public void removeICs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.ICS$18, i);
        }
    }
    
    @Override
    public List<CTOnOff> getCapsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CapsList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getCapsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getCapsArray(i);
                    CTParaRPrImpl.this.setCapsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewCaps(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getCapsArray(i);
                    CTParaRPrImpl.this.removeCaps(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfCapsArray();
                }
            }
            return new CapsList();
        }
    }
    
    @Override
    public CTOnOff[] getCapsArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.CAPS$20, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getCapsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.CAPS$20, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCapsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.CAPS$20);
        }
    }
    
    @Override
    public void setCapsArray(final CTOnOff[] capsArray) {
        this.check_orphaned();
        this.arraySetterHelper(capsArray, CTParaRPrImpl.CAPS$20);
    }
    
    @Override
    public void setCapsArray(final int i, final CTOnOff caps) {
        this.generatedSetterHelperImpl(caps, CTParaRPrImpl.CAPS$20, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.CAPS$20, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.CAPS$20);
            return target;
        }
    }
    
    @Override
    public void removeCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.CAPS$20, i);
        }
    }
    
    @Override
    public List<CTOnOff> getSmallCapsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SmallCapsList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getSmallCapsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getSmallCapsArray(i);
                    CTParaRPrImpl.this.setSmallCapsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewSmallCaps(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getSmallCapsArray(i);
                    CTParaRPrImpl.this.removeSmallCaps(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfSmallCapsArray();
                }
            }
            return new SmallCapsList();
        }
    }
    
    @Override
    public CTOnOff[] getSmallCapsArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SMALLCAPS$22, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getSmallCapsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.SMALLCAPS$22, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSmallCapsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.SMALLCAPS$22);
        }
    }
    
    @Override
    public void setSmallCapsArray(final CTOnOff[] smallCapsArray) {
        this.check_orphaned();
        this.arraySetterHelper(smallCapsArray, CTParaRPrImpl.SMALLCAPS$22);
    }
    
    @Override
    public void setSmallCapsArray(final int i, final CTOnOff smallCaps) {
        this.generatedSetterHelperImpl(smallCaps, CTParaRPrImpl.SMALLCAPS$22, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewSmallCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.SMALLCAPS$22, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewSmallCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.SMALLCAPS$22);
            return target;
        }
    }
    
    @Override
    public void removeSmallCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SMALLCAPS$22, i);
        }
    }
    
    @Override
    public List<CTOnOff> getStrikeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class StrikeList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getStrikeArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getStrikeArray(i);
                    CTParaRPrImpl.this.setStrikeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewStrike(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getStrikeArray(i);
                    CTParaRPrImpl.this.removeStrike(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfStrikeArray();
                }
            }
            return new StrikeList();
        }
    }
    
    @Override
    public CTOnOff[] getStrikeArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.STRIKE$24, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getStrikeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.STRIKE$24, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfStrikeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.STRIKE$24);
        }
    }
    
    @Override
    public void setStrikeArray(final CTOnOff[] strikeArray) {
        this.check_orphaned();
        this.arraySetterHelper(strikeArray, CTParaRPrImpl.STRIKE$24);
    }
    
    @Override
    public void setStrikeArray(final int i, final CTOnOff strike) {
        this.generatedSetterHelperImpl(strike, CTParaRPrImpl.STRIKE$24, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.STRIKE$24, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.STRIKE$24);
            return target;
        }
    }
    
    @Override
    public void removeStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.STRIKE$24, i);
        }
    }
    
    @Override
    public List<CTOnOff> getDstrikeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class DstrikeList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getDstrikeArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getDstrikeArray(i);
                    CTParaRPrImpl.this.setDstrikeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewDstrike(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getDstrikeArray(i);
                    CTParaRPrImpl.this.removeDstrike(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfDstrikeArray();
                }
            }
            return new DstrikeList();
        }
    }
    
    @Override
    public CTOnOff[] getDstrikeArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.DSTRIKE$26, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getDstrikeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.DSTRIKE$26, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfDstrikeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.DSTRIKE$26);
        }
    }
    
    @Override
    public void setDstrikeArray(final CTOnOff[] dstrikeArray) {
        this.check_orphaned();
        this.arraySetterHelper(dstrikeArray, CTParaRPrImpl.DSTRIKE$26);
    }
    
    @Override
    public void setDstrikeArray(final int i, final CTOnOff dstrike) {
        this.generatedSetterHelperImpl(dstrike, CTParaRPrImpl.DSTRIKE$26, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewDstrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.DSTRIKE$26, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewDstrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.DSTRIKE$26);
            return target;
        }
    }
    
    @Override
    public void removeDstrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.DSTRIKE$26, i);
        }
    }
    
    @Override
    public List<CTOnOff> getOutlineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OutlineList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getOutlineArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getOutlineArray(i);
                    CTParaRPrImpl.this.setOutlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewOutline(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getOutlineArray(i);
                    CTParaRPrImpl.this.removeOutline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfOutlineArray();
                }
            }
            return new OutlineList();
        }
    }
    
    @Override
    public CTOnOff[] getOutlineArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.OUTLINE$28, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getOutlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.OUTLINE$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOutlineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.OUTLINE$28);
        }
    }
    
    @Override
    public void setOutlineArray(final CTOnOff[] outlineArray) {
        this.check_orphaned();
        this.arraySetterHelper(outlineArray, CTParaRPrImpl.OUTLINE$28);
    }
    
    @Override
    public void setOutlineArray(final int i, final CTOnOff outline) {
        this.generatedSetterHelperImpl(outline, CTParaRPrImpl.OUTLINE$28, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.OUTLINE$28, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.OUTLINE$28);
            return target;
        }
    }
    
    @Override
    public void removeOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.OUTLINE$28, i);
        }
    }
    
    @Override
    public List<CTOnOff> getShadowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShadowList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getShadowArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getShadowArray(i);
                    CTParaRPrImpl.this.setShadowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewShadow(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getShadowArray(i);
                    CTParaRPrImpl.this.removeShadow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfShadowArray();
                }
            }
            return new ShadowList();
        }
    }
    
    @Override
    public CTOnOff[] getShadowArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SHADOW$30, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getShadowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.SHADOW$30, i);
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
            return this.get_store().count_elements(CTParaRPrImpl.SHADOW$30);
        }
    }
    
    @Override
    public void setShadowArray(final CTOnOff[] shadowArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadowArray, CTParaRPrImpl.SHADOW$30);
    }
    
    @Override
    public void setShadowArray(final int i, final CTOnOff shadow) {
        this.generatedSetterHelperImpl(shadow, CTParaRPrImpl.SHADOW$30, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.SHADOW$30, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.SHADOW$30);
            return target;
        }
    }
    
    @Override
    public void removeShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SHADOW$30, i);
        }
    }
    
    @Override
    public List<CTOnOff> getEmbossList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EmbossList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getEmbossArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getEmbossArray(i);
                    CTParaRPrImpl.this.setEmbossArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewEmboss(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getEmbossArray(i);
                    CTParaRPrImpl.this.removeEmboss(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfEmbossArray();
                }
            }
            return new EmbossList();
        }
    }
    
    @Override
    public CTOnOff[] getEmbossArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.EMBOSS$32, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getEmbossArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.EMBOSS$32, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEmbossArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.EMBOSS$32);
        }
    }
    
    @Override
    public void setEmbossArray(final CTOnOff[] embossArray) {
        this.check_orphaned();
        this.arraySetterHelper(embossArray, CTParaRPrImpl.EMBOSS$32);
    }
    
    @Override
    public void setEmbossArray(final int i, final CTOnOff emboss) {
        this.generatedSetterHelperImpl(emboss, CTParaRPrImpl.EMBOSS$32, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewEmboss(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.EMBOSS$32, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewEmboss() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.EMBOSS$32);
            return target;
        }
    }
    
    @Override
    public void removeEmboss(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.EMBOSS$32, i);
        }
    }
    
    @Override
    public List<CTOnOff> getImprintList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ImprintList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getImprintArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getImprintArray(i);
                    CTParaRPrImpl.this.setImprintArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewImprint(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getImprintArray(i);
                    CTParaRPrImpl.this.removeImprint(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfImprintArray();
                }
            }
            return new ImprintList();
        }
    }
    
    @Override
    public CTOnOff[] getImprintArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.IMPRINT$34, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getImprintArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.IMPRINT$34, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfImprintArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.IMPRINT$34);
        }
    }
    
    @Override
    public void setImprintArray(final CTOnOff[] imprintArray) {
        this.check_orphaned();
        this.arraySetterHelper(imprintArray, CTParaRPrImpl.IMPRINT$34);
    }
    
    @Override
    public void setImprintArray(final int i, final CTOnOff imprint) {
        this.generatedSetterHelperImpl(imprint, CTParaRPrImpl.IMPRINT$34, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewImprint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.IMPRINT$34, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewImprint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.IMPRINT$34);
            return target;
        }
    }
    
    @Override
    public void removeImprint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.IMPRINT$34, i);
        }
    }
    
    @Override
    public List<CTOnOff> getNoProofList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NoProofList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getNoProofArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getNoProofArray(i);
                    CTParaRPrImpl.this.setNoProofArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewNoProof(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getNoProofArray(i);
                    CTParaRPrImpl.this.removeNoProof(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfNoProofArray();
                }
            }
            return new NoProofList();
        }
    }
    
    @Override
    public CTOnOff[] getNoProofArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.NOPROOF$36, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getNoProofArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.NOPROOF$36, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNoProofArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.NOPROOF$36);
        }
    }
    
    @Override
    public void setNoProofArray(final CTOnOff[] noProofArray) {
        this.check_orphaned();
        this.arraySetterHelper(noProofArray, CTParaRPrImpl.NOPROOF$36);
    }
    
    @Override
    public void setNoProofArray(final int i, final CTOnOff noProof) {
        this.generatedSetterHelperImpl(noProof, CTParaRPrImpl.NOPROOF$36, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewNoProof(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.NOPROOF$36, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewNoProof() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.NOPROOF$36);
            return target;
        }
    }
    
    @Override
    public void removeNoProof(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.NOPROOF$36, i);
        }
    }
    
    @Override
    public List<CTOnOff> getSnapToGridList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SnapToGridList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getSnapToGridArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getSnapToGridArray(i);
                    CTParaRPrImpl.this.setSnapToGridArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewSnapToGrid(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getSnapToGridArray(i);
                    CTParaRPrImpl.this.removeSnapToGrid(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfSnapToGridArray();
                }
            }
            return new SnapToGridList();
        }
    }
    
    @Override
    public CTOnOff[] getSnapToGridArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SNAPTOGRID$38, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getSnapToGridArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.SNAPTOGRID$38, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSnapToGridArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.SNAPTOGRID$38);
        }
    }
    
    @Override
    public void setSnapToGridArray(final CTOnOff[] snapToGridArray) {
        this.check_orphaned();
        this.arraySetterHelper(snapToGridArray, CTParaRPrImpl.SNAPTOGRID$38);
    }
    
    @Override
    public void setSnapToGridArray(final int i, final CTOnOff snapToGrid) {
        this.generatedSetterHelperImpl(snapToGrid, CTParaRPrImpl.SNAPTOGRID$38, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewSnapToGrid(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.SNAPTOGRID$38, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewSnapToGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.SNAPTOGRID$38);
            return target;
        }
    }
    
    @Override
    public void removeSnapToGrid(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SNAPTOGRID$38, i);
        }
    }
    
    @Override
    public List<CTOnOff> getVanishList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VanishList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getVanishArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getVanishArray(i);
                    CTParaRPrImpl.this.setVanishArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewVanish(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getVanishArray(i);
                    CTParaRPrImpl.this.removeVanish(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfVanishArray();
                }
            }
            return new VanishList();
        }
    }
    
    @Override
    public CTOnOff[] getVanishArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.VANISH$40, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getVanishArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.VANISH$40, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfVanishArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.VANISH$40);
        }
    }
    
    @Override
    public void setVanishArray(final CTOnOff[] vanishArray) {
        this.check_orphaned();
        this.arraySetterHelper(vanishArray, CTParaRPrImpl.VANISH$40);
    }
    
    @Override
    public void setVanishArray(final int i, final CTOnOff vanish) {
        this.generatedSetterHelperImpl(vanish, CTParaRPrImpl.VANISH$40, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.VANISH$40, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewVanish() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.VANISH$40);
            return target;
        }
    }
    
    @Override
    public void removeVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.VANISH$40, i);
        }
    }
    
    @Override
    public List<CTOnOff> getWebHiddenList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WebHiddenList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getWebHiddenArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getWebHiddenArray(i);
                    CTParaRPrImpl.this.setWebHiddenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewWebHidden(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getWebHiddenArray(i);
                    CTParaRPrImpl.this.removeWebHidden(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfWebHiddenArray();
                }
            }
            return new WebHiddenList();
        }
    }
    
    @Override
    public CTOnOff[] getWebHiddenArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.WEBHIDDEN$42, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getWebHiddenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.WEBHIDDEN$42, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfWebHiddenArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.WEBHIDDEN$42);
        }
    }
    
    @Override
    public void setWebHiddenArray(final CTOnOff[] webHiddenArray) {
        this.check_orphaned();
        this.arraySetterHelper(webHiddenArray, CTParaRPrImpl.WEBHIDDEN$42);
    }
    
    @Override
    public void setWebHiddenArray(final int i, final CTOnOff webHidden) {
        this.generatedSetterHelperImpl(webHidden, CTParaRPrImpl.WEBHIDDEN$42, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewWebHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.WEBHIDDEN$42, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewWebHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.WEBHIDDEN$42);
            return target;
        }
    }
    
    @Override
    public void removeWebHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.WEBHIDDEN$42, i);
        }
    }
    
    @Override
    public List<CTColor> getColorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ColorList extends AbstractList<CTColor>
            {
                @Override
                public CTColor get(final int i) {
                    return CTParaRPrImpl.this.getColorArray(i);
                }
                
                @Override
                public CTColor set(final int i, final CTColor o) {
                    final CTColor old = CTParaRPrImpl.this.getColorArray(i);
                    CTParaRPrImpl.this.setColorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColor o) {
                    CTParaRPrImpl.this.insertNewColor(i).set(o);
                }
                
                @Override
                public CTColor remove(final int i) {
                    final CTColor old = CTParaRPrImpl.this.getColorArray(i);
                    CTParaRPrImpl.this.removeColor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfColorArray();
                }
            }
            return new ColorList();
        }
    }
    
    @Override
    public CTColor[] getColorArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.COLOR$44, new CTColor[0]);
    }
    
    @Override
    public CTColor getColorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTParaRPrImpl.COLOR$44, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfColorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.COLOR$44);
        }
    }
    
    @Override
    public void setColorArray(final CTColor[] colorArray) {
        this.check_orphaned();
        this.arraySetterHelper(colorArray, CTParaRPrImpl.COLOR$44);
    }
    
    @Override
    public void setColorArray(final int i, final CTColor color) {
        this.generatedSetterHelperImpl(color, CTParaRPrImpl.COLOR$44, i, (short)2);
    }
    
    @Override
    public CTColor insertNewColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().insert_element_user(CTParaRPrImpl.COLOR$44, i);
            return target;
        }
    }
    
    @Override
    public CTColor addNewColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTParaRPrImpl.COLOR$44);
            return target;
        }
    }
    
    @Override
    public void removeColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.COLOR$44, i);
        }
    }
    
    @Override
    public List<CTSignedTwipsMeasure> getSpacingList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SpacingList extends AbstractList<CTSignedTwipsMeasure>
            {
                @Override
                public CTSignedTwipsMeasure get(final int i) {
                    return CTParaRPrImpl.this.getSpacingArray(i);
                }
                
                @Override
                public CTSignedTwipsMeasure set(final int i, final CTSignedTwipsMeasure o) {
                    final CTSignedTwipsMeasure old = CTParaRPrImpl.this.getSpacingArray(i);
                    CTParaRPrImpl.this.setSpacingArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSignedTwipsMeasure o) {
                    CTParaRPrImpl.this.insertNewSpacing(i).set(o);
                }
                
                @Override
                public CTSignedTwipsMeasure remove(final int i) {
                    final CTSignedTwipsMeasure old = CTParaRPrImpl.this.getSpacingArray(i);
                    CTParaRPrImpl.this.removeSpacing(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfSpacingArray();
                }
            }
            return new SpacingList();
        }
    }
    
    @Override
    public CTSignedTwipsMeasure[] getSpacingArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SPACING$46, new CTSignedTwipsMeasure[0]);
    }
    
    @Override
    public CTSignedTwipsMeasure getSpacingArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedTwipsMeasure target = null;
            target = (CTSignedTwipsMeasure)this.get_store().find_element_user(CTParaRPrImpl.SPACING$46, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSpacingArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.SPACING$46);
        }
    }
    
    @Override
    public void setSpacingArray(final CTSignedTwipsMeasure[] spacingArray) {
        this.check_orphaned();
        this.arraySetterHelper(spacingArray, CTParaRPrImpl.SPACING$46);
    }
    
    @Override
    public void setSpacingArray(final int i, final CTSignedTwipsMeasure spacing) {
        this.generatedSetterHelperImpl(spacing, CTParaRPrImpl.SPACING$46, i, (short)2);
    }
    
    @Override
    public CTSignedTwipsMeasure insertNewSpacing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedTwipsMeasure target = null;
            target = (CTSignedTwipsMeasure)this.get_store().insert_element_user(CTParaRPrImpl.SPACING$46, i);
            return target;
        }
    }
    
    @Override
    public CTSignedTwipsMeasure addNewSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedTwipsMeasure target = null;
            target = (CTSignedTwipsMeasure)this.get_store().add_element_user(CTParaRPrImpl.SPACING$46);
            return target;
        }
    }
    
    @Override
    public void removeSpacing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SPACING$46, i);
        }
    }
    
    @Override
    public List<CTTextScale> getWList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class WList extends AbstractList<CTTextScale>
            {
                @Override
                public CTTextScale get(final int i) {
                    return CTParaRPrImpl.this.getWArray(i);
                }
                
                @Override
                public CTTextScale set(final int i, final CTTextScale o) {
                    final CTTextScale old = CTParaRPrImpl.this.getWArray(i);
                    CTParaRPrImpl.this.setWArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextScale o) {
                    CTParaRPrImpl.this.insertNewW(i).set(o);
                }
                
                @Override
                public CTTextScale remove(final int i) {
                    final CTTextScale old = CTParaRPrImpl.this.getWArray(i);
                    CTParaRPrImpl.this.removeW(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfWArray();
                }
            }
            return new WList();
        }
    }
    
    @Override
    public CTTextScale[] getWArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.W$48, new CTTextScale[0]);
    }
    
    @Override
    public CTTextScale getWArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextScale target = null;
            target = (CTTextScale)this.get_store().find_element_user(CTParaRPrImpl.W$48, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfWArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.W$48);
        }
    }
    
    @Override
    public void setWArray(final CTTextScale[] wArray) {
        this.check_orphaned();
        this.arraySetterHelper(wArray, CTParaRPrImpl.W$48);
    }
    
    @Override
    public void setWArray(final int i, final CTTextScale w) {
        this.generatedSetterHelperImpl(w, CTParaRPrImpl.W$48, i, (short)2);
    }
    
    @Override
    public CTTextScale insertNewW(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextScale target = null;
            target = (CTTextScale)this.get_store().insert_element_user(CTParaRPrImpl.W$48, i);
            return target;
        }
    }
    
    @Override
    public CTTextScale addNewW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextScale target = null;
            target = (CTTextScale)this.get_store().add_element_user(CTParaRPrImpl.W$48);
            return target;
        }
    }
    
    @Override
    public void removeW(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.W$48, i);
        }
    }
    
    @Override
    public List<CTHpsMeasure> getKernList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class KernList extends AbstractList<CTHpsMeasure>
            {
                @Override
                public CTHpsMeasure get(final int i) {
                    return CTParaRPrImpl.this.getKernArray(i);
                }
                
                @Override
                public CTHpsMeasure set(final int i, final CTHpsMeasure o) {
                    final CTHpsMeasure old = CTParaRPrImpl.this.getKernArray(i);
                    CTParaRPrImpl.this.setKernArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHpsMeasure o) {
                    CTParaRPrImpl.this.insertNewKern(i).set(o);
                }
                
                @Override
                public CTHpsMeasure remove(final int i) {
                    final CTHpsMeasure old = CTParaRPrImpl.this.getKernArray(i);
                    CTParaRPrImpl.this.removeKern(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfKernArray();
                }
            }
            return new KernList();
        }
    }
    
    @Override
    public CTHpsMeasure[] getKernArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.KERN$50, new CTHpsMeasure[0]);
    }
    
    @Override
    public CTHpsMeasure getKernArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTParaRPrImpl.KERN$50, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfKernArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.KERN$50);
        }
    }
    
    @Override
    public void setKernArray(final CTHpsMeasure[] kernArray) {
        this.check_orphaned();
        this.arraySetterHelper(kernArray, CTParaRPrImpl.KERN$50);
    }
    
    @Override
    public void setKernArray(final int i, final CTHpsMeasure kern) {
        this.generatedSetterHelperImpl(kern, CTParaRPrImpl.KERN$50, i, (short)2);
    }
    
    @Override
    public CTHpsMeasure insertNewKern(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().insert_element_user(CTParaRPrImpl.KERN$50, i);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure addNewKern() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTParaRPrImpl.KERN$50);
            return target;
        }
    }
    
    @Override
    public void removeKern(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.KERN$50, i);
        }
    }
    
    @Override
    public List<CTSignedHpsMeasure> getPositionList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class PositionList extends AbstractList<CTSignedHpsMeasure>
            {
                @Override
                public CTSignedHpsMeasure get(final int i) {
                    return CTParaRPrImpl.this.getPositionArray(i);
                }
                
                @Override
                public CTSignedHpsMeasure set(final int i, final CTSignedHpsMeasure o) {
                    final CTSignedHpsMeasure old = CTParaRPrImpl.this.getPositionArray(i);
                    CTParaRPrImpl.this.setPositionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSignedHpsMeasure o) {
                    CTParaRPrImpl.this.insertNewPosition(i).set(o);
                }
                
                @Override
                public CTSignedHpsMeasure remove(final int i) {
                    final CTSignedHpsMeasure old = CTParaRPrImpl.this.getPositionArray(i);
                    CTParaRPrImpl.this.removePosition(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfPositionArray();
                }
            }
            return new PositionList();
        }
    }
    
    @Override
    public CTSignedHpsMeasure[] getPositionArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.POSITION$52, new CTSignedHpsMeasure[0]);
    }
    
    @Override
    public CTSignedHpsMeasure getPositionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedHpsMeasure target = null;
            target = (CTSignedHpsMeasure)this.get_store().find_element_user(CTParaRPrImpl.POSITION$52, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfPositionArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.POSITION$52);
        }
    }
    
    @Override
    public void setPositionArray(final CTSignedHpsMeasure[] positionArray) {
        this.check_orphaned();
        this.arraySetterHelper(positionArray, CTParaRPrImpl.POSITION$52);
    }
    
    @Override
    public void setPositionArray(final int i, final CTSignedHpsMeasure position) {
        this.generatedSetterHelperImpl(position, CTParaRPrImpl.POSITION$52, i, (short)2);
    }
    
    @Override
    public CTSignedHpsMeasure insertNewPosition(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedHpsMeasure target = null;
            target = (CTSignedHpsMeasure)this.get_store().insert_element_user(CTParaRPrImpl.POSITION$52, i);
            return target;
        }
    }
    
    @Override
    public CTSignedHpsMeasure addNewPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedHpsMeasure target = null;
            target = (CTSignedHpsMeasure)this.get_store().add_element_user(CTParaRPrImpl.POSITION$52);
            return target;
        }
    }
    
    @Override
    public void removePosition(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.POSITION$52, i);
        }
    }
    
    @Override
    public List<CTHpsMeasure> getSzList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SzList extends AbstractList<CTHpsMeasure>
            {
                @Override
                public CTHpsMeasure get(final int i) {
                    return CTParaRPrImpl.this.getSzArray(i);
                }
                
                @Override
                public CTHpsMeasure set(final int i, final CTHpsMeasure o) {
                    final CTHpsMeasure old = CTParaRPrImpl.this.getSzArray(i);
                    CTParaRPrImpl.this.setSzArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHpsMeasure o) {
                    CTParaRPrImpl.this.insertNewSz(i).set(o);
                }
                
                @Override
                public CTHpsMeasure remove(final int i) {
                    final CTHpsMeasure old = CTParaRPrImpl.this.getSzArray(i);
                    CTParaRPrImpl.this.removeSz(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfSzArray();
                }
            }
            return new SzList();
        }
    }
    
    @Override
    public CTHpsMeasure[] getSzArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SZ$54, new CTHpsMeasure[0]);
    }
    
    @Override
    public CTHpsMeasure getSzArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTParaRPrImpl.SZ$54, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSzArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.SZ$54);
        }
    }
    
    @Override
    public void setSzArray(final CTHpsMeasure[] szArray) {
        this.check_orphaned();
        this.arraySetterHelper(szArray, CTParaRPrImpl.SZ$54);
    }
    
    @Override
    public void setSzArray(final int i, final CTHpsMeasure sz) {
        this.generatedSetterHelperImpl(sz, CTParaRPrImpl.SZ$54, i, (short)2);
    }
    
    @Override
    public CTHpsMeasure insertNewSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().insert_element_user(CTParaRPrImpl.SZ$54, i);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure addNewSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTParaRPrImpl.SZ$54);
            return target;
        }
    }
    
    @Override
    public void removeSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SZ$54, i);
        }
    }
    
    @Override
    public List<CTHpsMeasure> getSzCsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SzCsList extends AbstractList<CTHpsMeasure>
            {
                @Override
                public CTHpsMeasure get(final int i) {
                    return CTParaRPrImpl.this.getSzCsArray(i);
                }
                
                @Override
                public CTHpsMeasure set(final int i, final CTHpsMeasure o) {
                    final CTHpsMeasure old = CTParaRPrImpl.this.getSzCsArray(i);
                    CTParaRPrImpl.this.setSzCsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHpsMeasure o) {
                    CTParaRPrImpl.this.insertNewSzCs(i).set(o);
                }
                
                @Override
                public CTHpsMeasure remove(final int i) {
                    final CTHpsMeasure old = CTParaRPrImpl.this.getSzCsArray(i);
                    CTParaRPrImpl.this.removeSzCs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfSzCsArray();
                }
            }
            return new SzCsList();
        }
    }
    
    @Override
    public CTHpsMeasure[] getSzCsArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SZCS$56, new CTHpsMeasure[0]);
    }
    
    @Override
    public CTHpsMeasure getSzCsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTParaRPrImpl.SZCS$56, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSzCsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.SZCS$56);
        }
    }
    
    @Override
    public void setSzCsArray(final CTHpsMeasure[] szCsArray) {
        this.check_orphaned();
        this.arraySetterHelper(szCsArray, CTParaRPrImpl.SZCS$56);
    }
    
    @Override
    public void setSzCsArray(final int i, final CTHpsMeasure szCs) {
        this.generatedSetterHelperImpl(szCs, CTParaRPrImpl.SZCS$56, i, (short)2);
    }
    
    @Override
    public CTHpsMeasure insertNewSzCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().insert_element_user(CTParaRPrImpl.SZCS$56, i);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure addNewSzCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTParaRPrImpl.SZCS$56);
            return target;
        }
    }
    
    @Override
    public void removeSzCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SZCS$56, i);
        }
    }
    
    @Override
    public List<CTHighlight> getHighlightList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class HighlightList extends AbstractList<CTHighlight>
            {
                @Override
                public CTHighlight get(final int i) {
                    return CTParaRPrImpl.this.getHighlightArray(i);
                }
                
                @Override
                public CTHighlight set(final int i, final CTHighlight o) {
                    final CTHighlight old = CTParaRPrImpl.this.getHighlightArray(i);
                    CTParaRPrImpl.this.setHighlightArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHighlight o) {
                    CTParaRPrImpl.this.insertNewHighlight(i).set(o);
                }
                
                @Override
                public CTHighlight remove(final int i) {
                    final CTHighlight old = CTParaRPrImpl.this.getHighlightArray(i);
                    CTParaRPrImpl.this.removeHighlight(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfHighlightArray();
                }
            }
            return new HighlightList();
        }
    }
    
    @Override
    public CTHighlight[] getHighlightArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.HIGHLIGHT$58, new CTHighlight[0]);
    }
    
    @Override
    public CTHighlight getHighlightArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHighlight target = null;
            target = (CTHighlight)this.get_store().find_element_user(CTParaRPrImpl.HIGHLIGHT$58, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfHighlightArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.HIGHLIGHT$58);
        }
    }
    
    @Override
    public void setHighlightArray(final CTHighlight[] highlightArray) {
        this.check_orphaned();
        this.arraySetterHelper(highlightArray, CTParaRPrImpl.HIGHLIGHT$58);
    }
    
    @Override
    public void setHighlightArray(final int i, final CTHighlight highlight) {
        this.generatedSetterHelperImpl(highlight, CTParaRPrImpl.HIGHLIGHT$58, i, (short)2);
    }
    
    @Override
    public CTHighlight insertNewHighlight(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHighlight target = null;
            target = (CTHighlight)this.get_store().insert_element_user(CTParaRPrImpl.HIGHLIGHT$58, i);
            return target;
        }
    }
    
    @Override
    public CTHighlight addNewHighlight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHighlight target = null;
            target = (CTHighlight)this.get_store().add_element_user(CTParaRPrImpl.HIGHLIGHT$58);
            return target;
        }
    }
    
    @Override
    public void removeHighlight(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.HIGHLIGHT$58, i);
        }
    }
    
    @Override
    public List<CTUnderline> getUList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class UList extends AbstractList<CTUnderline>
            {
                @Override
                public CTUnderline get(final int i) {
                    return CTParaRPrImpl.this.getUArray(i);
                }
                
                @Override
                public CTUnderline set(final int i, final CTUnderline o) {
                    final CTUnderline old = CTParaRPrImpl.this.getUArray(i);
                    CTParaRPrImpl.this.setUArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnderline o) {
                    CTParaRPrImpl.this.insertNewU(i).set(o);
                }
                
                @Override
                public CTUnderline remove(final int i) {
                    final CTUnderline old = CTParaRPrImpl.this.getUArray(i);
                    CTParaRPrImpl.this.removeU(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfUArray();
                }
            }
            return new UList();
        }
    }
    
    @Override
    public CTUnderline[] getUArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.U$60, new CTUnderline[0]);
    }
    
    @Override
    public CTUnderline getUArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderline target = null;
            target = (CTUnderline)this.get_store().find_element_user(CTParaRPrImpl.U$60, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfUArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.U$60);
        }
    }
    
    @Override
    public void setUArray(final CTUnderline[] uArray) {
        this.check_orphaned();
        this.arraySetterHelper(uArray, CTParaRPrImpl.U$60);
    }
    
    @Override
    public void setUArray(final int i, final CTUnderline u) {
        this.generatedSetterHelperImpl(u, CTParaRPrImpl.U$60, i, (short)2);
    }
    
    @Override
    public CTUnderline insertNewU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderline target = null;
            target = (CTUnderline)this.get_store().insert_element_user(CTParaRPrImpl.U$60, i);
            return target;
        }
    }
    
    @Override
    public CTUnderline addNewU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderline target = null;
            target = (CTUnderline)this.get_store().add_element_user(CTParaRPrImpl.U$60);
            return target;
        }
    }
    
    @Override
    public void removeU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.U$60, i);
        }
    }
    
    @Override
    public List<CTTextEffect> getEffectList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EffectList extends AbstractList<CTTextEffect>
            {
                @Override
                public CTTextEffect get(final int i) {
                    return CTParaRPrImpl.this.getEffectArray(i);
                }
                
                @Override
                public CTTextEffect set(final int i, final CTTextEffect o) {
                    final CTTextEffect old = CTParaRPrImpl.this.getEffectArray(i);
                    CTParaRPrImpl.this.setEffectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextEffect o) {
                    CTParaRPrImpl.this.insertNewEffect(i).set((XmlObject)o);
                }
                
                @Override
                public CTTextEffect remove(final int i) {
                    final CTTextEffect old = CTParaRPrImpl.this.getEffectArray(i);
                    CTParaRPrImpl.this.removeEffect(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfEffectArray();
                }
            }
            return new EffectList();
        }
    }
    
    @Override
    public CTTextEffect[] getEffectArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.EFFECT$62, new CTTextEffect[0]);
    }
    
    @Override
    public CTTextEffect getEffectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextEffect target = null;
            target = (CTTextEffect)this.get_store().find_element_user(CTParaRPrImpl.EFFECT$62, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEffectArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.EFFECT$62);
        }
    }
    
    @Override
    public void setEffectArray(final CTTextEffect[] effectArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])effectArray, CTParaRPrImpl.EFFECT$62);
    }
    
    @Override
    public void setEffectArray(final int i, final CTTextEffect effect) {
        this.generatedSetterHelperImpl((XmlObject)effect, CTParaRPrImpl.EFFECT$62, i, (short)2);
    }
    
    @Override
    public CTTextEffect insertNewEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextEffect target = null;
            target = (CTTextEffect)this.get_store().insert_element_user(CTParaRPrImpl.EFFECT$62, i);
            return target;
        }
    }
    
    @Override
    public CTTextEffect addNewEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextEffect target = null;
            target = (CTTextEffect)this.get_store().add_element_user(CTParaRPrImpl.EFFECT$62);
            return target;
        }
    }
    
    @Override
    public void removeEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.EFFECT$62, i);
        }
    }
    
    @Override
    public List<CTBorder> getBdrList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BdrList extends AbstractList<CTBorder>
            {
                @Override
                public CTBorder get(final int i) {
                    return CTParaRPrImpl.this.getBdrArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTParaRPrImpl.this.getBdrArray(i);
                    CTParaRPrImpl.this.setBdrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTParaRPrImpl.this.insertNewBdr(i).set(o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTParaRPrImpl.this.getBdrArray(i);
                    CTParaRPrImpl.this.removeBdr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfBdrArray();
                }
            }
            return new BdrList();
        }
    }
    
    @Override
    public CTBorder[] getBdrArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.BDR$64, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBdrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTParaRPrImpl.BDR$64, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfBdrArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.BDR$64);
        }
    }
    
    @Override
    public void setBdrArray(final CTBorder[] bdrArray) {
        this.check_orphaned();
        this.arraySetterHelper(bdrArray, CTParaRPrImpl.BDR$64);
    }
    
    @Override
    public void setBdrArray(final int i, final CTBorder bdr) {
        this.generatedSetterHelperImpl(bdr, CTParaRPrImpl.BDR$64, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBdr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTParaRPrImpl.BDR$64, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTParaRPrImpl.BDR$64);
            return target;
        }
    }
    
    @Override
    public void removeBdr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.BDR$64, i);
        }
    }
    
    @Override
    public List<CTShd> getShdList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShdList extends AbstractList<CTShd>
            {
                @Override
                public CTShd get(final int i) {
                    return CTParaRPrImpl.this.getShdArray(i);
                }
                
                @Override
                public CTShd set(final int i, final CTShd o) {
                    final CTShd old = CTParaRPrImpl.this.getShdArray(i);
                    CTParaRPrImpl.this.setShdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShd o) {
                    CTParaRPrImpl.this.insertNewShd(i).set(o);
                }
                
                @Override
                public CTShd remove(final int i) {
                    final CTShd old = CTParaRPrImpl.this.getShdArray(i);
                    CTParaRPrImpl.this.removeShd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfShdArray();
                }
            }
            return new ShdList();
        }
    }
    
    @Override
    public CTShd[] getShdArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SHD$66, new CTShd[0]);
    }
    
    @Override
    public CTShd getShdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().find_element_user(CTParaRPrImpl.SHD$66, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfShdArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.SHD$66);
        }
    }
    
    @Override
    public void setShdArray(final CTShd[] shdArray) {
        this.check_orphaned();
        this.arraySetterHelper(shdArray, CTParaRPrImpl.SHD$66);
    }
    
    @Override
    public void setShdArray(final int i, final CTShd shd) {
        this.generatedSetterHelperImpl(shd, CTParaRPrImpl.SHD$66, i, (short)2);
    }
    
    @Override
    public CTShd insertNewShd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().insert_element_user(CTParaRPrImpl.SHD$66, i);
            return target;
        }
    }
    
    @Override
    public CTShd addNewShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().add_element_user(CTParaRPrImpl.SHD$66);
            return target;
        }
    }
    
    @Override
    public void removeShd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SHD$66, i);
        }
    }
    
    @Override
    public List<CTFitText> getFitTextList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FitTextList extends AbstractList<CTFitText>
            {
                @Override
                public CTFitText get(final int i) {
                    return CTParaRPrImpl.this.getFitTextArray(i);
                }
                
                @Override
                public CTFitText set(final int i, final CTFitText o) {
                    final CTFitText old = CTParaRPrImpl.this.getFitTextArray(i);
                    CTParaRPrImpl.this.setFitTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFitText o) {
                    CTParaRPrImpl.this.insertNewFitText(i).set(o);
                }
                
                @Override
                public CTFitText remove(final int i) {
                    final CTFitText old = CTParaRPrImpl.this.getFitTextArray(i);
                    CTParaRPrImpl.this.removeFitText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfFitTextArray();
                }
            }
            return new FitTextList();
        }
    }
    
    @Override
    public CTFitText[] getFitTextArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.FITTEXT$68, new CTFitText[0]);
    }
    
    @Override
    public CTFitText getFitTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFitText target = null;
            target = (CTFitText)this.get_store().find_element_user(CTParaRPrImpl.FITTEXT$68, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFitTextArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.FITTEXT$68);
        }
    }
    
    @Override
    public void setFitTextArray(final CTFitText[] fitTextArray) {
        this.check_orphaned();
        this.arraySetterHelper(fitTextArray, CTParaRPrImpl.FITTEXT$68);
    }
    
    @Override
    public void setFitTextArray(final int i, final CTFitText fitText) {
        this.generatedSetterHelperImpl(fitText, CTParaRPrImpl.FITTEXT$68, i, (short)2);
    }
    
    @Override
    public CTFitText insertNewFitText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFitText target = null;
            target = (CTFitText)this.get_store().insert_element_user(CTParaRPrImpl.FITTEXT$68, i);
            return target;
        }
    }
    
    @Override
    public CTFitText addNewFitText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFitText target = null;
            target = (CTFitText)this.get_store().add_element_user(CTParaRPrImpl.FITTEXT$68);
            return target;
        }
    }
    
    @Override
    public void removeFitText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.FITTEXT$68, i);
        }
    }
    
    @Override
    public List<CTVerticalAlignRun> getVertAlignList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VertAlignList extends AbstractList<CTVerticalAlignRun>
            {
                @Override
                public CTVerticalAlignRun get(final int i) {
                    return CTParaRPrImpl.this.getVertAlignArray(i);
                }
                
                @Override
                public CTVerticalAlignRun set(final int i, final CTVerticalAlignRun o) {
                    final CTVerticalAlignRun old = CTParaRPrImpl.this.getVertAlignArray(i);
                    CTParaRPrImpl.this.setVertAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTVerticalAlignRun o) {
                    CTParaRPrImpl.this.insertNewVertAlign(i).set(o);
                }
                
                @Override
                public CTVerticalAlignRun remove(final int i) {
                    final CTVerticalAlignRun old = CTParaRPrImpl.this.getVertAlignArray(i);
                    CTParaRPrImpl.this.removeVertAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfVertAlignArray();
                }
            }
            return new VertAlignList();
        }
    }
    
    @Override
    public CTVerticalAlignRun[] getVertAlignArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.VERTALIGN$70, new CTVerticalAlignRun[0]);
    }
    
    @Override
    public CTVerticalAlignRun getVertAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignRun target = null;
            target = (CTVerticalAlignRun)this.get_store().find_element_user(CTParaRPrImpl.VERTALIGN$70, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfVertAlignArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.VERTALIGN$70);
        }
    }
    
    @Override
    public void setVertAlignArray(final CTVerticalAlignRun[] vertAlignArray) {
        this.check_orphaned();
        this.arraySetterHelper(vertAlignArray, CTParaRPrImpl.VERTALIGN$70);
    }
    
    @Override
    public void setVertAlignArray(final int i, final CTVerticalAlignRun vertAlign) {
        this.generatedSetterHelperImpl(vertAlign, CTParaRPrImpl.VERTALIGN$70, i, (short)2);
    }
    
    @Override
    public CTVerticalAlignRun insertNewVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignRun target = null;
            target = (CTVerticalAlignRun)this.get_store().insert_element_user(CTParaRPrImpl.VERTALIGN$70, i);
            return target;
        }
    }
    
    @Override
    public CTVerticalAlignRun addNewVertAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignRun target = null;
            target = (CTVerticalAlignRun)this.get_store().add_element_user(CTParaRPrImpl.VERTALIGN$70);
            return target;
        }
    }
    
    @Override
    public void removeVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.VERTALIGN$70, i);
        }
    }
    
    @Override
    public List<CTOnOff> getRtlList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RtlList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getRtlArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getRtlArray(i);
                    CTParaRPrImpl.this.setRtlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewRtl(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getRtlArray(i);
                    CTParaRPrImpl.this.removeRtl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfRtlArray();
                }
            }
            return new RtlList();
        }
    }
    
    @Override
    public CTOnOff[] getRtlArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.RTL$72, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getRtlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.RTL$72, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRtlArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.RTL$72);
        }
    }
    
    @Override
    public void setRtlArray(final CTOnOff[] rtlArray) {
        this.check_orphaned();
        this.arraySetterHelper(rtlArray, CTParaRPrImpl.RTL$72);
    }
    
    @Override
    public void setRtlArray(final int i, final CTOnOff rtl) {
        this.generatedSetterHelperImpl(rtl, CTParaRPrImpl.RTL$72, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewRtl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.RTL$72, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.RTL$72);
            return target;
        }
    }
    
    @Override
    public void removeRtl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.RTL$72, i);
        }
    }
    
    @Override
    public List<CTOnOff> getCsList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CsList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getCsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getCsArray(i);
                    CTParaRPrImpl.this.setCsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewCs(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getCsArray(i);
                    CTParaRPrImpl.this.removeCs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfCsArray();
                }
            }
            return new CsList();
        }
    }
    
    @Override
    public CTOnOff[] getCsArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.CS$74, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getCsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.CS$74, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCsArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.CS$74);
        }
    }
    
    @Override
    public void setCsArray(final CTOnOff[] csArray) {
        this.check_orphaned();
        this.arraySetterHelper(csArray, CTParaRPrImpl.CS$74);
    }
    
    @Override
    public void setCsArray(final int i, final CTOnOff cs) {
        this.generatedSetterHelperImpl(cs, CTParaRPrImpl.CS$74, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.CS$74, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.CS$74);
            return target;
        }
    }
    
    @Override
    public void removeCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.CS$74, i);
        }
    }
    
    @Override
    public List<CTEm> getEmList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EmList extends AbstractList<CTEm>
            {
                @Override
                public CTEm get(final int i) {
                    return CTParaRPrImpl.this.getEmArray(i);
                }
                
                @Override
                public CTEm set(final int i, final CTEm o) {
                    final CTEm old = CTParaRPrImpl.this.getEmArray(i);
                    CTParaRPrImpl.this.setEmArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEm o) {
                    CTParaRPrImpl.this.insertNewEm(i).set(o);
                }
                
                @Override
                public CTEm remove(final int i) {
                    final CTEm old = CTParaRPrImpl.this.getEmArray(i);
                    CTParaRPrImpl.this.removeEm(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfEmArray();
                }
            }
            return new EmList();
        }
    }
    
    @Override
    public CTEm[] getEmArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.EM$76, new CTEm[0]);
    }
    
    @Override
    public CTEm getEmArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEm target = null;
            target = (CTEm)this.get_store().find_element_user(CTParaRPrImpl.EM$76, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEmArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.EM$76);
        }
    }
    
    @Override
    public void setEmArray(final CTEm[] emArray) {
        this.check_orphaned();
        this.arraySetterHelper(emArray, CTParaRPrImpl.EM$76);
    }
    
    @Override
    public void setEmArray(final int i, final CTEm em) {
        this.generatedSetterHelperImpl(em, CTParaRPrImpl.EM$76, i, (short)2);
    }
    
    @Override
    public CTEm insertNewEm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEm target = null;
            target = (CTEm)this.get_store().insert_element_user(CTParaRPrImpl.EM$76, i);
            return target;
        }
    }
    
    @Override
    public CTEm addNewEm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEm target = null;
            target = (CTEm)this.get_store().add_element_user(CTParaRPrImpl.EM$76);
            return target;
        }
    }
    
    @Override
    public void removeEm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.EM$76, i);
        }
    }
    
    @Override
    public List<CTLanguage> getLangList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class LangList extends AbstractList<CTLanguage>
            {
                @Override
                public CTLanguage get(final int i) {
                    return CTParaRPrImpl.this.getLangArray(i);
                }
                
                @Override
                public CTLanguage set(final int i, final CTLanguage o) {
                    final CTLanguage old = CTParaRPrImpl.this.getLangArray(i);
                    CTParaRPrImpl.this.setLangArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLanguage o) {
                    CTParaRPrImpl.this.insertNewLang(i).set(o);
                }
                
                @Override
                public CTLanguage remove(final int i) {
                    final CTLanguage old = CTParaRPrImpl.this.getLangArray(i);
                    CTParaRPrImpl.this.removeLang(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfLangArray();
                }
            }
            return new LangList();
        }
    }
    
    @Override
    public CTLanguage[] getLangArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.LANG$78, new CTLanguage[0]);
    }
    
    @Override
    public CTLanguage getLangArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().find_element_user(CTParaRPrImpl.LANG$78, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfLangArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.LANG$78);
        }
    }
    
    @Override
    public void setLangArray(final CTLanguage[] langArray) {
        this.check_orphaned();
        this.arraySetterHelper(langArray, CTParaRPrImpl.LANG$78);
    }
    
    @Override
    public void setLangArray(final int i, final CTLanguage lang) {
        this.generatedSetterHelperImpl(lang, CTParaRPrImpl.LANG$78, i, (short)2);
    }
    
    @Override
    public CTLanguage insertNewLang(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().insert_element_user(CTParaRPrImpl.LANG$78, i);
            return target;
        }
    }
    
    @Override
    public CTLanguage addNewLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().add_element_user(CTParaRPrImpl.LANG$78);
            return target;
        }
    }
    
    @Override
    public void removeLang(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.LANG$78, i);
        }
    }
    
    @Override
    public List<CTEastAsianLayout> getEastAsianLayoutList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EastAsianLayoutList extends AbstractList<CTEastAsianLayout>
            {
                @Override
                public CTEastAsianLayout get(final int i) {
                    return CTParaRPrImpl.this.getEastAsianLayoutArray(i);
                }
                
                @Override
                public CTEastAsianLayout set(final int i, final CTEastAsianLayout o) {
                    final CTEastAsianLayout old = CTParaRPrImpl.this.getEastAsianLayoutArray(i);
                    CTParaRPrImpl.this.setEastAsianLayoutArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEastAsianLayout o) {
                    CTParaRPrImpl.this.insertNewEastAsianLayout(i).set((XmlObject)o);
                }
                
                @Override
                public CTEastAsianLayout remove(final int i) {
                    final CTEastAsianLayout old = CTParaRPrImpl.this.getEastAsianLayoutArray(i);
                    CTParaRPrImpl.this.removeEastAsianLayout(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfEastAsianLayoutArray();
                }
            }
            return new EastAsianLayoutList();
        }
    }
    
    @Override
    public CTEastAsianLayout[] getEastAsianLayoutArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.EASTASIANLAYOUT$80, new CTEastAsianLayout[0]);
    }
    
    @Override
    public CTEastAsianLayout getEastAsianLayoutArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEastAsianLayout target = null;
            target = (CTEastAsianLayout)this.get_store().find_element_user(CTParaRPrImpl.EASTASIANLAYOUT$80, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEastAsianLayoutArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.EASTASIANLAYOUT$80);
        }
    }
    
    @Override
    public void setEastAsianLayoutArray(final CTEastAsianLayout[] eastAsianLayoutArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])eastAsianLayoutArray, CTParaRPrImpl.EASTASIANLAYOUT$80);
    }
    
    @Override
    public void setEastAsianLayoutArray(final int i, final CTEastAsianLayout eastAsianLayout) {
        this.generatedSetterHelperImpl((XmlObject)eastAsianLayout, CTParaRPrImpl.EASTASIANLAYOUT$80, i, (short)2);
    }
    
    @Override
    public CTEastAsianLayout insertNewEastAsianLayout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEastAsianLayout target = null;
            target = (CTEastAsianLayout)this.get_store().insert_element_user(CTParaRPrImpl.EASTASIANLAYOUT$80, i);
            return target;
        }
    }
    
    @Override
    public CTEastAsianLayout addNewEastAsianLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEastAsianLayout target = null;
            target = (CTEastAsianLayout)this.get_store().add_element_user(CTParaRPrImpl.EASTASIANLAYOUT$80);
            return target;
        }
    }
    
    @Override
    public void removeEastAsianLayout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.EASTASIANLAYOUT$80, i);
        }
    }
    
    @Override
    public List<CTOnOff> getSpecVanishList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SpecVanishList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getSpecVanishArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getSpecVanishArray(i);
                    CTParaRPrImpl.this.setSpecVanishArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewSpecVanish(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getSpecVanishArray(i);
                    CTParaRPrImpl.this.removeSpecVanish(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfSpecVanishArray();
                }
            }
            return new SpecVanishList();
        }
    }
    
    @Override
    public CTOnOff[] getSpecVanishArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.SPECVANISH$82, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getSpecVanishArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.SPECVANISH$82, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSpecVanishArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.SPECVANISH$82);
        }
    }
    
    @Override
    public void setSpecVanishArray(final CTOnOff[] specVanishArray) {
        this.check_orphaned();
        this.arraySetterHelper(specVanishArray, CTParaRPrImpl.SPECVANISH$82);
    }
    
    @Override
    public void setSpecVanishArray(final int i, final CTOnOff specVanish) {
        this.generatedSetterHelperImpl(specVanish, CTParaRPrImpl.SPECVANISH$82, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewSpecVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.SPECVANISH$82, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewSpecVanish() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.SPECVANISH$82);
            return target;
        }
    }
    
    @Override
    public void removeSpecVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.SPECVANISH$82, i);
        }
    }
    
    @Override
    public List<CTOnOff> getOMathList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OMathList extends AbstractList<CTOnOff>
            {
                @Override
                public CTOnOff get(final int i) {
                    return CTParaRPrImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTParaRPrImpl.this.getOMathArray(i);
                    CTParaRPrImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTParaRPrImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTParaRPrImpl.this.getOMathArray(i);
                    CTParaRPrImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTParaRPrImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOnOff[] getOMathArray() {
        return this.getXmlObjectArray(CTParaRPrImpl.OMATH$84, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTParaRPrImpl.OMATH$84, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOMathArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.OMATH$84);
        }
    }
    
    @Override
    public void setOMathArray(final CTOnOff[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTParaRPrImpl.OMATH$84);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOnOff oMath) {
        this.generatedSetterHelperImpl(oMath, CTParaRPrImpl.OMATH$84, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTParaRPrImpl.OMATH$84, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTParaRPrImpl.OMATH$84);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.OMATH$84, i);
        }
    }
    
    @Override
    public CTParaRPrChange getRPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTParaRPrChange target = null;
            target = (CTParaRPrChange)this.get_store().find_element_user(CTParaRPrImpl.RPRCHANGE$86, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetRPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTParaRPrImpl.RPRCHANGE$86) != 0;
        }
    }
    
    @Override
    public void setRPrChange(final CTParaRPrChange rPrChange) {
        this.generatedSetterHelperImpl((XmlObject)rPrChange, CTParaRPrImpl.RPRCHANGE$86, 0, (short)1);
    }
    
    @Override
    public CTParaRPrChange addNewRPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTParaRPrChange target = null;
            target = (CTParaRPrChange)this.get_store().add_element_user(CTParaRPrImpl.RPRCHANGE$86);
            return target;
        }
    }
    
    @Override
    public void unsetRPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTParaRPrImpl.RPRCHANGE$86, 0);
        }
    }
    
    static {
        INS$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "ins");
        DEL$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "del");
        MOVEFROM$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveFrom");
        MOVETO$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "moveTo");
        RSTYLE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rStyle");
        RFONTS$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rFonts");
        B$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "b");
        BCS$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bCs");
        I$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "i");
        ICS$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "iCs");
        CAPS$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "caps");
        SMALLCAPS$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "smallCaps");
        STRIKE$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "strike");
        DSTRIKE$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dstrike");
        OUTLINE$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "outline");
        SHADOW$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shadow");
        EMBOSS$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "emboss");
        IMPRINT$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "imprint");
        NOPROOF$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noProof");
        SNAPTOGRID$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "snapToGrid");
        VANISH$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vanish");
        WEBHIDDEN$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "webHidden");
        COLOR$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "color");
        SPACING$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "spacing");
        W$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "w");
        KERN$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "kern");
        POSITION$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "position");
        SZ$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sz");
        SZCS$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "szCs");
        HIGHLIGHT$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "highlight");
        U$60 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "u");
        EFFECT$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "effect");
        BDR$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bdr");
        SHD$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
        FITTEXT$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fitText");
        VERTALIGN$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vertAlign");
        RTL$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rtl");
        CS$74 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cs");
        EM$76 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "em");
        LANG$78 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lang");
        EASTASIANLAYOUT$80 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "eastAsianLayout");
        SPECVANISH$82 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "specVanish");
        OMATH$84 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "oMath");
        RPRCHANGE$86 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPrChange");
    }
}
