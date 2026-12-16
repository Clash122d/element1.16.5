// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.parser;

import java.util.Collections;
import java.util.WeakHashMap;
import java.security.AccessController;
import java.security.PrivilegedAction;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.concurrent.ArrayBlockingQueue;
import java.io.IOException;
import org.xml.sax.SAXException;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Document;
import java.io.InputStream;
import javax.xml.parsers.DocumentBuilder;
import java.util.Queue;
import java.util.Map;

public class XMLParserImpl implements XMLParser
{
    private static int parserPoolSize;
    private static final Map<ClassLoader, Queue<DocumentBuilder>> DOCUMENT_BUILDERS;
    private static final Map<ClassLoader, Queue<DocumentBuilder>> DOCUMENT_BUILDERS_DISALLOW_DOCTYPE;
    
    @Override
    public Document parse(final InputStream inputStream, final boolean disallowDocTypeDeclarations) throws XMLParserException {
        try {
            ClassLoader loader = getContextClassLoader();
            if (loader == null) {
                loader = getClassLoader(XMLUtils.class);
            }
            if (loader == null) {
                final DocumentBuilder documentBuilder = createDocumentBuilder(disallowDocTypeDeclarations);
                return documentBuilder.parse(inputStream);
            }
            final Queue<DocumentBuilder> queue = getDocumentBuilderQueue(disallowDocTypeDeclarations, loader);
            final DocumentBuilder documentBuilder2 = getDocumentBuilder(disallowDocTypeDeclarations, queue);
            final Document doc = documentBuilder2.parse(inputStream);
            repoolDocumentBuilder(documentBuilder2, queue);
            return doc;
        }
        catch (final ParserConfigurationException | SAXException | IOException ex) {
            throw new XMLParserException(ex, "empty", new Object[] { "Error parsing the inputstream" });
        }
    }
    
    private static Queue<DocumentBuilder> getDocumentBuilderQueue(final boolean disallowDocTypeDeclarations, final ClassLoader loader) throws ParserConfigurationException {
        final Map<ClassLoader, Queue<DocumentBuilder>> docBuilderCache = disallowDocTypeDeclarations ? XMLParserImpl.DOCUMENT_BUILDERS_DISALLOW_DOCTYPE : XMLParserImpl.DOCUMENT_BUILDERS;
        Queue<DocumentBuilder> queue = docBuilderCache.get(loader);
        if (queue == null) {
            queue = new ArrayBlockingQueue<DocumentBuilder>(XMLParserImpl.parserPoolSize);
            docBuilderCache.put(loader, queue);
        }
        return queue;
    }
    
    private static DocumentBuilder getDocumentBuilder(final boolean disallowDocTypeDeclarations, final Queue<DocumentBuilder> queue) throws ParserConfigurationException {
        DocumentBuilder db = queue.poll();
        if (db == null) {
            db = createDocumentBuilder(disallowDocTypeDeclarations);
        }
        return db;
    }
    
    private static DocumentBuilder createDocumentBuilder(final boolean disallowDocTypeDeclarations) throws ParserConfigurationException {
        final DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
        f.setNamespaceAware(true);
        f.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        f.setFeature("http://apache.org/xml/features/disallow-doctype-decl", disallowDocTypeDeclarations);
        return f.newDocumentBuilder();
    }
    
    private static void repoolDocumentBuilder(final DocumentBuilder db, final Queue<DocumentBuilder> queue) {
        if (queue != null) {
            db.reset();
            queue.offer(db);
        }
    }
    
    private static ClassLoader getContextClassLoader() {
        final SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            return AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<ClassLoader>() {
                @Override
                public ClassLoader run() {
                    return Thread.currentThread().getContextClassLoader();
                }
            });
        }
        return Thread.currentThread().getContextClassLoader();
    }
    
    private static ClassLoader getClassLoader(final Class<?> clazz) {
        final SecurityManager sm = System.getSecurityManager();
        if (sm != null) {
            return AccessController.doPrivileged((PrivilegedAction<ClassLoader>)new PrivilegedAction<ClassLoader>() {
                @Override
                public ClassLoader run() {
                    return clazz.getClassLoader();
                }
            });
        }
        return clazz.getClassLoader();
    }
    
    static {
        XMLParserImpl.parserPoolSize = AccessController.doPrivileged(() -> Integer.getInteger("org.apache.xml.security.parser.pool-size", 20));
        DOCUMENT_BUILDERS = Collections.synchronizedMap(new WeakHashMap<ClassLoader, Queue<DocumentBuilder>>());
        DOCUMENT_BUILDERS_DISALLOW_DOCTYPE = Collections.synchronizedMap(new WeakHashMap<ClassLoader, Queue<DocumentBuilder>>());
    }
}
