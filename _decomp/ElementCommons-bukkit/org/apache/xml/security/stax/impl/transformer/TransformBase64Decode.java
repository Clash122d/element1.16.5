// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.transformer;

import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary.Base64InputStream;
import java.io.InputStream;
import org.apache.xml.security.stax.ext.InputProcessorChain;
import org.apache.xml.security.stax.ext.XMLSecurityProperties;
import org.apache.xml.security.stax.impl.processor.input.XMLEventReaderInputProcessor;
import org.apache.xml.security.utils.UnsyncByteArrayInputStream;
import org.apache.xml.security.utils.UnsyncByteArrayOutputStream;
import javax.xml.stream.XMLStreamException;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.exceptions.XMLSecurityException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary.Base64OutputStream;
import java.io.IOException;
import java.io.FilterOutputStream;
import java.io.OutputStream;

public class TransformBase64Decode extends TransformIdentity
{
    private ChildOutputMethod childOutputMethod;
    
    @Override
    public void setOutputStream(final OutputStream outputStream) throws XMLSecurityException {
        super.setOutputStream(new Base64OutputStream(new FilterOutputStream(outputStream) {
            @Override
            public void close() throws IOException {
                super.flush();
            }
        }, false));
    }
    
    @Override
    public XMLSecurityConstants.TransformMethod getPreferredTransformMethod(final XMLSecurityConstants.TransformMethod forInput) {
        switch (forInput) {
            case XMLSecEvent: {
                return XMLSecurityConstants.TransformMethod.InputStream;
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
        final int eventType = xmlSecEvent.getEventType();
        if (4 == eventType) {
            if (this.getOutputStream() != null) {
                try {
                    this.getOutputStream().write(xmlSecEvent.asCharacters().getData().getBytes());
                    return;
                }
                catch (final IOException e) {
                    throw new XMLStreamException(e);
                }
            }
            if (this.childOutputMethod == null) {
                final XMLSecurityConstants.TransformMethod preferredChildTransformMethod = this.getTransformer().getPreferredTransformMethod(XMLSecurityConstants.TransformMethod.XMLSecEvent);
                if (preferredChildTransformMethod == XMLSecurityConstants.TransformMethod.XMLSecEvent) {
                    this.childOutputMethod = new ChildOutputMethod() {
                        private UnsyncByteArrayOutputStream byteArrayOutputStream;
                        private Base64OutputStream base64OutputStream;
                        
                        @Override
                        public void transform(final Object object) throws XMLStreamException {
                            if (this.base64OutputStream == null) {
                                this.byteArrayOutputStream = new UnsyncByteArrayOutputStream();
                                this.base64OutputStream = new Base64OutputStream(this.byteArrayOutputStream, false);
                            }
                            try {
                                this.base64OutputStream.write((byte[])object);
                            }
                            catch (final IOException e) {
                                throw new XMLStreamException(e);
                            }
                        }
                        
                        @Override
                        public void doFinal() throws XMLStreamException {
                            try {
                                this.base64OutputStream.close();
                            }
                            catch (final IOException e) {
                                throw new XMLStreamException(e);
                            }
                            try {
                                final InputStream is = new UnsyncByteArrayInputStream(this.byteArrayOutputStream.toByteArray());
                                Throwable t = null;
                                try {
                                    final XMLEventReaderInputProcessor xmlEventReaderInputProcessor = new XMLEventReaderInputProcessor(null, TransformIdentity.getXmlInputFactory().createXMLStreamReader(is));
                                    XMLSecEvent xmlSecEvent;
                                    do {
                                        xmlSecEvent = xmlEventReaderInputProcessor.processEvent(null);
                                        TransformBase64Decode.this.getTransformer().transform(xmlSecEvent);
                                    } while (xmlSecEvent.getEventType() != 8);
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
                            catch (final XMLSecurityException | IOException e2) {
                                throw new XMLStreamException(e2);
                            }
                            TransformBase64Decode.this.getTransformer().doFinal();
                        }
                    };
                }
                else if (preferredChildTransformMethod == XMLSecurityConstants.TransformMethod.InputStream) {
                    this.childOutputMethod = new ChildOutputMethod() {
                        private UnsyncByteArrayOutputStream byteArrayOutputStream;
                        private Base64OutputStream base64OutputStream;
                        
                        @Override
                        public void transform(final Object object) throws XMLStreamException {
                            if (this.base64OutputStream == null) {
                                this.byteArrayOutputStream = new UnsyncByteArrayOutputStream();
                                this.base64OutputStream = new Base64OutputStream(this.byteArrayOutputStream, false);
                            }
                            try {
                                this.base64OutputStream.write((byte[])object);
                            }
                            catch (final IOException e) {
                                throw new XMLStreamException(e);
                            }
                        }
                        
                        @Override
                        public void doFinal() throws XMLStreamException {
                            try {
                                this.base64OutputStream.close();
                            }
                            catch (final IOException e) {
                                throw new XMLStreamException(e);
                            }
                            try {
                                final InputStream is = new UnsyncByteArrayInputStream(this.byteArrayOutputStream.toByteArray());
                                Throwable t = null;
                                try {
                                    TransformBase64Decode.this.getTransformer().transform(is);
                                    TransformBase64Decode.this.getTransformer().doFinal();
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
                if (this.childOutputMethod != null) {
                    this.childOutputMethod.transform(xmlSecEvent.asCharacters().getData().getBytes());
                }
            }
        }
    }
    
    @Override
    public void transform(final InputStream inputStream) throws XMLStreamException {
        if (this.getOutputStream() != null) {
            super.transform(inputStream);
        }
        else {
            super.transform(new Base64InputStream(inputStream, false));
        }
    }
    
    @Override
    public void doFinal() throws XMLStreamException {
        if (this.getOutputStream() != null) {
            try {
                this.getOutputStream().close();
            }
            catch (final IOException e) {
                throw new XMLStreamException(e);
            }
        }
        if (this.childOutputMethod != null) {
            this.childOutputMethod.doFinal();
        }
        else if (this.getTransformer() != null) {
            this.getTransformer().doFinal();
        }
    }
}
