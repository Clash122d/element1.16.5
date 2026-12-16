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
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STXstring;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface CTExternalDefinedName extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctexternaldefinedname9408type");
    
    String getName();
    
    STXstring xgetName();
    
    void setName(final String p0);
    
    void xsetName(final STXstring p0);
    
    String getRefersTo();
    
    STXstring xgetRefersTo();
    
    boolean isSetRefersTo();
    
    void setRefersTo(final String p0);
    
    void xsetRefersTo(final STXstring p0);
    
    void unsetRefersTo();
    
    long getSheetId();
    
    XmlUnsignedInt xgetSheetId();
    
    boolean isSetSheetId();
    
    void setSheetId(final long p0);
    
    void xsetSheetId(final XmlUnsignedInt p0);
    
    void unsetSheetId();
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTExternalDefinedName newInstance() {
            return (CTExternalDefinedName)getTypeLoader().newInstance(CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName newInstance(final XmlOptions options) {
            return (CTExternalDefinedName)getTypeLoader().newInstance(CTExternalDefinedName.type, options);
        }
        
        public static CTExternalDefinedName parse(final String xmlAsString) throws XmlException {
            return (CTExternalDefinedName)getTypeLoader().parse(xmlAsString, CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTExternalDefinedName)getTypeLoader().parse(xmlAsString, CTExternalDefinedName.type, options);
        }
        
        public static CTExternalDefinedName parse(final File file) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(file, CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(file, CTExternalDefinedName.type, options);
        }
        
        public static CTExternalDefinedName parse(final URL u) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(u, CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(u, CTExternalDefinedName.type, options);
        }
        
        public static CTExternalDefinedName parse(final InputStream is) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(is, CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(is, CTExternalDefinedName.type, options);
        }
        
        public static CTExternalDefinedName parse(final Reader r) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(r, CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTExternalDefinedName)getTypeLoader().parse(r, CTExternalDefinedName.type, options);
        }
        
        public static CTExternalDefinedName parse(final XMLStreamReader sr) throws XmlException {
            return (CTExternalDefinedName)getTypeLoader().parse(sr, CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTExternalDefinedName)getTypeLoader().parse(sr, CTExternalDefinedName.type, options);
        }
        
        public static CTExternalDefinedName parse(final Node node) throws XmlException {
            return (CTExternalDefinedName)getTypeLoader().parse(node, CTExternalDefinedName.type, null);
        }
        
        public static CTExternalDefinedName parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTExternalDefinedName)getTypeLoader().parse(node, CTExternalDefinedName.type, options);
        }
        
        private Factory() {
        }
    }
}
