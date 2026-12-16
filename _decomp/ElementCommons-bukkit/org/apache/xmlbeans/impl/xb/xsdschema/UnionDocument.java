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
import org.apache.xmlbeans.XmlAnySimpleType;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface UnionDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("union5866doctype");
    
    Union getUnion();
    
    void setUnion(final Union p0);
    
    Union addNewUnion();
    
    public interface Union extends Annotated
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("union498belemtype");
        
        List<LocalSimpleType> getSimpleTypeList();
        
        LocalSimpleType[] getSimpleTypeArray();
        
        LocalSimpleType getSimpleTypeArray(final int p0);
        
        int sizeOfSimpleTypeArray();
        
        void setSimpleTypeArray(final LocalSimpleType[] p0);
        
        void setSimpleTypeArray(final int p0, final LocalSimpleType p1);
        
        LocalSimpleType insertNewSimpleType(final int p0);
        
        LocalSimpleType addNewSimpleType();
        
        void removeSimpleType(final int p0);
        
        List getMemberTypes();
        
        MemberTypes xgetMemberTypes();
        
        boolean isSetMemberTypes();
        
        void setMemberTypes(final List p0);
        
        void xsetMemberTypes(final MemberTypes p0);
        
        void unsetMemberTypes();
        
        public interface MemberTypes extends XmlAnySimpleType
        {
            public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("membertypes2404attrtype");
            
            List getListValue();
            
            List xgetListValue();
            
            void setListValue(final List<?> p0);
            
            public static final class Factory
            {
                private static synchronized TypeSystemHolder getTypeLoader() {
                    return TypeSystemHolder.typeSystem;
                }
                
                public static MemberTypes newValue(final Object obj) {
                    return (MemberTypes)MemberTypes.type.newValue(obj);
                }
                
                public static MemberTypes newInstance() {
                    return (MemberTypes)getTypeLoader().newInstance(MemberTypes.type, null);
                }
                
                public static MemberTypes newInstance(final XmlOptions options) {
                    return (MemberTypes)getTypeLoader().newInstance(MemberTypes.type, options);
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
            
            public static Union newInstance() {
                return (Union)getTypeLoader().newInstance(Union.type, null);
            }
            
            public static Union newInstance(final XmlOptions options) {
                return (Union)getTypeLoader().newInstance(Union.type, options);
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
        
        public static UnionDocument newInstance() {
            return (UnionDocument)getTypeLoader().newInstance(UnionDocument.type, null);
        }
        
        public static UnionDocument newInstance(final XmlOptions options) {
            return (UnionDocument)getTypeLoader().newInstance(UnionDocument.type, options);
        }
        
        public static UnionDocument parse(final String xmlAsString) throws XmlException {
            return (UnionDocument)getTypeLoader().parse(xmlAsString, UnionDocument.type, null);
        }
        
        public static UnionDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (UnionDocument)getTypeLoader().parse(xmlAsString, UnionDocument.type, options);
        }
        
        public static UnionDocument parse(final File file) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(file, UnionDocument.type, null);
        }
        
        public static UnionDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(file, UnionDocument.type, options);
        }
        
        public static UnionDocument parse(final URL u) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(u, UnionDocument.type, null);
        }
        
        public static UnionDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(u, UnionDocument.type, options);
        }
        
        public static UnionDocument parse(final InputStream is) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(is, UnionDocument.type, null);
        }
        
        public static UnionDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(is, UnionDocument.type, options);
        }
        
        public static UnionDocument parse(final Reader r) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(r, UnionDocument.type, null);
        }
        
        public static UnionDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (UnionDocument)getTypeLoader().parse(r, UnionDocument.type, options);
        }
        
        public static UnionDocument parse(final XMLStreamReader sr) throws XmlException {
            return (UnionDocument)getTypeLoader().parse(sr, UnionDocument.type, null);
        }
        
        public static UnionDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (UnionDocument)getTypeLoader().parse(sr, UnionDocument.type, options);
        }
        
        public static UnionDocument parse(final Node node) throws XmlException {
            return (UnionDocument)getTypeLoader().parse(node, UnionDocument.type, null);
        }
        
        public static UnionDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (UnionDocument)getTypeLoader().parse(node, UnionDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
