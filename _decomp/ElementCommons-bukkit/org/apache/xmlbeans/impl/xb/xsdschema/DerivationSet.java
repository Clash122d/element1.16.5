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
import java.util.List;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.metadata.system.sXMLSCHEMA.TypeSystemHolder;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlToken;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnySimpleType;

public interface DerivationSet extends XmlAnySimpleType
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("derivationset037atype");
    
    Object getObjectValue();
    
    void setObjectValue(final Object p0);
    
    SchemaType instanceType();
    
    public interface Member extends XmlToken
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anoned75type");
        public static final Enum ALL = Enum.forString("#all");
        public static final int INT_ALL = 1;
        
        StringEnumAbstractBase getEnumValue();
        
        void setEnumValue(final StringEnumAbstractBase p0);
        
        public static final class Enum extends StringEnumAbstractBase
        {
            static final int INT_ALL = 1;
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
                table = new Table(new Enum[] { new Enum("#all", 1) });
            }
        }
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Member newValue(final Object obj) {
                return (Member)Member.type.newValue(obj);
            }
            
            public static Member newInstance() {
                return (Member)getTypeLoader().newInstance(Member.type, null);
            }
            
            public static Member newInstance(final XmlOptions options) {
                return (Member)getTypeLoader().newInstance(Member.type, options);
            }
            
            private Factory() {
            }
        }
    }
    
    public interface Member2 extends XmlAnySimpleType
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("anon9394type");
        
        List getListValue();
        
        List xgetListValue();
        
        void setListValue(final List<?> p0);
        
        public static final class Factory
        {
            private static synchronized TypeSystemHolder getTypeLoader() {
                return TypeSystemHolder.typeSystem;
            }
            
            public static Member2 newValue(final Object obj) {
                return (Member2)Member2.type.newValue(obj);
            }
            
            public static Member2 newInstance() {
                return (Member2)getTypeLoader().newInstance(Member2.type, null);
            }
            
            public static Member2 newInstance(final XmlOptions options) {
                return (Member2)getTypeLoader().newInstance(Member2.type, options);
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
        
        public static DerivationSet newValue(final Object obj) {
            return (DerivationSet)DerivationSet.type.newValue(obj);
        }
        
        public static DerivationSet newInstance() {
            return (DerivationSet)getTypeLoader().newInstance(DerivationSet.type, null);
        }
        
        public static DerivationSet newInstance(final XmlOptions options) {
            return (DerivationSet)getTypeLoader().newInstance(DerivationSet.type, options);
        }
        
        public static DerivationSet parse(final String xmlAsString) throws XmlException {
            return (DerivationSet)getTypeLoader().parse(xmlAsString, DerivationSet.type, null);
        }
        
        public static DerivationSet parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (DerivationSet)getTypeLoader().parse(xmlAsString, DerivationSet.type, options);
        }
        
        public static DerivationSet parse(final File file) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(file, DerivationSet.type, null);
        }
        
        public static DerivationSet parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(file, DerivationSet.type, options);
        }
        
        public static DerivationSet parse(final URL u) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(u, DerivationSet.type, null);
        }
        
        public static DerivationSet parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(u, DerivationSet.type, options);
        }
        
        public static DerivationSet parse(final InputStream is) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(is, DerivationSet.type, null);
        }
        
        public static DerivationSet parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(is, DerivationSet.type, options);
        }
        
        public static DerivationSet parse(final Reader r) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(r, DerivationSet.type, null);
        }
        
        public static DerivationSet parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (DerivationSet)getTypeLoader().parse(r, DerivationSet.type, options);
        }
        
        public static DerivationSet parse(final XMLStreamReader sr) throws XmlException {
            return (DerivationSet)getTypeLoader().parse(sr, DerivationSet.type, null);
        }
        
        public static DerivationSet parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (DerivationSet)getTypeLoader().parse(sr, DerivationSet.type, options);
        }
        
        public static DerivationSet parse(final Node node) throws XmlException {
            return (DerivationSet)getTypeLoader().parse(node, DerivationSet.type, null);
        }
        
        public static DerivationSet parse(final Node node, final XmlOptions options) throws XmlException {
            return (DerivationSet)getTypeLoader().parse(node, DerivationSet.type, options);
        }
        
        private Factory() {
        }
    }
}
