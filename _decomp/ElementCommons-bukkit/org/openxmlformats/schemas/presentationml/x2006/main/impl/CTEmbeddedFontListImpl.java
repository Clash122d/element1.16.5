// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTEmbeddedFontListEntry;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTEmbeddedFontList;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTEmbeddedFontListImpl extends XmlComplexContentImpl implements CTEmbeddedFontList
{
    private static final long serialVersionUID = 1L;
    private static final QName EMBEDDEDFONT$0;
    
    public CTEmbeddedFontListImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTEmbeddedFontListEntry> getEmbeddedFontList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class EmbeddedFontList extends AbstractList<CTEmbeddedFontListEntry>
            {
                @Override
                public CTEmbeddedFontListEntry get(final int i) {
                    return CTEmbeddedFontListImpl.this.getEmbeddedFontArray(i);
                }
                
                @Override
                public CTEmbeddedFontListEntry set(final int i, final CTEmbeddedFontListEntry o) {
                    final CTEmbeddedFontListEntry old = CTEmbeddedFontListImpl.this.getEmbeddedFontArray(i);
                    CTEmbeddedFontListImpl.this.setEmbeddedFontArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTEmbeddedFontListEntry o) {
                    CTEmbeddedFontListImpl.this.insertNewEmbeddedFont(i).set(o);
                }
                
                @Override
                public CTEmbeddedFontListEntry remove(final int i) {
                    final CTEmbeddedFontListEntry old = CTEmbeddedFontListImpl.this.getEmbeddedFontArray(i);
                    CTEmbeddedFontListImpl.this.removeEmbeddedFont(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTEmbeddedFontListImpl.this.sizeOfEmbeddedFontArray();
                }
            }
            return new EmbeddedFontList();
        }
    }
    
    @Override
    public CTEmbeddedFontListEntry[] getEmbeddedFontArray() {
        return this.getXmlObjectArray(CTEmbeddedFontListImpl.EMBEDDEDFONT$0, new CTEmbeddedFontListEntry[0]);
    }
    
    @Override
    public CTEmbeddedFontListEntry getEmbeddedFontArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontListEntry target = null;
            target = (CTEmbeddedFontListEntry)this.get_store().find_element_user(CTEmbeddedFontListImpl.EMBEDDEDFONT$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfEmbeddedFontArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTEmbeddedFontListImpl.EMBEDDEDFONT$0);
        }
    }
    
    @Override
    public void setEmbeddedFontArray(final CTEmbeddedFontListEntry[] embeddedFontArray) {
        this.check_orphaned();
        this.arraySetterHelper(embeddedFontArray, CTEmbeddedFontListImpl.EMBEDDEDFONT$0);
    }
    
    @Override
    public void setEmbeddedFontArray(final int i, final CTEmbeddedFontListEntry embeddedFont) {
        this.generatedSetterHelperImpl(embeddedFont, CTEmbeddedFontListImpl.EMBEDDEDFONT$0, i, (short)2);
    }
    
    @Override
    public CTEmbeddedFontListEntry insertNewEmbeddedFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontListEntry target = null;
            target = (CTEmbeddedFontListEntry)this.get_store().insert_element_user(CTEmbeddedFontListImpl.EMBEDDEDFONT$0, i);
            return target;
        }
    }
    
    @Override
    public CTEmbeddedFontListEntry addNewEmbeddedFont() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedFontListEntry target = null;
            target = (CTEmbeddedFontListEntry)this.get_store().add_element_user(CTEmbeddedFontListImpl.EMBEDDEDFONT$0);
            return target;
        }
    }
    
    @Override
    public void removeEmbeddedFont(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTEmbeddedFontListImpl.EMBEDDEDFONT$0, i);
        }
    }
    
    static {
        EMBEDDEDFONT$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "embeddedFont");
    }
}
