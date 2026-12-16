// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xb.xmlconfig;

import org.w3c.dom.Node;
import javax.xml.stream.XMLStreamReader;
import java.io.Reader;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.File;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLCONFIG.TypeSystemHolder;
import org.apache.xmlbeans.XmlString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface Extensionconfig extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("extensionconfig2ac2type");
    
    List<Interface> getInterfaceList();
    
    Interface[] getInterfaceArray();
    
    Interface getInterfaceArray(final int p0);
    
    int sizeOfInterfaceArray();
    
    void setInterfaceArray(final Interface[] p0);
    
    void setInterfaceArray(final int p0, final Interface p1);
    
    Interface insertNewInterface(final int p0);
    
    Interface addNewInterface();
    
    void removeInterface(final int p0);
    
    PrePostSet getPrePostSet();
    
    boolean isSetPrePostSet();
    
    void setPrePostSet(final PrePostSet p0);
    
    PrePostSet addNewPrePostSet();
    
    void unsetPrePostSet();
    
    Object getFor();
    
    JavaNameList xgetFor();
    
    boolean isSetFor();
    
    void setFor(final Object p0);
    
    void xsetFor(final JavaNameList p0);
    
    void unsetFor();
    
    public interface Interface extends XmlObject
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("interface02a7elemtype");
        
        String getStaticHandler();
        
        XmlString xgetStaticHandler();
        
        void setStaticHandler(final String p0);
        
        void xsetStaticHandler(final XmlString p0);
        
        String getName();
        
        XmlString xgetName();
        
        boolean isSetName();
        
        void setName(final String p0);
        
        void xsetName(final XmlString p0);
        
        void unsetName();
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Interface newInstance() {
                return (Interface)getTypeLoader().newInstance(Interface.type, null);
            }
            
            public static Interface newInstance(final XmlOptions options) {
                return (Interface)getTypeLoader().newInstance(Interface.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public interface PrePostSet extends XmlObject
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("prepostset5c9delemtype");
        
        String getStaticHandler();
        
        XmlString xgetStaticHandler();
        
        void setStaticHandler(final String p0);
        
        void xsetStaticHandler(final XmlString p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static PrePostSet newInstance() {
                return (PrePostSet)getTypeLoader().newInstance(PrePostSet.type, null);
            }
            
            public static PrePostSet newInstance(final XmlOptions options) {
                return (PrePostSet)getTypeLoader().newInstance(PrePostSet.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static Extensionconfig newInstance() {
            return (Extensionconfig)getTypeLoader().newInstance(Extensionconfig.type, null);
        }
        
        public static Extensionconfig newInstance(final XmlOptions options) {
            return (Extensionconfig)getTypeLoader().newInstance(Extensionconfig.type, options);
        }
        
        public static Extensionconfig parse(final String xmlAsString) throws XmlException {
            return (Extensionconfig)getTypeLoader().parse(xmlAsString, Extensionconfig.type, null);
        }
        
        public static Extensionconfig parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (Extensionconfig)getTypeLoader().parse(xmlAsString, Extensionconfig.type, options);
        }
        
        public static Extensionconfig parse(final File file) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(file, Extensionconfig.type, null);
        }
        
        public static Extensionconfig parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(file, Extensionconfig.type, options);
        }
        
        public static Extensionconfig parse(final URL u) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(u, Extensionconfig.type, null);
        }
        
        public static Extensionconfig parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(u, Extensionconfig.type, options);
        }
        
        public static Extensionconfig parse(final InputStream is) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(is, Extensionconfig.type, null);
        }
        
        public static Extensionconfig parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(is, Extensionconfig.type, options);
        }
        
        public static Extensionconfig parse(final Reader r) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(r, Extensionconfig.type, null);
        }
        
        public static Extensionconfig parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (Extensionconfig)getTypeLoader().parse(r, Extensionconfig.type, options);
        }
        
        public static Extensionconfig parse(final XMLStreamReader sr) throws XmlException {
            return (Extensionconfig)getTypeLoader().parse(sr, Extensionconfig.type, null);
        }
        
        public static Extensionconfig parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (Extensionconfig)getTypeLoader().parse(sr, Extensionconfig.type, options);
        }
        
        public static Extensionconfig parse(final Node node) throws XmlException {
            return (Extensionconfig)getTypeLoader().parse(node, Extensionconfig.type, null);
        }
        
        public static Extensionconfig parse(final Node node, final XmlOptions options) throws XmlException {
            return (Extensionconfig)getTypeLoader().parse(node, Extensionconfig.type, options);
        }
        
        private Factory() {
        }
    }
}
