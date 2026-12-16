// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTInline;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.wordprocessingDrawing.CTAnchor;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDrawing;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDrawingImpl extends XmlComplexContentImpl implements CTDrawing
{
    private static final long serialVersionUID = 1L;
    private static final QName ANCHOR$0;
    private static final QName INLINE$2;
    
    public CTDrawingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTAnchor> getAnchorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AnchorList extends AbstractList<CTAnchor>
            {
                @Override
                public CTAnchor get(final int i) {
                    return CTDrawingImpl.this.getAnchorArray(i);
                }
                
                @Override
                public CTAnchor set(final int i, final CTAnchor o) {
                    final CTAnchor old = CTDrawingImpl.this.getAnchorArray(i);
                    CTDrawingImpl.this.setAnchorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAnchor o) {
                    CTDrawingImpl.this.insertNewAnchor(i).set(o);
                }
                
                @Override
                public CTAnchor remove(final int i) {
                    final CTAnchor old = CTDrawingImpl.this.getAnchorArray(i);
                    CTDrawingImpl.this.removeAnchor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDrawingImpl.this.sizeOfAnchorArray();
                }
            }
            return new AnchorList();
        }
    }
    
    @Override
    public CTAnchor[] getAnchorArray() {
        return this.getXmlObjectArray(CTDrawingImpl.ANCHOR$0, new CTAnchor[0]);
    }
    
    @Override
    public CTAnchor getAnchorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchor target = null;
            target = (CTAnchor)this.get_store().find_element_user(CTDrawingImpl.ANCHOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAnchorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDrawingImpl.ANCHOR$0);
        }
    }
    
    @Override
    public void setAnchorArray(final CTAnchor[] anchorArray) {
        this.check_orphaned();
        this.arraySetterHelper(anchorArray, CTDrawingImpl.ANCHOR$0);
    }
    
    @Override
    public void setAnchorArray(final int i, final CTAnchor anchor) {
        this.generatedSetterHelperImpl(anchor, CTDrawingImpl.ANCHOR$0, i, (short)2);
    }
    
    @Override
    public CTAnchor insertNewAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchor target = null;
            target = (CTAnchor)this.get_store().insert_element_user(CTDrawingImpl.ANCHOR$0, i);
            return target;
        }
    }
    
    @Override
    public CTAnchor addNewAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnchor target = null;
            target = (CTAnchor)this.get_store().add_element_user(CTDrawingImpl.ANCHOR$0);
            return target;
        }
    }
    
    @Override
    public void removeAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDrawingImpl.ANCHOR$0, i);
        }
    }
    
    @Override
    public List<CTInline> getInlineList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class InlineList extends AbstractList<CTInline>
            {
                @Override
                public CTInline get(final int i) {
                    return CTDrawingImpl.this.getInlineArray(i);
                }
                
                @Override
                public CTInline set(final int i, final CTInline o) {
                    final CTInline old = CTDrawingImpl.this.getInlineArray(i);
                    CTDrawingImpl.this.setInlineArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTInline o) {
                    CTDrawingImpl.this.insertNewInline(i).set(o);
                }
                
                @Override
                public CTInline remove(final int i) {
                    final CTInline old = CTDrawingImpl.this.getInlineArray(i);
                    CTDrawingImpl.this.removeInline(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDrawingImpl.this.sizeOfInlineArray();
                }
            }
            return new InlineList();
        }
    }
    
    @Override
    public CTInline[] getInlineArray() {
        return this.getXmlObjectArray(CTDrawingImpl.INLINE$2, new CTInline[0]);
    }
    
    @Override
    public CTInline getInlineArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInline target = null;
            target = (CTInline)this.get_store().find_element_user(CTDrawingImpl.INLINE$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfInlineArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDrawingImpl.INLINE$2);
        }
    }
    
    @Override
    public void setInlineArray(final CTInline[] inlineArray) {
        this.check_orphaned();
        this.arraySetterHelper(inlineArray, CTDrawingImpl.INLINE$2);
    }
    
    @Override
    public void setInlineArray(final int i, final CTInline inline) {
        this.generatedSetterHelperImpl(inline, CTDrawingImpl.INLINE$2, i, (short)2);
    }
    
    @Override
    public CTInline insertNewInline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInline target = null;
            target = (CTInline)this.get_store().insert_element_user(CTDrawingImpl.INLINE$2, i);
            return target;
        }
    }
    
    @Override
    public CTInline addNewInline() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTInline target = null;
            target = (CTInline)this.get_store().add_element_user(CTDrawingImpl.INLINE$2);
            return target;
        }
    }
    
    @Override
    public void removeInline(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDrawingImpl.INLINE$2, i);
        }
    }
    
    static {
        ANCHOR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "anchor");
        INLINE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "inline");
    }
}
