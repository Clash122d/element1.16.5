// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.spreadsheetml.x2006.main;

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
import org.apache.xmlbeans.XmlDouble;
import org.apache.xmlbeans.XmlBoolean;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTCalcPr extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctcalcprd480type");
    
    long getCalcId();
    
    XmlUnsignedInt xgetCalcId();
    
    boolean isSetCalcId();
    
    void setCalcId(final long p0);
    
    void xsetCalcId(final XmlUnsignedInt p0);
    
    void unsetCalcId();
    
    STCalcMode.Enum getCalcMode();
    
    STCalcMode xgetCalcMode();
    
    boolean isSetCalcMode();
    
    void setCalcMode(final STCalcMode.Enum p0);
    
    void xsetCalcMode(final STCalcMode p0);
    
    void unsetCalcMode();
    
    boolean getFullCalcOnLoad();
    
    XmlBoolean xgetFullCalcOnLoad();
    
    boolean isSetFullCalcOnLoad();
    
    void setFullCalcOnLoad(final boolean p0);
    
    void xsetFullCalcOnLoad(final XmlBoolean p0);
    
    void unsetFullCalcOnLoad();
    
    STRefMode.Enum getRefMode();
    
    STRefMode xgetRefMode();
    
    boolean isSetRefMode();
    
    void setRefMode(final STRefMode.Enum p0);
    
    void xsetRefMode(final STRefMode p0);
    
    void unsetRefMode();
    
    boolean getIterate();
    
    XmlBoolean xgetIterate();
    
    boolean isSetIterate();
    
    void setIterate(final boolean p0);
    
    void xsetIterate(final XmlBoolean p0);
    
    void unsetIterate();
    
    long getIterateCount();
    
    XmlUnsignedInt xgetIterateCount();
    
    boolean isSetIterateCount();
    
    void setIterateCount(final long p0);
    
    void xsetIterateCount(final XmlUnsignedInt p0);
    
    void unsetIterateCount();
    
    double getIterateDelta();
    
    XmlDouble xgetIterateDelta();
    
    boolean isSetIterateDelta();
    
    void setIterateDelta(final double p0);
    
    void xsetIterateDelta(final XmlDouble p0);
    
    void unsetIterateDelta();
    
    boolean getFullPrecision();
    
    XmlBoolean xgetFullPrecision();
    
    boolean isSetFullPrecision();
    
    void setFullPrecision(final boolean p0);
    
    void xsetFullPrecision(final XmlBoolean p0);
    
    void unsetFullPrecision();
    
    boolean getCalcCompleted();
    
    XmlBoolean xgetCalcCompleted();
    
    boolean isSetCalcCompleted();
    
    void setCalcCompleted(final boolean p0);
    
    void xsetCalcCompleted(final XmlBoolean p0);
    
    void unsetCalcCompleted();
    
    boolean getCalcOnSave();
    
    XmlBoolean xgetCalcOnSave();
    
    boolean isSetCalcOnSave();
    
    void setCalcOnSave(final boolean p0);
    
    void xsetCalcOnSave(final XmlBoolean p0);
    
    void unsetCalcOnSave();
    
    boolean getConcurrentCalc();
    
    XmlBoolean xgetConcurrentCalc();
    
    boolean isSetConcurrentCalc();
    
    void setConcurrentCalc(final boolean p0);
    
    void xsetConcurrentCalc(final XmlBoolean p0);
    
    void unsetConcurrentCalc();
    
    long getConcurrentManualCount();
    
    XmlUnsignedInt xgetConcurrentManualCount();
    
    boolean isSetConcurrentManualCount();
    
    void setConcurrentManualCount(final long p0);
    
    void xsetConcurrentManualCount(final XmlUnsignedInt p0);
    
    void unsetConcurrentManualCount();
    
    boolean getForceFullCalc();
    
    XmlBoolean xgetForceFullCalc();
    
    boolean isSetForceFullCalc();
    
    void setForceFullCalc(final boolean p0);
    
    void xsetForceFullCalc(final XmlBoolean p0);
    
    void unsetForceFullCalc();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTCalcPr newInstance() {
            return (CTCalcPr)getTypeLoader().newInstance(CTCalcPr.type, null);
        }
        
        public static CTCalcPr newInstance(final XmlOptions options) {
            return (CTCalcPr)getTypeLoader().newInstance(CTCalcPr.type, options);
        }
        
        public static CTCalcPr parse(final String xmlAsString) throws XmlException {
            return (CTCalcPr)getTypeLoader().parse(xmlAsString, CTCalcPr.type, null);
        }
        
        public static CTCalcPr parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTCalcPr)getTypeLoader().parse(xmlAsString, CTCalcPr.type, options);
        }
        
        public static CTCalcPr parse(final File file) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(file, CTCalcPr.type, null);
        }
        
        public static CTCalcPr parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(file, CTCalcPr.type, options);
        }
        
        public static CTCalcPr parse(final URL u) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(u, CTCalcPr.type, null);
        }
        
        public static CTCalcPr parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(u, CTCalcPr.type, options);
        }
        
        public static CTCalcPr parse(final InputStream is) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(is, CTCalcPr.type, null);
        }
        
        public static CTCalcPr parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(is, CTCalcPr.type, options);
        }
        
        public static CTCalcPr parse(final Reader r) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(r, CTCalcPr.type, null);
        }
        
        public static CTCalcPr parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTCalcPr)getTypeLoader().parse(r, CTCalcPr.type, options);
        }
        
        public static CTCalcPr parse(final XMLStreamReader sr) throws XmlException {
            return (CTCalcPr)getTypeLoader().parse(sr, CTCalcPr.type, null);
        }
        
        public static CTCalcPr parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTCalcPr)getTypeLoader().parse(sr, CTCalcPr.type, options);
        }
        
        public static CTCalcPr parse(final Node node) throws XmlException {
            return (CTCalcPr)getTypeLoader().parse(node, CTCalcPr.type, null);
        }
        
        public static CTCalcPr parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTCalcPr)getTypeLoader().parse(node, CTCalcPr.type, options);
        }
        
        private Factory() {
        }
    }
}
