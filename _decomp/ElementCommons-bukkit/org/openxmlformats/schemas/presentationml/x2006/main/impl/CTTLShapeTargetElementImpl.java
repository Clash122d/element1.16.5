// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.openxmlformats.schemas.drawingml.x2006.main.STDrawingElementId;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAnimationElementChoice;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLTextTargetElement;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLOleChartTargetElement;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLSubShapeId;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTEmpty;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTTLShapeTargetElement;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTTLShapeTargetElementImpl extends XmlComplexContentImpl implements CTTLShapeTargetElement
{
    private static final long serialVersionUID = 1L;
    private static final QName BG$0;
    private static final QName SUBSP$2;
    private static final QName OLECHARTEL$4;
    private static final QName TXEL$6;
    private static final QName GRAPHICEL$8;
    private static final QName SPID$10;
    
    public CTTLShapeTargetElementImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTEmpty getBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().find_element_user(CTTLShapeTargetElementImpl.BG$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLShapeTargetElementImpl.BG$0) != 0;
        }
    }
    
    @Override
    public void setBg(final CTEmpty bg) {
        this.generatedSetterHelperImpl((XmlObject)bg, CTTLShapeTargetElementImpl.BG$0, 0, (short)1);
    }
    
    @Override
    public CTEmpty addNewBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmpty target = null;
            target = (CTEmpty)this.get_store().add_element_user(CTTLShapeTargetElementImpl.BG$0);
            return target;
        }
    }
    
    @Override
    public void unsetBg() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLShapeTargetElementImpl.BG$0, 0);
        }
    }
    
    @Override
    public CTTLSubShapeId getSubSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLSubShapeId target = null;
            target = (CTTLSubShapeId)this.get_store().find_element_user(CTTLShapeTargetElementImpl.SUBSP$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSubSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLShapeTargetElementImpl.SUBSP$2) != 0;
        }
    }
    
    @Override
    public void setSubSp(final CTTLSubShapeId subSp) {
        this.generatedSetterHelperImpl((XmlObject)subSp, CTTLShapeTargetElementImpl.SUBSP$2, 0, (short)1);
    }
    
    @Override
    public CTTLSubShapeId addNewSubSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLSubShapeId target = null;
            target = (CTTLSubShapeId)this.get_store().add_element_user(CTTLShapeTargetElementImpl.SUBSP$2);
            return target;
        }
    }
    
    @Override
    public void unsetSubSp() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLShapeTargetElementImpl.SUBSP$2, 0);
        }
    }
    
    @Override
    public CTTLOleChartTargetElement getOleChartEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLOleChartTargetElement target = null;
            target = (CTTLOleChartTargetElement)this.get_store().find_element_user(CTTLShapeTargetElementImpl.OLECHARTEL$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetOleChartEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLShapeTargetElementImpl.OLECHARTEL$4) != 0;
        }
    }
    
    @Override
    public void setOleChartEl(final CTTLOleChartTargetElement oleChartEl) {
        this.generatedSetterHelperImpl((XmlObject)oleChartEl, CTTLShapeTargetElementImpl.OLECHARTEL$4, 0, (short)1);
    }
    
    @Override
    public CTTLOleChartTargetElement addNewOleChartEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLOleChartTargetElement target = null;
            target = (CTTLOleChartTargetElement)this.get_store().add_element_user(CTTLShapeTargetElementImpl.OLECHARTEL$4);
            return target;
        }
    }
    
    @Override
    public void unsetOleChartEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLShapeTargetElementImpl.OLECHARTEL$4, 0);
        }
    }
    
    @Override
    public CTTLTextTargetElement getTxEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTextTargetElement target = null;
            target = (CTTLTextTargetElement)this.get_store().find_element_user(CTTLShapeTargetElementImpl.TXEL$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTxEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLShapeTargetElementImpl.TXEL$6) != 0;
        }
    }
    
    @Override
    public void setTxEl(final CTTLTextTargetElement txEl) {
        this.generatedSetterHelperImpl((XmlObject)txEl, CTTLShapeTargetElementImpl.TXEL$6, 0, (short)1);
    }
    
    @Override
    public CTTLTextTargetElement addNewTxEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTTLTextTargetElement target = null;
            target = (CTTLTextTargetElement)this.get_store().add_element_user(CTTLShapeTargetElementImpl.TXEL$6);
            return target;
        }
    }
    
    @Override
    public void unsetTxEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLShapeTargetElementImpl.TXEL$6, 0);
        }
    }
    
    @Override
    public CTAnimationElementChoice getGraphicEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnimationElementChoice target = null;
            target = (CTAnimationElementChoice)this.get_store().find_element_user(CTTLShapeTargetElementImpl.GRAPHICEL$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetGraphicEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTTLShapeTargetElementImpl.GRAPHICEL$8) != 0;
        }
    }
    
    @Override
    public void setGraphicEl(final CTAnimationElementChoice graphicEl) {
        this.generatedSetterHelperImpl((XmlObject)graphicEl, CTTLShapeTargetElementImpl.GRAPHICEL$8, 0, (short)1);
    }
    
    @Override
    public CTAnimationElementChoice addNewGraphicEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAnimationElementChoice target = null;
            target = (CTAnimationElementChoice)this.get_store().add_element_user(CTTLShapeTargetElementImpl.GRAPHICEL$8);
            return target;
        }
    }
    
    @Override
    public void unsetGraphicEl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTTLShapeTargetElementImpl.GRAPHICEL$8, 0);
        }
    }
    
    @Override
    public long getSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLShapeTargetElementImpl.SPID$10);
            if (target == null) {
                return 0L;
            }
            return target.getLongValue();
        }
    }
    
    @Override
    public STDrawingElementId xgetSpid() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDrawingElementId target = null;
            target = (STDrawingElementId)this.get_store().find_attribute_user(CTTLShapeTargetElementImpl.SPID$10);
            return target;
        }
    }
    
    @Override
    public void setSpid(final long spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTTLShapeTargetElementImpl.SPID$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTTLShapeTargetElementImpl.SPID$10);
            }
            target.setLongValue(spid);
        }
    }
    
    @Override
    public void xsetSpid(final STDrawingElementId spid) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STDrawingElementId target = null;
            target = (STDrawingElementId)this.get_store().find_attribute_user(CTTLShapeTargetElementImpl.SPID$10);
            if (target == null) {
                target = (STDrawingElementId)this.get_store().add_attribute_user(CTTLShapeTargetElementImpl.SPID$10);
            }
            target.set(spid);
        }
    }
    
    static {
        BG$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "bg");
        SUBSP$2 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "subSp");
        OLECHARTEL$4 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "oleChartEl");
        TXEL$6 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "txEl");
        GRAPHICEL$8 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "graphicEl");
        SPID$10 = new QName("", "spid");
    }
}
