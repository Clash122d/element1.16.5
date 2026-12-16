// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.jdbc;

import java.util.HashMap;
import org.xml.sax.SAXException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.sax.TransformerHandler;
import javax.xml.stream.XMLOutputFactory;
import javax.xml.transform.stax.StAXResult;
import javax.xml.transform.sax.SAXTransformerFactory;
import java.io.BufferedOutputStream;
import java.io.OutputStream;
import org.xml.sax.XMLReader;
import javax.xml.parsers.DocumentBuilder;
import java.util.Iterator;
import org.xml.sax.ContentHandler;
import javax.xml.transform.sax.SAXResult;
import org.xml.sax.helpers.DefaultHandler;
import javax.xml.transform.stream.StreamSource;
import javax.xml.stream.XMLInputFactory;
import javax.xml.transform.stax.StAXSource;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.sax.SAXSource;
import org.xml.sax.InputSource;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.io.IOException;
import java.sql.SQLException;
import javax.xml.transform.Transformer;
import org.w3c.dom.Node;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.Reader;
import java.io.StringReader;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import java.io.Writer;
import javax.xml.transform.stream.StreamResult;
import java.io.StringWriter;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.TransformerFactory;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import java.io.Closeable;
import javax.xml.transform.dom.DOMResult;
import javax.xml.transform.URIResolver;
import org.xml.sax.EntityResolver;
import java.util.Map;
import java.sql.SQLXML;

public final class JdbcSQLXML extends JdbcLob implements SQLXML
{
    private static final Map<String, Boolean> secureFeatureMap;
    private static final EntityResolver NOOP_ENTITY_RESOLVER;
    private static final URIResolver NOOP_URI_RESOLVER;
    private DOMResult domResult;
    private Closeable closable;
    
    public JdbcSQLXML(final JdbcConnection jdbcConnection, final Value value, final State state, final int n) {
        super(jdbcConnection, value, state, 17, n);
    }
    
    @Override
    void checkReadable() throws SQLException, IOException {
        this.checkClosed();
        if (this.state != State.SET_CALLED) {
            return;
        }
        if (this.domResult != null) {
            final Node node = this.domResult.getNode();
            this.domResult = null;
            final TransformerFactory instance = TransformerFactory.newInstance();
            try {
                final Transformer transformer = instance.newTransformer();
                final DOMSource domSource = new DOMSource(node);
                final StringWriter stringWriter = new StringWriter();
                transformer.transform(domSource, new StreamResult(stringWriter));
                this.completeWrite(this.conn.createClob(new StringReader(stringWriter.toString()), -1L));
            }
            catch (final Exception ex) {
                throw this.logAndConvert(ex);
            }
            return;
        }
        if (this.closable != null) {
            this.closable.close();
            this.closable = null;
            return;
        }
        throw DbException.getUnsupportedException("Stream setter is not yet closed.");
    }
    
    @Override
    public InputStream getBinaryStream() throws SQLException {
        return super.getBinaryStream();
    }
    
    @Override
    public Reader getCharacterStream() throws SQLException {
        return super.getCharacterStream();
    }
    
    @Override
    public <T extends Source> T getSource(final Class<T> clazz) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("getSource(" + ((clazz != null) ? (clazz.getSimpleName() + ".class") : "null") + ')');
            }
            this.checkReadable();
            if (clazz == null || clazz == DOMSource.class) {
                final DocumentBuilderFactory instance = DocumentBuilderFactory.newInstance();
                for (final Map.Entry entry : JdbcSQLXML.secureFeatureMap.entrySet()) {
                    try {
                        instance.setFeature((String)entry.getKey(), (boolean)entry.getValue());
                    }
                    catch (final Exception ex) {}
                }
                instance.setXIncludeAware(false);
                instance.setExpandEntityReferences(false);
                instance.setAttribute("http://javax.xml.XMLConstants/property/accessExternalSchema", "");
                final DocumentBuilder documentBuilder = instance.newDocumentBuilder();
                documentBuilder.setEntityResolver(JdbcSQLXML.NOOP_ENTITY_RESOLVER);
                return (T)new DOMSource(documentBuilder.parse(new InputSource(this.value.getInputStream())));
            }
            if (clazz == SAXSource.class) {
                final SAXParserFactory instance2 = SAXParserFactory.newInstance();
                for (final Map.Entry entry2 : JdbcSQLXML.secureFeatureMap.entrySet()) {
                    try {
                        instance2.setFeature((String)entry2.getKey(), (boolean)entry2.getValue());
                    }
                    catch (final Exception ex2) {}
                }
                final XMLReader xmlReader = instance2.newSAXParser().getXMLReader();
                xmlReader.setEntityResolver(JdbcSQLXML.NOOP_ENTITY_RESOLVER);
                return (T)new SAXSource(xmlReader, new InputSource(this.value.getInputStream()));
            }
            if (clazz == StAXSource.class) {
                final XMLInputFactory instance3 = XMLInputFactory.newInstance();
                instance3.setProperty("javax.xml.stream.supportDTD", false);
                instance3.setProperty("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
                instance3.setProperty("javax.xml.stream.isSupportingExternalEntities", false);
                return (T)new StAXSource(instance3.createXMLStreamReader(this.value.getInputStream()));
            }
            if (clazz == StreamSource.class) {
                final TransformerFactory instance4 = TransformerFactory.newInstance();
                instance4.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
                instance4.setAttribute("http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
                instance4.setURIResolver(JdbcSQLXML.NOOP_URI_RESOLVER);
                instance4.newTransformer().transform(new StreamSource(this.value.getInputStream()), new SAXResult(new DefaultHandler()));
                return (T)new StreamSource(this.value.getInputStream());
            }
            throw this.unsupported(clazz.getName());
        }
        catch (final Exception ex3) {
            throw this.logAndConvert(ex3);
        }
    }
    
    @Override
    public String getString() throws SQLException {
        try {
            this.debugCodeCall("getString");
            this.checkReadable();
            return this.value.getString();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public OutputStream setBinaryStream() throws SQLException {
        try {
            this.debugCodeCall("setBinaryStream");
            this.checkEditable();
            this.state = State.SET_CALLED;
            return new BufferedOutputStream(this.setClobOutputStreamImpl());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public Writer setCharacterStream() throws SQLException {
        try {
            this.debugCodeCall("setCharacterStream");
            this.checkEditable();
            this.state = State.SET_CALLED;
            return this.setCharacterStreamImpl();
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public <T extends Result> T setResult(final Class<T> obj) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCode("setResult(" + ((obj != null) ? (obj.getSimpleName() + ".class") : "null") + ')');
            }
            this.checkEditable();
            if (obj == null || obj == DOMResult.class) {
                this.domResult = new DOMResult();
                this.state = State.SET_CALLED;
                return (T)this.domResult;
            }
            if (obj == SAXResult.class) {
                final TransformerHandler transformerHandler = ((SAXTransformerFactory)TransformerFactory.newInstance()).newTransformerHandler();
                final Writer setCharacterStreamImpl = this.setCharacterStreamImpl();
                transformerHandler.setResult(new StreamResult(setCharacterStreamImpl));
                final SAXResult saxResult = new SAXResult(transformerHandler);
                this.closable = setCharacterStreamImpl;
                this.state = State.SET_CALLED;
                return (T)saxResult;
            }
            if (obj == StAXResult.class) {
                final XMLOutputFactory instance = XMLOutputFactory.newInstance();
                final Writer setCharacterStreamImpl2 = this.setCharacterStreamImpl();
                final StAXResult stAXResult = new StAXResult(instance.createXMLStreamWriter(setCharacterStreamImpl2));
                this.closable = setCharacterStreamImpl2;
                this.state = State.SET_CALLED;
                return (T)stAXResult;
            }
            if (StreamResult.class.equals(obj)) {
                final Writer setCharacterStreamImpl3 = this.setCharacterStreamImpl();
                final StreamResult streamResult = new StreamResult(setCharacterStreamImpl3);
                this.closable = setCharacterStreamImpl3;
                this.state = State.SET_CALLED;
                return (T)streamResult;
            }
            throw this.unsupported(obj.getName());
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    @Override
    public void setString(final String s) throws SQLException {
        try {
            if (this.isDebugEnabled()) {
                this.debugCodeCall("getSource", s);
            }
            this.checkEditable();
            this.completeWrite(this.conn.createClob(new StringReader(s), -1L));
        }
        catch (final Exception ex) {
            throw this.logAndConvert(ex);
        }
    }
    
    static {
        secureFeatureMap = new HashMap<String, Boolean>();
        NOOP_ENTITY_RESOLVER = ((p0, p1) -> {
            new InputSource(new StringReader(""));
            return;
        });
        NOOP_URI_RESOLVER = ((p0, p1) -> {
            new StreamSource(new StringReader(""));
            return;
        });
        JdbcSQLXML.secureFeatureMap.put("http://javax.xml.XMLConstants/feature/secure-processing", true);
        JdbcSQLXML.secureFeatureMap.put("http://apache.org/xml/features/disallow-doctype-decl", true);
        JdbcSQLXML.secureFeatureMap.put("http://xml.org/sax/features/external-general-entities", false);
        JdbcSQLXML.secureFeatureMap.put("http://xml.org/sax/features/external-parameter-entities", false);
        JdbcSQLXML.secureFeatureMap.put("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
    }
}
