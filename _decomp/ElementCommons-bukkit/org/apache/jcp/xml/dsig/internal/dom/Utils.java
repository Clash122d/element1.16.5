// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import javax.xml.crypto.XMLCryptoContext;
import org.w3c.dom.NamedNodeMap;
import java.util.HashSet;
import java.util.Set;
import org.w3c.dom.Node;
import java.util.Iterator;
import java.io.IOException;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;

public final class Utils
{
    private Utils() {
    }
    
    public static byte[] readBytesFromStream(final InputStream is) throws IOException {
        final ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Throwable t = null;
        try {
            final byte[] buf = new byte[1024];
            int read;
            do {
                read = is.read(buf);
                if (read == -1) {
                    break;
                }
                baos.write(buf, 0, read);
            } while (read >= 1024);
            return baos.toByteArray();
        }
        catch (final Throwable t2) {
            t = t2;
            throw t2;
        }
        finally {
            if (t != null) {
                try {
                    baos.close();
                }
                catch (final Throwable exception) {
                    t.addSuppressed(exception);
                }
            }
            else {
                baos.close();
            }
        }
    }
    
    static Set<Node> toNodeSet(final Iterator<Node> i) {
        final Set<Node> nodeSet = new HashSet<Node>();
        while (i.hasNext()) {
            final Node n = i.next();
            nodeSet.add(n);
            if (n.getNodeType() == 1) {
                final NamedNodeMap nnm = n.getAttributes();
                for (int j = 0, length = nnm.getLength(); j < length; ++j) {
                    nodeSet.add(nnm.item(j));
                }
            }
        }
        return nodeSet;
    }
    
    public static String parseIdFromSameDocumentURI(final String uri) {
        if (uri.length() == 0) {
            return null;
        }
        String id = uri.substring(1);
        if (id.startsWith("xpointer(id(")) {
            final int i1 = id.indexOf(39);
            final int i2 = id.indexOf(39, i1 + 1);
            id = id.substring(i1 + 1, i2);
        }
        return id;
    }
    
    public static boolean sameDocumentURI(final String uri) {
        return uri != null && (uri.length() == 0 || uri.charAt(0) == '#');
    }
    
    static boolean secureValidation(final XMLCryptoContext xc) {
        return xc != null && getBoolean(xc, "org.apache.jcp.xml.dsig.secureValidation");
    }
    
    private static boolean getBoolean(final XMLCryptoContext xc, final String name) {
        final Boolean value = (Boolean)xc.getProperty(name);
        return value != null && value;
    }
}
