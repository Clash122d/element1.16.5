// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime;

import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEvent;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.attachment.AttachmentMarshaller;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.annotation.adapters.XmlAdapter;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.PropertyException;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.Encoded;
import java.io.UnsupportedEncodingException;
import java.io.OutputStreamWriter;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.UTF8XmlOutput;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.C14nXmlOutput;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.IndentingUTF8XmlOutput;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.XMLWriter;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.DataWriter;
import java.io.BufferedWriter;
import java.io.Writer;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.DumbEscapeHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.marshaller.NioEscapeHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.MinimumEscapeHandler;
import java.util.logging.Level;
import javax.xml.validation.ValidatorHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.ForkXmlOutput;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.NamespaceContextImpl;
import org.xml.sax.helpers.XMLFilterImpl;
import org.xml.sax.ErrorHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.util.FatalAdapter;
import javax.xml.stream.XMLStreamException;
import org.xml.sax.SAXException;
import org.w3c.dom.Document;
import org.xml.sax.ContentHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.SAX2DOMEx;
import org.w3c.dom.Node;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.MarshalException;
import java.io.FileOutputStream;
import java.net.URISyntaxException;
import java.net.URI;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.dom.DOMResult;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.SAXOutput;
import javax.xml.transform.sax.SAXResult;
import javax.xml.transform.Result;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.XmlOutput;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.XMLEventWriterOutput;
import javax.xml.stream.XMLEventWriter;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output.XMLStreamWriterOutput;
import javax.xml.stream.XMLStreamWriter;
import javax.xml.namespace.NamespaceContext;
import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.JAXBException;
import java.io.Closeable;
import java.io.Flushable;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.Marshaller;
import javax.xml.validation.Schema;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.CharacterEscapeHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.marshaller.NamespacePrefixMapper;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.ValidationEventHandler;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.helpers.AbstractMarshallerImpl;

public final class MarshallerImpl extends AbstractMarshallerImpl implements ValidationEventHandler
{
    private static final Logger LOGGER;
    private String indent;
    private NamespacePrefixMapper prefixMapper;
    private CharacterEscapeHandler escapeHandler;
    private String header;
    final JAXBContextImpl context;
    protected final XMLSerializer serializer;
    private Schema schema;
    private Marshaller.Listener externalListener;
    private boolean c14nSupport;
    private Flushable toBeFlushed;
    private Closeable toBeClosed;
    protected static final String INDENT_STRING = "org.glassfish.jaxb.indentString";
    protected static final String PREFIX_MAPPER = "org.glassfish.jaxb.namespacePrefixMapper";
    protected static final String ENCODING_HANDLER = "org.glassfish.jaxb.characterEscapeHandler";
    protected static final String ENCODING_HANDLER2 = "org.glassfish.jaxb.marshaller.CharacterEscapeHandler";
    protected static final String XMLDECLARATION = "org.glassfish.jaxb.xmlDeclaration";
    protected static final String XML_HEADERS = "org.glassfish.jaxb.xmlHeaders";
    protected static final String C14N = "org.glassfish.jaxb.c14n";
    protected static final String OBJECT_IDENTITY_CYCLE_DETECTION = "org.glassfish.jaxb.objectIdentitityCycleDetection";
    
    public MarshallerImpl(final JAXBContextImpl c, final AssociationMap assoc) {
        this.indent = "    ";
        this.prefixMapper = null;
        this.escapeHandler = null;
        this.header = null;
        this.externalListener = null;
        this.context = c;
        this.serializer = new XMLSerializer(this);
        this.c14nSupport = this.context.c14nSupport;
        try {
            this.setEventHandler(this);
        }
        catch (final JAXBException e) {
            throw new AssertionError((Object)e);
        }
    }
    
    public JAXBContextImpl getContext() {
        return this.context;
    }
    
    public void marshal(final Object obj, final OutputStream out, final NamespaceContext inscopeNamespace) throws JAXBException {
        this.write(obj, this.createWriter(out), new StAXPostInitAction(inscopeNamespace, this.serializer));
    }
    
    @Override
    public void marshal(final Object obj, final XMLStreamWriter writer) throws JAXBException {
        this.write(obj, XMLStreamWriterOutput.create(writer, this.context, this.escapeHandler), new StAXPostInitAction(writer, this.serializer));
    }
    
    @Override
    public void marshal(final Object obj, final XMLEventWriter writer) throws JAXBException {
        this.write(obj, new XMLEventWriterOutput(writer), new StAXPostInitAction(writer, this.serializer));
    }
    
    public void marshal(final Object obj, final XmlOutput output) throws JAXBException {
        this.write(obj, output, null);
    }
    
    XmlOutput createXmlOutput(final Result result) throws JAXBException {
        if (result instanceof SAXResult) {
            return new SAXOutput(((SAXResult)result).getHandler());
        }
        if (!(result instanceof DOMResult)) {
            if (result instanceof StreamResult) {
                final StreamResult sr = (StreamResult)result;
                if (sr.getWriter() != null) {
                    return this.createWriter(sr.getWriter());
                }
                if (sr.getOutputStream() != null) {
                    return this.createWriter(sr.getOutputStream());
                }
                if (sr.getSystemId() != null) {
                    String fileURL = sr.getSystemId();
                    try {
                        fileURL = new URI(fileURL).getPath();
                    }
                    catch (final URISyntaxException ex) {}
                    try {
                        final FileOutputStream fos = new FileOutputStream(fileURL);
                        assert this.toBeClosed == null;
                        this.toBeClosed = fos;
                        return this.createWriter(fos);
                    }
                    catch (final IOException e) {
                        throw new MarshalException(e);
                    }
                }
            }
            throw new MarshalException(Messages.UNSUPPORTED_RESULT.format(new Object[0]));
        }
        final Node node = ((DOMResult)result).getNode();
        if (node == null) {
            final Document doc = JAXBContextImpl.createDom(this.getContext().disableSecurityProcessing);
            ((DOMResult)result).setNode(doc);
            return new SAXOutput(new SAX2DOMEx(doc));
        }
        return new SAXOutput(new SAX2DOMEx(node));
    }
    
    Runnable createPostInitAction(final Result result) {
        if (result instanceof DOMResult) {
            final Node node = ((DOMResult)result).getNode();
            return new DomPostInitAction(node, this.serializer);
        }
        return null;
    }
    
    @Override
    public void marshal(final Object target, final Result result) throws JAXBException {
        this.write(target, this.createXmlOutput(result), this.createPostInitAction(result));
    }
    
    protected <T> void write(final Name rootTagName, final JaxBeanInfo<T> bi, final T obj, final XmlOutput out, final Runnable postInitAction) throws JAXBException {
        try {
            try {
                this.prewrite(out, true, postInitAction);
                this.serializer.startElement(rootTagName, null);
                if (bi.jaxbType == Void.class || bi.jaxbType == Void.TYPE) {
                    this.serializer.endNamespaceDecls(null);
                    this.serializer.endAttributes();
                }
                else if (obj == null) {
                    this.serializer.writeXsiNilTrue();
                }
                else {
                    this.serializer.childAsXsiType(obj, "root", bi, false);
                }
                this.serializer.endElement();
                this.postwrite();
            }
            catch (final SAXException | XMLStreamException | IOException e) {
                throw new MarshalException(e);
            }
            finally {
                this.serializer.close();
            }
        }
        finally {
            this.cleanUp();
        }
    }
    
    private void write(final Object obj, XmlOutput out, final Runnable postInitAction) throws JAXBException {
        try {
            if (obj == null) {
                throw new IllegalArgumentException(Messages.NOT_MARSHALLABLE.format(new Object[0]));
            }
            if (this.schema != null) {
                final ValidatorHandler validator = this.schema.newValidatorHandler();
                validator.setErrorHandler(new FatalAdapter(this.serializer));
                final XMLFilterImpl f = new XMLFilterImpl() {
                    @Override
                    public void startPrefixMapping(final String prefix, final String uri) throws SAXException {
                        super.startPrefixMapping(prefix.intern(), uri.intern());
                    }
                };
                f.setContentHandler(validator);
                out = new ForkXmlOutput(new SAXOutput(f) {
                    @Override
                    public void startDocument(final XMLSerializer serializer, final boolean fragment, final int[] nsUriIndex2prefixIndex, final NamespaceContextImpl nsContext) throws SAXException, IOException, XMLStreamException {
                        super.startDocument(serializer, false, nsUriIndex2prefixIndex, nsContext);
                    }
                    
                    @Override
                    public void endDocument(final boolean fragment) throws SAXException, IOException, XMLStreamException {
                        super.endDocument(false);
                    }
                }, out);
            }
            try {
                this.prewrite(out, this.isFragment(), postInitAction);
                this.serializer.childAsRoot(obj);
                this.postwrite();
            }
            catch (final SAXException | XMLStreamException | IOException e) {
                throw new MarshalException(e);
            }
            finally {
                this.serializer.close();
            }
        }
        finally {
            this.cleanUp();
        }
    }
    
    private void cleanUp() {
        if (this.toBeFlushed != null) {
            try {
                this.toBeFlushed.flush();
            }
            catch (final IOException e) {
                MarshallerImpl.LOGGER.log(Level.SEVERE, e.getMessage(), e);
            }
        }
        if (this.toBeClosed != null) {
            try {
                this.toBeClosed.close();
            }
            catch (final IOException e) {
                MarshallerImpl.LOGGER.log(Level.SEVERE, e.getMessage(), e);
            }
        }
        this.toBeFlushed = null;
        this.toBeClosed = null;
    }
    
    private void prewrite(final XmlOutput out, final boolean fragment, final Runnable postInitAction) throws IOException, SAXException, XMLStreamException {
        this.serializer.startDocument(out, fragment, this.getSchemaLocation(), this.getNoNSSchemaLocation());
        if (postInitAction != null) {
            postInitAction.run();
        }
        if (this.prefixMapper != null) {
            final String[] decls = this.prefixMapper.getContextualNamespaceDecls();
            if (decls != null) {
                for (int i = 0; i < decls.length; i += 2) {
                    final String prefix = decls[i];
                    final String nsUri = decls[i + 1];
                    if (nsUri != null && prefix != null) {
                        this.serializer.addInscopeBinding(nsUri, prefix);
                    }
                }
            }
        }
        this.serializer.setPrefixMapper(this.prefixMapper);
    }
    
    private void postwrite() throws IOException, SAXException, XMLStreamException {
        this.serializer.endDocument();
        this.serializer.reconcileID();
    }
    
    CharacterEscapeHandler getEscapeHandler() {
        return this.escapeHandler;
    }
    
    protected CharacterEscapeHandler createEscapeHandler(final String encoding) {
        if (this.escapeHandler != null) {
            return this.escapeHandler;
        }
        if (encoding.startsWith("UTF")) {
            return MinimumEscapeHandler.theInstance;
        }
        try {
            return new NioEscapeHandler(this.getJavaEncoding(encoding));
        }
        catch (final Throwable e) {
            return DumbEscapeHandler.theInstance;
        }
    }
    
    public XmlOutput createWriter(Writer w, final String encoding) {
        if (!(w instanceof BufferedWriter)) {
            w = new BufferedWriter(w);
        }
        assert this.toBeFlushed == null;
        this.toBeFlushed = w;
        final CharacterEscapeHandler ceh = this.createEscapeHandler(encoding);
        XMLWriter xw;
        if (this.isFormattedOutput()) {
            final DataWriter d = new DataWriter(w, encoding, ceh);
            d.setIndentStep(this.indent);
            xw = d;
        }
        else {
            xw = new XMLWriter(w, encoding, ceh);
        }
        xw.setXmlDecl(!this.isFragment());
        xw.setHeader(this.header);
        return new SAXOutput(xw);
    }
    
    public XmlOutput createWriter(final Writer w) {
        return this.createWriter(w, this.getEncoding());
    }
    
    public XmlOutput createWriter(final OutputStream os) throws JAXBException {
        return this.createWriter(os, this.getEncoding());
    }
    
    public XmlOutput createWriter(final OutputStream os, final String encoding) throws JAXBException {
        if (encoding.equals("UTF-8")) {
            final Encoded[] table = this.context.getUTF8NameTable();
            final CharacterEscapeHandler ceh = this.createEscapeHandler(encoding);
            UTF8XmlOutput out;
            if (this.isFormattedOutput()) {
                out = new IndentingUTF8XmlOutput(os, this.indent, table, ceh);
            }
            else if (this.c14nSupport) {
                out = new C14nXmlOutput(os, table, this.context.c14nSupport, ceh);
            }
            else {
                out = new UTF8XmlOutput(os, table, ceh);
            }
            if (this.header != null) {
                out.setHeader(this.header);
            }
            return out;
        }
        try {
            return this.createWriter(new OutputStreamWriter(os, this.getJavaEncoding(encoding)), encoding);
        }
        catch (final UnsupportedEncodingException e) {
            throw new MarshalException(Messages.UNSUPPORTED_ENCODING.format(encoding), e);
        }
    }
    
    @Override
    public Object getProperty(final String name) throws PropertyException {
        if ("org.glassfish.jaxb.indentString".equals(name)) {
            return this.indent;
        }
        if ("org.glassfish.jaxb.characterEscapeHandler".equals(name) || "org.glassfish.jaxb.marshaller.CharacterEscapeHandler".equals(name)) {
            return this.escapeHandler;
        }
        if ("org.glassfish.jaxb.namespacePrefixMapper".equals(name)) {
            return this.prefixMapper;
        }
        if ("org.glassfish.jaxb.xmlDeclaration".equals(name)) {
            return !this.isFragment();
        }
        if ("org.glassfish.jaxb.xmlHeaders".equals(name)) {
            return this.header;
        }
        if ("org.glassfish.jaxb.c14n".equals(name)) {
            return this.c14nSupport;
        }
        if ("org.glassfish.jaxb.objectIdentitityCycleDetection".equals(name)) {
            return this.serializer.getObjectIdentityCycleDetection();
        }
        return super.getProperty(name);
    }
    
    @Override
    public void setProperty(final String name, final Object value) throws PropertyException {
        if ("org.glassfish.jaxb.indentString".equals(name)) {
            this.checkString(name, value);
            this.indent = (String)value;
            return;
        }
        if ("org.glassfish.jaxb.characterEscapeHandler".equals(name) || "org.glassfish.jaxb.marshaller.CharacterEscapeHandler".equals(name)) {
            if (!(value instanceof CharacterEscapeHandler)) {
                throw new PropertyException(Messages.MUST_BE_X.format(name, CharacterEscapeHandler.class.getName(), value.getClass().getName()));
            }
            this.escapeHandler = (CharacterEscapeHandler)value;
        }
        else if ("org.glassfish.jaxb.namespacePrefixMapper".equals(name)) {
            if (!(value instanceof NamespacePrefixMapper)) {
                throw new PropertyException(Messages.MUST_BE_X.format(name, NamespacePrefixMapper.class.getName(), value.getClass().getName()));
            }
            this.prefixMapper = (NamespacePrefixMapper)value;
        }
        else {
            if ("org.glassfish.jaxb.xmlDeclaration".equals(name)) {
                this.checkBoolean(name, value);
                super.setProperty("jaxb.fragment", !(boolean)value);
                return;
            }
            if ("org.glassfish.jaxb.xmlHeaders".equals(name)) {
                this.checkString(name, value);
                this.header = (String)value;
                return;
            }
            if ("org.glassfish.jaxb.c14n".equals(name)) {
                this.checkBoolean(name, value);
                this.c14nSupport = (boolean)value;
                return;
            }
            if ("org.glassfish.jaxb.objectIdentitityCycleDetection".equals(name)) {
                this.checkBoolean(name, value);
                this.serializer.setObjectIdentityCycleDetection((boolean)value);
                return;
            }
            super.setProperty(name, value);
        }
    }
    
    private void checkBoolean(final String name, final Object value) throws PropertyException {
        if (!(value instanceof Boolean)) {
            throw new PropertyException(Messages.MUST_BE_X.format(name, Boolean.class.getName(), value.getClass().getName()));
        }
    }
    
    private void checkString(final String name, final Object value) throws PropertyException {
        if (!(value instanceof String)) {
            throw new PropertyException(Messages.MUST_BE_X.format(name, String.class.getName(), value.getClass().getName()));
        }
    }
    
    @Override
    public <A extends XmlAdapter<?, ?>> void setAdapter(final Class<A> type, final A adapter) {
        if (type == null) {
            throw new IllegalArgumentException();
        }
        this.serializer.putAdapter(type, adapter);
    }
    
    @Override
    public <A extends XmlAdapter<?, ?>> A getAdapter(final Class<A> type) {
        if (type == null) {
            throw new IllegalArgumentException();
        }
        if (this.serializer.containsAdapter(type)) {
            return this.serializer.getAdapter(type);
        }
        return null;
    }
    
    @Override
    public void setAttachmentMarshaller(final AttachmentMarshaller am) {
        this.serializer.attachmentMarshaller = am;
    }
    
    @Override
    public AttachmentMarshaller getAttachmentMarshaller() {
        return this.serializer.attachmentMarshaller;
    }
    
    @Override
    public Schema getSchema() {
        return this.schema;
    }
    
    @Override
    public void setSchema(final Schema s) {
        this.schema = s;
    }
    
    @Override
    public boolean handleEvent(final ValidationEvent event) {
        return false;
    }
    
    @Override
    public Marshaller.Listener getListener() {
        return this.externalListener;
    }
    
    @Override
    public void setListener(final Marshaller.Listener listener) {
        this.externalListener = listener;
    }
    
    static {
        LOGGER = Logger.getLogger(MarshallerImpl.class.getName());
    }
}
