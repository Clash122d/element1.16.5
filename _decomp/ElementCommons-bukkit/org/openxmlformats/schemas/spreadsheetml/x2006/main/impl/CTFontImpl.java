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
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontFamily;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTIntProperty;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFontName;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTFont;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontImpl extends XmlComplexContentImpl implements CTFont
{
    private static final long serialVersionUID = 1L;
    private static final QName NAME$0;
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
    
    public CTFontImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTFontName> getNameList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class NameList extends AbstractList<CTFontName>
            {
                @Override
                public CTFontName get(final int i) {
                    return CTFontImpl.this.getNameArray(i);
                }
                
                @Override
                public CTFontName set(final int i, final CTFontName o) {
                    final CTFontName old = CTFontImpl.this.getNameArray(i);
                    CTFontImpl.this.setNameArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFontName o) {
                    CTFontImpl.this.insertNewName(i).set(o);
                }
                
                @Override
                public CTFontName remove(final int i) {
                    final CTFontName old = CTFontImpl.this.getNameArray(i);
                    CTFontImpl.this.removeName(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfNameArray();
                }
            }
            return new NameList();
        }
    }
    
    @Override
    public CTFontName[] getNameArray() {
        return this.getXmlObjectArray(CTFontImpl.NAME$0, new CTFontName[0]);
    }
    
    @Override
    public CTFontName getNameArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontName target = null;
            target = (CTFontName)this.get_store().find_element_user(CTFontImpl.NAME$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfNameArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFontImpl.NAME$0);
        }
    }
    
    @Override
    public void setNameArray(final CTFontName[] nameArray) {
        this.check_orphaned();
        this.arraySetterHelper(nameArray, CTFontImpl.NAME$0);
    }
    
    @Override
    public void setNameArray(final int i, final CTFontName name) {
        this.generatedSetterHelperImpl(name, CTFontImpl.NAME$0, i, (short)2);
    }
    
    @Override
    public CTFontName insertNewName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontName target = null;
            target = (CTFontName)this.get_store().insert_element_user(CTFontImpl.NAME$0, i);
            return target;
        }
    }
    
    @Override
    public CTFontName addNewName() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontName target = null;
            target = (CTFontName)this.get_store().add_element_user(CTFontImpl.NAME$0);
            return target;
        }
    }
    
    @Override
    public void removeName(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.NAME$0, i);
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
                    return CTFontImpl.this.getCharsetArray(i);
                }
                
                @Override
                public CTIntProperty set(final int i, final CTIntProperty o) {
                    final CTIntProperty old = CTFontImpl.this.getCharsetArray(i);
                    CTFontImpl.this.setCharsetArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTIntProperty o) {
                    CTFontImpl.this.insertNewCharset(i).set(o);
                }
                
                @Override
                public CTIntProperty remove(final int i) {
                    final CTIntProperty old = CTFontImpl.this.getCharsetArray(i);
                    CTFontImpl.this.removeCharset(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfCharsetArray();
                }
            }
            return new CharsetList();
        }
    }
    
    @Override
    public CTIntProperty[] getCharsetArray() {
        return this.getXmlObjectArray(CTFontImpl.CHARSET$2, new CTIntProperty[0]);
    }
    
    @Override
    public CTIntProperty getCharsetArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().find_element_user(CTFontImpl.CHARSET$2, i);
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
            return this.get_store().count_elements(CTFontImpl.CHARSET$2);
        }
    }
    
    @Override
    public void setCharsetArray(final CTIntProperty[] charsetArray) {
        this.check_orphaned();
        this.arraySetterHelper(charsetArray, CTFontImpl.CHARSET$2);
    }
    
    @Override
    public void setCharsetArray(final int i, final CTIntProperty charset) {
        this.generatedSetterHelperImpl(charset, CTFontImpl.CHARSET$2, i, (short)2);
    }
    
    @Override
    public CTIntProperty insertNewCharset(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().insert_element_user(CTFontImpl.CHARSET$2, i);
            return target;
        }
    }
    
    @Override
    public CTIntProperty addNewCharset() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTIntProperty target = null;
            target = (CTIntProperty)this.get_store().add_element_user(CTFontImpl.CHARSET$2);
            return target;
        }
    }
    
    @Override
    public void removeCharset(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.CHARSET$2, i);
        }
    }
    
    @Override
    public List<CTFontFamily> getFamilyList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FamilyList extends AbstractList<CTFontFamily>
            {
                @Override
                public CTFontFamily get(final int i) {
                    return CTFontImpl.this.getFamilyArray(i);
                }
                
                @Override
                public CTFontFamily set(final int i, final CTFontFamily o) {
                    final CTFontFamily old = CTFontImpl.this.getFamilyArray(i);
                    CTFontImpl.this.setFamilyArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFontFamily o) {
                    CTFontImpl.this.insertNewFamily(i).set(o);
                }
                
                @Override
                public CTFontFamily remove(final int i) {
                    final CTFontFamily old = CTFontImpl.this.getFamilyArray(i);
                    CTFontImpl.this.removeFamily(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfFamilyArray();
                }
            }
            return new FamilyList();
        }
    }
    
    @Override
    public CTFontFamily[] getFamilyArray() {
        return this.getXmlObjectArray(CTFontImpl.FAMILY$4, new CTFontFamily[0]);
    }
    
    @Override
    public CTFontFamily getFamilyArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontFamily target = null;
            target = (CTFontFamily)this.get_store().find_element_user(CTFontImpl.FAMILY$4, i);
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
            return this.get_store().count_elements(CTFontImpl.FAMILY$4);
        }
    }
    
    @Override
    public void setFamilyArray(final CTFontFamily[] familyArray) {
        this.check_orphaned();
        this.arraySetterHelper(familyArray, CTFontImpl.FAMILY$4);
    }
    
    @Override
    public void setFamilyArray(final int i, final CTFontFamily family) {
        this.generatedSetterHelperImpl(family, CTFontImpl.FAMILY$4, i, (short)2);
    }
    
    @Override
    public CTFontFamily insertNewFamily(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontFamily target = null;
            target = (CTFontFamily)this.get_store().insert_element_user(CTFontImpl.FAMILY$4, i);
            return target;
        }
    }
    
    @Override
    public CTFontFamily addNewFamily() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontFamily target = null;
            target = (CTFontFamily)this.get_store().add_element_user(CTFontImpl.FAMILY$4);
            return target;
        }
    }
    
    @Override
    public void removeFamily(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.FAMILY$4, i);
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
                    return CTFontImpl.this.getBArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTFontImpl.this.getBArray(i);
                    CTFontImpl.this.setBArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTFontImpl.this.insertNewB(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTFontImpl.this.getBArray(i);
                    CTFontImpl.this.removeB(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfBArray();
                }
            }
            return new BList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getBArray() {
        return this.getXmlObjectArray(CTFontImpl.B$6, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getBArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTFontImpl.B$6, i);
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
            return this.get_store().count_elements(CTFontImpl.B$6);
        }
    }
    
    @Override
    public void setBArray(final CTBooleanProperty[] bArray) {
        this.check_orphaned();
        this.arraySetterHelper(bArray, CTFontImpl.B$6);
    }
    
    @Override
    public void setBArray(final int i, final CTBooleanProperty b) {
        this.generatedSetterHelperImpl(b, CTFontImpl.B$6, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTFontImpl.B$6, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewB() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTFontImpl.B$6);
            return target;
        }
    }
    
    @Override
    public void removeB(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.B$6, i);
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
                    return CTFontImpl.this.getIArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTFontImpl.this.getIArray(i);
                    CTFontImpl.this.setIArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTFontImpl.this.insertNewI(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTFontImpl.this.getIArray(i);
                    CTFontImpl.this.removeI(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfIArray();
                }
            }
            return new IList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getIArray() {
        return this.getXmlObjectArray(CTFontImpl.I$8, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getIArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTFontImpl.I$8, i);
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
            return this.get_store().count_elements(CTFontImpl.I$8);
        }
    }
    
    @Override
    public void setIArray(final CTBooleanProperty[] iValueArray) {
        this.check_orphaned();
        this.arraySetterHelper(iValueArray, CTFontImpl.I$8);
    }
    
    @Override
    public void setIArray(final int i, final CTBooleanProperty iValue) {
        this.generatedSetterHelperImpl(iValue, CTFontImpl.I$8, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTFontImpl.I$8, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewI() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTFontImpl.I$8);
            return target;
        }
    }
    
    @Override
    public void removeI(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.I$8, i);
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
                    return CTFontImpl.this.getStrikeArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTFontImpl.this.getStrikeArray(i);
                    CTFontImpl.this.setStrikeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTFontImpl.this.insertNewStrike(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTFontImpl.this.getStrikeArray(i);
                    CTFontImpl.this.removeStrike(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfStrikeArray();
                }
            }
            return new StrikeList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getStrikeArray() {
        return this.getXmlObjectArray(CTFontImpl.STRIKE$10, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getStrikeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTFontImpl.STRIKE$10, i);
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
            return this.get_store().count_elements(CTFontImpl.STRIKE$10);
        }
    }
    
    @Override
    public void setStrikeArray(final CTBooleanProperty[] strikeArray) {
        this.check_orphaned();
        this.arraySetterHelper(strikeArray, CTFontImpl.STRIKE$10);
    }
    
    @Override
    public void setStrikeArray(final int i, final CTBooleanProperty strike) {
        this.generatedSetterHelperImpl(strike, CTFontImpl.STRIKE$10, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTFontImpl.STRIKE$10, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewStrike() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTFontImpl.STRIKE$10);
            return target;
        }
    }
    
    @Override
    public void removeStrike(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.STRIKE$10, i);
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
                    return CTFontImpl.this.getOutlineArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTFontImpl.this.getOutlineArray(i);
                    CTFontImpl.this.setOutlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTFontImpl.this.insertNewOutline(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTFontImpl.this.getOutlineArray(i);
                    CTFontImpl.this.removeOutline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfOutlineArray();
                }
            }
            return new OutlineList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getOutlineArray() {
        return this.getXmlObjectArray(CTFontImpl.OUTLINE$12, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getOutlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTFontImpl.OUTLINE$12, i);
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
            return this.get_store().count_elements(CTFontImpl.OUTLINE$12);
        }
    }
    
    @Override
    public void setOutlineArray(final CTBooleanProperty[] outlineArray) {
        this.check_orphaned();
        this.arraySetterHelper(outlineArray, CTFontImpl.OUTLINE$12);
    }
    
    @Override
    public void setOutlineArray(final int i, final CTBooleanProperty outline) {
        this.generatedSetterHelperImpl(outline, CTFontImpl.OUTLINE$12, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTFontImpl.OUTLINE$12, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewOutline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTFontImpl.OUTLINE$12);
            return target;
        }
    }
    
    @Override
    public void removeOutline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.OUTLINE$12, i);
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
                    return CTFontImpl.this.getShadowArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTFontImpl.this.getShadowArray(i);
                    CTFontImpl.this.setShadowArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTFontImpl.this.insertNewShadow(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTFontImpl.this.getShadowArray(i);
                    CTFontImpl.this.removeShadow(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfShadowArray();
                }
            }
            return new ShadowList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getShadowArray() {
        return this.getXmlObjectArray(CTFontImpl.SHADOW$14, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getShadowArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTFontImpl.SHADOW$14, i);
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
            return this.get_store().count_elements(CTFontImpl.SHADOW$14);
        }
    }
    
    @Override
    public void setShadowArray(final CTBooleanProperty[] shadowArray) {
        this.check_orphaned();
        this.arraySetterHelper(shadowArray, CTFontImpl.SHADOW$14);
    }
    
    @Override
    public void setShadowArray(final int i, final CTBooleanProperty shadow) {
        this.generatedSetterHelperImpl(shadow, CTFontImpl.SHADOW$14, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTFontImpl.SHADOW$14, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewShadow() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTFontImpl.SHADOW$14);
            return target;
        }
    }
    
    @Override
    public void removeShadow(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.SHADOW$14, i);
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
                    return CTFontImpl.this.getCondenseArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTFontImpl.this.getCondenseArray(i);
                    CTFontImpl.this.setCondenseArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTFontImpl.this.insertNewCondense(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTFontImpl.this.getCondenseArray(i);
                    CTFontImpl.this.removeCondense(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfCondenseArray();
                }
            }
            return new CondenseList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getCondenseArray() {
        return this.getXmlObjectArray(CTFontImpl.CONDENSE$16, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getCondenseArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTFontImpl.CONDENSE$16, i);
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
            return this.get_store().count_elements(CTFontImpl.CONDENSE$16);
        }
    }
    
    @Override
    public void setCondenseArray(final CTBooleanProperty[] condenseArray) {
        this.check_orphaned();
        this.arraySetterHelper(condenseArray, CTFontImpl.CONDENSE$16);
    }
    
    @Override
    public void setCondenseArray(final int i, final CTBooleanProperty condense) {
        this.generatedSetterHelperImpl(condense, CTFontImpl.CONDENSE$16, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewCondense(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTFontImpl.CONDENSE$16, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewCondense() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTFontImpl.CONDENSE$16);
            return target;
        }
    }
    
    @Override
    public void removeCondense(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.CONDENSE$16, i);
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
                    return CTFontImpl.this.getExtendArray(i);
                }
                
                @Override
                public CTBooleanProperty set(final int i, final CTBooleanProperty o) {
                    final CTBooleanProperty old = CTFontImpl.this.getExtendArray(i);
                    CTFontImpl.this.setExtendArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTBooleanProperty o) {
                    CTFontImpl.this.insertNewExtend(i).set(o);
                }
                
                @Override
                public CTBooleanProperty remove(final int i) {
                    final CTBooleanProperty old = CTFontImpl.this.getExtendArray(i);
                    CTFontImpl.this.removeExtend(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfExtendArray();
                }
            }
            return new ExtendList();
        }
    }
    
    @Override
    public CTBooleanProperty[] getExtendArray() {
        return this.getXmlObjectArray(CTFontImpl.EXTEND$18, new CTBooleanProperty[0]);
    }
    
    @Override
    public CTBooleanProperty getExtendArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().find_element_user(CTFontImpl.EXTEND$18, i);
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
            return this.get_store().count_elements(CTFontImpl.EXTEND$18);
        }
    }
    
    @Override
    public void setExtendArray(final CTBooleanProperty[] extendArray) {
        this.check_orphaned();
        this.arraySetterHelper(extendArray, CTFontImpl.EXTEND$18);
    }
    
    @Override
    public void setExtendArray(final int i, final CTBooleanProperty extend) {
        this.generatedSetterHelperImpl(extend, CTFontImpl.EXTEND$18, i, (short)2);
    }
    
    @Override
    public CTBooleanProperty insertNewExtend(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().insert_element_user(CTFontImpl.EXTEND$18, i);
            return target;
        }
    }
    
    @Override
    public CTBooleanProperty addNewExtend() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTBooleanProperty target = null;
            target = (CTBooleanProperty)this.get_store().add_element_user(CTFontImpl.EXTEND$18);
            return target;
        }
    }
    
    @Override
    public void removeExtend(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.EXTEND$18, i);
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
                    return CTFontImpl.this.getColorArray(i);
                }
                
                @Override
                public CTColor set(final int i, final CTColor o) {
                    final CTColor old = CTFontImpl.this.getColorArray(i);
                    CTFontImpl.this.setColorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTColor o) {
                    CTFontImpl.this.insertNewColor(i).set(o);
                }
                
                @Override
                public CTColor remove(final int i) {
                    final CTColor old = CTFontImpl.this.getColorArray(i);
                    CTFontImpl.this.removeColor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfColorArray();
                }
            }
            return new ColorList();
        }
    }
    
    @Override
    public CTColor[] getColorArray() {
        return this.getXmlObjectArray(CTFontImpl.COLOR$20, new CTColor[0]);
    }
    
    @Override
    public CTColor getColorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().find_element_user(CTFontImpl.COLOR$20, i);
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
            return this.get_store().count_elements(CTFontImpl.COLOR$20);
        }
    }
    
    @Override
    public void setColorArray(final CTColor[] colorArray) {
        this.check_orphaned();
        this.arraySetterHelper(colorArray, CTFontImpl.COLOR$20);
    }
    
    @Override
    public void setColorArray(final int i, final CTColor color) {
        this.generatedSetterHelperImpl(color, CTFontImpl.COLOR$20, i, (short)2);
    }
    
    @Override
    public CTColor insertNewColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().insert_element_user(CTFontImpl.COLOR$20, i);
            return target;
        }
    }
    
    @Override
    public CTColor addNewColor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTColor target = null;
            target = (CTColor)this.get_store().add_element_user(CTFontImpl.COLOR$20);
            return target;
        }
    }
    
    @Override
    public void removeColor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.COLOR$20, i);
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
                    return CTFontImpl.this.getSzArray(i);
                }
                
                @Override
                public CTFontSize set(final int i, final CTFontSize o) {
                    final CTFontSize old = CTFontImpl.this.getSzArray(i);
                    CTFontImpl.this.setSzArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFontSize o) {
                    CTFontImpl.this.insertNewSz(i).set(o);
                }
                
                @Override
                public CTFontSize remove(final int i) {
                    final CTFontSize old = CTFontImpl.this.getSzArray(i);
                    CTFontImpl.this.removeSz(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfSzArray();
                }
            }
            return new SzList();
        }
    }
    
    @Override
    public CTFontSize[] getSzArray() {
        return this.getXmlObjectArray(CTFontImpl.SZ$22, new CTFontSize[0]);
    }
    
    @Override
    public CTFontSize getSzArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontSize target = null;
            target = (CTFontSize)this.get_store().find_element_user(CTFontImpl.SZ$22, i);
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
            return this.get_store().count_elements(CTFontImpl.SZ$22);
        }
    }
    
    @Override
    public void setSzArray(final CTFontSize[] szArray) {
        this.check_orphaned();
        this.arraySetterHelper(szArray, CTFontImpl.SZ$22);
    }
    
    @Override
    public void setSzArray(final int i, final CTFontSize sz) {
        this.generatedSetterHelperImpl(sz, CTFontImpl.SZ$22, i, (short)2);
    }
    
    @Override
    public CTFontSize insertNewSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontSize target = null;
            target = (CTFontSize)this.get_store().insert_element_user(CTFontImpl.SZ$22, i);
            return target;
        }
    }
    
    @Override
    public CTFontSize addNewSz() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontSize target = null;
            target = (CTFontSize)this.get_store().add_element_user(CTFontImpl.SZ$22);
            return target;
        }
    }
    
    @Override
    public void removeSz(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.SZ$22, i);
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
                    return CTFontImpl.this.getUArray(i);
                }
                
                @Override
                public CTUnderlineProperty set(final int i, final CTUnderlineProperty o) {
                    final CTUnderlineProperty old = CTFontImpl.this.getUArray(i);
                    CTFontImpl.this.setUArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTUnderlineProperty o) {
                    CTFontImpl.this.insertNewU(i).set(o);
                }
                
                @Override
                public CTUnderlineProperty remove(final int i) {
                    final CTUnderlineProperty old = CTFontImpl.this.getUArray(i);
                    CTFontImpl.this.removeU(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfUArray();
                }
            }
            return new UList();
        }
    }
    
    @Override
    public CTUnderlineProperty[] getUArray() {
        return this.getXmlObjectArray(CTFontImpl.U$24, new CTUnderlineProperty[0]);
    }
    
    @Override
    public CTUnderlineProperty getUArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderlineProperty target = null;
            target = (CTUnderlineProperty)this.get_store().find_element_user(CTFontImpl.U$24, i);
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
            return this.get_store().count_elements(CTFontImpl.U$24);
        }
    }
    
    @Override
    public void setUArray(final CTUnderlineProperty[] uArray) {
        this.check_orphaned();
        this.arraySetterHelper(uArray, CTFontImpl.U$24);
    }
    
    @Override
    public void setUArray(final int i, final CTUnderlineProperty u) {
        this.generatedSetterHelperImpl(u, CTFontImpl.U$24, i, (short)2);
    }
    
    @Override
    public CTUnderlineProperty insertNewU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderlineProperty target = null;
            target = (CTUnderlineProperty)this.get_store().insert_element_user(CTFontImpl.U$24, i);
            return target;
        }
    }
    
    @Override
    public CTUnderlineProperty addNewU() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTUnderlineProperty target = null;
            target = (CTUnderlineProperty)this.get_store().add_element_user(CTFontImpl.U$24);
            return target;
        }
    }
    
    @Override
    public void removeU(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.U$24, i);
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
                    return CTFontImpl.this.getVertAlignArray(i);
                }
                
                @Override
                public CTVerticalAlignFontProperty set(final int i, final CTVerticalAlignFontProperty o) {
                    final CTVerticalAlignFontProperty old = CTFontImpl.this.getVertAlignArray(i);
                    CTFontImpl.this.setVertAlignArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTVerticalAlignFontProperty o) {
                    CTFontImpl.this.insertNewVertAlign(i).set(o);
                }
                
                @Override
                public CTVerticalAlignFontProperty remove(final int i) {
                    final CTVerticalAlignFontProperty old = CTFontImpl.this.getVertAlignArray(i);
                    CTFontImpl.this.removeVertAlign(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfVertAlignArray();
                }
            }
            return new VertAlignList();
        }
    }
    
    @Override
    public CTVerticalAlignFontProperty[] getVertAlignArray() {
        return this.getXmlObjectArray(CTFontImpl.VERTALIGN$26, new CTVerticalAlignFontProperty[0]);
    }
    
    @Override
    public CTVerticalAlignFontProperty getVertAlignArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignFontProperty target = null;
            target = (CTVerticalAlignFontProperty)this.get_store().find_element_user(CTFontImpl.VERTALIGN$26, i);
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
            return this.get_store().count_elements(CTFontImpl.VERTALIGN$26);
        }
    }
    
    @Override
    public void setVertAlignArray(final CTVerticalAlignFontProperty[] vertAlignArray) {
        this.check_orphaned();
        this.arraySetterHelper(vertAlignArray, CTFontImpl.VERTALIGN$26);
    }
    
    @Override
    public void setVertAlignArray(final int i, final CTVerticalAlignFontProperty vertAlign) {
        this.generatedSetterHelperImpl(vertAlign, CTFontImpl.VERTALIGN$26, i, (short)2);
    }
    
    @Override
    public CTVerticalAlignFontProperty insertNewVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignFontProperty target = null;
            target = (CTVerticalAlignFontProperty)this.get_store().insert_element_user(CTFontImpl.VERTALIGN$26, i);
            return target;
        }
    }
    
    @Override
    public CTVerticalAlignFontProperty addNewVertAlign() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVerticalAlignFontProperty target = null;
            target = (CTVerticalAlignFontProperty)this.get_store().add_element_user(CTFontImpl.VERTALIGN$26);
            return target;
        }
    }
    
    @Override
    public void removeVertAlign(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.VERTALIGN$26, i);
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
                    return CTFontImpl.this.getSchemeArray(i);
                }
                
                @Override
                public CTFontScheme set(final int i, final CTFontScheme o) {
                    final CTFontScheme old = CTFontImpl.this.getSchemeArray(i);
                    CTFontImpl.this.setSchemeArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTFontScheme o) {
                    CTFontImpl.this.insertNewScheme(i).set(o);
                }
                
                @Override
                public CTFontScheme remove(final int i) {
                    final CTFontScheme old = CTFontImpl.this.getSchemeArray(i);
                    CTFontImpl.this.removeScheme(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontImpl.this.sizeOfSchemeArray();
                }
            }
            return new SchemeList();
        }
    }
    
    @Override
    public CTFontScheme[] getSchemeArray() {
        return this.getXmlObjectArray(CTFontImpl.SCHEME$28, new CTFontScheme[0]);
    }
    
    @Override
    public CTFontScheme getSchemeArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().find_element_user(CTFontImpl.SCHEME$28, i);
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
            return this.get_store().count_elements(CTFontImpl.SCHEME$28);
        }
    }
    
    @Override
    public void setSchemeArray(final CTFontScheme[] schemeArray) {
        this.check_orphaned();
        this.arraySetterHelper(schemeArray, CTFontImpl.SCHEME$28);
    }
    
    @Override
    public void setSchemeArray(final int i, final CTFontScheme scheme) {
        this.generatedSetterHelperImpl(scheme, CTFontImpl.SCHEME$28, i, (short)2);
    }
    
    @Override
    public CTFontScheme insertNewScheme(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().insert_element_user(CTFontImpl.SCHEME$28, i);
            return target;
        }
    }
    
    @Override
    public CTFontScheme addNewScheme() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTFontScheme target = null;
            target = (CTFontScheme)this.get_store().add_element_user(CTFontImpl.SCHEME$28);
            return target;
        }
    }
    
    @Override
    public void removeScheme(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontImpl.SCHEME$28, i);
        }
    }
    
    static {
        NAME$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "name");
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
