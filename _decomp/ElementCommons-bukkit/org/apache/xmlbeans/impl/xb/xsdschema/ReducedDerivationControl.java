// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xsdschema;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.SchemaType;

public interface ReducedDerivationControl extends DerivationControl
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("reducedderivationcontrole1cbtype");
    public static final Enum EXTENSION = DerivationControl.EXTENSION;
    public static final Enum RESTRICTION = DerivationControl.RESTRICTION;
    public static final int INT_EXTENSION = 2;
    public static final int INT_RESTRICTION = 3;
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static ReducedDerivationControl newValue(final Object obj) {
            return (ReducedDerivationControl)ReducedDerivationControl.type.newValue(obj);
        }
        
        public static ReducedDerivationControl newInstance() {
            return (ReducedDerivationControl)getTypeLoader().newInstance(ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl newInstance(final XmlOptions options) {
            return (ReducedDerivationControl)getTypeLoader().newInstance(ReducedDerivationControl.type, options);
        }
        
        public static ReducedDerivationControl parse(final String xmlAsString) throws XmlException {
            return (ReducedDerivationControl)getTypeLoader().parse(xmlAsString, ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (ReducedDerivationControl)getTypeLoader().parse(xmlAsString, ReducedDerivationControl.type, options);
        }
        
        public static ReducedDerivationControl parse(final File file) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(file, ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(file, ReducedDerivationControl.type, options);
        }
        
        public static ReducedDerivationControl parse(final URL u) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(u, ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(u, ReducedDerivationControl.type, options);
        }
        
        public static ReducedDerivationControl parse(final InputStream is) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(is, ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(is, ReducedDerivationControl.type, options);
        }
        
        public static ReducedDerivationControl parse(final Reader r) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(r, ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (ReducedDerivationControl)getTypeLoader().parse(r, ReducedDerivationControl.type, options);
        }
        
        public static ReducedDerivationControl parse(final XMLStreamReader sr) throws XmlException {
            return (ReducedDerivationControl)getTypeLoader().parse(sr, ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (ReducedDerivationControl)getTypeLoader().parse(sr, ReducedDerivationControl.type, options);
        }
        
        public static ReducedDerivationControl parse(final Node node) throws XmlException {
            return (ReducedDerivationControl)getTypeLoader().parse(node, ReducedDerivationControl.type, null);
        }
        
        public static ReducedDerivationControl parse(final Node node, final XmlOptions options) throws XmlException {
            return (ReducedDerivationControl)getTypeLoader().parse(node, ReducedDerivationControl.type, options);
        }
        
        private Factory() {
        }
    }
}
