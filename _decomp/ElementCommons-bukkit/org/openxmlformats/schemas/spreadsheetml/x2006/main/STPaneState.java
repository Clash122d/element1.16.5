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
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlString;

public interface STPaneState extends XmlString
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("stpanestateae58type");
    public static final Enum SPLIT = Enum.forString("split");
    public static final Enum FROZEN = Enum.forString("frozen");
    public static final Enum FROZEN_SPLIT = Enum.forString("frozenSplit");
    public static final int INT_SPLIT = 1;
    public static final int INT_FROZEN = 2;
    public static final int INT_FROZEN_SPLIT = 3;
    
    StringEnumAbstractBase getEnumValue();
    
    void setEnumValue(final StringEnumAbstractBase p0);
    
    public static final class Enum extends StringEnumAbstractBase
    {
        static final int INT_SPLIT = 1;
        static final int INT_FROZEN = 2;
        static final int INT_FROZEN_SPLIT = 3;
        public static final Table table;
        private static final long serialVersionUID = 1L;
        
        public static Enum forString(final String s) {
            return (Enum)Enum.table.forString(s);
        }
        
        public static Enum forInt(final int i) {
            return (Enum)Enum.table.forInt(i);
        }
        
        private Enum(final String s, final int i) {
            super(s, i);
        }
        
        private Object readResolve() {
            return forInt(this.intValue());
        }
        
        static {
            table = new Table(new Enum[] { new Enum("split", 1), new Enum("frozen", 2), new Enum("frozenSplit", 3) });
        }
    }
    
    public static final class Factory
    {
        private static synchronized TypeSystemHolder getTypeLoader() {
            return TypeSystemHolder.typeSystem;
        }
        
        public static STPaneState newValue(final Object obj) {
            return (STPaneState)STPaneState.type.newValue(obj);
        }
        
        public static STPaneState newInstance() {
            return (STPaneState)getTypeLoader().newInstance(STPaneState.type, null);
        }
        
        public static STPaneState newInstance(final XmlOptions options) {
            return (STPaneState)getTypeLoader().newInstance(STPaneState.type, options);
        }
        
        public static STPaneState parse(final String xmlAsString) throws XmlException {
            return (STPaneState)getTypeLoader().parse(xmlAsString, STPaneState.type, null);
        }
        
        public static STPaneState parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (STPaneState)getTypeLoader().parse(xmlAsString, STPaneState.type, options);
        }
        
        public static STPaneState parse(final File file) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(file, STPaneState.type, null);
        }
        
        public static STPaneState parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(file, STPaneState.type, options);
        }
        
        public static STPaneState parse(final URL u) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(u, STPaneState.type, null);
        }
        
        public static STPaneState parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(u, STPaneState.type, options);
        }
        
        public static STPaneState parse(final InputStream is) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(is, STPaneState.type, null);
        }
        
        public static STPaneState parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(is, STPaneState.type, options);
        }
        
        public static STPaneState parse(final Reader r) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(r, STPaneState.type, null);
        }
        
        public static STPaneState parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (STPaneState)getTypeLoader().parse(r, STPaneState.type, options);
        }
        
        public static STPaneState parse(final XMLStreamReader sr) throws XmlException {
            return (STPaneState)getTypeLoader().parse(sr, STPaneState.type, null);
        }
        
        public static STPaneState parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (STPaneState)getTypeLoader().parse(sr, STPaneState.type, options);
        }
        
        public static STPaneState parse(final Node node) throws XmlException {
            return (STPaneState)getTypeLoader().parse(node, STPaneState.type, null);
        }
        
        public static STPaneState parse(final Node node, final XmlOptions options) throws XmlException {
            return (STPaneState)getTypeLoader().parse(node, STPaneState.type, options);
        }
        
        private Factory() {
        }
    }
}
