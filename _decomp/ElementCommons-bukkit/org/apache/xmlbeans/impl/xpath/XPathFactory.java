// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import java.util.WeakHashMap;
import org.apache.xmlbeans.impl.xpath.saxon.SaxonXQuery;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.store.Cur;
import org.apache.xmlbeans.impl.xpath.saxon.SaxonXPath;
import org.apache.xmlbeans.impl.xpath.xmlbeans.XmlbeansXPath;
import java.util.HashMap;
import org.apache.xmlbeans.XmlOptions;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.lang.ref.WeakReference;
import java.util.Map;

public class XPathFactory
{
    private static final int USE_XMLBEANS = 1;
    private static final int USE_SAXON = 4;
    private static final Map<String, WeakReference<Path>> _xmlbeansPathCache;
    private static final ReentrantReadWriteLock lock;
    
    static String getCurrentNodeVar(XmlOptions options) {
        String currentNodeVar = "this";
        options = XmlOptions.maskNull(options);
        final String cnv = options.getXqueryCurrentNodeVar();
        if (cnv != null) {
            currentNodeVar = cnv;
            if (currentNodeVar.startsWith("$")) {
                throw new IllegalArgumentException("Omit the '$' prefix for the current node variable");
            }
        }
        return currentNodeVar;
    }
    
    public static Path getCompiledPath(final String pathExpr, XmlOptions options) {
        options = XmlOptions.maskNull(options);
        return getCompiledPath(pathExpr, options, getCurrentNodeVar(options));
    }
    
    public static Path getCompiledPath(final String pathExpr, final XmlOptions options, final String currentVar) {
        final int force = options.isXPathUseSaxon() ? 4 : (options.isXPathUseXmlBeans() ? 1 : 5);
        Path path = null;
        WeakReference<Path> pathWeakRef = null;
        final Map<String, String> namespaces = ((force & 0x4) != 0x0) ? new HashMap<String, String>() : null;
        XPathFactory.lock.readLock().lock();
        try {
            if ((force & 0x1) != 0x0) {
                pathWeakRef = XPathFactory._xmlbeansPathCache.get(pathExpr);
            }
            if (pathWeakRef != null) {
                path = pathWeakRef.get();
            }
            if (path != null) {
                return path;
            }
        }
        finally {
            XPathFactory.lock.readLock().unlock();
        }
        XPathFactory.lock.writeLock().lock();
        try {
            if ((force & 0x1) != 0x0) {
                pathWeakRef = XPathFactory._xmlbeansPathCache.get(pathExpr);
                if (pathWeakRef != null) {
                    path = pathWeakRef.get();
                }
                if (path == null) {
                    path = getCompiledPathXmlBeans(pathExpr, currentVar, namespaces);
                }
            }
            if (path == null && (force & 0x4) != 0x0) {
                path = getCompiledPathSaxon(pathExpr, currentVar, namespaces);
            }
            if (path == null) {
                final StringBuilder errMessage = new StringBuilder();
                if ((force & 0x1) != 0x0) {
                    errMessage.append(" Trying XmlBeans path engine...");
                }
                if ((force & 0x4) != 0x0) {
                    errMessage.append(" Trying Saxon path engine...");
                }
                throw new RuntimeException(errMessage.toString() + " FAILED on " + pathExpr);
            }
        }
        finally {
            XPathFactory.lock.writeLock().unlock();
        }
        return path;
    }
    
    private static Path getCompiledPathXmlBeans(final String pathExpr, final String currentVar, final Map<String, String> namespaces) {
        try {
            final Path path = new XmlbeansXPath(pathExpr, currentVar, XPath.compileXPath(pathExpr, currentVar, namespaces));
            XPathFactory._xmlbeansPathCache.put(pathExpr, new WeakReference<Path>(path));
            return path;
        }
        catch (final XPath.XPathCompileException ignored) {
            return null;
        }
    }
    
    public static Path getCompiledPathSaxon(final String pathExpr, final String currentVar, Map<String, String> namespaces) {
        if (namespaces == null) {
            namespaces = new HashMap<String, String>();
        }
        try {
            XPath.compileXPath(pathExpr, currentVar, namespaces);
        }
        catch (final XPath.XPathCompileException ex) {}
        final int offset = Integer.parseInt(namespaces.getOrDefault("$xmlbeans!ns_boundary", "0"));
        namespaces.remove("$xmlbeans!ns_boundary");
        return new SaxonXPath(pathExpr.substring(offset), currentVar, namespaces);
    }
    
    public static String compilePath(final String pathExpr, final XmlOptions options) {
        getCompiledPath(pathExpr, options);
        return pathExpr;
    }
    
    public static XmlObject[] objectExecQuery(final Cur c, final String queryExpr, final XmlOptions options) {
        return getCompiledQuery(queryExpr, options).objectExecute(c, options);
    }
    
    public static XmlCursor cursorExecQuery(final Cur c, final String queryExpr, final XmlOptions options) {
        return getCompiledQuery(queryExpr, options).cursorExecute(c, options);
    }
    
    public static synchronized XQuery getCompiledQuery(final String queryExpr, final XmlOptions options) {
        return getCompiledQuery(queryExpr, getCurrentNodeVar(options), options);
    }
    
    static synchronized XQuery getCompiledQuery(final String queryExpr, final String currentVar, XmlOptions options) {
        assert queryExpr != null;
        options = XmlOptions.maskNull(options);
        final Map<String, String> boundary = new HashMap<String, String>();
        int boundaryVal = 0;
        try {
            XPath.compileXPath(queryExpr, currentVar, boundary);
        }
        catch (final XPath.XPathCompileException ex) {}
        finally {
            boundaryVal = Integer.parseInt(boundary.getOrDefault("$xmlbeans!ns_boundary", "0"));
        }
        return new SaxonXQuery(queryExpr, currentVar, boundaryVal, options);
    }
    
    public static synchronized String compileQuery(final String queryExpr, final XmlOptions options) {
        getCompiledQuery(queryExpr, options);
        return queryExpr;
    }
    
    static {
        _xmlbeansPathCache = new WeakHashMap<String, WeakReference<Path>>();
        lock = new ReentrantReadWriteLock();
    }
}
