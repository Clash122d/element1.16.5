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
import java.util.List;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTRst extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctrsta472type");
    
    String getT();
    
    STXstring xgetT();
    
    boolean isSetT();
    
    void setT(final String p0);
    
    void xsetT(final STXstring p0);
    
    void unsetT();
    
    List<CTRElt> getRList();
    
    CTRElt[] getRArray();
    
    CTRElt getRArray(final int p0);
    
    int sizeOfRArray();
    
    void setRArray(final CTRElt[] p0);
    
    void setRArray(final int p0, final CTRElt p1);
    
    CTRElt insertNewR(final int p0);
    
    CTRElt addNewR();
    
    void removeR(final int p0);
    
    List<CTPhoneticRun> getRPhList();
    
    CTPhoneticRun[] getRPhArray();
    
    CTPhoneticRun getRPhArray(final int p0);
    
    int sizeOfRPhArray();
    
    void setRPhArray(final CTPhoneticRun[] p0);
    
    void setRPhArray(final int p0, final CTPhoneticRun p1);
    
    CTPhoneticRun insertNewRPh(final int p0);
    
    CTPhoneticRun addNewRPh();
    
    void removeRPh(final int p0);
    
    CTPhoneticPr getPhoneticPr();
    
    boolean isSetPhoneticPr();
    
    void setPhoneticPr(final CTPhoneticPr p0);
    
    CTPhoneticPr addNewPhoneticPr();
    
    void unsetPhoneticPr();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTRst newInstance() {
            return (CTRst)getTypeLoader().newInstance(CTRst.type, null);
        }
        
        public static CTRst newInstance(final XmlOptions options) {
            return (CTRst)getTypeLoader().newInstance(CTRst.type, options);
        }
        
        public static CTRst parse(final String xmlAsString) throws XmlException {
            return (CTRst)getTypeLoader().parse(xmlAsString, CTRst.type, null);
        }
        
        public static CTRst parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTRst)getTypeLoader().parse(xmlAsString, CTRst.type, options);
        }
        
        public static CTRst parse(final File file) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(file, CTRst.type, null);
        }
        
        public static CTRst parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(file, CTRst.type, options);
        }
        
        public static CTRst parse(final URL u) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(u, CTRst.type, null);
        }
        
        public static CTRst parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(u, CTRst.type, options);
        }
        
        public static CTRst parse(final InputStream is) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(is, CTRst.type, null);
        }
        
        public static CTRst parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(is, CTRst.type, options);
        }
        
        public static CTRst parse(final Reader r) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(r, CTRst.type, null);
        }
        
        public static CTRst parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTRst)getTypeLoader().parse(r, CTRst.type, options);
        }
        
        public static CTRst parse(final XMLStreamReader sr) throws XmlException {
            return (CTRst)getTypeLoader().parse(sr, CTRst.type, null);
        }
        
        public static CTRst parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTRst)getTypeLoader().parse(sr, CTRst.type, options);
        }
        
        public static CTRst parse(final Node node) throws XmlException {
            return (CTRst)getTypeLoader().parse(node, CTRst.type, null);
        }
        
        public static CTRst parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTRst)getTypeLoader().parse(node, CTRst.type, options);
        }
        
        private Factory() {
        }
    }
}
