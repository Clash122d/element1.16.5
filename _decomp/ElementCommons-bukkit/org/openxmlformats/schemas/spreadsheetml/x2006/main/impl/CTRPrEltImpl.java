// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontScheme;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTVerticalAlignFontProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTUnderlineProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontSize;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTColor;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTBooleanProperty;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIntProperty;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontName;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTRPrElt;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTRPrEltImpl extends XmlComplexContentImpl implements CTRPrElt
{
    private static final long serialVersionUID = 1L;
    private static final QName RFONT$0;
    private static final QName CHARSET$2;
    private static final QName FAMILY$4;
    private static final QName B$6;
    private static final QName I$8;
    private static final QName STRIKE$10;
    private static final QName OUTLINE$12;
    private static final QName SHADOW$14;
    private static final QName CONDENSE$16;
    private static final QName EXTEND$18;
    private static final QName COLOR$20;
    private static final QName SZ$22;
    private static final QName U$24;
    private static final QName VERTALIGN$26;
    private static final QName SCHEME$28;
    
    public CTRPrEltImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFontName> getRFontList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class RFontList extends AbstractList<CTFontName>
            {
                @Override
                public CTFontName get(final int i) {
                    return CTRPrEltImpl.this.getRFontArray(i);
                }
                
                @Override
                public CTFontName set(final int i, final CTFontName o) {
                    final CTFontName old = CTRPrEltImpl.this.getRFontArray(i);
                    CTRPrEltImpl.this.setRFontArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFontName o) {
                    CTRPrEltImpl.this.insertNewRFont(i).set(o);
                }
                
                @Override
                public CTFontName remove(final int i) {
                    final CTFontName old = CTRPrEltImpl.this.getRFontArray(i);
                    CTRPrEltImpl.this.removeRFont(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfRFontArray();
                }
            }
            return new RFontList();
        }
    }
    
    @Override
    public CTFontName[] getRFontArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.RFONT$0, new CTFontName[0]);
    }
    
    @Override
    public CTFontName getRFontArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontName target = null;
            target = (CTFontName)this.get_store().find_element_user(CTRPrEltImpl.RFONT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfRFontArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRPrEltImpl.RFONT$0);
        }
    }
    
    @Override
    public void setRFontArray(final CTFontName[] rFontArray) {
        this.check_orphaned();
        this.arraySetterHelper(rFontArray, CTRPrEltImpl.RFONT$0);
    }
    
    @Override
    public void setRFontArray(final int i, final CTFontName rFont) {
        this.generatedSetterHelperImpl(rFont, CTRPrEltImpl.RFONT$0, i, (short)2);
    }
    
    @Override
    public CTFontName insertNewRFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontName target = null;
            target = (CTFontName)this.get_store().insert_element_user(CTRPrEltImpl.RFONT$0, i);
            return target;
        }
    }
    
    @Override
    public CTFontName addNewRFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontName target = null;
            target = (CTFontName)this.get_store().add_element_user(CTRPrEltImpl.RFONT$0);
            return target;
        }
    }
    
    @Override
    public void removeRFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.RFONT$0, i);
        }
    }
    
    @Override
    public List<CTIntProperty> getCharsetList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CharsetList extends AbstractList<CTIntProperty>
            {
                @Override
                public CTIntProperty get(final int i) {
                    return CTRPrEltImpl.this.getCharsetArray(i);
                }
                
                @Override
                public CTIntProperty set(final int i, final CTIntProperty o) {
                    final CTIntProperty old = CTRPrEltImpl.this.getCharsetArray(i);
                    CTRPrEltImpl.this.setCharsetArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTIntProperty o) {
                    CTRPrEltImpl.this.insertNewCharset(i).set(o);
                }
                
                @Override
                public CTIntProperty remove(final int i) {
                    final CTIntProperty old = CTRPrEltImpl.this.getCharsetArray(i);
                    CTRPrEltImpl.this.removeCharset(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfCharsetArray();
                }
            }
            return new CharsetList();
        }
    }
    
    @Override
    public CTIntProperty[] getCharsetArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.CHARSET$2, new CTIntProperty[0]);
    }
    
    @Override
    public CTIntProperty getCharsetArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().find_element_user(CTRPrEltImpl.CHARSET$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCharsetArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRPrEltImpl.CHARSET$2);
        }
    }
    
    @Override
    public void setCharsetArray(final CTIntProperty[] charsetArray) {
        this.check_orphaned();
        this.arraySetterHelper(charsetArray, CTRPrEltImpl.CHARSET$2);
    }
    
    @Override
    public void setCharsetArray(final int i, final CTIntProperty charset) {
        this.generatedSetterHelperImpl(charset, CTRPrEltImpl.CHARSET$2, i, (short)2);
    }
    
    @Override
    public CTIntProperty insertNewCharset(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().insert_element_user(CTRPrEltImpl.CHARSET$2, i);
            return target;
        }
    }
    
    @Override
    public CTIntProperty addNewCharset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().add_element_user(CTRPrEltImpl.CHARSET$2);
            return target;
        }
    }
    
    @Override
    public void removeCharset(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.CHARSET$2, i);
        }
    }
    
    @Override
    public List<CTIntProperty> getFamilyList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FamilyList extends AbstractList<CTIntProperty>
            {
                @Override
                public CTIntProperty get(final int i) {
                    return CTRPrEltImpl.this.getFamilyArray(i);
                }
                
                @Override
                public CTIntProperty set(final int i, final CTIntProperty o) {
                    final CTIntProperty old = CTRPrEltImpl.this.getFamilyArray(i);
                    CTRPrEltImpl.this.setFamilyArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTIntProperty o) {
                    CTRPrEltImpl.this.insertNewFamily(i).set(o);
                }
                
                @Override
                public CTIntProperty remove(final int i) {
                    final CTIntProperty old = CTRPrEltImpl.this.getFamilyArray(i);
                    CTRPrEltImpl.this.removeFamily(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfFamilyArray();
                }
            }
            return new FamilyList();
        }
    }
    
    @Override
    public CTIntProperty[] getFamilyArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.FAMILY$4, new CTIntProperty[0]);
    }
    
    @Override
    public CTIntProperty getFamilyArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().find_element_user(CTRPrEltImpl.FAMILY$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFamilyArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRPrEltImpl.FAMILY$4);
        }
    }
    
    @Override
    public void setFamilyArray(final CTIntProperty[] familyArray) {
        this.check_orphaned();
        this.arraySetterHelper(familyArray, CTRPrEltImpl.FAMILY$4);
    }
    
    @Override
    public void setFamilyArray(final int i, final CTIntProperty family) {
        this.generatedSetterHelperImpl(family, CTRPrEltImpl.FAMILY$4, i, (short)2);
    }
    
    @Override
    public CTIntProperty insertNewFamily(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().insert_element_user(CTRPrEltImpl.FAMILY$4, i);
            return target;
        }
    }
    
    @Override
    public CTIntProperty addNewFamily() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().add_element_user(CTRPrEltImpl.FAMILY$4);
            return target;
        }
    }
    
    @Override
    public void removeFamily(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.FAMILY$4, i);
        }
    }
    
    @Override
    public List<CTBooleanProperty> getBList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class BList extends AbstractList<CTBooleanProperty>
            {
                @Override
                public CTBooleanProperty get(final int i) {
                    return CTRPrEltImpl.this.getBArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getBArray(i);
                    CTRPrEltImpl.this.setBArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTRPrEltImpl.this.insertNewB(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getBArray(i);
                    CTRPrEltImpl.this.removeB(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfBArray();
                }
            }
            return new BList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getBArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.B$6, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getBArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTRPrEltImpl.B$6, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.B$6);
        }
    }
    
    @Override
    public void setBArray(final CTBooleanProperty[] bArray) {
        this.check_orphaned();
        this.arraySetterHelper(bArray, CTRPrEltImpl.B$6);
    }
    
    @Override
    public void setBArray(final int i, final CTBooleanProperty b) {
        this.generatedSetterHelperImpl(b, CTRPrEltImpl.B$6, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTRPrEltImpl.B$6, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTRPrEltImpl.B$6);
            return target;
        }
    }
    
    @Override
    public void removeB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.B$6, i);
        }
    }
    
    @Override
    public List<CTBooleanProperty> getIList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class IList extends AbstractList<CTBooleanProperty>
            {
                @Override
                public CTBooleanProperty get(final int i) {
                    return CTRPrEltImpl.this.getIArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getIArray(i);
                    CTRPrEltImpl.this.setIArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTRPrEltImpl.this.insertNewI(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getIArray(i);
                    CTRPrEltImpl.this.removeI(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfIArray();
                }
            }
            return new IList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getIArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.I$8, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getIArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTRPrEltImpl.I$8, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.I$8);
        }
    }
    
    @Override
    public void setIArray(final CTBooleanProperty[] iValueArray) {
        this.check_orphaned();
        this.arraySetterHelper(iValueArray, CTRPrEltImpl.I$8);
    }
    
    @Override
    public void setIArray(final int i, final CTBooleanProperty iValue) {
        this.generatedSetterHelperImpl(iValue, CTRPrEltImpl.I$8, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTRPrEltImpl.I$8, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTRPrEltImpl.I$8);
            return target;
        }
    }
    
    @Override
    public void removeI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.I$8, i);
        }
    }
    
    @Override
    public List<CTBooleanProperty> getStrikeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class StrikeList extends AbstractList<CTBooleanProperty>
            {
                @Override
                public CTBooleanProperty get(final int i) {
                    return CTRPrEltImpl.this.getStrikeArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getStrikeArray(i);
                    CTRPrEltImpl.this.setStrikeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTRPrEltImpl.this.insertNewStrike(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getStrikeArray(i);
                    CTRPrEltImpl.this.removeStrike(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfStrikeArray();
                }
            }
            return new StrikeList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getStrikeArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.STRIKE$10, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getStrikeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTRPrEltImpl.STRIKE$10, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.STRIKE$10);
        }
    }
    
    @Override
    public void setStrikeArray(final CTBooleanProperty[] strikeArray) {
        this.check_orphaned();
        this.arraySetterHelper(strikeArray, CTRPrEltImpl.STRIKE$10);
    }
    
    @Override
    public void setStrikeArray(final int i, final CTBooleanProperty strike) {
        this.generatedSetterHelperImpl(strike, CTRPrEltImpl.STRIKE$10, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTRPrEltImpl.STRIKE$10, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTRPrEltImpl.STRIKE$10);
            return target;
        }
    }
    
    @Override
    public void removeStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.STRIKE$10, i);
        }
    }
    
    @Override
    public List<CTBooleanProperty> getOutlineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OutlineList extends AbstractList<CTBooleanProperty>
            {
                @Override
                public CTBooleanProperty get(final int i) {
                    return CTRPrEltImpl.this.getOutlineArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getOutlineArray(i);
                    CTRPrEltImpl.this.setOutlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTRPrEltImpl.this.insertNewOutline(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getOutlineArray(i);
                    CTRPrEltImpl.this.removeOutline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfOutlineArray();
                }
            }
            return new OutlineList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getOutlineArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.OUTLINE$12, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getOutlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTRPrEltImpl.OUTLINE$12, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.OUTLINE$12);
        }
    }
    
    @Override
    public void setOutlineArray(final CTBooleanProperty[] outlineArray) {
        this.check_orphaned();
        this.arraySetterHelper(outlineArray, CTRPrEltImpl.OUTLINE$12);
    }
    
    @Override
    public void setOutlineArray(final int i, final CTBooleanProperty outline) {
        this.generatedSetterHelperImpl(outline, CTRPrEltImpl.OUTLINE$12, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTRPrEltImpl.OUTLINE$12, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTRPrEltImpl.OUTLINE$12);
            return target;
        }
    }
    
    @Override
    public void removeOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.OUTLINE$12, i);
        }
    }
    
    @Override
    public List<CTBooleanProperty> getShadowList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ShadowList extends AbstractList<CTBooleanProperty>
            {
                @Override
                public CTBooleanProperty get(final int i) {
                    return CTRPrEltImpl.this.getShadowArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getShadowArray(i);
                    CTRPrEltImpl.this.setShadowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTRPrEltImpl.this.insertNewShadow(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getShadowArray(i);
                    CTRPrEltImpl.this.removeShadow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfShadowArray();
                }
            }
            return new ShadowList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getShadowArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.SHADOW$14, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getShadowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTRPrEltImpl.SHADOW$14, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.SHADOW$14);
        }
    }
    
    @Override
    public void setShadowArray(final CTBooleanProperty[] shadowArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadowArray, CTRPrEltImpl.SHADOW$14);
    }
    
    @Override
    public void setShadowArray(final int i, final CTBooleanProperty shadow) {
        this.generatedSetterHelperImpl(shadow, CTRPrEltImpl.SHADOW$14, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTRPrEltImpl.SHADOW$14, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTRPrEltImpl.SHADOW$14);
            return target;
        }
    }
    
    @Override
    public void removeShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.SHADOW$14, i);
        }
    }
    
    @Override
    public List<CTBooleanProperty> getCondenseList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class CondenseList extends AbstractList<CTBooleanProperty>
            {
                @Override
                public CTBooleanProperty get(final int i) {
                    return CTRPrEltImpl.this.getCondenseArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getCondenseArray(i);
                    CTRPrEltImpl.this.setCondenseArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTRPrEltImpl.this.insertNewCondense(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getCondenseArray(i);
                    CTRPrEltImpl.this.removeCondense(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfCondenseArray();
                }
            }
            return new CondenseList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getCondenseArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.CONDENSE$16, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getCondenseArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTRPrEltImpl.CONDENSE$16, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfCondenseArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRPrEltImpl.CONDENSE$16);
        }
    }
    
    @Override
    public void setCondenseArray(final CTBooleanProperty[] condenseArray) {
        this.check_orphaned();
        this.arraySetterHelper(condenseArray, CTRPrEltImpl.CONDENSE$16);
    }
    
    @Override
    public void setCondenseArray(final int i, final CTBooleanProperty condense) {
        this.generatedSetterHelperImpl(condense, CTRPrEltImpl.CONDENSE$16, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewCondense(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTRPrEltImpl.CONDENSE$16, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewCondense() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTRPrEltImpl.CONDENSE$16);
            return target;
        }
    }
    
    @Override
    public void removeCondense(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.CONDENSE$16, i);
        }
    }
    
    @Override
    public List<CTBooleanProperty> getExtendList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class ExtendList extends AbstractList<CTBooleanProperty>
            {
                @Override
                public CTBooleanProperty get(final int i) {
                    return CTRPrEltImpl.this.getExtendArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getExtendArray(i);
                    CTRPrEltImpl.this.setExtendArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTRPrEltImpl.this.insertNewExtend(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTRPrEltImpl.this.getExtendArray(i);
                    CTRPrEltImpl.this.removeExtend(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfExtendArray();
                }
            }
            return new ExtendList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getExtendArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.EXTEND$18, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getExtendArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTRPrEltImpl.EXTEND$18, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfExtendArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRPrEltImpl.EXTEND$18);
        }
    }
    
    @Override
    public void setExtendArray(final CTBooleanProperty[] extendArray) {
        this.check_orphaned();
        this.arraySetterHelper(extendArray, CTRPrEltImpl.EXTEND$18);
    }
    
    @Override
    public void setExtendArray(final int i, final CTBooleanProperty extend) {
        this.generatedSetterHelperImpl(extend, CTRPrEltImpl.EXTEND$18, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewExtend(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTRPrEltImpl.EXTEND$18, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewExtend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTRPrEltImpl.EXTEND$18);
            return target;
        }
    }
    
    @Override
    public void removeExtend(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.EXTEND$18, i);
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
                    return CTRPrEltImpl.this.getColorArray(i);
                }
                
                @Override
                public CTColor set(final int i, final CTColor o) {
                    final CTColor old = CTRPrEltImpl.this.getColorArray(i);
                    CTRPrEltImpl.this.setColorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColor o) {
                    CTRPrEltImpl.this.insertNewColor(i).set(o);
                }
                
                @Override
                public CTColor remove(final int i) {
                    final CTColor old = CTRPrEltImpl.this.getColorArray(i);
                    CTRPrEltImpl.this.removeColor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfColorArray();
                }
            }
            return new ColorList();
        }
    }
    
    @Override
    public CTColor[] getColorArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.COLOR$20, new CTColor[0]);
    }
    
    @Override
    public CTColor getColorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTRPrEltImpl.COLOR$20, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.COLOR$20);
        }
    }
    
    @Override
    public void setColorArray(final CTColor[] colorArray) {
        this.check_orphaned();
        this.arraySetterHelper(colorArray, CTRPrEltImpl.COLOR$20);
    }
    
    @Override
    public void setColorArray(final int i, final CTColor color) {
        this.generatedSetterHelperImpl(color, CTRPrEltImpl.COLOR$20, i, (short)2);
    }
    
    @Override
    public CTColor insertNewColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().insert_element_user(CTRPrEltImpl.COLOR$20, i);
            return target;
        }
    }
    
    @Override
    public CTColor addNewColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTRPrEltImpl.COLOR$20);
            return target;
        }
    }
    
    @Override
    public void removeColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.COLOR$20, i);
        }
    }
    
    @Override
    public List<CTFontSize> getSzList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SzList extends AbstractList<CTFontSize>
            {
                @Override
                public CTFontSize get(final int i) {
                    return CTRPrEltImpl.this.getSzArray(i);
                }
                
                @Override
                public CTFontSize set(final int i, final CTFontSize o) {
                    final CTFontSize old = CTRPrEltImpl.this.getSzArray(i);
                    CTRPrEltImpl.this.setSzArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFontSize o) {
                    CTRPrEltImpl.this.insertNewSz(i).set(o);
                }
                
                @Override
                public CTFontSize remove(final int i) {
                    final CTFontSize old = CTRPrEltImpl.this.getSzArray(i);
                    CTRPrEltImpl.this.removeSz(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfSzArray();
                }
            }
            return new SzList();
        }
    }
    
    @Override
    public CTFontSize[] getSzArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.SZ$22, new CTFontSize[0]);
    }
    
    @Override
    public CTFontSize getSzArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontSize target = null;
            target = (CTFontSize)this.get_store().find_element_user(CTRPrEltImpl.SZ$22, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.SZ$22);
        }
    }
    
    @Override
    public void setSzArray(final CTFontSize[] szArray) {
        this.check_orphaned();
        this.arraySetterHelper(szArray, CTRPrEltImpl.SZ$22);
    }
    
    @Override
    public void setSzArray(final int i, final CTFontSize sz) {
        this.generatedSetterHelperImpl(sz, CTRPrEltImpl.SZ$22, i, (short)2);
    }
    
    @Override
    public CTFontSize insertNewSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontSize target = null;
            target = (CTFontSize)this.get_store().insert_element_user(CTRPrEltImpl.SZ$22, i);
            return target;
        }
    }
    
    @Override
    public CTFontSize addNewSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontSize target = null;
            target = (CTFontSize)this.get_store().add_element_user(CTRPrEltImpl.SZ$22);
            return target;
        }
    }
    
    @Override
    public void removeSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.SZ$22, i);
        }
    }
    
    @Override
    public List<CTUnderlineProperty> getUList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class UList extends AbstractList<CTUnderlineProperty>
            {
                @Override
                public CTUnderlineProperty get(final int i) {
                    return CTRPrEltImpl.this.getUArray(i);
                }
                
                @Override
                public CTUnderlineProperty set(final int i, final CTUnderlineProperty o) {
                    final CTUnderlineProperty old = CTRPrEltImpl.this.getUArray(i);
                    CTRPrEltImpl.this.setUArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnderlineProperty o) {
                    CTRPrEltImpl.this.insertNewU(i).set(o);
                }
                
                @Override
                public CTUnderlineProperty remove(final int i) {
                    final CTUnderlineProperty old = CTRPrEltImpl.this.getUArray(i);
                    CTRPrEltImpl.this.removeU(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfUArray();
                }
            }
            return new UList();
        }
    }
    
    @Override
    public CTUnderlineProperty[] getUArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.U$24, new CTUnderlineProperty[0]);
    }
    
    @Override
    public CTUnderlineProperty getUArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderlineProperty target = null;
            target = (CTUnderlineProperty)this.get_store().find_element_user(CTRPrEltImpl.U$24, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.U$24);
        }
    }
    
    @Override
    public void setUArray(final CTUnderlineProperty[] uArray) {
        this.check_orphaned();
        this.arraySetterHelper(uArray, CTRPrEltImpl.U$24);
    }
    
    @Override
    public void setUArray(final int i, final CTUnderlineProperty u) {
        this.generatedSetterHelperImpl(u, CTRPrEltImpl.U$24, i, (short)2);
    }
    
    @Override
    public CTUnderlineProperty insertNewU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderlineProperty target = null;
            target = (CTUnderlineProperty)this.get_store().insert_element_user(CTRPrEltImpl.U$24, i);
            return target;
        }
    }
    
    @Override
    public CTUnderlineProperty addNewU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderlineProperty target = null;
            target = (CTUnderlineProperty)this.get_store().add_element_user(CTRPrEltImpl.U$24);
            return target;
        }
    }
    
    @Override
    public void removeU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.U$24, i);
        }
    }
    
    @Override
    public List<CTVerticalAlignFontProperty> getVertAlignList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class VertAlignList extends AbstractList<CTVerticalAlignFontProperty>
            {
                @Override
                public CTVerticalAlignFontProperty get(final int i) {
                    return CTRPrEltImpl.this.getVertAlignArray(i);
                }
                
                @Override
                public CTVerticalAlignFontProperty set(final int i, final CTVerticalAlignFontProperty o) {
                    final CTVerticalAlignFontProperty old = CTRPrEltImpl.this.getVertAlignArray(i);
                    CTRPrEltImpl.this.setVertAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTVerticalAlignFontProperty o) {
                    CTRPrEltImpl.this.insertNewVertAlign(i).set(o);
                }
                
                @Override
                public CTVerticalAlignFontProperty remove(final int i) {
                    final CTVerticalAlignFontProperty old = CTRPrEltImpl.this.getVertAlignArray(i);
                    CTRPrEltImpl.this.removeVertAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfVertAlignArray();
                }
            }
            return new VertAlignList();
        }
    }
    
    @Override
    public CTVerticalAlignFontProperty[] getVertAlignArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.VERTALIGN$26, new CTVerticalAlignFontProperty[0]);
    }
    
    @Override
    public CTVerticalAlignFontProperty getVertAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignFontProperty target = null;
            target = (CTVerticalAlignFontProperty)this.get_store().find_element_user(CTRPrEltImpl.VERTALIGN$26, i);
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
            return this.get_store().count_elements(CTRPrEltImpl.VERTALIGN$26);
        }
    }
    
    @Override
    public void setVertAlignArray(final CTVerticalAlignFontProperty[] vertAlignArray) {
        this.check_orphaned();
        this.arraySetterHelper(vertAlignArray, CTRPrEltImpl.VERTALIGN$26);
    }
    
    @Override
    public void setVertAlignArray(final int i, final CTVerticalAlignFontProperty vertAlign) {
        this.generatedSetterHelperImpl(vertAlign, CTRPrEltImpl.VERTALIGN$26, i, (short)2);
    }
    
    @Override
    public CTVerticalAlignFontProperty insertNewVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignFontProperty target = null;
            target = (CTVerticalAlignFontProperty)this.get_store().insert_element_user(CTRPrEltImpl.VERTALIGN$26, i);
            return target;
        }
    }
    
    @Override
    public CTVerticalAlignFontProperty addNewVertAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignFontProperty target = null;
            target = (CTVerticalAlignFontProperty)this.get_store().add_element_user(CTRPrEltImpl.VERTALIGN$26);
            return target;
        }
    }
    
    @Override
    public void removeVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.VERTALIGN$26, i);
        }
    }
    
    @Override
    public List<CTFontScheme> getSchemeList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class SchemeList extends AbstractList<CTFontScheme>
            {
                @Override
                public CTFontScheme get(final int i) {
                    return CTRPrEltImpl.this.getSchemeArray(i);
                }
                
                @Override
                public CTFontScheme set(final int i, final CTFontScheme o) {
                    final CTFontScheme old = CTRPrEltImpl.this.getSchemeArray(i);
                    CTRPrEltImpl.this.setSchemeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFontScheme o) {
                    CTRPrEltImpl.this.insertNewScheme(i).set(o);
                }
                
                @Override
                public CTFontScheme remove(final int i) {
                    final CTFontScheme old = CTRPrEltImpl.this.getSchemeArray(i);
                    CTRPrEltImpl.this.removeScheme(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTRPrEltImpl.this.sizeOfSchemeArray();
                }
            }
            return new SchemeList();
        }
    }
    
    @Override
    public CTFontScheme[] getSchemeArray() {
        return this.getXmlObjectArray(CTRPrEltImpl.SCHEME$28, new CTFontScheme[0]);
    }
    
    @Override
    public CTFontScheme getSchemeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().find_element_user(CTRPrEltImpl.SCHEME$28, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfSchemeArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTRPrEltImpl.SCHEME$28);
        }
    }
    
    @Override
    public void setSchemeArray(final CTFontScheme[] schemeArray) {
        this.check_orphaned();
        this.arraySetterHelper(schemeArray, CTRPrEltImpl.SCHEME$28);
    }
    
    @Override
    public void setSchemeArray(final int i, final CTFontScheme scheme) {
        this.generatedSetterHelperImpl(scheme, CTRPrEltImpl.SCHEME$28, i, (short)2);
    }
    
    @Override
    public CTFontScheme insertNewScheme(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().insert_element_user(CTRPrEltImpl.SCHEME$28, i);
            return target;
        }
    }
    
    @Override
    public CTFontScheme addNewScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().add_element_user(CTRPrEltImpl.SCHEME$28);
            return target;
        }
    }
    
    @Override
    public void removeScheme(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTRPrEltImpl.SCHEME$28, i);
        }
    }
    
    static {
        RFONT$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "rFont");
        CHARSET$2 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "charset");
        FAMILY$4 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "family");
        B$6 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "b");
        I$8 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "i");
        STRIKE$10 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "strike");
        OUTLINE$12 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "outline");
        SHADOW$14 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "shadow");
        CONDENSE$16 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "condense");
        EXTEND$18 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "extend");
        COLOR$20 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "color");
        SZ$22 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "sz");
        U$24 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "u");
        VERTALIGN$26 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "vertAlign");
        SCHEME$28 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "scheme");
    }
}
