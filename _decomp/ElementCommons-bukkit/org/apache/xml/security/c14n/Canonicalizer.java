// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.c14n;

import java.util.concurrent.ConcurrentHashMap;
import java.nio.charset.StandardCharsets;
import java.util.Set;
import org.w3c.dom.Node;
import java.io.IOException;
import org.apache.xml.security.parser.XMLParserException;
import java.io.OutputStream;
import org.apache.xml.security.c14n.implementations.CanonicalizerPhysical;
import org.apache.xml.security.c14n.implementations.Canonicalizer11_WithComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer11_OmitComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315ExclWithComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315ExclOmitComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315WithComments;
import org.apache.xml.security.c14n.implementations.Canonicalizer20010315OmitComments;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.exceptions.AlgorithmAlreadyRegisteredException;
import org.apache.xml.security.utils.JavaUtils;
import java.util.Map;

public final class Canonicalizer
{
    public static final String ENCODING;
    public static final String XPATH_C14N_WITH_COMMENTS_SINGLE_NODE = "(.//. | .//@* | .//namespace::*)";
    public static final String ALGO_ID_C14N_OMIT_COMMENTS = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315";
    public static final String ALGO_ID_C14N_WITH_COMMENTS = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments";
    public static final String ALGO_ID_C14N_EXCL_OMIT_COMMENTS = "http://www.w3.org/2001/10/xml-exc-c14n#";
    public static final String ALGO_ID_C14N_EXCL_WITH_COMMENTS = "http://www.w3.org/2001/10/xml-exc-c14n#WithComments";
    public static final String ALGO_ID_C14N11_OMIT_COMMENTS = "http://www.w3.org/2006/12/xml-c14n11";
    public static final String ALGO_ID_C14N11_WITH_COMMENTS = "http://www.w3.org/2006/12/xml-c14n11#WithComments";
    public static final String ALGO_ID_C14N_PHYSICAL = "http://santuario.apache.org/c14n/physical";
    private static Map<String, Class<? extends CanonicalizerSpi>> canonicalizerHash;
    private final CanonicalizerSpi canonicalizerSpi;
    
    private Canonicalizer(final String algorithmURI) throws InvalidCanonicalizerException {
        try {
            final Class<? extends CanonicalizerSpi> implementingClass = Canonicalizer.canonicalizerHash.get(algorithmURI);
            this.canonicalizerSpi = (CanonicalizerSpi)implementingClass.newInstance();
        }
        catch (final Exception e) {
            final Object[] exArgs = { algorithmURI };
            throw new InvalidCanonicalizerException(e, "signature.Canonicalizer.UnknownCanonicalizer", exArgs);
        }
    }
    
    public static final Canonicalizer getInstance(final String algorithmURI) throws InvalidCanonicalizerException {
        return new Canonicalizer(algorithmURI);
    }
    
    public static void register(final String algorithmURI, final String implementingClass) throws AlgorithmAlreadyRegisteredException, ClassNotFoundException {
        JavaUtils.checkRegisterPermission();
        final Class<? extends CanonicalizerSpi> registeredClass = Canonicalizer.canonicalizerHash.get(algorithmURI);
        if (registeredClass != null) {
            final Object[] exArgs = { algorithmURI, registeredClass };
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", exArgs);
        }
        Canonicalizer.canonicalizerHash.put(algorithmURI, (Class<? extends CanonicalizerSpi>)ClassLoaderUtils.loadClass(implementingClass, Canonicalizer.class));
    }
    
    public static void register(final String algorithmURI, final Class<? extends CanonicalizerSpi> implementingClass) throws AlgorithmAlreadyRegisteredException, ClassNotFoundException {
        JavaUtils.checkRegisterPermission();
        final Class<? extends CanonicalizerSpi> registeredClass = Canonicalizer.canonicalizerHash.get(algorithmURI);
        if (registeredClass != null) {
            final Object[] exArgs = { algorithmURI, registeredClass };
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", exArgs);
        }
        Canonicalizer.canonicalizerHash.put(algorithmURI, implementingClass);
    }
    
    public static void registerDefaultAlgorithms() {
        Canonicalizer.canonicalizerHash.put("http://www.w3.org/TR/2001/REC-xml-c14n-20010315", Canonicalizer20010315OmitComments.class);
        Canonicalizer.canonicalizerHash.put("http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments", Canonicalizer20010315WithComments.class);
        Canonicalizer.canonicalizerHash.put("http://www.w3.org/2001/10/xml-exc-c14n#", Canonicalizer20010315ExclOmitComments.class);
        Canonicalizer.canonicalizerHash.put("http://www.w3.org/2001/10/xml-exc-c14n#WithComments", Canonicalizer20010315ExclWithComments.class);
        Canonicalizer.canonicalizerHash.put("http://www.w3.org/2006/12/xml-c14n11", Canonicalizer11_OmitComments.class);
        Canonicalizer.canonicalizerHash.put("http://www.w3.org/2006/12/xml-c14n11#WithComments", Canonicalizer11_WithComments.class);
        Canonicalizer.canonicalizerHash.put("http://santuario.apache.org/c14n/physical", CanonicalizerPhysical.class);
    }
    
    public void canonicalize(final byte[] inputBytes, final OutputStream writer, final boolean secureValidation) throws XMLParserException, IOException, CanonicalizationException {
        this.canonicalizerSpi.engineCanonicalize(inputBytes, writer, secureValidation);
    }
    
    public void canonicalizeSubtree(final Node node, final OutputStream writer) throws CanonicalizationException {
        this.canonicalizerSpi.engineCanonicalizeSubTree(node, writer);
    }
    
    public void canonicalizeSubtree(final Node node, final String inclusiveNamespaces, final OutputStream writer) throws CanonicalizationException {
        this.canonicalizerSpi.engineCanonicalizeSubTree(node, inclusiveNamespaces, writer);
    }
    
    public void canonicalizeSubtree(final Node node, final String inclusiveNamespaces, final boolean propagateDefaultNamespace, final OutputStream writer) throws CanonicalizationException {
        this.canonicalizerSpi.engineCanonicalizeSubTree(node, inclusiveNamespaces, propagateDefaultNamespace, writer);
    }
    
    public void canonicalizeXPathNodeSet(final Set<Node> xpathNodeSet, final OutputStream writer) throws CanonicalizationException {
        this.canonicalizerSpi.engineCanonicalizeXPathNodeSet(xpathNodeSet, writer);
    }
    
    public void canonicalizeXPathNodeSet(final Set<Node> xpathNodeSet, final String inclusiveNamespaces, final OutputStream writer) throws CanonicalizationException {
        this.canonicalizerSpi.engineCanonicalizeXPathNodeSet(xpathNodeSet, inclusiveNamespaces, writer);
    }
    
    static {
        ENCODING = StandardCharsets.UTF_8.name();
        Canonicalizer.canonicalizerHash = new ConcurrentHashMap<String, Class<? extends CanonicalizerSpi>>();
    }
}
