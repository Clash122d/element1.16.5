// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver.implementations;

import org.slf4j.LoggerFactory;
import java.net.URISyntaxException;
import java.io.InputStream;
import java.net.URI;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import org.slf4j.Logger;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;

public class ResolverLocalFilesystem extends ResourceResolverSpi
{
    private static final int FILE_URI_LENGTH;
    private static final Logger LOG;
    
    @Override
    public XMLSignatureInput engineResolveURI(final ResourceResolverContext context) throws ResourceResolverException {
        try {
            final URI uriNew = getNewURI(context.uriToResolve, context.baseUri);
            final String fileName = translateUriToFilename(uriNew.toString());
            final InputStream inputStream = Files.newInputStream(Paths.get(fileName, new String[0]), new OpenOption[0]);
            final XMLSignatureInput result = new XMLSignatureInput(inputStream);
            result.setSecureValidation(context.secureValidation);
            result.setSourceURI(uriNew.toString());
            return result;
        }
        catch (final Exception e) {
            throw new ResourceResolverException(e, context.uriToResolve, context.baseUri, "generic.EmptyMessage");
        }
    }
    
    private static String translateUriToFilename(final String uri) {
        String subStr = uri.substring(ResolverLocalFilesystem.FILE_URI_LENGTH);
        if (subStr.indexOf("%20") > -1) {
            int offset = 0;
            int index = 0;
            final StringBuilder temp = new StringBuilder(subStr.length());
            do {
                index = subStr.indexOf("%20", offset);
                if (index == -1) {
                    temp.append(subStr.substring(offset));
                }
                else {
                    temp.append(subStr.substring(offset, index));
                    temp.append(' ');
                    offset = index + 3;
                }
            } while (index != -1);
            subStr = temp.toString();
        }
        if (subStr.charAt(1) == ':') {
            return subStr;
        }
        return "/" + subStr;
    }
    
    @Override
    public boolean engineCanResolveURI(final ResourceResolverContext context) {
        if (context.uriToResolve == null) {
            return false;
        }
        if (context.uriToResolve.isEmpty() || context.uriToResolve.charAt(0) == '#' || context.uriToResolve.startsWith("http:")) {
            return false;
        }
        try {
            ResolverLocalFilesystem.LOG.debug("I was asked whether I can resolve {}", (Object)context.uriToResolve);
            if (context.uriToResolve.startsWith("file:") || context.baseUri.startsWith("file:")) {
                ResolverLocalFilesystem.LOG.debug("I state that I can resolve {}", (Object)context.uriToResolve);
                return true;
            }
        }
        catch (final Exception e) {
            ResolverLocalFilesystem.LOG.debug(e.getMessage(), (Throwable)e);
        }
        ResolverLocalFilesystem.LOG.debug("But I can't");
        return false;
    }
    
    private static URI getNewURI(final String uri, final String baseURI) throws URISyntaxException {
        URI newUri = null;
        if (baseURI == null || "".equals(baseURI)) {
            newUri = new URI(uri);
        }
        else {
            newUri = new URI(baseURI).resolve(uri);
        }
        if (newUri.getFragment() != null) {
            return new URI(newUri.getScheme(), newUri.getSchemeSpecificPart(), null);
        }
        return newUri;
    }
    
    static {
        FILE_URI_LENGTH = "file:/".length();
        LOG = LoggerFactory.getLogger((Class)ResolverLocalFilesystem.class);
    }
}
