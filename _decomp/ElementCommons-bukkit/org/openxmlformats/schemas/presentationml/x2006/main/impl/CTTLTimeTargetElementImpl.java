// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.presentationml.x2006.main.CTTLSubShapeId;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLShapeTargetElement;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEmbeddedWAVAudioFile;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTEmpty;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTimeTargetElement;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLTimeTargetElementImpl extends XmlComplexContentImpl implements CTTLTimeTargetElement
{
    private static final long serialVersionUID = 1L;
    private static final QName SLDTGT$0;
    private static final QName SNDTGT$2;
    private static final QName SPTGT$4;
    private static final QName INKTGT$6;
    
    public CTTLTimeTargetElementImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTEmpty getSldTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTTLTimeTargetElementImpl.SLDTGT$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSldTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeTargetElementImpl.SLDTGT$0) != 0;
        }
    }
    
    @Override
    public void setSldTgt(final CTEmpty sldTgt) {
        this.generatedSetterHelperImpl((XmlObject)sldTgt, CTTLTimeTargetElementImpl.SLDTGT$0, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewSldTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTTLTimeTargetElementImpl.SLDTGT$0);
            return target;
        }
    }
    
    @Override
    public void unsetSldTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeTargetElementImpl.SLDTGT$0, 0);
        }
    }
    
    @Override
    public CTEmbeddedWAVAudioFile getSndTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedWAVAudioFile target = null;
            target = (CTEmbeddedWAVAudioFile)this.get_store().find_element_user(CTTLTimeTargetElementImpl.SNDTGT$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSndTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeTargetElementImpl.SNDTGT$2) != 0;
        }
    }
    
    @Override
    public void setSndTgt(final CTEmbeddedWAVAudioFile sndTgt) {
        this.generatedSetterHelperImpl((XmlObject)sndTgt, CTTLTimeTargetElementImpl.SNDTGT$2, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedWAVAudioFile addNewSndTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedWAVAudioFile target = null;
            target = (CTEmbeddedWAVAudioFile)this.get_store().add_element_user(CTTLTimeTargetElementImpl.SNDTGT$2);
            return target;
        }
    }
    
    @Override
    public void unsetSndTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeTargetElementImpl.SNDTGT$2, 0);
        }
    }
    
    @Override
    public CTTLShapeTargetElement getSpTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLShapeTargetElement target = null;
            target = (CTTLShapeTargetElement)this.get_store().find_element_user(CTTLTimeTargetElementImpl.SPTGT$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSpTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeTargetElementImpl.SPTGT$4) != 0;
        }
    }
    
    @Override
    public void setSpTgt(final CTTLShapeTargetElement spTgt) {
        this.generatedSetterHelperImpl(spTgt, CTTLTimeTargetElementImpl.SPTGT$4, 0, (short)1);
    }
    
    @Override
    public CTTLShapeTargetElement addNewSpTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLShapeTargetElement target = null;
            target = (CTTLShapeTargetElement)this.get_store().add_element_user(CTTLTimeTargetElementImpl.SPTGT$4);
            return target;
        }
    }
    
    @Override
    public void unsetSpTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeTargetElementImpl.SPTGT$4, 0);
        }
    }
    
    @Override
    public CTTLSubShapeId getInkTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLSubShapeId target = null;
            target = (CTTLSubShapeId)this.get_store().find_element_user(CTTLTimeTargetElementImpl.INKTGT$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInkTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLTimeTargetElementImpl.INKTGT$6) != 0;
        }
    }
    
    @Override
    public void setInkTgt(final CTTLSubShapeId inkTgt) {
        this.generatedSetterHelperImpl((XmlObject)inkTgt, CTTLTimeTargetElementImpl.INKTGT$6, 0, (short)1);
    }
    
    @Override
    public CTTLSubShapeId addNewInkTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLSubShapeId target = null;
            target = (CTTLSubShapeId)this.get_store().add_element_user(CTTLTimeTargetElementImpl.INKTGT$6);
            return target;
        }
    }
    
    @Override
    public void unsetInkTgt() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLTimeTargetElementImpl.INKTGT$6, 0);
        }
    }
    
    static {
        SLDTGT$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldTgt");
        SNDTGT$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sndTgt");
        SPTGT$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "spTgt");
        INKTGT$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "inkTgt");
    }
}
