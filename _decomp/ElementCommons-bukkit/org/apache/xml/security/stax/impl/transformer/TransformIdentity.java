// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.transformer;

import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.impl.processor.input.XMLEventReaderInputProcessor;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import java.io.InputStream;
import org.apache.xml.security.utils.UnsyncByteArrayInputStream;
import org.apache.xml.security.utils.UnsyncByteArrayOutputStream;
import javax.xml.stream.events.XMLEvent;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import java.util.Map;
import javax.xml.stream.XMLStreamException;
import java.io.IOException;
import java.io.FilterOutputStream;
import org.apache.xml.security.exceptions.XMLSecurityException;
import javax.xml.stream.XMLEventWriter;
import java.io.OutputStream;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLOutputFactory;
import org.apache.xml.security.stax.ext.Transformer;

public class TransformIdentity implements Transformer
{
    private static XMLOutputFactory xmlOutputFactory;
    private static XMLInputFactory xmlInputFactory;
    private OutputStream outputStream;
    private XMLEventWriter xmlEventWriterForOutputStream;
    private Transformer transformer;
    private ChildOutputMethod childOutputMethod;
    
    protected static XMLOutputFactory getXmlOutputFactory() {
        synchronized (TransformIdentity.class) {
            if (TransformIdentity.xmlOutputFactory == null) {
                TransformIdentity.xmlOutputFactory = XMLOutputFactory.newInstance();
            }
        }
        return TransformIdentity.xmlOutputFactory;
    }
    
    public static XMLInputFactory getXmlInputFactory() {
        synchronized (TransformIdentity.class) {
            if (TransformIdentity.xmlInputFactory == null) {
                TransformIdentity.xmlInputFactory = XMLInputFactory.newInstance();
            }
        }
        return TransformIdentity.xmlInputFactory;
    }
    
    @Override
    public void setOutputStream(final OutputStream outputStream) throws XMLSecurityException {
        this.outputStream = outputStream;
    }
    
    protected OutputStream getOutputStream() {
        return this.outputStream;
    }
    
    protected XMLEventWriter getXmlEventWriterForOutputStream() throws XMLStreamException {
        if (this.xmlEventWriterForOutputStream != null) {
            return this.xmlEventWriterForOutputStream;
        }
        if (this.outputStream != null) {
            return this.xmlEventWriterForOutputStream = getXmlOutputFactory().createXMLEventWriter(new FilterOutputStream(this.outputStream) {
                @Override
                public void close() throws IOException {
                    super.flush();
                }
            });
        }
        return null;
    }
    
    @Override
    public void setTransformer(final Transformer transformer) throws XMLSecurityException {
        this.transformer = transformer;
    }
    
    protected Transformer getTransformer() {
        return this.transformer;
    }
    
    @Override
    public void setProperties(final Map<String, Object> properties) throws XMLSecurityException {
        throw new UnsupportedOperationException("no properties supported");
    }
    
    @Override
    public XMLSecurityConstants.TransformMethod getPreferredTransformMethod(final XMLSecurityConstants.TransformMethod forInput) {
        switch (forInput) {
            case XMLSecEvent: {
                return XMLSecurityConstants.TransformMethod.XMLSecEvent;
            }
            case InputStream: {
                return XMLSecurityConstants.TransformMethod.InputStream;
            }
            default: {
                throw new IllegalArgumentException("Unsupported class " + forInput.name());
            }
        }
    }
    
    @Override
    public void transform(final XMLSecEvent xmlSecEvent) throws XMLStreamException {
        if (this.getXmlEventWriterForOutputStream() != null) {
            this.getXmlEventWriterForOutputStream().add(xmlSecEvent);
        }
        else {
            if (this.childOutputMethod == null) {
                final XMLSecurityConstants.TransformMethod preferredChildTransformMethod = this.getTransformer().getPreferredTransformMethod(XMLSecurityConstants.TransformMethod.XMLSecEvent);
                if (preferredChildTransformMethod == XMLSecurityConstants.TransformMethod.XMLSecEvent) {
                    this.childOutputMethod = new ChildOutputMethod() {
                        @Override
                        public void transform(final Object object) throws XMLStreamException {
                            TransformIdentity.this.getTransformer().transform((XMLSecEvent)object);
                        }
                        
                        @Override
                        public void doFinal() throws XMLStreamException {
                            TransformIdentity.this.getTransformer().doFinal();
                        }
                    };
                }
                else if (preferredChildTransformMethod == XMLSecurityConstants.TransformMethod.InputStream) {
                    this.childOutputMethod = new ChildOutputMethod() {
                        private UnsyncByteArrayOutputStream baos;
                        private XMLEventWriter xmlEventWriter;
                        
                        @Override
                        public void transform(final Object object) throws XMLStreamException {
                            if (this.xmlEventWriter == null) {
                                this.baos = new UnsyncByteArrayOutputStream();
                                this.xmlEventWriter = TransformIdentity.getXmlOutputFactory().createXMLEventWriter(this.baos);
                            }
                            this.xmlEventWriter.add((XMLEvent)object);
                        }
                        
                        @Override
                        public void doFinal() throws XMLStreamException {
                            this.xmlEventWriter.close();
                            try {
                                final InputStream is = new UnsyncByteArrayInputStream(this.baos.toByteArray());
                                Throwable t = null;
                                try {
                                    TransformIdentity.this.getTransformer().transform(is);
                                    TransformIdentity.this.getTransformer().doFinal();
                                }
                                catch (final Throwable t2) {
                                    t = t2;
                                    throw t2;
                                }
                                finally {
                                    if (t != null) {
                                        try {
                                            is.close();
                                        }
                                        catch (final Throwable exception) {
                                            t.addSuppressed(exception);
                                        }
                                    }
                                    else {
                                        is.close();
                                    }
                                }
                            }
                            catch (final IOException ex) {
                                throw new XMLStreamException(ex);
                            }
                        }
                    };
                }
            }
            if (this.childOutputMethod != null) {
                this.childOutputMethod.transform(xmlSecEvent);
            }
        }
    }
    
    @Override
    public void transform(final InputStream inputStream) throws XMLStreamException {
        if (this.getOutputStream() != null) {
            try {
                XMLSecurityUtils.copy(inputStream, this.getOutputStream());
                return;
            }
            catch (final IOException e) {
                throw new XMLStreamException(e);
            }
        }
        if (this.childOutputMethod == null) {
            final XMLSecurityConstants.TransformMethod preferredChildTransformMethod = this.getTransformer().getPreferredTransformMethod(XMLSecurityConstants.TransformMethod.InputStream);
            if (preferredChildTransformMethod == XMLSecurityConstants.TransformMethod.XMLSecEvent) {
                this.childOutputMethod = new ChildOutputMethod() {
                    private XMLEventReaderInputProcessor xmlEventReaderInputProcessor;
                    
                    @Override
                    public void transform(final Object object) throws XMLStreamException {
                        Label_0029: {
                            if (this.xmlEventReaderInputProcessor != null) {
                                break Label_0029;
                            }
                            this.xmlEventReaderInputProcessor = new XMLEventReaderInputProcessor(null, TransformIdentity.getXmlInputFactory().createXMLStreamReader(inputStream));
                            try {
                                XMLSecEvent xmlSecEvent;
                                do {
                                    xmlSecEvent = this.xmlEventReaderInputProcessor.processEvent(null);
                                    TransformIdentity.this.getTransformer().transform(xmlSecEvent);
                                } while (xmlSecEvent.getEventType() != 8);
                            }
                            catch (final XMLSecurityException e) {
                                throw new XMLStreamException(e);
                            }
                        }
                    }
                    
                    @Override
                    public void doFinal() throws XMLStreamException {
                        TransformIdentity.this.getTransformer().doFinal();
                    }
                };
            }
            else if (preferredChildTransformMethod == XMLSecurityConstants.TransformMethod.InputStream) {
                this.childOutputMethod = new ChildOutputMethod() {
                    @Override
                    public void transform(final Object object) throws XMLStreamException {
                        TransformIdentity.this.getTransformer().transform(inputStream);
                    }
                    
                    @Override
                    public void doFinal() throws XMLStreamException {
                        TransformIdentity.this.getTransformer().doFinal();
                    }
                };
            }
        }
        if (this.childOutputMethod != null) {
            this.childOutputMethod.transform(inputStream);
        }
    }
    
    @Override
    public void doFinal() throws XMLStreamException {
        if (this.xmlEventWriterForOutputStream != null) {
            this.xmlEventWriterForOutputStream.close();
        }
        if (this.childOutputMethod != null) {
            this.childOutputMethod.doFinal();
        }
        else if (this.transformer != null) {
            this.transformer.doFinal();
        }
    }
    
    interface ChildOutputMethod
    {
        void transform(final Object p0) throws XMLStreamException;
        
        void doFinal() throws XMLStreamException;
    }
}
