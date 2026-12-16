// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTSupplementalFont;
import java.util.List;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextFont;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTFontCollection;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTFontCollectionImpl extends XmlComplexContentImpl implements CTFontCollection
{
    private static final long serialVersionUID = 1L;
    private static final QName LATIN$0;
    private static final QName EA$2;
    private static final QName CS$4;
    private static final QName FONT$6;
    private static final QName EXTLST$8;
    
    public CTFontCollectionImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTTextFont getLatin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTFontCollectionImpl.LATIN$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setLatin(final CTTextFont latin) {
        this.generatedSetterHelperImpl(latin, CTFontCollectionImpl.LATIN$0, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewLatin() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTFontCollectionImpl.LATIN$0);
            return target;
        }
    }
    
    @Override
    public CTTextFont getEa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTFontCollectionImpl.EA$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setEa(final CTTextFont ea) {
        this.generatedSetterHelperImpl(ea, CTFontCollectionImpl.EA$2, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewEa() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTFontCollectionImpl.EA$2);
            return target;
        }
    }
    
    @Override
    public CTTextFont getCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().find_element_user(CTFontCollectionImpl.CS$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public void setCs(final CTTextFont cs) {
        this.generatedSetterHelperImpl(cs, CTFontCollectionImpl.CS$4, 0, (short)1);
    }
    
    @Override
    public CTTextFont addNewCs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTextFont target = null;
            target = (CTTextFont)this.get_store().add_element_user(CTFontCollectionImpl.CS$4);
            return target;
        }
    }
    
    @Override
    public List<CTSupplementalFont> getFontList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class FontList extends AbstractList<CTSupplementalFont>
            {
                @Override
                public CTSupplementalFont get(final int i) {
                    return CTFontCollectionImpl.this.getFontArray(i);
                }
                
                @Override
                public CTSupplementalFont set(final int i, final CTSupplementalFont o) {
                    final CTSupplementalFont old = CTFontCollectionImpl.this.getFontArray(i);
                    CTFontCollectionImpl.this.setFontArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTSupplementalFont o) {
                    CTFontCollectionImpl.this.insertNewFont(i).set((XmlObject)o);
                }
                
                @Override
                public CTSupplementalFont remove(final int i) {
                    final CTSupplementalFont old = CTFontCollectionImpl.this.getFontArray(i);
                    CTFontCollectionImpl.this.removeFont(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTFontCollectionImpl.this.sizeOfFontArray();
                }
            }
            return new FontList();
        }
    }
    
    @Override
    public CTSupplementalFont[] getFontArray() {
        return this.getXmlObjectArray(CTFontCollectionImpl.FONT$6, new CTSupplementalFont[0]);
    }
    
    @Override
    public CTSupplementalFont getFontArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSupplementalFont target = null;
            target = (CTSupplementalFont)this.get_store().find_element_user(CTFontCollectionImpl.FONT$6, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfFontArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFontCollectionImpl.FONT$6);
        }
    }
    
    @Override
    public void setFontArray(final CTSupplementalFont[] fontArray) {
        this.check_orphaned();
        this.arraySetterHelper((XmlObject[])fontArray, CTFontCollectionImpl.FONT$6);
    }
    
    @Override
    public void setFontArray(final int i, final CTSupplementalFont font) {
        this.generatedSetterHelperImpl((XmlObject)font, CTFontCollectionImpl.FONT$6, i, (short)2);
    }
    
    @Override
    public CTSupplementalFont insertNewFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSupplementalFont target = null;
            target = (CTSupplementalFont)this.get_store().insert_element_user(CTFontCollectionImpl.FONT$6, i);
            return target;
        }
    }
    
    @Override
    public CTSupplementalFont addNewFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTSupplementalFont target = null;
            target = (CTSupplementalFont)this.get_store().add_element_user(CTFontCollectionImpl.FONT$6);
            return target;
        }
    }
    
    @Override
    public void removeFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontCollectionImpl.FONT$6, i);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTFontCollectionImpl.EXTLST$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTFontCollectionImpl.EXTLST$8) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTFontCollectionImpl.EXTLST$8, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTFontCollectionImpl.EXTLST$8);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTFontCollectionImpl.EXTLST$8, 0);
        }
    }
    
    static {
        LATIN$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "latin");
        EA$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "ea");
        CS$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "cs");
        FONT$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "font");
        EXTLST$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
    }
}
