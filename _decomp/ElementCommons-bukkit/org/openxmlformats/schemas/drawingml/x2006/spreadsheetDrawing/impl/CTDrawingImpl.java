// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.impl;

import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTAbsoluteAnchor;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTOneCellAnchor;
import org.apache.xmlbeans.XmlObject;
import java.util.AbstractList;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTTwoCellAnchor;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.spreadsheetDrawing.CTDrawing;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTDrawingImpl extends XmlComplexContentImpl implements CTDrawing
{
    private static final long serialVersionUID = 1L;
    private static final QName TWOCELLANCHOR$0;
    private static final QName ONECELLANCHOR$2;
    private static final QName ABSOLUTEANCHOR$4;
    
    public CTDrawingImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public List<CTTwoCellAnchor> getTwoCellAnchorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class TwoCellAnchorList extends AbstractList<CTTwoCellAnchor>
            {
                @Override
                public CTTwoCellAnchor get(final int i) {
                    return CTDrawingImpl.this.getTwoCellAnchorArray(i);
                }
                
                @Override
                public CTTwoCellAnchor set(final int i, final CTTwoCellAnchor o) {
                    final CTTwoCellAnchor old = CTDrawingImpl.this.getTwoCellAnchorArray(i);
                    CTDrawingImpl.this.setTwoCellAnchorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTTwoCellAnchor o) {
                    CTDrawingImpl.this.insertNewTwoCellAnchor(i).set(o);
                }
                
                @Override
                public CTTwoCellAnchor remove(final int i) {
                    final CTTwoCellAnchor old = CTDrawingImpl.this.getTwoCellAnchorArray(i);
                    CTDrawingImpl.this.removeTwoCellAnchor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDrawingImpl.this.sizeOfTwoCellAnchorArray();
                }
            }
            return new TwoCellAnchorList();
        }
    }
    
    @Override
    public CTTwoCellAnchor[] getTwoCellAnchorArray() {
        return this.getXmlObjectArray(CTDrawingImpl.TWOCELLANCHOR$0, new CTTwoCellAnchor[0]);
    }
    
    @Override
    public CTTwoCellAnchor getTwoCellAnchorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwoCellAnchor target = null;
            target = (CTTwoCellAnchor)this.get_store().find_element_user(CTDrawingImpl.TWOCELLANCHOR$0, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfTwoCellAnchorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDrawingImpl.TWOCELLANCHOR$0);
        }
    }
    
    @Override
    public void setTwoCellAnchorArray(final CTTwoCellAnchor[] twoCellAnchorArray) {
        this.check_orphaned();
        this.arraySetterHelper(twoCellAnchorArray, CTDrawingImpl.TWOCELLANCHOR$0);
    }
    
    @Override
    public void setTwoCellAnchorArray(final int i, final CTTwoCellAnchor twoCellAnchor) {
        this.generatedSetterHelperImpl(twoCellAnchor, CTDrawingImpl.TWOCELLANCHOR$0, i, (short)2);
    }
    
    @Override
    public CTTwoCellAnchor insertNewTwoCellAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwoCellAnchor target = null;
            target = (CTTwoCellAnchor)this.get_store().insert_element_user(CTDrawingImpl.TWOCELLANCHOR$0, i);
            return target;
        }
    }
    
    @Override
    public CTTwoCellAnchor addNewTwoCellAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTwoCellAnchor target = null;
            target = (CTTwoCellAnchor)this.get_store().add_element_user(CTDrawingImpl.TWOCELLANCHOR$0);
            return target;
        }
    }
    
    @Override
    public void removeTwoCellAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDrawingImpl.TWOCELLANCHOR$0, i);
        }
    }
    
    @Override
    public List<CTOneCellAnchor> getOneCellAnchorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class OneCellAnchorList extends AbstractList<CTOneCellAnchor>
            {
                @Override
                public CTOneCellAnchor get(final int i) {
                    return CTDrawingImpl.this.getOneCellAnchorArray(i);
                }
                
                @Override
                public CTOneCellAnchor set(final int i, final CTOneCellAnchor o) {
                    final CTOneCellAnchor old = CTDrawingImpl.this.getOneCellAnchorArray(i);
                    CTDrawingImpl.this.setOneCellAnchorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTOneCellAnchor o) {
                    CTDrawingImpl.this.insertNewOneCellAnchor(i).set(o);
                }
                
                @Override
                public CTOneCellAnchor remove(final int i) {
                    final CTOneCellAnchor old = CTDrawingImpl.this.getOneCellAnchorArray(i);
                    CTDrawingImpl.this.removeOneCellAnchor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDrawingImpl.this.sizeOfOneCellAnchorArray();
                }
            }
            return new OneCellAnchorList();
        }
    }
    
    @Override
    public CTOneCellAnchor[] getOneCellAnchorArray() {
        return this.getXmlObjectArray(CTDrawingImpl.ONECELLANCHOR$2, new CTOneCellAnchor[0]);
    }
    
    @Override
    public CTOneCellAnchor getOneCellAnchorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOneCellAnchor target = null;
            target = (CTOneCellAnchor)this.get_store().find_element_user(CTDrawingImpl.ONECELLANCHOR$2, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfOneCellAnchorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDrawingImpl.ONECELLANCHOR$2);
        }
    }
    
    @Override
    public void setOneCellAnchorArray(final CTOneCellAnchor[] oneCellAnchorArray) {
        this.check_orphaned();
        this.arraySetterHelper(oneCellAnchorArray, CTDrawingImpl.ONECELLANCHOR$2);
    }
    
    @Override
    public void setOneCellAnchorArray(final int i, final CTOneCellAnchor oneCellAnchor) {
        this.generatedSetterHelperImpl(oneCellAnchor, CTDrawingImpl.ONECELLANCHOR$2, i, (short)2);
    }
    
    @Override
    public CTOneCellAnchor insertNewOneCellAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOneCellAnchor target = null;
            target = (CTOneCellAnchor)this.get_store().insert_element_user(CTDrawingImpl.ONECELLANCHOR$2, i);
            return target;
        }
    }
    
    @Override
    public CTOneCellAnchor addNewOneCellAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOneCellAnchor target = null;
            target = (CTOneCellAnchor)this.get_store().add_element_user(CTDrawingImpl.ONECELLANCHOR$2);
            return target;
        }
    }
    
    @Override
    public void removeOneCellAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDrawingImpl.ONECELLANCHOR$2, i);
        }
    }
    
    @Override
    public List<CTAbsoluteAnchor> getAbsoluteAnchorList() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            final class AbsoluteAnchorList extends AbstractList<CTAbsoluteAnchor>
            {
                @Override
                public CTAbsoluteAnchor get(final int i) {
                    return CTDrawingImpl.this.getAbsoluteAnchorArray(i);
                }
                
                @Override
                public CTAbsoluteAnchor set(final int i, final CTAbsoluteAnchor o) {
                    final CTAbsoluteAnchor old = CTDrawingImpl.this.getAbsoluteAnchorArray(i);
                    CTDrawingImpl.this.setAbsoluteAnchorArray(i, o);
                    return old;
                }
                
                @Override
                public void add(final int i, final CTAbsoluteAnchor o) {
                    CTDrawingImpl.this.insertNewAbsoluteAnchor(i).set(o);
                }
                
                @Override
                public CTAbsoluteAnchor remove(final int i) {
                    final CTAbsoluteAnchor old = CTDrawingImpl.this.getAbsoluteAnchorArray(i);
                    CTDrawingImpl.this.removeAbsoluteAnchor(i);
                    return old;
                }
                
                @Override
                public int size() {
                    return CTDrawingImpl.this.sizeOfAbsoluteAnchorArray();
                }
            }
            return new AbsoluteAnchorList();
        }
    }
    
    @Override
    public CTAbsoluteAnchor[] getAbsoluteAnchorArray() {
        return this.getXmlObjectArray(CTDrawingImpl.ABSOLUTEANCHOR$4, new CTAbsoluteAnchor[0]);
    }
    
    @Override
    public CTAbsoluteAnchor getAbsoluteAnchorArray(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAbsoluteAnchor target = null;
            target = (CTAbsoluteAnchor)this.get_store().find_element_user(CTDrawingImpl.ABSOLUTEANCHOR$4, i);
            if (target == null) {
                throw new IndexOutOfBoundsException();
            }
            return target;
        }
    }
    
    @Override
    public int sizeOfAbsoluteAnchorArray() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTDrawingImpl.ABSOLUTEANCHOR$4);
        }
    }
    
    @Override
    public void setAbsoluteAnchorArray(final CTAbsoluteAnchor[] absoluteAnchorArray) {
        this.check_orphaned();
        this.arraySetterHelper(absoluteAnchorArray, CTDrawingImpl.ABSOLUTEANCHOR$4);
    }
    
    @Override
    public void setAbsoluteAnchorArray(final int i, final CTAbsoluteAnchor absoluteAnchor) {
        this.generatedSetterHelperImpl(absoluteAnchor, CTDrawingImpl.ABSOLUTEANCHOR$4, i, (short)2);
    }
    
    @Override
    public CTAbsoluteAnchor insertNewAbsoluteAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAbsoluteAnchor target = null;
            target = (CTAbsoluteAnchor)this.get_store().insert_element_user(CTDrawingImpl.ABSOLUTEANCHOR$4, i);
            return target;
        }
    }
    
    @Override
    public CTAbsoluteAnchor addNewAbsoluteAnchor() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAbsoluteAnchor target = null;
            target = (CTAbsoluteAnchor)this.get_store().add_element_user(CTDrawingImpl.ABSOLUTEANCHOR$4);
            return target;
        }
    }
    
    @Override
    public void removeAbsoluteAnchor(final int i) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTDrawingImpl.ABSOLUTEANCHOR$4, i);
        }
    }
    
    static {
        TWOCELLANCHOR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "twoCellAnchor");
        ONECELLANCHOR$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "oneCellAnchor");
        ABSOLUTEANCHOR$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/spreadsheetDrawing", "absoluteAnchor");
    }
}
