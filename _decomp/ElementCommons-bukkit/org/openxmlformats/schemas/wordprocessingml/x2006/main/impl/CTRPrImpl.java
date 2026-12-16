// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPrChange;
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
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRPr;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRPrImpl extends XmlComplexContentImpl implements CTRPr
{
    private static final long serialVersionUID = 1L;
    private static final QName RSTYLE$0;
    private static final QName RFONTS$2;
    private static final QName B$4;
    private static final QName BCS$6;
    private static final QName I$8;
    private static final QName ICS$10;
    private static final QName CAPS$12;
    private static final QName SMALLCAPS$14;
    private static final QName STRIKE$16;
    private static final QName DSTRIKE$18;
    private static final QName OUTLINE$20;
    private static final QName SHADOW$22;
    private static final QName EMBOSS$24;
    private static final QName IMPRINT$26;
    private static final QName NOPROOF$28;
    private static final QName SNAPTOGRID$30;
    private static final QName VANISH$32;
    private static final QName WEBHIDDEN$34;
    private static final QName COLOR$36;
    private static final QName SPACING$38;
    private static final QName W$40;
    private static final QName KERN$42;
    private static final QName POSITION$44;
    private static final QName SZ$46;
    private static final QName SZCS$48;
    private static final QName HIGHLIGHT$50;
    private static final QName U$52;
    private static final QName EFFECT$54;
    private static final QName BDR$56;
    private static final QName SHD$58;
    private static final QName FITTEXT$60;
    private static final QName VERTALIGN$62;
    private static final QName RTL$64;
    private static final QName CS$66;
    private static final QName EM$68;
    private static final QName LANG$70;
    private static final QName EASTASIANLAYOUT$72;
    private static final QName SPECVANISH$74;
    private static final QName OMATH$76;
    private static final QName RPRCHANGE$78;
    
    public CTRPrImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTString> getRStyleList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RStyleList extends AbstractList<CTString>
            {
                @Override
                public CTString get(final int i) {
                    return CTRPrImpl.this.getRStyleArray(i);
                }
                
                @Override
                public CTString set(final int i, final CTString o) {
                    final CTString old = CTRPrImpl.this.getRStyleArray(i);
                    CTRPrImpl.this.setRStyleArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTString o) {
                    CTRPrImpl.this.insertNewRStyle(i).set(o);
                }
                
                @Override
                public CTString remove(final int i) {
                    final CTString old = CTRPrImpl.this.getRStyleArray(i);
                    CTRPrImpl.this.removeRStyle(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfRStyleArray();
                }
            }
            return new RStyleList();
        }
    }
    
    @Override
    public CTString[] getRStyleArray() {
        return this.getXmlObjectArray(CTRPrImpl.RSTYLE$0, new CTString[0]);
    }
    
    @Override
    public CTString getRStyleArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().find_element_user(CTRPrImpl.RSTYLE$0, i);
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
            return this.get_store().count_elements(CTRPrImpl.RSTYLE$0);
        }
    }
    
    @Override
    public void setRStyleArray(final CTString[] rStyleArray) {
        this.check_orphaned();
        this.arraySetterHelper(rStyleArray, CTRPrImpl.RSTYLE$0);
    }
    
    @Override
    public void setRStyleArray(final int i, final CTString rStyle) {
        this.generatedSetterHelperImpl(rStyle, CTRPrImpl.RSTYLE$0, i, (short)2);
    }
    
    @Override
    public CTString insertNewRStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().insert_element_user(CTRPrImpl.RSTYLE$0, i);
            return target;
        }
    }
    
    @Override
    public CTString addNewRStyle() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTString target = null;
            target = (CTString)this.get_store().add_element_user(CTRPrImpl.RSTYLE$0);
            return target;
        }
    }
    
    @Override
    public void removeRStyle(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.RSTYLE$0, i);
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
                    return CTRPrImpl.this.getRFontsArray(i);
                }
                
                @Override
                public CTFonts set(final int i, final CTFonts o) {
                    final CTFonts old = CTRPrImpl.this.getRFontsArray(i);
                    CTRPrImpl.this.setRFontsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFonts o) {
                    CTRPrImpl.this.insertNewRFonts(i).set(o);
                }
                
                @Override
                public CTFonts remove(final int i) {
                    final CTFonts old = CTRPrImpl.this.getRFontsArray(i);
                    CTRPrImpl.this.removeRFonts(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfRFontsArray();
                }
            }
            return new RFontsList();
        }
    }
    
    @Override
    public CTFonts[] getRFontsArray() {
        return this.getXmlObjectArray(CTRPrImpl.RFONTS$2, new CTFonts[0]);
    }
    
    @Override
    public CTFonts getRFontsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().find_element_user(CTRPrImpl.RFONTS$2, i);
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
            return this.get_store().count_elements(CTRPrImpl.RFONTS$2);
        }
    }
    
    @Override
    public void setRFontsArray(final CTFonts[] rFontsArray) {
        this.check_orphaned();
        this.arraySetterHelper(rFontsArray, CTRPrImpl.RFONTS$2);
    }
    
    @Override
    public void setRFontsArray(final int i, final CTFonts rFonts) {
        this.generatedSetterHelperImpl(rFonts, CTRPrImpl.RFONTS$2, i, (short)2);
    }
    
    @Override
    public CTFonts insertNewRFonts(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().insert_element_user(CTRPrImpl.RFONTS$2, i);
            return target;
        }
    }
    
    @Override
    public CTFonts addNewRFonts() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFonts target = null;
            target = (CTFonts)this.get_store().add_element_user(CTRPrImpl.RFONTS$2);
            return target;
        }
    }
    
    @Override
    public void removeRFonts(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.RFONTS$2, i);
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
                    return CTRPrImpl.this.getBArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getBArray(i);
                    CTRPrImpl.this.setBArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewB(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getBArray(i);
                    CTRPrImpl.this.removeB(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfBArray();
                }
            }
            return new BList();
        }
    }
    
    @Override
    public CTOnOff[] getBArray() {
        return this.getXmlObjectArray(CTRPrImpl.B$4, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getBArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.B$4, i);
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
            return this.get_store().count_elements(CTRPrImpl.B$4);
        }
    }
    
    @Override
    public void setBArray(final CTOnOff[] bArray) {
        this.check_orphaned();
        this.arraySetterHelper(bArray, CTRPrImpl.B$4);
    }
    
    @Override
    public void setBArray(final int i, final CTOnOff b) {
        this.generatedSetterHelperImpl(b, CTRPrImpl.B$4, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.B$4, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.B$4);
            return target;
        }
    }
    
    @Override
    public void removeB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.B$4, i);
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
                    return CTRPrImpl.this.getBCsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getBCsArray(i);
                    CTRPrImpl.this.setBCsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewBCs(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getBCsArray(i);
                    CTRPrImpl.this.removeBCs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfBCsArray();
                }
            }
            return new BCsList();
        }
    }
    
    @Override
    public CTOnOff[] getBCsArray() {
        return this.getXmlObjectArray(CTRPrImpl.BCS$6, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getBCsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.BCS$6, i);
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
            return this.get_store().count_elements(CTRPrImpl.BCS$6);
        }
    }
    
    @Override
    public void setBCsArray(final CTOnOff[] bCsArray) {
        this.check_orphaned();
        this.arraySetterHelper(bCsArray, CTRPrImpl.BCS$6);
    }
    
    @Override
    public void setBCsArray(final int i, final CTOnOff bCs) {
        this.generatedSetterHelperImpl(bCs, CTRPrImpl.BCS$6, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewBCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.BCS$6, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewBCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.BCS$6);
            return target;
        }
    }
    
    @Override
    public void removeBCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.BCS$6, i);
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
                    return CTRPrImpl.this.getIArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getIArray(i);
                    CTRPrImpl.this.setIArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewI(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getIArray(i);
                    CTRPrImpl.this.removeI(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfIArray();
                }
            }
            return new IList();
        }
    }
    
    @Override
    public CTOnOff[] getIArray() {
        return this.getXmlObjectArray(CTRPrImpl.I$8, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getIArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.I$8, i);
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
            return this.get_store().count_elements(CTRPrImpl.I$8);
        }
    }
    
    @Override
    public void setIArray(final CTOnOff[] iValueArray) {
        this.check_orphaned();
        this.arraySetterHelper(iValueArray, CTRPrImpl.I$8);
    }
    
    @Override
    public void setIArray(final int i, final CTOnOff iValue) {
        this.generatedSetterHelperImpl(iValue, CTRPrImpl.I$8, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.I$8, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.I$8);
            return target;
        }
    }
    
    @Override
    public void removeI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.I$8, i);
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
                    return CTRPrImpl.this.getICsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getICsArray(i);
                    CTRPrImpl.this.setICsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewICs(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getICsArray(i);
                    CTRPrImpl.this.removeICs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfICsArray();
                }
            }
            return new ICsList();
        }
    }
    
    @Override
    public CTOnOff[] getICsArray() {
        return this.getXmlObjectArray(CTRPrImpl.ICS$10, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getICsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.ICS$10, i);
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
            return this.get_store().count_elements(CTRPrImpl.ICS$10);
        }
    }
    
    @Override
    public void setICsArray(final CTOnOff[] iCsArray) {
        this.check_orphaned();
        this.arraySetterHelper(iCsArray, CTRPrImpl.ICS$10);
    }
    
    @Override
    public void setICsArray(final int i, final CTOnOff iCs) {
        this.generatedSetterHelperImpl(iCs, CTRPrImpl.ICS$10, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewICs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.ICS$10, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewICs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.ICS$10);
            return target;
        }
    }
    
    @Override
    public void removeICs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.ICS$10, i);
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
                    return CTRPrImpl.this.getCapsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getCapsArray(i);
                    CTRPrImpl.this.setCapsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewCaps(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getCapsArray(i);
                    CTRPrImpl.this.removeCaps(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfCapsArray();
                }
            }
            return new CapsList();
        }
    }
    
    @Override
    public CTOnOff[] getCapsArray() {
        return this.getXmlObjectArray(CTRPrImpl.CAPS$12, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getCapsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.CAPS$12, i);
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
            return this.get_store().count_elements(CTRPrImpl.CAPS$12);
        }
    }
    
    @Override
    public void setCapsArray(final CTOnOff[] capsArray) {
        this.check_orphaned();
        this.arraySetterHelper(capsArray, CTRPrImpl.CAPS$12);
    }
    
    @Override
    public void setCapsArray(final int i, final CTOnOff caps) {
        this.generatedSetterHelperImpl(caps, CTRPrImpl.CAPS$12, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.CAPS$12, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.CAPS$12);
            return target;
        }
    }
    
    @Override
    public void removeCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.CAPS$12, i);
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
                    return CTRPrImpl.this.getSmallCapsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getSmallCapsArray(i);
                    CTRPrImpl.this.setSmallCapsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewSmallCaps(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getSmallCapsArray(i);
                    CTRPrImpl.this.removeSmallCaps(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfSmallCapsArray();
                }
            }
            return new SmallCapsList();
        }
    }
    
    @Override
    public CTOnOff[] getSmallCapsArray() {
        return this.getXmlObjectArray(CTRPrImpl.SMALLCAPS$14, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getSmallCapsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.SMALLCAPS$14, i);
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
            return this.get_store().count_elements(CTRPrImpl.SMALLCAPS$14);
        }
    }
    
    @Override
    public void setSmallCapsArray(final CTOnOff[] smallCapsArray) {
        this.check_orphaned();
        this.arraySetterHelper(smallCapsArray, CTRPrImpl.SMALLCAPS$14);
    }
    
    @Override
    public void setSmallCapsArray(final int i, final CTOnOff smallCaps) {
        this.generatedSetterHelperImpl(smallCaps, CTRPrImpl.SMALLCAPS$14, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewSmallCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.SMALLCAPS$14, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewSmallCaps() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.SMALLCAPS$14);
            return target;
        }
    }
    
    @Override
    public void removeSmallCaps(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SMALLCAPS$14, i);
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
                    return CTRPrImpl.this.getStrikeArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getStrikeArray(i);
                    CTRPrImpl.this.setStrikeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewStrike(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getStrikeArray(i);
                    CTRPrImpl.this.removeStrike(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfStrikeArray();
                }
            }
            return new StrikeList();
        }
    }
    
    @Override
    public CTOnOff[] getStrikeArray() {
        return this.getXmlObjectArray(CTRPrImpl.STRIKE$16, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getStrikeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.STRIKE$16, i);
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
            return this.get_store().count_elements(CTRPrImpl.STRIKE$16);
        }
    }
    
    @Override
    public void setStrikeArray(final CTOnOff[] strikeArray) {
        this.check_orphaned();
        this.arraySetterHelper(strikeArray, CTRPrImpl.STRIKE$16);
    }
    
    @Override
    public void setStrikeArray(final int i, final CTOnOff strike) {
        this.generatedSetterHelperImpl(strike, CTRPrImpl.STRIKE$16, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.STRIKE$16, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.STRIKE$16);
            return target;
        }
    }
    
    @Override
    public void removeStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.STRIKE$16, i);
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
                    return CTRPrImpl.this.getDstrikeArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getDstrikeArray(i);
                    CTRPrImpl.this.setDstrikeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewDstrike(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getDstrikeArray(i);
                    CTRPrImpl.this.removeDstrike(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfDstrikeArray();
                }
            }
            return new DstrikeList();
        }
    }
    
    @Override
    public CTOnOff[] getDstrikeArray() {
        return this.getXmlObjectArray(CTRPrImpl.DSTRIKE$18, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getDstrikeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.DSTRIKE$18, i);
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
            return this.get_store().count_elements(CTRPrImpl.DSTRIKE$18);
        }
    }
    
    @Override
    public void setDstrikeArray(final CTOnOff[] dstrikeArray) {
        this.check_orphaned();
        this.arraySetterHelper(dstrikeArray, CTRPrImpl.DSTRIKE$18);
    }
    
    @Override
    public void setDstrikeArray(final int i, final CTOnOff dstrike) {
        this.generatedSetterHelperImpl(dstrike, CTRPrImpl.DSTRIKE$18, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewDstrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.DSTRIKE$18, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewDstrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.DSTRIKE$18);
            return target;
        }
    }
    
    @Override
    public void removeDstrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.DSTRIKE$18, i);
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
                    return CTRPrImpl.this.getOutlineArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getOutlineArray(i);
                    CTRPrImpl.this.setOutlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewOutline(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getOutlineArray(i);
                    CTRPrImpl.this.removeOutline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfOutlineArray();
                }
            }
            return new OutlineList();
        }
    }
    
    @Override
    public CTOnOff[] getOutlineArray() {
        return this.getXmlObjectArray(CTRPrImpl.OUTLINE$20, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getOutlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.OUTLINE$20, i);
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
            return this.get_store().count_elements(CTRPrImpl.OUTLINE$20);
        }
    }
    
    @Override
    public void setOutlineArray(final CTOnOff[] outlineArray) {
        this.check_orphaned();
        this.arraySetterHelper(outlineArray, CTRPrImpl.OUTLINE$20);
    }
    
    @Override
    public void setOutlineArray(final int i, final CTOnOff outline) {
        this.generatedSetterHelperImpl(outline, CTRPrImpl.OUTLINE$20, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.OUTLINE$20, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.OUTLINE$20);
            return target;
        }
    }
    
    @Override
    public void removeOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.OUTLINE$20, i);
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
                    return CTRPrImpl.this.getShadowArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getShadowArray(i);
                    CTRPrImpl.this.setShadowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewShadow(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getShadowArray(i);
                    CTRPrImpl.this.removeShadow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfShadowArray();
                }
            }
            return new ShadowList();
        }
    }
    
    @Override
    public CTOnOff[] getShadowArray() {
        return this.getXmlObjectArray(CTRPrImpl.SHADOW$22, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getShadowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.SHADOW$22, i);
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
            return this.get_store().count_elements(CTRPrImpl.SHADOW$22);
        }
    }
    
    @Override
    public void setShadowArray(final CTOnOff[] shadowArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadowArray, CTRPrImpl.SHADOW$22);
    }
    
    @Override
    public void setShadowArray(final int i, final CTOnOff shadow) {
        this.generatedSetterHelperImpl(shadow, CTRPrImpl.SHADOW$22, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.SHADOW$22, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.SHADOW$22);
            return target;
        }
    }
    
    @Override
    public void removeShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SHADOW$22, i);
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
                    return CTRPrImpl.this.getEmbossArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getEmbossArray(i);
                    CTRPrImpl.this.setEmbossArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewEmboss(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getEmbossArray(i);
                    CTRPrImpl.this.removeEmboss(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfEmbossArray();
                }
            }
            return new EmbossList();
        }
    }
    
    @Override
    public CTOnOff[] getEmbossArray() {
        return this.getXmlObjectArray(CTRPrImpl.EMBOSS$24, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getEmbossArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.EMBOSS$24, i);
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
            return this.get_store().count_elements(CTRPrImpl.EMBOSS$24);
        }
    }
    
    @Override
    public void setEmbossArray(final CTOnOff[] embossArray) {
        this.check_orphaned();
        this.arraySetterHelper(embossArray, CTRPrImpl.EMBOSS$24);
    }
    
    @Override
    public void setEmbossArray(final int i, final CTOnOff emboss) {
        this.generatedSetterHelperImpl(emboss, CTRPrImpl.EMBOSS$24, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewEmboss(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.EMBOSS$24, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewEmboss() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.EMBOSS$24);
            return target;
        }
    }
    
    @Override
    public void removeEmboss(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.EMBOSS$24, i);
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
                    return CTRPrImpl.this.getImprintArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getImprintArray(i);
                    CTRPrImpl.this.setImprintArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewImprint(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getImprintArray(i);
                    CTRPrImpl.this.removeImprint(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfImprintArray();
                }
            }
            return new ImprintList();
        }
    }
    
    @Override
    public CTOnOff[] getImprintArray() {
        return this.getXmlObjectArray(CTRPrImpl.IMPRINT$26, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getImprintArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.IMPRINT$26, i);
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
            return this.get_store().count_elements(CTRPrImpl.IMPRINT$26);
        }
    }
    
    @Override
    public void setImprintArray(final CTOnOff[] imprintArray) {
        this.check_orphaned();
        this.arraySetterHelper(imprintArray, CTRPrImpl.IMPRINT$26);
    }
    
    @Override
    public void setImprintArray(final int i, final CTOnOff imprint) {
        this.generatedSetterHelperImpl(imprint, CTRPrImpl.IMPRINT$26, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewImprint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.IMPRINT$26, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewImprint() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.IMPRINT$26);
            return target;
        }
    }
    
    @Override
    public void removeImprint(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.IMPRINT$26, i);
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
                    return CTRPrImpl.this.getNoProofArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getNoProofArray(i);
                    CTRPrImpl.this.setNoProofArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewNoProof(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getNoProofArray(i);
                    CTRPrImpl.this.removeNoProof(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfNoProofArray();
                }
            }
            return new NoProofList();
        }
    }
    
    @Override
    public CTOnOff[] getNoProofArray() {
        return this.getXmlObjectArray(CTRPrImpl.NOPROOF$28, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getNoProofArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.NOPROOF$28, i);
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
            return this.get_store().count_elements(CTRPrImpl.NOPROOF$28);
        }
    }
    
    @Override
    public void setNoProofArray(final CTOnOff[] noProofArray) {
        this.check_orphaned();
        this.arraySetterHelper(noProofArray, CTRPrImpl.NOPROOF$28);
    }
    
    @Override
    public void setNoProofArray(final int i, final CTOnOff noProof) {
        this.generatedSetterHelperImpl(noProof, CTRPrImpl.NOPROOF$28, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewNoProof(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.NOPROOF$28, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewNoProof() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.NOPROOF$28);
            return target;
        }
    }
    
    @Override
    public void removeNoProof(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.NOPROOF$28, i);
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
                    return CTRPrImpl.this.getSnapToGridArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getSnapToGridArray(i);
                    CTRPrImpl.this.setSnapToGridArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewSnapToGrid(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getSnapToGridArray(i);
                    CTRPrImpl.this.removeSnapToGrid(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfSnapToGridArray();
                }
            }
            return new SnapToGridList();
        }
    }
    
    @Override
    public CTOnOff[] getSnapToGridArray() {
        return this.getXmlObjectArray(CTRPrImpl.SNAPTOGRID$30, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getSnapToGridArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.SNAPTOGRID$30, i);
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
            return this.get_store().count_elements(CTRPrImpl.SNAPTOGRID$30);
        }
    }
    
    @Override
    public void setSnapToGridArray(final CTOnOff[] snapToGridArray) {
        this.check_orphaned();
        this.arraySetterHelper(snapToGridArray, CTRPrImpl.SNAPTOGRID$30);
    }
    
    @Override
    public void setSnapToGridArray(final int i, final CTOnOff snapToGrid) {
        this.generatedSetterHelperImpl(snapToGrid, CTRPrImpl.SNAPTOGRID$30, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewSnapToGrid(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.SNAPTOGRID$30, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewSnapToGrid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.SNAPTOGRID$30);
            return target;
        }
    }
    
    @Override
    public void removeSnapToGrid(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SNAPTOGRID$30, i);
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
                    return CTRPrImpl.this.getVanishArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getVanishArray(i);
                    CTRPrImpl.this.setVanishArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewVanish(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getVanishArray(i);
                    CTRPrImpl.this.removeVanish(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfVanishArray();
                }
            }
            return new VanishList();
        }
    }
    
    @Override
    public CTOnOff[] getVanishArray() {
        return this.getXmlObjectArray(CTRPrImpl.VANISH$32, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getVanishArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.VANISH$32, i);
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
            return this.get_store().count_elements(CTRPrImpl.VANISH$32);
        }
    }
    
    @Override
    public void setVanishArray(final CTOnOff[] vanishArray) {
        this.check_orphaned();
        this.arraySetterHelper(vanishArray, CTRPrImpl.VANISH$32);
    }
    
    @Override
    public void setVanishArray(final int i, final CTOnOff vanish) {
        this.generatedSetterHelperImpl(vanish, CTRPrImpl.VANISH$32, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.VANISH$32, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewVanish() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.VANISH$32);
            return target;
        }
    }
    
    @Override
    public void removeVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.VANISH$32, i);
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
                    return CTRPrImpl.this.getWebHiddenArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getWebHiddenArray(i);
                    CTRPrImpl.this.setWebHiddenArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewWebHidden(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getWebHiddenArray(i);
                    CTRPrImpl.this.removeWebHidden(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfWebHiddenArray();
                }
            }
            return new WebHiddenList();
        }
    }
    
    @Override
    public CTOnOff[] getWebHiddenArray() {
        return this.getXmlObjectArray(CTRPrImpl.WEBHIDDEN$34, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getWebHiddenArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.WEBHIDDEN$34, i);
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
            return this.get_store().count_elements(CTRPrImpl.WEBHIDDEN$34);
        }
    }
    
    @Override
    public void setWebHiddenArray(final CTOnOff[] webHiddenArray) {
        this.check_orphaned();
        this.arraySetterHelper(webHiddenArray, CTRPrImpl.WEBHIDDEN$34);
    }
    
    @Override
    public void setWebHiddenArray(final int i, final CTOnOff webHidden) {
        this.generatedSetterHelperImpl(webHidden, CTRPrImpl.WEBHIDDEN$34, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewWebHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.WEBHIDDEN$34, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewWebHidden() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.WEBHIDDEN$34);
            return target;
        }
    }
    
    @Override
    public void removeWebHidden(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.WEBHIDDEN$34, i);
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
                    return CTRPrImpl.this.getColorArray(i);
                }
                
                @Override
                public CTColor set(final int i, final CTColor o) {
                    final CTColor old = CTRPrImpl.this.getColorArray(i);
                    CTRPrImpl.this.setColorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColor o) {
                    CTRPrImpl.this.insertNewColor(i).set(o);
                }
                
                @Override
                public CTColor remove(final int i) {
                    final CTColor old = CTRPrImpl.this.getColorArray(i);
                    CTRPrImpl.this.removeColor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfColorArray();
                }
            }
            return new ColorList();
        }
    }
    
    @Override
    public CTColor[] getColorArray() {
        return this.getXmlObjectArray(CTRPrImpl.COLOR$36, new CTColor[0]);
    }
    
    @Override
    public CTColor getColorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTRPrImpl.COLOR$36, i);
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
            return this.get_store().count_elements(CTRPrImpl.COLOR$36);
        }
    }
    
    @Override
    public void setColorArray(final CTColor[] colorArray) {
        this.check_orphaned();
        this.arraySetterHelper(colorArray, CTRPrImpl.COLOR$36);
    }
    
    @Override
    public void setColorArray(final int i, final CTColor color) {
        this.generatedSetterHelperImpl(color, CTRPrImpl.COLOR$36, i, (short)2);
    }
    
    @Override
    public CTColor insertNewColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().insert_element_user(CTRPrImpl.COLOR$36, i);
            return target;
        }
    }
    
    @Override
    public CTColor addNewColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTRPrImpl.COLOR$36);
            return target;
        }
    }
    
    @Override
    public void removeColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.COLOR$36, i);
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
                    return CTRPrImpl.this.getSpacingArray(i);
                }
                
                @Override
                public CTSignedTwipsMeasure set(final int i, final CTSignedTwipsMeasure o) {
                    final CTSignedTwipsMeasure old = CTRPrImpl.this.getSpacingArray(i);
                    CTRPrImpl.this.setSpacingArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSignedTwipsMeasure o) {
                    CTRPrImpl.this.insertNewSpacing(i).set(o);
                }
                
                @Override
                public CTSignedTwipsMeasure remove(final int i) {
                    final CTSignedTwipsMeasure old = CTRPrImpl.this.getSpacingArray(i);
                    CTRPrImpl.this.removeSpacing(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfSpacingArray();
                }
            }
            return new SpacingList();
        }
    }
    
    @Override
    public CTSignedTwipsMeasure[] getSpacingArray() {
        return this.getXmlObjectArray(CTRPrImpl.SPACING$38, new CTSignedTwipsMeasure[0]);
    }
    
    @Override
    public CTSignedTwipsMeasure getSpacingArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedTwipsMeasure target = null;
            target = (CTSignedTwipsMeasure)this.get_store().find_element_user(CTRPrImpl.SPACING$38, i);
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
            return this.get_store().count_elements(CTRPrImpl.SPACING$38);
        }
    }
    
    @Override
    public void setSpacingArray(final CTSignedTwipsMeasure[] spacingArray) {
        this.check_orphaned();
        this.arraySetterHelper(spacingArray, CTRPrImpl.SPACING$38);
    }
    
    @Override
    public void setSpacingArray(final int i, final CTSignedTwipsMeasure spacing) {
        this.generatedSetterHelperImpl(spacing, CTRPrImpl.SPACING$38, i, (short)2);
    }
    
    @Override
    public CTSignedTwipsMeasure insertNewSpacing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedTwipsMeasure target = null;
            target = (CTSignedTwipsMeasure)this.get_store().insert_element_user(CTRPrImpl.SPACING$38, i);
            return target;
        }
    }
    
    @Override
    public CTSignedTwipsMeasure addNewSpacing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedTwipsMeasure target = null;
            target = (CTSignedTwipsMeasure)this.get_store().add_element_user(CTRPrImpl.SPACING$38);
            return target;
        }
    }
    
    @Override
    public void removeSpacing(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SPACING$38, i);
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
                    return CTRPrImpl.this.getWArray(i);
                }
                
                @Override
                public CTTextScale set(final int i, final CTTextScale o) {
                    final CTTextScale old = CTRPrImpl.this.getWArray(i);
                    CTRPrImpl.this.setWArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextScale o) {
                    CTRPrImpl.this.insertNewW(i).set(o);
                }
                
                @Override
                public CTTextScale remove(final int i) {
                    final CTTextScale old = CTRPrImpl.this.getWArray(i);
                    CTRPrImpl.this.removeW(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfWArray();
                }
            }
            return new WList();
        }
    }
    
    @Override
    public CTTextScale[] getWArray() {
        return this.getXmlObjectArray(CTRPrImpl.W$40, new CTTextScale[0]);
    }
    
    @Override
    public CTTextScale getWArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextScale target = null;
            target = (CTTextScale)this.get_store().find_element_user(CTRPrImpl.W$40, i);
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
            return this.get_store().count_elements(CTRPrImpl.W$40);
        }
    }
    
    @Override
    public void setWArray(final CTTextScale[] wArray) {
        this.check_orphaned();
        this.arraySetterHelper(wArray, CTRPrImpl.W$40);
    }
    
    @Override
    public void setWArray(final int i, final CTTextScale w) {
        this.generatedSetterHelperImpl(w, CTRPrImpl.W$40, i, (short)2);
    }
    
    @Override
    public CTTextScale insertNewW(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextScale target = null;
            target = (CTTextScale)this.get_store().insert_element_user(CTRPrImpl.W$40, i);
            return target;
        }
    }
    
    @Override
    public CTTextScale addNewW() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextScale target = null;
            target = (CTTextScale)this.get_store().add_element_user(CTRPrImpl.W$40);
            return target;
        }
    }
    
    @Override
    public void removeW(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.W$40, i);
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
                    return CTRPrImpl.this.getKernArray(i);
                }
                
                @Override
                public CTHpsMeasure set(final int i, final CTHpsMeasure o) {
                    final CTHpsMeasure old = CTRPrImpl.this.getKernArray(i);
                    CTRPrImpl.this.setKernArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHpsMeasure o) {
                    CTRPrImpl.this.insertNewKern(i).set(o);
                }
                
                @Override
                public CTHpsMeasure remove(final int i) {
                    final CTHpsMeasure old = CTRPrImpl.this.getKernArray(i);
                    CTRPrImpl.this.removeKern(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfKernArray();
                }
            }
            return new KernList();
        }
    }
    
    @Override
    public CTHpsMeasure[] getKernArray() {
        return this.getXmlObjectArray(CTRPrImpl.KERN$42, new CTHpsMeasure[0]);
    }
    
    @Override
    public CTHpsMeasure getKernArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTRPrImpl.KERN$42, i);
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
            return this.get_store().count_elements(CTRPrImpl.KERN$42);
        }
    }
    
    @Override
    public void setKernArray(final CTHpsMeasure[] kernArray) {
        this.check_orphaned();
        this.arraySetterHelper(kernArray, CTRPrImpl.KERN$42);
    }
    
    @Override
    public void setKernArray(final int i, final CTHpsMeasure kern) {
        this.generatedSetterHelperImpl(kern, CTRPrImpl.KERN$42, i, (short)2);
    }
    
    @Override
    public CTHpsMeasure insertNewKern(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().insert_element_user(CTRPrImpl.KERN$42, i);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure addNewKern() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTRPrImpl.KERN$42);
            return target;
        }
    }
    
    @Override
    public void removeKern(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.KERN$42, i);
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
                    return CTRPrImpl.this.getPositionArray(i);
                }
                
                @Override
                public CTSignedHpsMeasure set(final int i, final CTSignedHpsMeasure o) {
                    final CTSignedHpsMeasure old = CTRPrImpl.this.getPositionArray(i);
                    CTRPrImpl.this.setPositionArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSignedHpsMeasure o) {
                    CTRPrImpl.this.insertNewPosition(i).set(o);
                }
                
                @Override
                public CTSignedHpsMeasure remove(final int i) {
                    final CTSignedHpsMeasure old = CTRPrImpl.this.getPositionArray(i);
                    CTRPrImpl.this.removePosition(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfPositionArray();
                }
            }
            return new PositionList();
        }
    }
    
    @Override
    public CTSignedHpsMeasure[] getPositionArray() {
        return this.getXmlObjectArray(CTRPrImpl.POSITION$44, new CTSignedHpsMeasure[0]);
    }
    
    @Override
    public CTSignedHpsMeasure getPositionArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedHpsMeasure target = null;
            target = (CTSignedHpsMeasure)this.get_store().find_element_user(CTRPrImpl.POSITION$44, i);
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
            return this.get_store().count_elements(CTRPrImpl.POSITION$44);
        }
    }
    
    @Override
    public void setPositionArray(final CTSignedHpsMeasure[] positionArray) {
        this.check_orphaned();
        this.arraySetterHelper(positionArray, CTRPrImpl.POSITION$44);
    }
    
    @Override
    public void setPositionArray(final int i, final CTSignedHpsMeasure position) {
        this.generatedSetterHelperImpl(position, CTRPrImpl.POSITION$44, i, (short)2);
    }
    
    @Override
    public CTSignedHpsMeasure insertNewPosition(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedHpsMeasure target = null;
            target = (CTSignedHpsMeasure)this.get_store().insert_element_user(CTRPrImpl.POSITION$44, i);
            return target;
        }
    }
    
    @Override
    public CTSignedHpsMeasure addNewPosition() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSignedHpsMeasure target = null;
            target = (CTSignedHpsMeasure)this.get_store().add_element_user(CTRPrImpl.POSITION$44);
            return target;
        }
    }
    
    @Override
    public void removePosition(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.POSITION$44, i);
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
                    return CTRPrImpl.this.getSzArray(i);
                }
                
                @Override
                public CTHpsMeasure set(final int i, final CTHpsMeasure o) {
                    final CTHpsMeasure old = CTRPrImpl.this.getSzArray(i);
                    CTRPrImpl.this.setSzArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHpsMeasure o) {
                    CTRPrImpl.this.insertNewSz(i).set(o);
                }
                
                @Override
                public CTHpsMeasure remove(final int i) {
                    final CTHpsMeasure old = CTRPrImpl.this.getSzArray(i);
                    CTRPrImpl.this.removeSz(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfSzArray();
                }
            }
            return new SzList();
        }
    }
    
    @Override
    public CTHpsMeasure[] getSzArray() {
        return this.getXmlObjectArray(CTRPrImpl.SZ$46, new CTHpsMeasure[0]);
    }
    
    @Override
    public CTHpsMeasure getSzArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTRPrImpl.SZ$46, i);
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
            return this.get_store().count_elements(CTRPrImpl.SZ$46);
        }
    }
    
    @Override
    public void setSzArray(final CTHpsMeasure[] szArray) {
        this.check_orphaned();
        this.arraySetterHelper(szArray, CTRPrImpl.SZ$46);
    }
    
    @Override
    public void setSzArray(final int i, final CTHpsMeasure sz) {
        this.generatedSetterHelperImpl(sz, CTRPrImpl.SZ$46, i, (short)2);
    }
    
    @Override
    public CTHpsMeasure insertNewSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().insert_element_user(CTRPrImpl.SZ$46, i);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure addNewSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTRPrImpl.SZ$46);
            return target;
        }
    }
    
    @Override
    public void removeSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SZ$46, i);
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
                    return CTRPrImpl.this.getSzCsArray(i);
                }
                
                @Override
                public CTHpsMeasure set(final int i, final CTHpsMeasure o) {
                    final CTHpsMeasure old = CTRPrImpl.this.getSzCsArray(i);
                    CTRPrImpl.this.setSzCsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHpsMeasure o) {
                    CTRPrImpl.this.insertNewSzCs(i).set(o);
                }
                
                @Override
                public CTHpsMeasure remove(final int i) {
                    final CTHpsMeasure old = CTRPrImpl.this.getSzCsArray(i);
                    CTRPrImpl.this.removeSzCs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfSzCsArray();
                }
            }
            return new SzCsList();
        }
    }
    
    @Override
    public CTHpsMeasure[] getSzCsArray() {
        return this.getXmlObjectArray(CTRPrImpl.SZCS$48, new CTHpsMeasure[0]);
    }
    
    @Override
    public CTHpsMeasure getSzCsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().find_element_user(CTRPrImpl.SZCS$48, i);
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
            return this.get_store().count_elements(CTRPrImpl.SZCS$48);
        }
    }
    
    @Override
    public void setSzCsArray(final CTHpsMeasure[] szCsArray) {
        this.check_orphaned();
        this.arraySetterHelper(szCsArray, CTRPrImpl.SZCS$48);
    }
    
    @Override
    public void setSzCsArray(final int i, final CTHpsMeasure szCs) {
        this.generatedSetterHelperImpl(szCs, CTRPrImpl.SZCS$48, i, (short)2);
    }
    
    @Override
    public CTHpsMeasure insertNewSzCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().insert_element_user(CTRPrImpl.SZCS$48, i);
            return target;
        }
    }
    
    @Override
    public CTHpsMeasure addNewSzCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHpsMeasure target = null;
            target = (CTHpsMeasure)this.get_store().add_element_user(CTRPrImpl.SZCS$48);
            return target;
        }
    }
    
    @Override
    public void removeSzCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SZCS$48, i);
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
                    return CTRPrImpl.this.getHighlightArray(i);
                }
                
                @Override
                public CTHighlight set(final int i, final CTHighlight o) {
                    final CTHighlight old = CTRPrImpl.this.getHighlightArray(i);
                    CTRPrImpl.this.setHighlightArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTHighlight o) {
                    CTRPrImpl.this.insertNewHighlight(i).set(o);
                }
                
                @Override
                public CTHighlight remove(final int i) {
                    final CTHighlight old = CTRPrImpl.this.getHighlightArray(i);
                    CTRPrImpl.this.removeHighlight(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfHighlightArray();
                }
            }
            return new HighlightList();
        }
    }
    
    @Override
    public CTHighlight[] getHighlightArray() {
        return this.getXmlObjectArray(CTRPrImpl.HIGHLIGHT$50, new CTHighlight[0]);
    }
    
    @Override
    public CTHighlight getHighlightArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHighlight target = null;
            target = (CTHighlight)this.get_store().find_element_user(CTRPrImpl.HIGHLIGHT$50, i);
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
            return this.get_store().count_elements(CTRPrImpl.HIGHLIGHT$50);
        }
    }
    
    @Override
    public void setHighlightArray(final CTHighlight[] highlightArray) {
        this.check_orphaned();
        this.arraySetterHelper(highlightArray, CTRPrImpl.HIGHLIGHT$50);
    }
    
    @Override
    public void setHighlightArray(final int i, final CTHighlight highlight) {
        this.generatedSetterHelperImpl(highlight, CTRPrImpl.HIGHLIGHT$50, i, (short)2);
    }
    
    @Override
    public CTHighlight insertNewHighlight(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHighlight target = null;
            target = (CTHighlight)this.get_store().insert_element_user(CTRPrImpl.HIGHLIGHT$50, i);
            return target;
        }
    }
    
    @Override
    public CTHighlight addNewHighlight() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTHighlight target = null;
            target = (CTHighlight)this.get_store().add_element_user(CTRPrImpl.HIGHLIGHT$50);
            return target;
        }
    }
    
    @Override
    public void removeHighlight(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.HIGHLIGHT$50, i);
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
                    return CTRPrImpl.this.getUArray(i);
                }
                
                @Override
                public CTUnderline set(final int i, final CTUnderline o) {
                    final CTUnderline old = CTRPrImpl.this.getUArray(i);
                    CTRPrImpl.this.setUArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnderline o) {
                    CTRPrImpl.this.insertNewU(i).set(o);
                }
                
                @Override
                public CTUnderline remove(final int i) {
                    final CTUnderline old = CTRPrImpl.this.getUArray(i);
                    CTRPrImpl.this.removeU(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfUArray();
                }
            }
            return new UList();
        }
    }
    
    @Override
    public CTUnderline[] getUArray() {
        return this.getXmlObjectArray(CTRPrImpl.U$52, new CTUnderline[0]);
    }
    
    @Override
    public CTUnderline getUArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderline target = null;
            target = (CTUnderline)this.get_store().find_element_user(CTRPrImpl.U$52, i);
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
            return this.get_store().count_elements(CTRPrImpl.U$52);
        }
    }
    
    @Override
    public void setUArray(final CTUnderline[] uArray) {
        this.check_orphaned();
        this.arraySetterHelper(uArray, CTRPrImpl.U$52);
    }
    
    @Override
    public void setUArray(final int i, final CTUnderline u) {
        this.generatedSetterHelperImpl(u, CTRPrImpl.U$52, i, (short)2);
    }
    
    @Override
    public CTUnderline insertNewU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderline target = null;
            target = (CTUnderline)this.get_store().insert_element_user(CTRPrImpl.U$52, i);
            return target;
        }
    }
    
    @Override
    public CTUnderline addNewU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderline target = null;
            target = (CTUnderline)this.get_store().add_element_user(CTRPrImpl.U$52);
            return target;
        }
    }
    
    @Override
    public void removeU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.U$52, i);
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
                    return CTRPrImpl.this.getEffectArray(i);
                }
                
                @Override
                public CTTextEffect set(final int i, final CTTextEffect o) {
                    final CTTextEffect old = CTRPrImpl.this.getEffectArray(i);
                    CTRPrImpl.this.setEffectArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTextEffect o) {
                    CTRPrImpl.this.insertNewEffect(i).set((XmlObject)o);
                }
                
                @Override
                public CTTextEffect remove(final int i) {
                    final CTTextEffect old = CTRPrImpl.this.getEffectArray(i);
                    CTRPrImpl.this.removeEffect(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfEffectArray();
                }
            }
            return new EffectList();
        }
    }
    
    @Override
    public CTTextEffect[] getEffectArray() {
        return this.getXmlObjectArray(CTRPrImpl.EFFECT$54, new CTTextEffect[0]);
    }
    
    @Override
    public CTTextEffect getEffectArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextEffect target = null;
            target = (CTTextEffect)this.get_store().find_element_user(CTRPrImpl.EFFECT$54, i);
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
            return this.get_store().count_elements(CTRPrImpl.EFFECT$54);
        }
    }
    
    @Override
    public void setEffectArray(final CTTextEffect[] effectArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])effectArray, CTRPrImpl.EFFECT$54);
    }
    
    @Override
    public void setEffectArray(final int i, final CTTextEffect effect) {
        this.generatedSetterHelperImpl((XmlObject)effect, CTRPrImpl.EFFECT$54, i, (short)2);
    }
    
    @Override
    public CTTextEffect insertNewEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextEffect target = null;
            target = (CTTextEffect)this.get_store().insert_element_user(CTRPrImpl.EFFECT$54, i);
            return target;
        }
    }
    
    @Override
    public CTTextEffect addNewEffect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextEffect target = null;
            target = (CTTextEffect)this.get_store().add_element_user(CTRPrImpl.EFFECT$54);
            return target;
        }
    }
    
    @Override
    public void removeEffect(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.EFFECT$54, i);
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
                    return CTRPrImpl.this.getBdrArray(i);
                }
                
                @Override
                public CTBorder set(final int i, final CTBorder o) {
                    final CTBorder old = CTRPrImpl.this.getBdrArray(i);
                    CTRPrImpl.this.setBdrArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBorder o) {
                    CTRPrImpl.this.insertNewBdr(i).set(o);
                }
                
                @Override
                public CTBorder remove(final int i) {
                    final CTBorder old = CTRPrImpl.this.getBdrArray(i);
                    CTRPrImpl.this.removeBdr(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfBdrArray();
                }
            }
            return new BdrList();
        }
    }
    
    @Override
    public CTBorder[] getBdrArray() {
        return this.getXmlObjectArray(CTRPrImpl.BDR$56, new CTBorder[0]);
    }
    
    @Override
    public CTBorder getBdrArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().find_element_user(CTRPrImpl.BDR$56, i);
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
            return this.get_store().count_elements(CTRPrImpl.BDR$56);
        }
    }
    
    @Override
    public void setBdrArray(final CTBorder[] bdrArray) {
        this.check_orphaned();
        this.arraySetterHelper(bdrArray, CTRPrImpl.BDR$56);
    }
    
    @Override
    public void setBdrArray(final int i, final CTBorder bdr) {
        this.generatedSetterHelperImpl(bdr, CTRPrImpl.BDR$56, i, (short)2);
    }
    
    @Override
    public CTBorder insertNewBdr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().insert_element_user(CTRPrImpl.BDR$56, i);
            return target;
        }
    }
    
    @Override
    public CTBorder addNewBdr() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBorder target = null;
            target = (CTBorder)this.get_store().add_element_user(CTRPrImpl.BDR$56);
            return target;
        }
    }
    
    @Override
    public void removeBdr(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.BDR$56, i);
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
                    return CTRPrImpl.this.getShdArray(i);
                }
                
                @Override
                public CTShd set(final int i, final CTShd o) {
                    final CTShd old = CTRPrImpl.this.getShdArray(i);
                    CTRPrImpl.this.setShdArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTShd o) {
                    CTRPrImpl.this.insertNewShd(i).set(o);
                }
                
                @Override
                public CTShd remove(final int i) {
                    final CTShd old = CTRPrImpl.this.getShdArray(i);
                    CTRPrImpl.this.removeShd(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfShdArray();
                }
            }
            return new ShdList();
        }
    }
    
    @Override
    public CTShd[] getShdArray() {
        return this.getXmlObjectArray(CTRPrImpl.SHD$58, new CTShd[0]);
    }
    
    @Override
    public CTShd getShdArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().find_element_user(CTRPrImpl.SHD$58, i);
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
            return this.get_store().count_elements(CTRPrImpl.SHD$58);
        }
    }
    
    @Override
    public void setShdArray(final CTShd[] shdArray) {
        this.check_orphaned();
        this.arraySetterHelper(shdArray, CTRPrImpl.SHD$58);
    }
    
    @Override
    public void setShdArray(final int i, final CTShd shd) {
        this.generatedSetterHelperImpl(shd, CTRPrImpl.SHD$58, i, (short)2);
    }
    
    @Override
    public CTShd insertNewShd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().insert_element_user(CTRPrImpl.SHD$58, i);
            return target;
        }
    }
    
    @Override
    public CTShd addNewShd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTShd target = null;
            target = (CTShd)this.get_store().add_element_user(CTRPrImpl.SHD$58);
            return target;
        }
    }
    
    @Override
    public void removeShd(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SHD$58, i);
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
                    return CTRPrImpl.this.getFitTextArray(i);
                }
                
                @Override
                public CTFitText set(final int i, final CTFitText o) {
                    final CTFitText old = CTRPrImpl.this.getFitTextArray(i);
                    CTRPrImpl.this.setFitTextArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFitText o) {
                    CTRPrImpl.this.insertNewFitText(i).set(o);
                }
                
                @Override
                public CTFitText remove(final int i) {
                    final CTFitText old = CTRPrImpl.this.getFitTextArray(i);
                    CTRPrImpl.this.removeFitText(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfFitTextArray();
                }
            }
            return new FitTextList();
        }
    }
    
    @Override
    public CTFitText[] getFitTextArray() {
        return this.getXmlObjectArray(CTRPrImpl.FITTEXT$60, new CTFitText[0]);
    }
    
    @Override
    public CTFitText getFitTextArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFitText target = null;
            target = (CTFitText)this.get_store().find_element_user(CTRPrImpl.FITTEXT$60, i);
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
            return this.get_store().count_elements(CTRPrImpl.FITTEXT$60);
        }
    }
    
    @Override
    public void setFitTextArray(final CTFitText[] fitTextArray) {
        this.check_orphaned();
        this.arraySetterHelper(fitTextArray, CTRPrImpl.FITTEXT$60);
    }
    
    @Override
    public void setFitTextArray(final int i, final CTFitText fitText) {
        this.generatedSetterHelperImpl(fitText, CTRPrImpl.FITTEXT$60, i, (short)2);
    }
    
    @Override
    public CTFitText insertNewFitText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFitText target = null;
            target = (CTFitText)this.get_store().insert_element_user(CTRPrImpl.FITTEXT$60, i);
            return target;
        }
    }
    
    @Override
    public CTFitText addNewFitText() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFitText target = null;
            target = (CTFitText)this.get_store().add_element_user(CTRPrImpl.FITTEXT$60);
            return target;
        }
    }
    
    @Override
    public void removeFitText(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.FITTEXT$60, i);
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
                    return CTRPrImpl.this.getVertAlignArray(i);
                }
                
                @Override
                public CTVerticalAlignRun set(final int i, final CTVerticalAlignRun o) {
                    final CTVerticalAlignRun old = CTRPrImpl.this.getVertAlignArray(i);
                    CTRPrImpl.this.setVertAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTVerticalAlignRun o) {
                    CTRPrImpl.this.insertNewVertAlign(i).set(o);
                }
                
                @Override
                public CTVerticalAlignRun remove(final int i) {
                    final CTVerticalAlignRun old = CTRPrImpl.this.getVertAlignArray(i);
                    CTRPrImpl.this.removeVertAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfVertAlignArray();
                }
            }
            return new VertAlignList();
        }
    }
    
    @Override
    public CTVerticalAlignRun[] getVertAlignArray() {
        return this.getXmlObjectArray(CTRPrImpl.VERTALIGN$62, new CTVerticalAlignRun[0]);
    }
    
    @Override
    public CTVerticalAlignRun getVertAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignRun target = null;
            target = (CTVerticalAlignRun)this.get_store().find_element_user(CTRPrImpl.VERTALIGN$62, i);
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
            return this.get_store().count_elements(CTRPrImpl.VERTALIGN$62);
        }
    }
    
    @Override
    public void setVertAlignArray(final CTVerticalAlignRun[] vertAlignArray) {
        this.check_orphaned();
        this.arraySetterHelper(vertAlignArray, CTRPrImpl.VERTALIGN$62);
    }
    
    @Override
    public void setVertAlignArray(final int i, final CTVerticalAlignRun vertAlign) {
        this.generatedSetterHelperImpl(vertAlign, CTRPrImpl.VERTALIGN$62, i, (short)2);
    }
    
    @Override
    public CTVerticalAlignRun insertNewVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignRun target = null;
            target = (CTVerticalAlignRun)this.get_store().insert_element_user(CTRPrImpl.VERTALIGN$62, i);
            return target;
        }
    }
    
    @Override
    public CTVerticalAlignRun addNewVertAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignRun target = null;
            target = (CTVerticalAlignRun)this.get_store().add_element_user(CTRPrImpl.VERTALIGN$62);
            return target;
        }
    }
    
    @Override
    public void removeVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.VERTALIGN$62, i);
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
                    return CTRPrImpl.this.getRtlArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getRtlArray(i);
                    CTRPrImpl.this.setRtlArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewRtl(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getRtlArray(i);
                    CTRPrImpl.this.removeRtl(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfRtlArray();
                }
            }
            return new RtlList();
        }
    }
    
    @Override
    public CTOnOff[] getRtlArray() {
        return this.getXmlObjectArray(CTRPrImpl.RTL$64, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getRtlArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.RTL$64, i);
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
            return this.get_store().count_elements(CTRPrImpl.RTL$64);
        }
    }
    
    @Override
    public void setRtlArray(final CTOnOff[] rtlArray) {
        this.check_orphaned();
        this.arraySetterHelper(rtlArray, CTRPrImpl.RTL$64);
    }
    
    @Override
    public void setRtlArray(final int i, final CTOnOff rtl) {
        this.generatedSetterHelperImpl(rtl, CTRPrImpl.RTL$64, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewRtl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.RTL$64, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewRtl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.RTL$64);
            return target;
        }
    }
    
    @Override
    public void removeRtl(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.RTL$64, i);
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
                    return CTRPrImpl.this.getCsArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getCsArray(i);
                    CTRPrImpl.this.setCsArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewCs(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getCsArray(i);
                    CTRPrImpl.this.removeCs(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfCsArray();
                }
            }
            return new CsList();
        }
    }
    
    @Override
    public CTOnOff[] getCsArray() {
        return this.getXmlObjectArray(CTRPrImpl.CS$66, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getCsArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.CS$66, i);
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
            return this.get_store().count_elements(CTRPrImpl.CS$66);
        }
    }
    
    @Override
    public void setCsArray(final CTOnOff[] csArray) {
        this.check_orphaned();
        this.arraySetterHelper(csArray, CTRPrImpl.CS$66);
    }
    
    @Override
    public void setCsArray(final int i, final CTOnOff cs) {
        this.generatedSetterHelperImpl(cs, CTRPrImpl.CS$66, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.CS$66, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.CS$66);
            return target;
        }
    }
    
    @Override
    public void removeCs(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.CS$66, i);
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
                    return CTRPrImpl.this.getEmArray(i);
                }
                
                @Override
                public CTEm set(final int i, final CTEm o) {
                    final CTEm old = CTRPrImpl.this.getEmArray(i);
                    CTRPrImpl.this.setEmArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEm o) {
                    CTRPrImpl.this.insertNewEm(i).set(o);
                }
                
                @Override
                public CTEm remove(final int i) {
                    final CTEm old = CTRPrImpl.this.getEmArray(i);
                    CTRPrImpl.this.removeEm(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfEmArray();
                }
            }
            return new EmList();
        }
    }
    
    @Override
    public CTEm[] getEmArray() {
        return this.getXmlObjectArray(CTRPrImpl.EM$68, new CTEm[0]);
    }
    
    @Override
    public CTEm getEmArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEm target = null;
            target = (CTEm)this.get_store().find_element_user(CTRPrImpl.EM$68, i);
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
            return this.get_store().count_elements(CTRPrImpl.EM$68);
        }
    }
    
    @Override
    public void setEmArray(final CTEm[] emArray) {
        this.check_orphaned();
        this.arraySetterHelper(emArray, CTRPrImpl.EM$68);
    }
    
    @Override
    public void setEmArray(final int i, final CTEm em) {
        this.generatedSetterHelperImpl(em, CTRPrImpl.EM$68, i, (short)2);
    }
    
    @Override
    public CTEm insertNewEm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEm target = null;
            target = (CTEm)this.get_store().insert_element_user(CTRPrImpl.EM$68, i);
            return target;
        }
    }
    
    @Override
    public CTEm addNewEm() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEm target = null;
            target = (CTEm)this.get_store().add_element_user(CTRPrImpl.EM$68);
            return target;
        }
    }
    
    @Override
    public void removeEm(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.EM$68, i);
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
                    return CTRPrImpl.this.getLangArray(i);
                }
                
                @Override
                public CTLanguage set(final int i, final CTLanguage o) {
                    final CTLanguage old = CTRPrImpl.this.getLangArray(i);
                    CTRPrImpl.this.setLangArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTLanguage o) {
                    CTRPrImpl.this.insertNewLang(i).set(o);
                }
                
                @Override
                public CTLanguage remove(final int i) {
                    final CTLanguage old = CTRPrImpl.this.getLangArray(i);
                    CTRPrImpl.this.removeLang(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfLangArray();
                }
            }
            return new LangList();
        }
    }
    
    @Override
    public CTLanguage[] getLangArray() {
        return this.getXmlObjectArray(CTRPrImpl.LANG$70, new CTLanguage[0]);
    }
    
    @Override
    public CTLanguage getLangArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().find_element_user(CTRPrImpl.LANG$70, i);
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
            return this.get_store().count_elements(CTRPrImpl.LANG$70);
        }
    }
    
    @Override
    public void setLangArray(final CTLanguage[] langArray) {
        this.check_orphaned();
        this.arraySetterHelper(langArray, CTRPrImpl.LANG$70);
    }
    
    @Override
    public void setLangArray(final int i, final CTLanguage lang) {
        this.generatedSetterHelperImpl(lang, CTRPrImpl.LANG$70, i, (short)2);
    }
    
    @Override
    public CTLanguage insertNewLang(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().insert_element_user(CTRPrImpl.LANG$70, i);
            return target;
        }
    }
    
    @Override
    public CTLanguage addNewLang() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTLanguage target = null;
            target = (CTLanguage)this.get_store().add_element_user(CTRPrImpl.LANG$70);
            return target;
        }
    }
    
    @Override
    public void removeLang(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.LANG$70, i);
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
                    return CTRPrImpl.this.getEastAsianLayoutArray(i);
                }
                
                @Override
                public CTEastAsianLayout set(final int i, final CTEastAsianLayout o) {
                    final CTEastAsianLayout old = CTRPrImpl.this.getEastAsianLayoutArray(i);
                    CTRPrImpl.this.setEastAsianLayoutArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEastAsianLayout o) {
                    CTRPrImpl.this.insertNewEastAsianLayout(i).set((XmlObject)o);
                }
                
                @Override
                public CTEastAsianLayout remove(final int i) {
                    final CTEastAsianLayout old = CTRPrImpl.this.getEastAsianLayoutArray(i);
                    CTRPrImpl.this.removeEastAsianLayout(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfEastAsianLayoutArray();
                }
            }
            return new EastAsianLayoutList();
        }
    }
    
    @Override
    public CTEastAsianLayout[] getEastAsianLayoutArray() {
        return this.getXmlObjectArray(CTRPrImpl.EASTASIANLAYOUT$72, new CTEastAsianLayout[0]);
    }
    
    @Override
    public CTEastAsianLayout getEastAsianLayoutArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEastAsianLayout target = null;
            target = (CTEastAsianLayout)this.get_store().find_element_user(CTRPrImpl.EASTASIANLAYOUT$72, i);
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
            return this.get_store().count_elements(CTRPrImpl.EASTASIANLAYOUT$72);
        }
    }
    
    @Override
    public void setEastAsianLayoutArray(final CTEastAsianLayout[] eastAsianLayoutArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])eastAsianLayoutArray, CTRPrImpl.EASTASIANLAYOUT$72);
    }
    
    @Override
    public void setEastAsianLayoutArray(final int i, final CTEastAsianLayout eastAsianLayout) {
        this.generatedSetterHelperImpl((XmlObject)eastAsianLayout, CTRPrImpl.EASTASIANLAYOUT$72, i, (short)2);
    }
    
    @Override
    public CTEastAsianLayout insertNewEastAsianLayout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEastAsianLayout target = null;
            target = (CTEastAsianLayout)this.get_store().insert_element_user(CTRPrImpl.EASTASIANLAYOUT$72, i);
            return target;
        }
    }
    
    @Override
    public CTEastAsianLayout addNewEastAsianLayout() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEastAsianLayout target = null;
            target = (CTEastAsianLayout)this.get_store().add_element_user(CTRPrImpl.EASTASIANLAYOUT$72);
            return target;
        }
    }
    
    @Override
    public void removeEastAsianLayout(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.EASTASIANLAYOUT$72, i);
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
                    return CTRPrImpl.this.getSpecVanishArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getSpecVanishArray(i);
                    CTRPrImpl.this.setSpecVanishArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewSpecVanish(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getSpecVanishArray(i);
                    CTRPrImpl.this.removeSpecVanish(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfSpecVanishArray();
                }
            }
            return new SpecVanishList();
        }
    }
    
    @Override
    public CTOnOff[] getSpecVanishArray() {
        return this.getXmlObjectArray(CTRPrImpl.SPECVANISH$74, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getSpecVanishArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.SPECVANISH$74, i);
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
            return this.get_store().count_elements(CTRPrImpl.SPECVANISH$74);
        }
    }
    
    @Override
    public void setSpecVanishArray(final CTOnOff[] specVanishArray) {
        this.check_orphaned();
        this.arraySetterHelper(specVanishArray, CTRPrImpl.SPECVANISH$74);
    }
    
    @Override
    public void setSpecVanishArray(final int i, final CTOnOff specVanish) {
        this.generatedSetterHelperImpl(specVanish, CTRPrImpl.SPECVANISH$74, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewSpecVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.SPECVANISH$74, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewSpecVanish() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.SPECVANISH$74);
            return target;
        }
    }
    
    @Override
    public void removeSpecVanish(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.SPECVANISH$74, i);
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
                    return CTRPrImpl.this.getOMathArray(i);
                }
                
                @Override
                public CTOnOff set(final int i, final CTOnOff o) {
                    final CTOnOff old = CTRPrImpl.this.getOMathArray(i);
                    CTRPrImpl.this.setOMathArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOnOff o) {
                    CTRPrImpl.this.insertNewOMath(i).set(o);
                }
                
                @Override
                public CTOnOff remove(final int i) {
                    final CTOnOff old = CTRPrImpl.this.getOMathArray(i);
                    CTRPrImpl.this.removeOMath(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrImpl.this.sizeOfOMathArray();
                }
            }
            return new OMathList();
        }
    }
    
    @Override
    public CTOnOff[] getOMathArray() {
        return this.getXmlObjectArray(CTRPrImpl.OMATH$76, new CTOnOff[0]);
    }
    
    @Override
    public CTOnOff getOMathArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().find_element_user(CTRPrImpl.OMATH$76, i);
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
            return this.get_store().count_elements(CTRPrImpl.OMATH$76);
        }
    }
    
    @Override
    public void setOMathArray(final CTOnOff[] oMathArray) {
        this.check_orphaned();
        this.arraySetterHelper(oMathArray, CTRPrImpl.OMATH$76);
    }
    
    @Override
    public void setOMathArray(final int i, final CTOnOff oMath) {
        this.generatedSetterHelperImpl(oMath, CTRPrImpl.OMATH$76, i, (short)2);
    }
    
    @Override
    public CTOnOff insertNewOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().insert_element_user(CTRPrImpl.OMATH$76, i);
            return target;
        }
    }
    
    @Override
    public CTOnOff addNewOMath() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOnOff target = null;
            target = (CTOnOff)this.get_store().add_element_user(CTRPrImpl.OMATH$76);
            return target;
        }
    }
    
    @Override
    public void removeOMath(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.OMATH$76, i);
        }
    }
    
    @Override
    public CTRPrChange getRPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPrChange target = null;
            target = (CTRPrChange)this.get_store().find_element_user(CTRPrImpl.RPRCHANGE$78, 0);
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
            return this.get_store().count_elements(CTRPrImpl.RPRCHANGE$78) != 0;
        }
    }
    
    @Override
    public void setRPrChange(final CTRPrChange rPrChange) {
        this.generatedSetterHelperImpl((XmlObject)rPrChange, CTRPrImpl.RPRCHANGE$78, 0, (short)1);
    }
    
    @Override
    public CTRPrChange addNewRPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRPrChange target = null;
            target = (CTRPrChange)this.get_store().add_element_user(CTRPrImpl.RPRCHANGE$78);
            return target;
        }
    }
    
    @Override
    public void unsetRPrChange() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrImpl.RPRCHANGE$78, 0);
        }
    }
    
    static {
        RSTYLE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rStyle");
        RFONTS$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rFonts");
        B$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "b");
        BCS$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bCs");
        I$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "i");
        ICS$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "iCs");
        CAPS$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "caps");
        SMALLCAPS$14 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "smallCaps");
        STRIKE$16 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "strike");
        DSTRIKE$18 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dstrike");
        OUTLINE$20 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "outline");
        SHADOW$22 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shadow");
        EMBOSS$24 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "emboss");
        IMPRINT$26 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "imprint");
        NOPROOF$28 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "noProof");
        SNAPTOGRID$30 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "snapToGrid");
        VANISH$32 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vanish");
        WEBHIDDEN$34 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "webHidden");
        COLOR$36 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "color");
        SPACING$38 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "spacing");
        W$40 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "w");
        KERN$42 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "kern");
        POSITION$44 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "position");
        SZ$46 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "sz");
        SZCS$48 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "szCs");
        HIGHLIGHT$50 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "highlight");
        U$52 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "u");
        EFFECT$54 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "effect");
        BDR$56 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "bdr");
        SHD$58 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "shd");
        FITTEXT$60 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "fitText");
        VERTALIGN$62 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "vertAlign");
        RTL$64 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rtl");
        CS$66 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "cs");
        EM$68 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "em");
        LANG$70 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "lang");
        EASTASIANLAYOUT$72 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "eastAsianLayout");
        SPECVANISH$74 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "specVanish");
        OMATH$76 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "oMath");
        RPRCHANGE$78 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "rPrChange");
    }
}
