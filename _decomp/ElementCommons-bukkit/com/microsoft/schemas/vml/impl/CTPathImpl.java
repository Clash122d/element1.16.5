// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.vml.impl;

import com.microsoft.schemas.office.office.STConnectType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTrueFalse;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlString;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import com.microsoft.schemas.vml.CTPath;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTPathImpl extends XmlComplexContentImpl implements CTPath
{
    private static final long serialVersionUID = 1L;
    private static final QName ID$0;
    private static final QName V$2;
    private static final QName LIMO$4;
    private static final QName TEXTBOXRECT$6;
    private static final QName FILLOK$8;
    private static final QName STROKEOK$10;
    private static final QName SHADOWOK$12;
    private static final QName ARROWOK$14;
    private static final QName GRADIENTSHAPEOK$16;
    private static final QName TEXTPATHOK$18;
    private static final QName INSETPENOK$20;
    private static final QName CONNECTTYPE$22;
    private static final QName CONNECTLOCS$24;
    private static final QName CONNECTANGLES$26;
    private static final QName EXTRUSIONOK$28;
    
    public CTPathImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public String getId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.ID$0);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.ID$0);
            return target;
        }
    }
    
    @Override
    public boolean isSetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.ID$0) != null;
        }
    }
    
    @Override
    public void setId(final String id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.ID$0);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.ID$0);
            }
            target.setStringValue(id);
        }
    }
    
    @Override
    public void xsetId(final XmlString id) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.ID$0);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPathImpl.ID$0);
            }
            target.set(id);
        }
    }
    
    @Override
    public void unsetId() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.ID$0);
        }
    }
    
    @Override
    public String getV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.V$2);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.V$2);
            return target;
        }
    }
    
    @Override
    public boolean isSetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.V$2) != null;
        }
    }
    
    @Override
    public void setV(final String v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.V$2);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.V$2);
            }
            target.setStringValue(v);
        }
    }
    
    @Override
    public void xsetV(final XmlString v) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.V$2);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPathImpl.V$2);
            }
            target.set(v);
        }
    }
    
    @Override
    public void unsetV() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.V$2);
        }
    }
    
    @Override
    public String getLimo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.LIMO$4);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetLimo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.LIMO$4);
            return target;
        }
    }
    
    @Override
    public boolean isSetLimo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.LIMO$4) != null;
        }
    }
    
    @Override
    public void setLimo(final String limo) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.LIMO$4);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.LIMO$4);
            }
            target.setStringValue(limo);
        }
    }
    
    @Override
    public void xsetLimo(final XmlString limo) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.LIMO$4);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPathImpl.LIMO$4);
            }
            target.set(limo);
        }
    }
    
    @Override
    public void unsetLimo() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.LIMO$4);
        }
    }
    
    @Override
    public String getTextboxrect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.TEXTBOXRECT$6);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetTextboxrect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.TEXTBOXRECT$6);
            return target;
        }
    }
    
    @Override
    public boolean isSetTextboxrect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.TEXTBOXRECT$6) != null;
        }
    }
    
    @Override
    public void setTextboxrect(final String textboxrect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.TEXTBOXRECT$6);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.TEXTBOXRECT$6);
            }
            target.setStringValue(textboxrect);
        }
    }
    
    @Override
    public void xsetTextboxrect(final XmlString textboxrect) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.TEXTBOXRECT$6);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPathImpl.TEXTBOXRECT$6);
            }
            target.set(textboxrect);
        }
    }
    
    @Override
    public void unsetTextboxrect() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.TEXTBOXRECT$6);
        }
    }
    
    @Override
    public STTrueFalse.Enum getFillok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.FILLOK$8);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetFillok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.FILLOK$8);
            return target;
        }
    }
    
    @Override
    public boolean isSetFillok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.FILLOK$8) != null;
        }
    }
    
    @Override
    public void setFillok(final STTrueFalse.Enum fillok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.FILLOK$8);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.FILLOK$8);
            }
            target.setEnumValue(fillok);
        }
    }
    
    @Override
    public void xsetFillok(final STTrueFalse fillok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.FILLOK$8);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.FILLOK$8);
            }
            target.set(fillok);
        }
    }
    
    @Override
    public void unsetFillok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.FILLOK$8);
        }
    }
    
    @Override
    public STTrueFalse.Enum getStrokeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.STROKEOK$10);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetStrokeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.STROKEOK$10);
            return target;
        }
    }
    
    @Override
    public boolean isSetStrokeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.STROKEOK$10) != null;
        }
    }
    
    @Override
    public void setStrokeok(final STTrueFalse.Enum strokeok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.STROKEOK$10);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.STROKEOK$10);
            }
            target.setEnumValue(strokeok);
        }
    }
    
    @Override
    public void xsetStrokeok(final STTrueFalse strokeok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.STROKEOK$10);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.STROKEOK$10);
            }
            target.set(strokeok);
        }
    }
    
    @Override
    public void unsetStrokeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.STROKEOK$10);
        }
    }
    
    @Override
    public STTrueFalse.Enum getShadowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.SHADOWOK$12);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetShadowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.SHADOWOK$12);
            return target;
        }
    }
    
    @Override
    public boolean isSetShadowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.SHADOWOK$12) != null;
        }
    }
    
    @Override
    public void setShadowok(final STTrueFalse.Enum shadowok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.SHADOWOK$12);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.SHADOWOK$12);
            }
            target.setEnumValue(shadowok);
        }
    }
    
    @Override
    public void xsetShadowok(final STTrueFalse shadowok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.SHADOWOK$12);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.SHADOWOK$12);
            }
            target.set(shadowok);
        }
    }
    
    @Override
    public void unsetShadowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.SHADOWOK$12);
        }
    }
    
    @Override
    public STTrueFalse.Enum getArrowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.ARROWOK$14);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetArrowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.ARROWOK$14);
            return target;
        }
    }
    
    @Override
    public boolean isSetArrowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.ARROWOK$14) != null;
        }
    }
    
    @Override
    public void setArrowok(final STTrueFalse.Enum arrowok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.ARROWOK$14);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.ARROWOK$14);
            }
            target.setEnumValue(arrowok);
        }
    }
    
    @Override
    public void xsetArrowok(final STTrueFalse arrowok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.ARROWOK$14);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.ARROWOK$14);
            }
            target.set(arrowok);
        }
    }
    
    @Override
    public void unsetArrowok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.ARROWOK$14);
        }
    }
    
    @Override
    public STTrueFalse.Enum getGradientshapeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.GRADIENTSHAPEOK$16);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetGradientshapeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.GRADIENTSHAPEOK$16);
            return target;
        }
    }
    
    @Override
    public boolean isSetGradientshapeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.GRADIENTSHAPEOK$16) != null;
        }
    }
    
    @Override
    public void setGradientshapeok(final STTrueFalse.Enum gradientshapeok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.GRADIENTSHAPEOK$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.GRADIENTSHAPEOK$16);
            }
            target.setEnumValue(gradientshapeok);
        }
    }
    
    @Override
    public void xsetGradientshapeok(final STTrueFalse gradientshapeok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.GRADIENTSHAPEOK$16);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.GRADIENTSHAPEOK$16);
            }
            target.set(gradientshapeok);
        }
    }
    
    @Override
    public void unsetGradientshapeok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.GRADIENTSHAPEOK$16);
        }
    }
    
    @Override
    public STTrueFalse.Enum getTextpathok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.TEXTPATHOK$18);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetTextpathok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.TEXTPATHOK$18);
            return target;
        }
    }
    
    @Override
    public boolean isSetTextpathok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.TEXTPATHOK$18) != null;
        }
    }
    
    @Override
    public void setTextpathok(final STTrueFalse.Enum textpathok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.TEXTPATHOK$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.TEXTPATHOK$18);
            }
            target.setEnumValue(textpathok);
        }
    }
    
    @Override
    public void xsetTextpathok(final STTrueFalse textpathok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.TEXTPATHOK$18);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.TEXTPATHOK$18);
            }
            target.set(textpathok);
        }
    }
    
    @Override
    public void unsetTextpathok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.TEXTPATHOK$18);
        }
    }
    
    @Override
    public STTrueFalse.Enum getInsetpenok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.INSETPENOK$20);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetInsetpenok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.INSETPENOK$20);
            return target;
        }
    }
    
    @Override
    public boolean isSetInsetpenok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.INSETPENOK$20) != null;
        }
    }
    
    @Override
    public void setInsetpenok(final STTrueFalse.Enum insetpenok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.INSETPENOK$20);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.INSETPENOK$20);
            }
            target.setEnumValue(insetpenok);
        }
    }
    
    @Override
    public void xsetInsetpenok(final STTrueFalse insetpenok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.INSETPENOK$20);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.INSETPENOK$20);
            }
            target.set(insetpenok);
        }
    }
    
    @Override
    public void unsetInsetpenok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.INSETPENOK$20);
        }
    }
    
    @Override
    public STConnectType.Enum getConnecttype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.CONNECTTYPE$22);
            if (target == null) {
                return null;
            }
            return (STConnectType.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STConnectType xgetConnecttype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConnectType target = null;
            target = (STConnectType)this.get_store().find_attribute_user(CTPathImpl.CONNECTTYPE$22);
            return target;
        }
    }
    
    @Override
    public boolean isSetConnecttype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.CONNECTTYPE$22) != null;
        }
    }
    
    @Override
    public void setConnecttype(final STConnectType.Enum connecttype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.CONNECTTYPE$22);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.CONNECTTYPE$22);
            }
            target.setEnumValue(connecttype);
        }
    }
    
    @Override
    public void xsetConnecttype(final STConnectType connecttype) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STConnectType target = null;
            target = (STConnectType)this.get_store().find_attribute_user(CTPathImpl.CONNECTTYPE$22);
            if (target == null) {
                target = (STConnectType)this.get_store().add_attribute_user(CTPathImpl.CONNECTTYPE$22);
            }
            target.set(connecttype);
        }
    }
    
    @Override
    public void unsetConnecttype() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.CONNECTTYPE$22);
        }
    }
    
    @Override
    public String getConnectlocs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.CONNECTLOCS$24);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetConnectlocs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.CONNECTLOCS$24);
            return target;
        }
    }
    
    @Override
    public boolean isSetConnectlocs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.CONNECTLOCS$24) != null;
        }
    }
    
    @Override
    public void setConnectlocs(final String connectlocs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.CONNECTLOCS$24);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.CONNECTLOCS$24);
            }
            target.setStringValue(connectlocs);
        }
    }
    
    @Override
    public void xsetConnectlocs(final XmlString connectlocs) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.CONNECTLOCS$24);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPathImpl.CONNECTLOCS$24);
            }
            target.set(connectlocs);
        }
    }
    
    @Override
    public void unsetConnectlocs() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.CONNECTLOCS$24);
        }
    }
    
    @Override
    public String getConnectangles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.CONNECTANGLES$26);
            if (target == null) {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    @Override
    public XmlString xgetConnectangles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.CONNECTANGLES$26);
            return target;
        }
    }
    
    @Override
    public boolean isSetConnectangles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.CONNECTANGLES$26) != null;
        }
    }
    
    @Override
    public void setConnectangles(final String connectangles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.CONNECTANGLES$26);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.CONNECTANGLES$26);
            }
            target.setStringValue(connectangles);
        }
    }
    
    @Override
    public void xsetConnectangles(final XmlString connectangles) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlString target = null;
            target = (XmlString)this.get_store().find_attribute_user(CTPathImpl.CONNECTANGLES$26);
            if (target == null) {
                target = (XmlString)this.get_store().add_attribute_user(CTPathImpl.CONNECTANGLES$26);
            }
            target.set(connectangles);
        }
    }
    
    @Override
    public void unsetConnectangles() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.CONNECTANGLES$26);
        }
    }
    
    @Override
    public STTrueFalse.Enum getExtrusionok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.EXTRUSIONOK$28);
            if (target == null) {
                return null;
            }
            return (STTrueFalse.Enum)target.getEnumValue();
        }
    }
    
    @Override
    public STTrueFalse xgetExtrusionok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.EXTRUSIONOK$28);
            return target;
        }
    }
    
    @Override
    public boolean isSetExtrusionok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTPathImpl.EXTRUSIONOK$28) != null;
        }
    }
    
    @Override
    public void setExtrusionok(final STTrueFalse.Enum extrusionok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTPathImpl.EXTRUSIONOK$28);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTPathImpl.EXTRUSIONOK$28);
            }
            target.setEnumValue(extrusionok);
        }
    }
    
    @Override
    public void xsetExtrusionok(final STTrueFalse extrusionok) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            STTrueFalse target = null;
            target = (STTrueFalse)this.get_store().find_attribute_user(CTPathImpl.EXTRUSIONOK$28);
            if (target == null) {
                target = (STTrueFalse)this.get_store().add_attribute_user(CTPathImpl.EXTRUSIONOK$28);
            }
            target.set(extrusionok);
        }
    }
    
    @Override
    public void unsetExtrusionok() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTPathImpl.EXTRUSIONOK$28);
        }
    }
    
    static {
        ID$0 = new QName("", "id");
        V$2 = new QName("", "v");
        LIMO$4 = new QName("", "limo");
        TEXTBOXRECT$6 = new QName("", "textboxrect");
        FILLOK$8 = new QName("", "fillok");
        STROKEOK$10 = new QName("", "strokeok");
        SHADOWOK$12 = new QName("", "shadowok");
        ARROWOK$14 = new QName("", "arrowok");
        GRADIENTSHAPEOK$16 = new QName("", "gradientshapeok");
        TEXTPATHOK$18 = new QName("", "textpathok");
        INSETPENOK$20 = new QName("", "insetpenok");
        CONNECTTYPE$22 = new QName("urn:schemas-microsoft-com:office:office", "connecttype");
        CONNECTLOCS$24 = new QName("urn:schemas-microsoft-com:office:office", "connectlocs");
        CONNECTANGLES$26 = new QName("urn:schemas-microsoft-com:office:office", "connectangles");
        EXTRUSIONOK$28 = new QName("urn:schemas-microsoft-com:office:office", "extrusionok");
    }
}
