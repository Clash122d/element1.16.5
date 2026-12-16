// 
// Decompiled by Procyon v0.6.0
// 

package com.microsoft.schemas.compatibility;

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
import org.apache.xmlbeans.XmlString;
import java.util.List;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlObject;

public interface AlternateContentDocument extends XmlObject
{
    public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("alternatecontentdd64doctype");
    
    AlternateContent getAlternateContent();
    
    void setAlternateContent(final AlternateContent p0);
    
    AlternateContent addNewAlternateContent();
    
    public interface AlternateContent extends XmlObject
    {
        public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("alternatecontenta8a9elemtype");
        
        List<Choice> getChoiceList();
        
        Choice[] getChoiceArray();
        
        Choice getChoiceArray(final int p0);
        
        int sizeOfChoiceArray();
        
        void setChoiceArray(final Choice[] p0);
        
        void setChoiceArray(final int p0, final Choice p1);
        
        Choice insertNewChoice(final int p0);
        
        Choice addNewChoice();
        
        void removeChoice(final int p0);
        
        Fallback getFallback();
        
        boolean isSetFallback();
        
        void setFallback(final Fallback p0);
        
        Fallback addNewFallback();
        
        void unsetFallback();
        
        String getIgnorable();
        
        XmlString xgetIgnorable();
        
        boolean isSetIgnorable();
        
        void setIgnorable(final String p0);
        
        void xsetIgnorable(final XmlString p0);
        
        void unsetIgnorable();
        
        String getMustUnderstand();
        
        XmlString xgetMustUnderstand();
        
        boolean isSetMustUnderstand();
        
        void setMustUnderstand(final String p0);
        
        void xsetMustUnderstand(final XmlString p0);
        
        void unsetMustUnderstand();
        
        String getProcessContent();
        
        XmlString xgetProcessContent();
        
        boolean isSetProcessContent();
        
        void setProcessContent(final String p0);
        
        void xsetProcessContent(final XmlString p0);
        
        void unsetProcessContent();
        
        public interface Choice extends XmlObject
        {
            public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("choice69c6elemtype");
            
            String getRequires();
            
            XmlString xgetRequires();
            
            void setRequires(final String p0);
            
            void xsetRequires(final XmlString p0);
            
            String getIgnorable();
            
            XmlString xgetIgnorable();
            
            boolean isSetIgnorable();
            
            void setIgnorable(final String p0);
            
            void xsetIgnorable(final XmlString p0);
            
            void unsetIgnorable();
            
            String getMustUnderstand();
            
            XmlString xgetMustUnderstand();
            
            boolean isSetMustUnderstand();
            
            void setMustUnderstand(final String p0);
            
            void xsetMustUnderstand(final XmlString p0);
            
            void unsetMustUnderstand();
            
            String getProcessContent();
            
            XmlString xgetProcessContent();
            
            boolean isSetProcessContent();
            
            void setProcessContent(final String p0);
            
            void xsetProcessContent(final XmlString p0);
            
            void unsetProcessContent();
            
            public static final class Factory
            {
                private static synchronized TypeSystemHolder getTypeLoader() {
                    return TypeSystemHolder.typeSystem;
                }
                
                public static Choice newInstance() {
                    return (Choice)getTypeLoader().newInstance(Choice.type, null);
                }
                
                public static Choice newInstance(final XmlOptions options) {
                    return (Choice)getTypeLoader().newInstance(Choice.type, options);
                }
                
                private Factory() {
                }
            }
        }
        
        public interface Fallback extends XmlObject
        {
            public static final SchemaType type = (SchemaType)getTypeLoader().resolveHandle("fallback4cc7elemtype");
            
            String getIgnorable();
            
            XmlString xgetIgnorable();
            
            boolean isSetIgnorable();
            
            void setIgnorable(final String p0);
            
            void xsetIgnorable(final XmlString p0);
            
            void unsetIgnorable();
            
            String getMustUnderstand();
            
            XmlString xgetMustUnderstand();
            
            boolean isSetMustUnderstand();
            
            void setMustUnderstand(final String p0);
            
            void xsetMustUnderstand(final XmlString p0);
            
            void unsetMustUnderstand();
            
            String getProcessContent();
            
            XmlString xgetProcessContent();
            
            boolean isSetProcessContent();
            
            void setProcessContent(final String p0);
            
            void xsetProcessContent(final XmlString p0);
            
            void unsetProcessContent();
            
            public static final class Factory
            {
                private static synchronized TypeSystemHolder getTypeLoader() {
                    return TypeSystemHolder.typeSystem;
                }
                
                public static Fallback newInstance() {
                    return (Fallback)getTypeLoader().newInstance(Fallback.type, null);
                }
                
                public static Fallback newInstance(final XmlOptions options) {
                    return (Fallback)getTypeLoader().newInstance(Fallback.type, options);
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
            
            public static AlternateContent newInstance() {
                return (AlternateContent)getTypeLoader().newInstance(AlternateContent.type, null);
            }
            
            public static AlternateContent newInstance(final XmlOptions options) {
                return (AlternateContent)getTypeLoader().newInstance(AlternateContent.type, options);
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
        
        public static AlternateContentDocument newInstance() {
            return (AlternateContentDocument)getTypeLoader().newInstance(AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument newInstance(final XmlOptions options) {
            return (AlternateContentDocument)getTypeLoader().newInstance(AlternateContentDocument.type, options);
        }
        
        public static AlternateContentDocument parse(final String xmlAsString) throws XmlException {
            return (AlternateContentDocument)getTypeLoader().parse(xmlAsString, AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument parse(final String xmlAsString, final XmlOptions options) throws XmlException {
            return (AlternateContentDocument)getTypeLoader().parse(xmlAsString, AlternateContentDocument.type, options);
        }
        
        public static AlternateContentDocument parse(final File file) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(file, AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument parse(final File file, final XmlOptions options) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(file, AlternateContentDocument.type, options);
        }
        
        public static AlternateContentDocument parse(final URL u) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(u, AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument parse(final URL u, final XmlOptions options) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(u, AlternateContentDocument.type, options);
        }
        
        public static AlternateContentDocument parse(final InputStream is) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(is, AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument parse(final InputStream is, final XmlOptions options) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(is, AlternateContentDocument.type, options);
        }
        
        public static AlternateContentDocument parse(final Reader r) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(r, AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument parse(final Reader r, final XmlOptions options) throws XmlException, IOException {
            return (AlternateContentDocument)getTypeLoader().parse(r, AlternateContentDocument.type, options);
        }
        
        public static AlternateContentDocument parse(final XMLStreamReader sr) throws XmlException {
            return (AlternateContentDocument)getTypeLoader().parse(sr, AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument parse(final XMLStreamReader sr, final XmlOptions options) throws XmlException {
            return (AlternateContentDocument)getTypeLoader().parse(sr, AlternateContentDocument.type, options);
        }
        
        public static AlternateContentDocument parse(final Node node) throws XmlException {
            return (AlternateContentDocument)getTypeLoader().parse(node, AlternateContentDocument.type, null);
        }
        
        public static AlternateContentDocument parse(final Node node, final XmlOptions options) throws XmlException {
            return (AlternateContentDocument)getTypeLoader().parse(node, AlternateContentDocument.type, options);
        }
        
        private Factory() {
        }
    }
}
