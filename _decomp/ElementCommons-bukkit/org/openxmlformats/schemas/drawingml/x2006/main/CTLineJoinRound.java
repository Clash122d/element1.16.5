// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main;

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

public interface CTLineJoinRound extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("ctlinejoinround7be1type");
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static CTLineJoinRound newInstance() {
            return (CTLineJoinRound)getTypeLoader().newInstance(CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound newInstance(final XmlOptions options) {
            return (CTLineJoinRound)getTypeLoader().newInstance(CTLineJoinRound.type, options);
        }
        
        public static CTLineJoinRound parse(final String xmlAsString) throws XmlException {
            return (CTLineJoinRound)getTypeLoader().parse(xmlAsString, CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (CTLineJoinRound)getTypeLoader().parse(xmlAsString, CTLineJoinRound.type, options);
        }
        
        public static CTLineJoinRound parse(final File file) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(file, CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(file, CTLineJoinRound.type, options);
        }
        
        public static CTLineJoinRound parse(final URL u) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(u, CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(u, CTLineJoinRound.type, options);
        }
        
        public static CTLineJoinRound parse(final InputStream is) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(is, CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(is, CTLineJoinRound.type, options);
        }
        
        public static CTLineJoinRound parse(final Reader r) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(r, CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (CTLineJoinRound)getTypeLoader().parse(r, CTLineJoinRound.type, options);
        }
        
        public static CTLineJoinRound parse(final XMLStreamReader sr) throws XmlException {
            return (CTLineJoinRound)getTypeLoader().parse(sr, CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (CTLineJoinRound)getTypeLoader().parse(sr, CTLineJoinRound.type, options);
        }
        
        public static CTLineJoinRound parse(final Node node) throws XmlException {
            return (CTLineJoinRound)getTypeLoader().parse(node, CTLineJoinRound.type, null);
        }
        
        public static CTLineJoinRound parse(final Node node, final XmlOptions options) throws XmlException {
            return (CTLineJoinRound)getTypeLoader().parse(node, CTLineJoinRound.type, options);
        }
        
        private Factory() {
        }
    }
}
