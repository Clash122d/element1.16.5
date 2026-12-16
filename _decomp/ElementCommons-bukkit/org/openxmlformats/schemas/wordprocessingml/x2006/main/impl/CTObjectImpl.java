// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTRel;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTObjectEmbed;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTObjectLink;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTControl;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDrawing;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTObject;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTObjectImpl extends XmlComplexContentImpl implements CTObject
{
    private static final long serialVersionUID = 1L;
    private static final QName DRAWING$0;
    private static final QName CONTROL$2;
    private static final QName OBJECTLINK$4;
    private static final QName OBJECTEMBED$6;
    private static final QName MOVIE$8;
    private static final QName DXAORIG$10;
    private static final QName DYAORIG$12;
    
    public CTObjectImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTDrawing getDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().find_element_user(CTObjectImpl.DRAWING$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTObjectImpl.DRAWING$0) != 0;
        }
    }
    
    @Override
    public void setDrawing(final CTDrawing drawing) {
        this.generatedSetterHelperImpl(drawing, CTObjectImpl.DRAWING$0, 0, (short)1);
    }
    
    @Override
    public CTDrawing addNewDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTDrawing target = null;
            target = (CTDrawing)this.get_store().add_element_user(CTObjectImpl.DRAWING$0);
            return target;
        }
    }
    
    @Override
    public void unsetDrawing() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTObjectImpl.DRAWING$0, 0);
        }
    }
    
    @Override
    public CTControl getControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControl target = null;
            target = (CTControl)this.get_store().find_element_user(CTObjectImpl.CONTROL$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTObjectImpl.CONTROL$2) != 0;
        }
    }
    
    @Override
    public void setControl(final CTControl control) {
        this.generatedSetterHelperImpl((XmlObject)control, CTObjectImpl.CONTROL$2, 0, (short)1);
    }
    
    @Override
    public CTControl addNewControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTControl target = null;
            target = (CTControl)this.get_store().add_element_user(CTObjectImpl.CONTROL$2);
            return target;
        }
    }
    
    @Override
    public void unsetControl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTObjectImpl.CONTROL$2, 0);
        }
    }
    
    @Override
    public CTObjectLink getObjectLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectLink target = null;
            target = (CTObjectLink)this.get_store().find_element_user(CTObjectImpl.OBJECTLINK$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetObjectLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTObjectImpl.OBJECTLINK$4) != 0;
        }
    }
    
    @Override
    public void setObjectLink(final CTObjectLink objectLink) {
        this.generatedSetterHelperImpl((XmlObject)objectLink, CTObjectImpl.OBJECTLINK$4, 0, (short)1);
    }
    
    @Override
    public CTObjectLink addNewObjectLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectLink target = null;
            target = (CTObjectLink)this.get_store().add_element_user(CTObjectImpl.OBJECTLINK$4);
            return target;
        }
    }
    
    @Override
    public void unsetObjectLink() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTObjectImpl.OBJECTLINK$4, 0);
        }
    }
    
    @Override
    public CTObjectEmbed getObjectEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectEmbed target = null;
            target = (CTObjectEmbed)this.get_store().find_element_user(CTObjectImpl.OBJECTEMBED$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetObjectEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTObjectImpl.OBJECTEMBED$6) != 0;
        }
    }
    
    @Override
    public void setObjectEmbed(final CTObjectEmbed objectEmbed) {
        this.generatedSetterHelperImpl((XmlObject)objectEmbed, CTObjectImpl.OBJECTEMBED$6, 0, (short)1);
    }
    
    @Override
    public CTObjectEmbed addNewObjectEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTObjectEmbed target = null;
            target = (CTObjectEmbed)this.get_store().add_element_user(CTObjectImpl.OBJECTEMBED$6);
            return target;
        }
    }
    
    @Override
    public void unsetObjectEmbed() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTObjectImpl.OBJECTEMBED$6, 0);
        }
    }
    
    @Override
    public CTRel getMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().find_element_user(CTObjectImpl.MOVIE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTObjectImpl.MOVIE$8) != 0;
        }
    }
    
    @Override
    public void setMovie(final CTRel movie) {
        this.generatedSetterHelperImpl(movie, CTObjectImpl.MOVIE$8, 0, (short)1);
    }
    
    @Override
    public CTRel addNewMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTRel target = null;
            target = (CTRel)this.get_store().add_element_user(CTObjectImpl.MOVIE$8);
            return target;
        }
    }
    
    @Override
    public void unsetMovie() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTObjectImpl.MOVIE$8, 0);
        }
    }
    
    @Override
    public Object getDxaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTObjectImpl.DXAORIG$10);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetDxaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTObjectImpl.DXAORIG$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetDxaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTObjectImpl.DXAORIG$10) != null;
        }
    }
    
    @Override
    public void setDxaOrig(final Object dxaOrig) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTObjectImpl.DXAORIG$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTObjectImpl.DXAORIG$10);
            }
            target.setObjectValue(dxaOrig);
        }
    }
    
    @Override
    public void xsetDxaOrig(final STTwipsMeasure dxaOrig) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTObjectImpl.DXAORIG$10);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTObjectImpl.DXAORIG$10);
            }
            target.set(dxaOrig);
        }
    }
    
    @Override
    public void unsetDxaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTObjectImpl.DXAORIG$10);
        }
    }
    
    @Override
    public Object getDyaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTObjectImpl.DYAORIG$12);
            if (target == null) {
                return null;
            }
            return target.getObjectValue();
        }
    }
    
    @Override
    public STTwipsMeasure xgetDyaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTObjectImpl.DYAORIG$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetDyaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTObjectImpl.DYAORIG$12) != null;
        }
    }
    
    @Override
    public void setDyaOrig(final Object dyaOrig) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTObjectImpl.DYAORIG$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTObjectImpl.DYAORIG$12);
            }
            target.setObjectValue(dyaOrig);
        }
    }
    
    @Override
    public void xsetDyaOrig(final STTwipsMeasure dyaOrig) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTwipsMeasure target = null;
            target = (STTwipsMeasure)this.get_store().find_attribute_user(CTObjectImpl.DYAORIG$12);
            if (target == null) {
                target = (STTwipsMeasure)this.get_store().add_attribute_user(CTObjectImpl.DYAORIG$12);
            }
            target.set(dyaOrig);
        }
    }
    
    @Override
    public void unsetDyaOrig() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTObjectImpl.DYAORIG$12);
        }
    }
    
    static {
        DRAWING$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "drawing");
        CONTROL$2 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "control");
        OBJECTLINK$4 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "objectLink");
        OBJECTEMBED$6 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "objectEmbed");
        MOVIE$8 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "movie");
        DXAORIG$10 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dxaOrig");
        DYAORIG$12 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "dyaOrig");
    }
}
