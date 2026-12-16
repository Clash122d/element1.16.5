// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlString;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.drawingml.x2006.main.CTOfficeArtExtensionList;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEmbeddedWAVAudioFile;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.drawingml.x2006.main.CTHyperlink;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTHyperlinkImpl extends XmlComplexContentImpl implements CTHyperlink
{
    private static final long serialVersionUID = 1L;
    private static final QName SND$0;
    private static final QName EXTLST$2;
    private static final QName ID$4;
    private static final QName INVALIDURL$6;
    private static final QName ACTION$8;
    private static final QName TGTFRAME$10;
    private static final QName TOOLTIP$12;
    private static final QName HISTORY$14;
    private static final QName HIGHLIGHTCLICK$16;
    private static final QName ENDSND$18;
    
    public CTHyperlinkImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTEmbeddedWAVAudioFile getSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedWAVAudioFile target = null;
            target = (CTEmbeddedWAVAudioFile)this.get_store().find_element_user(CTHyperlinkImpl.SND$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTHyperlinkImpl.SND$0) != 0;
        }
    }
    
    @Override
    public void setSnd(final CTEmbeddedWAVAudioFile snd) {
        this.generatedSetterHelperImpl((XmlObject)snd, CTHyperlinkImpl.SND$0, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedWAVAudioFile addNewSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedWAVAudioFile target = null;
            target = (CTEmbeddedWAVAudioFile)this.get_store().add_element_user(CTHyperlinkImpl.SND$0);
            return target;
        }
    }
    
    @Override
    public void unsetSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.SND$0, 0);
        }
    }
    
    @Override
    public CTOfficeArtExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().find_element_user(CTHyperlinkImpl.EXTLST$2, 0);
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
            return this.get_store().count_elements(CTHyperlinkImpl.EXTLST$2) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTOfficeArtExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTHyperlinkImpl.EXTLST$2, 0, (short)1);
    }
    
    @Override
    public CTOfficeArtExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTOfficeArtExtensionList target = null;
            target = (CTOfficeArtExtensionList)this.get_store().add_element_user(CTHyperlinkImpl.EXTLST$2);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTHyperlinkImpl.EXTLST$2, 0);
        }
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public STRelationshipId xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.ID$4) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.ID$4);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final STRelationshipId id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STRelationshipId target = null;
            target = (STRelationshipId)this.get_store().find_attribute_user(CTHyperlinkImpl.ID$4);
            if (target == null) {
                target = (STRelationshipId)this.get_store().add_attribute_user(CTHyperlinkImpl.ID$4);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.ID$4);
        }
    }
    
    @Override
    public String getInvalidUrl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.INVALIDURL$6);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHyperlinkImpl.INVALIDURL$6);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetInvalidUrl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.INVALIDURL$6);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTHyperlinkImpl.INVALIDURL$6);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetInvalidUrl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.INVALIDURL$6) != null;
        }
    }
    
    @Override
    public void setInvalidUrl(final String invalidUrl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.INVALIDURL$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.INVALIDURL$6);
            }
            target.setStringValue(invalidUrl);
        }
    }
    
    @Override
    public void xsetInvalidUrl(final XmlString invalidUrl) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.INVALIDURL$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHyperlinkImpl.INVALIDURL$6);
            }
            target.set(invalidUrl);
        }
    }
    
    @Override
    public void unsetInvalidUrl() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.INVALIDURL$6);
        }
    }
    
    @Override
    public String getAction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ACTION$8);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHyperlinkImpl.ACTION$8);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetAction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.ACTION$8);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTHyperlinkImpl.ACTION$8);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.ACTION$8) != null;
        }
    }
    
    @Override
    public void setAction(final String action) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ACTION$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.ACTION$8);
            }
            target.setStringValue(action);
        }
    }
    
    @Override
    public void xsetAction(final XmlString action) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.ACTION$8);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHyperlinkImpl.ACTION$8);
            }
            target.set(action);
        }
    }
    
    @Override
    public void unsetAction() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.ACTION$8);
        }
    }
    
    @Override
    public String getTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHyperlinkImpl.TGTFRAME$10);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$10);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTHyperlinkImpl.TGTFRAME$10);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$10) != null;
        }
    }
    
    @Override
    public void setTgtFrame(final String tgtFrame) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.TGTFRAME$10);
            }
            target.setStringValue(tgtFrame);
        }
    }
    
    @Override
    public void xsetTgtFrame(final XmlString tgtFrame) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.TGTFRAME$10);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHyperlinkImpl.TGTFRAME$10);
            }
            target.set(tgtFrame);
        }
    }
    
    @Override
    public void unsetTgtFrame() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.TGTFRAME$10);
        }
    }
    
    @Override
    public String getTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$12);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHyperlinkImpl.TOOLTIP$12);
            }
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$12);
            if (target == null) {
                target = (XmlString)this.get_default_attribute_value(CTHyperlinkImpl.TOOLTIP$12);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$12) != null;
        }
    }
    
    @Override
    public void setTooltip(final String tooltip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.TOOLTIP$12);
            }
            target.setStringValue(tooltip);
        }
    }
    
    @Override
    public void xsetTooltip(final XmlString tooltip) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTHyperlinkImpl.TOOLTIP$12);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTHyperlinkImpl.TOOLTIP$12);
            }
            target.set(tooltip);
        }
    }
    
    @Override
    public void unsetTooltip() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.TOOLTIP$12);
        }
    }
    
    @Override
    public boolean getHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$14);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHyperlinkImpl.HISTORY$14);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$14);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHyperlinkImpl.HISTORY$14);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$14) != null;
        }
    }
    
    @Override
    public void setHistory(final boolean history) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.HISTORY$14);
            }
            target.setBooleanValue(history);
        }
    }
    
    @Override
    public void xsetHistory(final XmlBoolean history) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHyperlinkImpl.HISTORY$14);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHyperlinkImpl.HISTORY$14);
            }
            target.set(history);
        }
    }
    
    @Override
    public void unsetHistory() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.HISTORY$14);
        }
    }
    
    @Override
    public boolean getHighlightClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetHighlightClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetHighlightClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.HIGHLIGHTCLICK$16) != null;
        }
    }
    
    @Override
    public void setHighlightClick(final boolean highlightClick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            }
            target.setBooleanValue(highlightClick);
        }
    }
    
    @Override
    public void xsetHighlightClick(final XmlBoolean highlightClick) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
            }
            target.set(highlightClick);
        }
    }
    
    @Override
    public void unsetHighlightClick() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.HIGHLIGHTCLICK$16);
        }
    }
    
    @Override
    public boolean getEndSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ENDSND$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTHyperlinkImpl.ENDSND$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetEndSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHyperlinkImpl.ENDSND$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTHyperlinkImpl.ENDSND$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetEndSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTHyperlinkImpl.ENDSND$18) != null;
        }
    }
    
    @Override
    public void setEndSnd(final boolean endSnd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTHyperlinkImpl.ENDSND$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTHyperlinkImpl.ENDSND$18);
            }
            target.setBooleanValue(endSnd);
        }
    }
    
    @Override
    public void xsetEndSnd(final XmlBoolean endSnd) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTHyperlinkImpl.ENDSND$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTHyperlinkImpl.ENDSND$18);
            }
            target.set(endSnd);
        }
    }
    
    @Override
    public void unsetEndSnd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTHyperlinkImpl.ENDSND$18);
        }
    }
    
    static {
        SND$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "snd");
        EXTLST$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "extLst");
        ID$4 = new QName("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "id");
        INVALIDURL$6 = new QName("", "invalidUrl");
        ACTION$8 = new QName("", "action");
        TGTFRAME$10 = new QName("", "tgtFrame");
        TOOLTIP$12 = new QName("", "tooltip");
        HISTORY$14 = new QName("", "history");
        HIGHLIGHTCLICK$16 = new QName("", "highlightClick");
        ENDSND$18 = new QName("", "endSnd");
    }
}
