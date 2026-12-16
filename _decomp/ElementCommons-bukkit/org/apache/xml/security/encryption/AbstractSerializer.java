// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.encryption;

import org.w3c.dom.NamedNodeMap;
import java.util.Map;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import org.w3c.dom.NodeList;
import java.io.OutputStream;
import org.w3c.dom.Node;
import java.io.ByteArrayOutputStream;
import org.w3c.dom.Element;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.c14n.Canonicalizer;

public abstract class AbstractSerializer implements Serializer
{
    private final Canonicalizer canon;
    protected final boolean secureValidation;
    
    protected AbstractSerializer(final String canonAlg, final boolean secureValidation) throws InvalidCanonicalizerException {
        this.canon = Canonicalizer.getInstance(canonAlg);
        this.secureValidation = secureValidation;
    }
    
    @Override
    public byte[] serializeToByteArray(final Element element) throws Exception {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Throwable x0 = null;
        try {
            this.canon.canonicalizeSubtree(element, baos);
            return baos.toByteArray();
        }
        catch (final Throwable t) {
            x0 = t;
            throw t;
        }
        finally {
            $closeResource(x0, baos);
        }
    }
    
    @Override
    public byte[] serializeToByteArray(final NodeList content) throws Exception {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Throwable x0 = null;
        try {
            for (int i = 0; i < content.getLength(); ++i) {
                this.canon.canonicalizeSubtree(content.item(i), baos);
            }
            return baos.toByteArray();
        }
        catch (final Throwable t) {
            x0 = t;
            throw t;
        }
        finally {
            $closeResource(x0, baos);
        }
    }
    
    protected static byte[] createContext(final byte[] source, final Node ctx) throws XMLEncryptionException {
        try {
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Throwable x0 = null;
            try {
                final OutputStreamWriter outputStreamWriter = new OutputStreamWriter(byteArrayOutputStream, StandardCharsets.UTF_8);
                outputStreamWriter.write("<?xml version=\"1.0\" encoding=\"UTF-8\"?><dummy");
                final Map<String, String> storedNamespaces = new HashMap<String, String>();
                for (Node wk = ctx; wk != null; wk = wk.getParentNode()) {
                    final NamedNodeMap atts = wk.getAttributes();
                    if (atts != null) {
                        for (int i = 0; i < atts.getLength(); ++i) {
                            final Node att = atts.item(i);
                            final String nodeName = att.getNodeName();
                            if (("xmlns".equals(nodeName) || nodeName.startsWith("xmlns:")) && !storedNamespaces.containsKey(att.getNodeName())) {
                                outputStreamWriter.write(" ");
                                outputStreamWriter.write(nodeName);
                                outputStreamWriter.write("=\"");
                                outputStreamWriter.write(att.getNodeValue());
                                outputStreamWriter.write("\"");
                                storedNamespaces.put(nodeName, att.getNodeValue());
                            }
                        }
                    }
                }
                outputStreamWriter.write(">");
                outputStreamWriter.flush();
                byteArrayOutputStream.write(source);
                outputStreamWriter.write("</dummy>");
                outputStreamWriter.close();
                return byteArrayOutputStream.toByteArray();
            }
            catch (final Throwable t) {
                x0 = t;
                throw t;
            }
            finally {
                $closeResource(x0, byteArrayOutputStream);
            }
        }
        catch (final UnsupportedEncodingException e) {
            throw new XMLEncryptionException(e);
        }
        catch (final IOException e2) {
            throw new XMLEncryptionException(e2);
        }
    }
    
    private static /* synthetic */ void $closeResource(final Throwable x0, final AutoCloseable x1) {
        if (x0 != null) {
            try {
                x1.close();
            }
            catch (final Throwable exception) {
                x0.addSuppressed(exception);
            }
        }
        else {
            x1.close();
        }
    }
}
