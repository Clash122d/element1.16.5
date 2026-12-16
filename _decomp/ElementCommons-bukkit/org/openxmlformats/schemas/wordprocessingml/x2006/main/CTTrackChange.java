// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main;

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
import java.util.Calendar;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STString;
import org.apache.xmlbeans.SchemaType;

public interface CTTrackChange extends CTMarkup
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("cttrackchangec317type");
    
    String getAuthor();
    
    STString xgetAuthor();
    
    void setAuthor(final String p0);
    
    void xsetAuthor(final STString p0);
    
    Calendar getDate();
    
    STDateTime xgetDate();
    
    boolean isSetDate();
    
    void setDate(final Calendar p0);
    
    void xsetDate(final STDateTime p0);
    
    void unsetDate();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTTrackChange newInstance() {
            return (CTTrackChange)getTypeLoader().newInstance(CTTrackChange.type, null);
        }
        
        public static CTTrackChange newInstance(final XmlOptions options) {
            return (CTTrackChange)getTypeLoader().newInstance(CTTrackChange.type, options);
        }
        
        public static CTTrackChange parse(final String xmlAsString) throws XmlException {
            return (CTTrackChange)getTypeLoader().parse(xmlAsString, CTTrackChange.type, null);
        }
        
        public static CTTrackChange parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTTrackChange)getTypeLoader().parse(xmlAsString, CTTrackChange.type, options);
        }
        
        public static CTTrackChange parse(final File file) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(file, CTTrackChange.type, null);
        }
        
        public static CTTrackChange parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(file, CTTrackChange.type, options);
        }
        
        public static CTTrackChange parse(final URL u) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(u, CTTrackChange.type, null);
        }
        
        public static CTTrackChange parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(u, CTTrackChange.type, options);
        }
        
        public static CTTrackChange parse(final InputStream is) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(is, CTTrackChange.type, null);
        }
        
        public static CTTrackChange parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(is, CTTrackChange.type, options);
        }
        
        public static CTTrackChange parse(final Reader r) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(r, CTTrackChange.type, null);
        }
        
        public static CTTrackChange parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTTrackChange)getTypeLoader().parse(r, CTTrackChange.type, options);
        }
        
        public static CTTrackChange parse(final XMLStreamReader sr) throws XmlException {
            return (CTTrackChange)getTypeLoader().parse(sr, CTTrackChange.type, null);
        }
        
        public static CTTrackChange parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTTrackChange)getTypeLoader().parse(sr, CTTrackChange.type, options);
        }
        
        public static CTTrackChange parse(final Node node) throws XmlException {
            return (CTTrackChange)getTypeLoader().parse(node, CTTrackChange.type, null);
        }
        
        public static CTTrackChange parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTTrackChange)getTypeLoader().parse(node, CTTrackChange.type, options);
        }
        
        private Factory() {
        }
    }
}
