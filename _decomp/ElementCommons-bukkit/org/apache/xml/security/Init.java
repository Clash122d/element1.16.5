// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security;

import org.slf4j.LoggerFactory;
import java.util.List;
import org.w3c.dom.Attr;
import org.w3c.dom.Node;
import org.w3c.dom.Document;
import java.util.ArrayList;
import org.w3c.dom.Element;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.keys.keyresolver.KeyResolver;
import org.apache.xml.security.utils.resolver.ResourceResolver;
import org.apache.xml.security.c14n.Canonicalizer;
import org.apache.xml.security.algorithms.JCEMapper;
import org.apache.xml.security.algorithms.SignatureAlgorithm;
import org.apache.xml.security.transforms.Transform;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.utils.ElementProxy;
import org.apache.xml.security.utils.I18n;
import java.io.IOException;
import java.security.AccessController;
import org.apache.xml.security.utils.ClassLoaderUtils;
import java.io.InputStream;
import org.slf4j.Logger;

public class Init
{
    public static final String CONF_NS = "http://www.xmlsecurity.org/NS/#configuration";
    private static final Logger LOG;
    private static boolean alreadyInitialized;
    
    public static final synchronized boolean isInitialized() {
        return Init.alreadyInitialized;
    }
    
    public static synchronized void init() {
        if (Init.alreadyInitialized) {
            return;
        }
        final InputStream is = AccessController.doPrivileged(() -> {
            final String cfile = System.getProperty("org.apache.xml.security.resource.config");
            if (cfile == null) {
                return null;
            }
            else {
                return ClassLoaderUtils.getResourceAsStream(cfile, Init.class);
            }
        });
        if (is == null) {
            dynamicInit();
        }
        else {
            fileInit(is);
            try {
                is.close();
            }
            catch (final IOException ex) {
                Init.LOG.warn(ex.getMessage());
            }
        }
        Init.alreadyInitialized = true;
    }
    
    private static void dynamicInit() {
        I18n.init("en", "US");
        Init.LOG.debug("Registering default algorithms");
        try {
            ElementProxy.registerDefaultPrefixes();
        }
        catch (final XMLSecurityException ex) {
            Init.LOG.error(ex.getMessage(), (Throwable)ex);
        }
        Transform.registerDefaultAlgorithms();
        SignatureAlgorithm.registerDefaultAlgorithms();
        JCEMapper.registerDefaultAlgorithms();
        Canonicalizer.registerDefaultAlgorithms();
        ResourceResolver.registerDefaultResolvers();
        KeyResolver.registerDefaultResolvers();
    }
    
    private static void fileInit(final InputStream is) {
        try {
            final Document doc = XMLUtils.read(is, true);
            Node config;
            for (config = doc.getFirstChild(); config != null && !"Configuration".equals(config.getLocalName()); config = config.getNextSibling()) {}
            if (config == null) {
                Init.LOG.error("Error in reading configuration file - Configuration element not found");
                return;
            }
            for (Node el = config.getFirstChild(); el != null; el = el.getNextSibling()) {
                if (1 == el.getNodeType()) {
                    final String tag = el.getLocalName();
                    if ("ResourceBundles".equals(tag)) {
                        final Element resource = (Element)el;
                        final Attr langAttr = resource.getAttributeNodeNS(null, "defaultLanguageCode");
                        final Attr countryAttr = resource.getAttributeNodeNS(null, "defaultCountryCode");
                        final String languageCode = (langAttr == null) ? null : langAttr.getNodeValue();
                        final String countryCode = (countryAttr == null) ? null : countryAttr.getNodeValue();
                        I18n.init(languageCode, countryCode);
                    }
                    if ("CanonicalizationMethods".equals(tag)) {
                        final Element[] selectNodes;
                        final Element[] list = selectNodes = XMLUtils.selectNodes(el.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "CanonicalizationMethod");
                        for (final Element element : selectNodes) {
                            final String uri = element.getAttributeNS(null, "URI");
                            final String javaClass = element.getAttributeNS(null, "JAVACLASS");
                            try {
                                Canonicalizer.register(uri, javaClass);
                                Init.LOG.debug("Canonicalizer.register({}, {})", (Object)uri, (Object)javaClass);
                            }
                            catch (final ClassNotFoundException e) {
                                final Object[] exArgs = { uri, javaClass };
                                Init.LOG.error(I18n.translate("algorithm.classDoesNotExist", exArgs));
                            }
                        }
                    }
                    if ("TransformAlgorithms".equals(tag)) {
                        final Element[] selectNodes2;
                        final Element[] tranElem = selectNodes2 = XMLUtils.selectNodes(el.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "TransformAlgorithm");
                        for (final Element element : selectNodes2) {
                            final String uri = element.getAttributeNS(null, "URI");
                            final String javaClass = element.getAttributeNS(null, "JAVACLASS");
                            try {
                                Transform.register(uri, javaClass);
                                Init.LOG.debug("Transform.register({}, {})", (Object)uri, (Object)javaClass);
                            }
                            catch (final ClassNotFoundException e) {
                                final Object[] exArgs = { uri, javaClass };
                                Init.LOG.error(I18n.translate("algorithm.classDoesNotExist", exArgs));
                            }
                            catch (final NoClassDefFoundError ex) {
                                Init.LOG.warn("Not able to found dependencies for algorithm, I'll keep working.");
                            }
                        }
                    }
                    if ("JCEAlgorithmMappings".equals(tag)) {
                        final Node algorithmsNode = ((Element)el).getElementsByTagName("Algorithms").item(0);
                        if (algorithmsNode != null) {
                            final Element[] selectNodes3;
                            final Element[] algorithms = selectNodes3 = XMLUtils.selectNodes(algorithmsNode.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "Algorithm");
                            for (final Element element2 : selectNodes3) {
                                final String id = element2.getAttributeNS(null, "URI");
                                JCEMapper.register(id, new JCEMapper.Algorithm(element2));
                            }
                        }
                    }
                    if ("SignatureAlgorithms".equals(tag)) {
                        final Element[] selectNodes4;
                        final Element[] sigElems = selectNodes4 = XMLUtils.selectNodes(el.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "SignatureAlgorithm");
                        for (final Element sigElem : selectNodes4) {
                            final String uri = sigElem.getAttributeNS(null, "URI");
                            final String javaClass = sigElem.getAttributeNS(null, "JAVACLASS");
                            try {
                                SignatureAlgorithm.register(uri, javaClass);
                                Init.LOG.debug("SignatureAlgorithm.register({}, {})", (Object)uri, (Object)javaClass);
                            }
                            catch (final ClassNotFoundException e) {
                                final Object[] exArgs = { uri, javaClass };
                                Init.LOG.error(I18n.translate("algorithm.classDoesNotExist", exArgs));
                            }
                        }
                    }
                    if ("ResourceResolvers".equals(tag)) {
                        final Element[] resolverElem = XMLUtils.selectNodes(el.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "Resolver");
                        final List<String> classNames = new ArrayList<String>(resolverElem.length);
                        for (final Element element2 : resolverElem) {
                            final String javaClass = element2.getAttributeNS(null, "JAVACLASS");
                            final String description = element2.getAttributeNS(null, "DESCRIPTION");
                            if (description != null && description.length() > 0) {
                                Init.LOG.debug("Register Resolver: {}: {}", (Object)javaClass, (Object)description);
                            }
                            else {
                                Init.LOG.debug("Register Resolver: {}: For unknown purposes", (Object)javaClass);
                            }
                            classNames.add(javaClass);
                        }
                        ResourceResolver.registerClassNames(classNames);
                    }
                    if ("KeyResolver".equals(tag)) {
                        final Element[] resolverElem = XMLUtils.selectNodes(el.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "Resolver");
                        final List<String> classNames = new ArrayList<String>(resolverElem.length);
                        for (final Element element2 : resolverElem) {
                            final String javaClass = element2.getAttributeNS(null, "JAVACLASS");
                            final String description = element2.getAttributeNS(null, "DESCRIPTION");
                            if (description != null && description.length() > 0) {
                                Init.LOG.debug("Register Resolver: {}: {}", (Object)javaClass, (Object)description);
                            }
                            else {
                                Init.LOG.debug("Register Resolver: {}: For unknown purposes", (Object)javaClass);
                            }
                            classNames.add(javaClass);
                        }
                        KeyResolver.registerClassNames(classNames);
                    }
                    if ("PrefixMappings".equals(tag)) {
                        Init.LOG.debug("Now I try to bind prefixes:");
                        final Element[] selectNodes5;
                        final Element[] nl = selectNodes5 = XMLUtils.selectNodes(el.getFirstChild(), "http://www.xmlsecurity.org/NS/#configuration", "PrefixMapping");
                        for (final Element element : selectNodes5) {
                            final String namespace = element.getAttributeNS(null, "namespace");
                            final String prefix = element.getAttributeNS(null, "prefix");
                            Init.LOG.debug("Now I try to bind {} to {}", (Object)prefix, (Object)namespace);
                            ElementProxy.setDefaultPrefix(namespace, prefix);
                        }
                    }
                }
            }
        }
        catch (final Exception e2) {
            Init.LOG.error("Bad: ", (Throwable)e2);
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)Init.class);
        Init.alreadyInitialized = false;
    }
}
