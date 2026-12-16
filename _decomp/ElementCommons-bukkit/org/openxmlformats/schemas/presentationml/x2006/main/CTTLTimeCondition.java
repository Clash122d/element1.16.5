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
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTTLTimeCondition extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttltimecondition1eb9type");
    
    CTTLTimeTargetElement getTgtEl();
    
    boolean isSetTgtEl();
    
    void setTgtEl(final CTTLTimeTargetElement p0);
    
    CTTLTimeTargetElement addNewTgtEl();
    
    void unsetTgtEl();
    
    CTTLTriggerTimeNodeID getTn();
    
    boolean isSetTn();
    
    void setTn(final CTTLTriggerTimeNodeID p0);
    
    CTTLTriggerTimeNodeID addNewTn();
    
    void unsetTn();
    
    CTTLTriggerRuntimeNode getRtn();
    
    boolean isSetRtn();
    
    void setRtn(final CTTLTriggerRuntimeNode p0);
    
    CTTLTriggerRuntimeNode addNewRtn();
    
    void unsetRtn();
    
    STTLTriggerEvent.Enum getEvt();
    
    STTLTriggerEvent xgetEvt();
    
    boolean isSetEvt();
    
    void setEvt(final STTLTriggerEvent.Enum p0);
    
    void xsetEvt(final STTLTriggerEvent p0);
    
    void unsetEvt();
    
    Object getDelay();
    
    STTLTime xgetDelay();
    
    boolean isSetDelay();
    
    void setDelay(final Object p0);
    
    void xsetDelay(final STTLTime p0);
    
    void unsetDelay();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTLTimeCondition newInstance() {
            return (CTTLTimeCondition)getTypeLoader().newInstance(CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition newInstance(final XmlOptions options) {
            return (CTTLTimeCondition)getTypeLoader().newInstance(CTTLTimeCondition.type, options);
        }
        
        public static CTTLTimeCondition parse(final String xmlAsString) throws XmlException {
            return (CTTLTimeCondition)getTypeLoader().parse(xmlAsString, CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTLTimeCondition)getTypeLoader().parse(xmlAsString, CTTLTimeCondition.type, options);
        }
        
        public static CTTLTimeCondition parse(final File file) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(file, CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(file, CTTLTimeCondition.type, options);
        }
        
        public static CTTLTimeCondition parse(final URL u) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(u, CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(u, CTTLTimeCondition.type, options);
        }
        
        public static CTTLTimeCondition parse(final InputStream is) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(is, CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(is, CTTLTimeCondition.type, options);
        }
        
        public static CTTLTimeCondition parse(final Reader r) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(r, CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTLTimeCondition)getTypeLoader().parse(r, CTTLTimeCondition.type, options);
        }
        
        public static CTTLTimeCondition parse(final XMLStreamReader sr) throws XmlException {
            return (CTTLTimeCondition)getTypeLoader().parse(sr, CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTLTimeCondition)getTypeLoader().parse(sr, CTTLTimeCondition.type, options);
        }
        
        public static CTTLTimeCondition parse(final Node node) throws XmlException {
            return (CTTLTimeCondition)getTypeLoader().parse(node, CTTLTimeCondition.type, null);
        }
        
        public static CTTLTimeCondition parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTLTimeCondition)getTypeLoader().parse(node, CTTLTimeCondition.type, options);
        }
        
        private Factory() {
        }
    }
}
