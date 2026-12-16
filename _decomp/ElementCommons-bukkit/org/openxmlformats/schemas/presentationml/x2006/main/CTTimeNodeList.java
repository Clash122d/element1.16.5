// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.poi.schemas.ooxml.system.ooxml.TypeSystemHolder;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTimeNodeList extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttimenodelist0258type");
    
    List<CTTLTimeNodeParallel> getParList();
    
    CTTLTimeNodeParallel[] getParArray();
    
    CTTLTimeNodeParallel getParArray(final int p0);
    
    int sizeOfParArray();
    
    void setParArray(final CTTLTimeNodeParallel[] p0);
    
    void setParArray(final int p0, final CTTLTimeNodeParallel p1);
    
    CTTLTimeNodeParallel insertNewPar(final int p0);
    
    CTTLTimeNodeParallel addNewPar();
    
    void removePar(final int p0);
    
    List<CTTLTimeNodeSequence> getSeqList();
    
    CTTLTimeNodeSequence[] getSeqArray();
    
    CTTLTimeNodeSequence getSeqArray(final int p0);
    
    int sizeOfSeqArray();
    
    void setSeqArray(final CTTLTimeNodeSequence[] p0);
    
    void setSeqArray(final int p0, final CTTLTimeNodeSequence p1);
    
    CTTLTimeNodeSequence insertNewSeq(final int p0);
    
    CTTLTimeNodeSequence addNewSeq();
    
    void removeSeq(final int p0);
    
    List<CTTLTimeNodeExclusive> getExclList();
    
    CTTLTimeNodeExclusive[] getExclArray();
    
    CTTLTimeNodeExclusive getExclArray(final int p0);
    
    int sizeOfExclArray();
    
    void setExclArray(final CTTLTimeNodeExclusive[] p0);
    
    void setExclArray(final int p0, final CTTLTimeNodeExclusive p1);
    
    CTTLTimeNodeExclusive insertNewExcl(final int p0);
    
    CTTLTimeNodeExclusive addNewExcl();
    
    void removeExcl(final int p0);
    
    List<CTTLAnimateBehavior> getAnimList();
    
    CTTLAnimateBehavior[] getAnimArray();
    
    CTTLAnimateBehavior getAnimArray(final int p0);
    
    int sizeOfAnimArray();
    
    void setAnimArray(final CTTLAnimateBehavior[] p0);
    
    void setAnimArray(final int p0, final CTTLAnimateBehavior p1);
    
    CTTLAnimateBehavior insertNewAnim(final int p0);
    
    CTTLAnimateBehavior addNewAnim();
    
    void removeAnim(final int p0);
    
    List<CTTLAnimateColorBehavior> getAnimClrList();
    
    CTTLAnimateColorBehavior[] getAnimClrArray();
    
    CTTLAnimateColorBehavior getAnimClrArray(final int p0);
    
    int sizeOfAnimClrArray();
    
    void setAnimClrArray(final CTTLAnimateColorBehavior[] p0);
    
    void setAnimClrArray(final int p0, final CTTLAnimateColorBehavior p1);
    
    CTTLAnimateColorBehavior insertNewAnimClr(final int p0);
    
    CTTLAnimateColorBehavior addNewAnimClr();
    
    void removeAnimClr(final int p0);
    
    List<CTTLAnimateEffectBehavior> getAnimEffectList();
    
    CTTLAnimateEffectBehavior[] getAnimEffectArray();
    
    CTTLAnimateEffectBehavior getAnimEffectArray(final int p0);
    
    int sizeOfAnimEffectArray();
    
    void setAnimEffectArray(final CTTLAnimateEffectBehavior[] p0);
    
    void setAnimEffectArray(final int p0, final CTTLAnimateEffectBehavior p1);
    
    CTTLAnimateEffectBehavior insertNewAnimEffect(final int p0);
    
    CTTLAnimateEffectBehavior addNewAnimEffect();
    
    void removeAnimEffect(final int p0);
    
    List<CTTLAnimateMotionBehavior> getAnimMotionList();
    
    CTTLAnimateMotionBehavior[] getAnimMotionArray();
    
    CTTLAnimateMotionBehavior getAnimMotionArray(final int p0);
    
    int sizeOfAnimMotionArray();
    
    void setAnimMotionArray(final CTTLAnimateMotionBehavior[] p0);
    
    void setAnimMotionArray(final int p0, final CTTLAnimateMotionBehavior p1);
    
    CTTLAnimateMotionBehavior insertNewAnimMotion(final int p0);
    
    CTTLAnimateMotionBehavior addNewAnimMotion();
    
    void removeAnimMotion(final int p0);
    
    List<CTTLAnimateRotationBehavior> getAnimRotList();
    
    CTTLAnimateRotationBehavior[] getAnimRotArray();
    
    CTTLAnimateRotationBehavior getAnimRotArray(final int p0);
    
    int sizeOfAnimRotArray();
    
    void setAnimRotArray(final CTTLAnimateRotationBehavior[] p0);
    
    void setAnimRotArray(final int p0, final CTTLAnimateRotationBehavior p1);
    
    CTTLAnimateRotationBehavior insertNewAnimRot(final int p0);
    
    CTTLAnimateRotationBehavior addNewAnimRot();
    
    void removeAnimRot(final int p0);
    
    List<CTTLAnimateScaleBehavior> getAnimScaleList();
    
    CTTLAnimateScaleBehavior[] getAnimScaleArray();
    
    CTTLAnimateScaleBehavior getAnimScaleArray(final int p0);
    
    int sizeOfAnimScaleArray();
    
    void setAnimScaleArray(final CTTLAnimateScaleBehavior[] p0);
    
    void setAnimScaleArray(final int p0, final CTTLAnimateScaleBehavior p1);
    
    CTTLAnimateScaleBehavior insertNewAnimScale(final int p0);
    
    CTTLAnimateScaleBehavior addNewAnimScale();
    
    void removeAnimScale(final int p0);
    
    List<CTTLCommandBehavior> getCmdList();
    
    CTTLCommandBehavior[] getCmdArray();
    
    CTTLCommandBehavior getCmdArray(final int p0);
    
    int sizeOfCmdArray();
    
    void setCmdArray(final CTTLCommandBehavior[] p0);
    
    void setCmdArray(final int p0, final CTTLCommandBehavior p1);
    
    CTTLCommandBehavior insertNewCmd(final int p0);
    
    CTTLCommandBehavior addNewCmd();
    
    void removeCmd(final int p0);
    
    List<CTTLSetBehavior> getSetList();
    
    CTTLSetBehavior[] getSetArray();
    
    CTTLSetBehavior getSetArray(final int p0);
    
    int sizeOfSetArray();
    
    void setSetArray(final CTTLSetBehavior[] p0);
    
    void setSetArray(final int p0, final CTTLSetBehavior p1);
    
    CTTLSetBehavior insertNewSet(final int p0);
    
    CTTLSetBehavior addNewSet();
    
    void removeSet(final int p0);
    
    List<CTTLMediaNodeAudio> getAudioList();
    
    CTTLMediaNodeAudio[] getAudioArray();
    
    CTTLMediaNodeAudio getAudioArray(final int p0);
    
    int sizeOfAudioArray();
    
    void setAudioArray(final CTTLMediaNodeAudio[] p0);
    
    void setAudioArray(final int p0, final CTTLMediaNodeAudio p1);
    
    CTTLMediaNodeAudio insertNewAudio(final int p0);
    
    CTTLMediaNodeAudio addNewAudio();
    
    void removeAudio(final int p0);
    
    List<CTTLMediaNodeVideo> getVideoList();
    
    CTTLMediaNodeVideo[] getVideoArray();
    
    CTTLMediaNodeVideo getVideoArray(final int p0);
    
    int sizeOfVideoArray();
    
    void setVideoArray(final CTTLMediaNodeVideo[] p0);
    
    void setVideoArray(final int p0, final CTTLMediaNodeVideo p1);
    
    CTTLMediaNodeVideo insertNewVideo(final int p0);
    
    CTTLMediaNodeVideo addNewVideo();
    
    void removeVideo(final int p0);
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTimeNodeList newInstance() {
            return (CTTimeNodeList)getTypeLoader().newInstance(CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList newInstance(final XmlOptions options) {
            return (CTTimeNodeList)getTypeLoader().newInstance(CTTimeNodeList.type, options);
        }
        
        public static CTTimeNodeList parse(final String xmlAsString) throws XmlException {
            return (CTTimeNodeList)getTypeLoader().parse(xmlAsString, CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTimeNodeList)getTypeLoader().parse(xmlAsString, CTTimeNodeList.type, options);
        }
        
        public static CTTimeNodeList parse(final File file) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(file, CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(file, CTTimeNodeList.type, options);
        }
        
        public static CTTimeNodeList parse(final URL u) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(u, CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(u, CTTimeNodeList.type, options);
        }
        
        public static CTTimeNodeList parse(final InputStream is) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(is, CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(is, CTTimeNodeList.type, options);
        }
        
        public static CTTimeNodeList parse(final Reader r) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(r, CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTimeNodeList)getTypeLoader().parse(r, CTTimeNodeList.type, options);
        }
        
        public static CTTimeNodeList parse(final XMLStreamReader sr) throws XmlException {
            return (CTTimeNodeList)getTypeLoader().parse(sr, CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTimeNodeList)getTypeLoader().parse(sr, CTTimeNodeList.type, options);
        }
        
        public static CTTimeNodeList parse(final Node node) throws XmlException {
            return (CTTimeNodeList)getTypeLoader().parse(node, CTTimeNodeList.type, null);
        }
        
        public static CTTimeNodeList parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTimeNodeList)getTypeLoader().parse(node, CTTimeNodeList.type, options);
        }
        
        private Factory() {
        }
    }
}
