// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.SimpleValue;
import org.openxmlformats.schemas.presentationml.x2006.main.CTExtensionList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCustomerDataList;
import org.openxmlformats.schemas.drawingml.x2006.main.CTQuickTimeFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTVideoFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAudioFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEmbeddedWAVAudioFile;
import org.openxmlformats.schemas.drawingml.x2006.main.CTAudioCD;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPlaceholder;
import org.apache.xmlbeans.SchemaType;
import javax.xml.namespace.QName;
import org.openxmlformats.schemas.presentationml.x2006.main.CTApplicationNonVisualDrawingProps;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;

public class CTApplicationNonVisualDrawingPropsImpl extends XmlComplexContentImpl implements CTApplicationNonVisualDrawingProps
{
    private static final long serialVersionUID = 1L;
    private static final QName PH$0;
    private static final QName AUDIOCD$2;
    private static final QName WAVAUDIOFILE$4;
    private static final QName AUDIOFILE$6;
    private static final QName VIDEOFILE$8;
    private static final QName QUICKTIMEFILE$10;
    private static final QName CUSTDATALST$12;
    private static final QName EXTLST$14;
    private static final QName ISPHOTO$16;
    private static final QName USERDRAWN$18;
    
    public CTApplicationNonVisualDrawingPropsImpl(final SchemaType sType) {
        super(sType);
    }
    
    @Override
    public CTPlaceholder getPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPlaceholder target = null;
            target = (CTPlaceholder)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.PH$0, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.PH$0) != 0;
        }
    }
    
    @Override
    public void setPh(final CTPlaceholder ph) {
        this.generatedSetterHelperImpl(ph, CTApplicationNonVisualDrawingPropsImpl.PH$0, 0, (short)1);
    }
    
    @Override
    public CTPlaceholder addNewPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTPlaceholder target = null;
            target = (CTPlaceholder)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.PH$0);
            return target;
        }
    }
    
    @Override
    public void unsetPh() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.PH$0, 0);
        }
    }
    
    @Override
    public CTAudioCD getAudioCd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAudioCD target = null;
            target = (CTAudioCD)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.AUDIOCD$2, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAudioCd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.AUDIOCD$2) != 0;
        }
    }
    
    @Override
    public void setAudioCd(final CTAudioCD audioCd) {
        this.generatedSetterHelperImpl((XmlObject)audioCd, CTApplicationNonVisualDrawingPropsImpl.AUDIOCD$2, 0, (short)1);
    }
    
    @Override
    public CTAudioCD addNewAudioCd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAudioCD target = null;
            target = (CTAudioCD)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.AUDIOCD$2);
            return target;
        }
    }
    
    @Override
    public void unsetAudioCd() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.AUDIOCD$2, 0);
        }
    }
    
    @Override
    public CTEmbeddedWAVAudioFile getWavAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedWAVAudioFile target = null;
            target = (CTEmbeddedWAVAudioFile)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.WAVAUDIOFILE$4, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetWavAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.WAVAUDIOFILE$4) != 0;
        }
    }
    
    @Override
    public void setWavAudioFile(final CTEmbeddedWAVAudioFile wavAudioFile) {
        this.generatedSetterHelperImpl((XmlObject)wavAudioFile, CTApplicationNonVisualDrawingPropsImpl.WAVAUDIOFILE$4, 0, (short)1);
    }
    
    @Override
    public CTEmbeddedWAVAudioFile addNewWavAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTEmbeddedWAVAudioFile target = null;
            target = (CTEmbeddedWAVAudioFile)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.WAVAUDIOFILE$4);
            return target;
        }
    }
    
    @Override
    public void unsetWavAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.WAVAUDIOFILE$4, 0);
        }
    }
    
    @Override
    public CTAudioFile getAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAudioFile target = null;
            target = (CTAudioFile)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.AUDIOFILE$6, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.AUDIOFILE$6) != 0;
        }
    }
    
    @Override
    public void setAudioFile(final CTAudioFile audioFile) {
        this.generatedSetterHelperImpl((XmlObject)audioFile, CTApplicationNonVisualDrawingPropsImpl.AUDIOFILE$6, 0, (short)1);
    }
    
    @Override
    public CTAudioFile addNewAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTAudioFile target = null;
            target = (CTAudioFile)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.AUDIOFILE$6);
            return target;
        }
    }
    
    @Override
    public void unsetAudioFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.AUDIOFILE$6, 0);
        }
    }
    
    @Override
    public CTVideoFile getVideoFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVideoFile target = null;
            target = (CTVideoFile)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.VIDEOFILE$8, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetVideoFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.VIDEOFILE$8) != 0;
        }
    }
    
    @Override
    public void setVideoFile(final CTVideoFile videoFile) {
        this.generatedSetterHelperImpl(videoFile, CTApplicationNonVisualDrawingPropsImpl.VIDEOFILE$8, 0, (short)1);
    }
    
    @Override
    public CTVideoFile addNewVideoFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTVideoFile target = null;
            target = (CTVideoFile)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.VIDEOFILE$8);
            return target;
        }
    }
    
    @Override
    public void unsetVideoFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.VIDEOFILE$8, 0);
        }
    }
    
    @Override
    public CTQuickTimeFile getQuickTimeFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTQuickTimeFile target = null;
            target = (CTQuickTimeFile)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.QUICKTIMEFILE$10, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetQuickTimeFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.QUICKTIMEFILE$10) != 0;
        }
    }
    
    @Override
    public void setQuickTimeFile(final CTQuickTimeFile quickTimeFile) {
        this.generatedSetterHelperImpl((XmlObject)quickTimeFile, CTApplicationNonVisualDrawingPropsImpl.QUICKTIMEFILE$10, 0, (short)1);
    }
    
    @Override
    public CTQuickTimeFile addNewQuickTimeFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTQuickTimeFile target = null;
            target = (CTQuickTimeFile)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.QUICKTIMEFILE$10);
            return target;
        }
    }
    
    @Override
    public void unsetQuickTimeFile() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.QUICKTIMEFILE$10, 0);
        }
    }
    
    @Override
    public CTCustomerDataList getCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerDataList target = null;
            target = (CTCustomerDataList)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.CUSTDATALST$12, 0);
            if (target == null) {
                return null;
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.CUSTDATALST$12) != 0;
        }
    }
    
    @Override
    public void setCustDataLst(final CTCustomerDataList custDataLst) {
        this.generatedSetterHelperImpl(custDataLst, CTApplicationNonVisualDrawingPropsImpl.CUSTDATALST$12, 0, (short)1);
    }
    
    @Override
    public CTCustomerDataList addNewCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTCustomerDataList target = null;
            target = (CTCustomerDataList)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.CUSTDATALST$12);
            return target;
        }
    }
    
    @Override
    public void unsetCustDataLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.CUSTDATALST$12, 0);
        }
    }
    
    @Override
    public CTExtensionList getExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().find_element_user(CTApplicationNonVisualDrawingPropsImpl.EXTLST$14, 0);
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
            return this.get_store().count_elements(CTApplicationNonVisualDrawingPropsImpl.EXTLST$14) != 0;
        }
    }
    
    @Override
    public void setExtLst(final CTExtensionList extLst) {
        this.generatedSetterHelperImpl(extLst, CTApplicationNonVisualDrawingPropsImpl.EXTLST$14, 0, (short)1);
    }
    
    @Override
    public CTExtensionList addNewExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            CTExtensionList target = null;
            target = (CTExtensionList)this.get_store().add_element_user(CTApplicationNonVisualDrawingPropsImpl.EXTLST$14);
            return target;
        }
    }
    
    @Override
    public void unsetExtLst() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_element(CTApplicationNonVisualDrawingPropsImpl.EXTLST$14, 0);
        }
    }
    
    @Override
    public boolean getIsPhoto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetIsPhoto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetIsPhoto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16) != null;
        }
    }
    
    @Override
    public void setIsPhoto(final boolean isPhoto) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            }
            target.setBooleanValue(isPhoto);
        }
    }
    
    @Override
    public void xsetIsPhoto(final XmlBoolean isPhoto) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
            }
            target.set(isPhoto);
        }
    }
    
    @Override
    public void unsetIsPhoto() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTApplicationNonVisualDrawingPropsImpl.ISPHOTO$16);
        }
    }
    
    @Override
    public boolean getUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            if (target == null) {
                target = (SimpleValue)this.get_default_attribute_value(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            }
            return target != null && target.getBooleanValue();
        }
    }
    
    @Override
    public XmlBoolean xgetUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            if (target == null) {
                target = (XmlBoolean)this.get_default_attribute_value(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            }
            return target;
        }
    }
    
    @Override
    public boolean isSetUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            return this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18) != null;
        }
    }
    
    @Override
    public void setUserDrawn(final boolean userDrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            SimpleValue target = null;
            target = (SimpleValue)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            if (target == null) {
                target = (SimpleValue)this.get_store().add_attribute_user(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            }
            target.setBooleanValue(userDrawn);
        }
    }
    
    @Override
    public void xsetUserDrawn(final XmlBoolean userDrawn) {
        synchronized (this.monitor()) {
            this.check_orphaned();
            XmlBoolean target = null;
            target = (XmlBoolean)this.get_store().find_attribute_user(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            if (target == null) {
                target = (XmlBoolean)this.get_store().add_attribute_user(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
            }
            target.set(userDrawn);
        }
    }
    
    @Override
    public void unsetUserDrawn() {
        synchronized (this.monitor()) {
            this.check_orphaned();
            this.get_store().remove_attribute(CTApplicationNonVisualDrawingPropsImpl.USERDRAWN$18);
        }
    }
    
    static {
        PH$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "ph");
        AUDIOCD$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "audioCd");
        WAVAUDIOFILE$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "wavAudioFile");
        AUDIOFILE$6 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "audioFile");
        VIDEOFILE$8 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "videoFile");
        QUICKTIMEFILE$10 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "quickTimeFile");
        CUSTDATALST$12 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "custDataLst");
        EXTLST$14 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "extLst");
        ISPHOTO$16 = new QName("", "isPhoto");
        USERDRAWN$18 = new QName("", "userDrawn");
    }
}
