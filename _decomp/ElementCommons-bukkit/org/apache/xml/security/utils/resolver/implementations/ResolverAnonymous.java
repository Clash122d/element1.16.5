// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver.implementations;

import org.apache.xml.security.utils.resolver.ResourceResolverException;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Path;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;

public class ResolverAnonymous extends ResourceResolverSpi
{
    private final Path resourcePath;
    
    public ResolverAnonymous(final String filename) throws IOException {
        this(Paths.get(filename, new String[0]));
    }
    
    public ResolverAnonymous(final Path resourcePath) {
        this.resourcePath = resourcePath;
    }
    
    @Override
    public XMLSignatureInput engineResolveURI(final ResourceResolverContext context) throws ResourceResolverException {
        try {
            final XMLSignatureInput input = new XMLSignatureInput(Files.newInputStream(this.resourcePath, new OpenOption[0]));
            input.setSecureValidation(context.secureValidation);
            return input;
        }
        catch (final IOException e) {
            throw new ResourceResolverException(e, context.uriToResolve, context.baseUri, "generic.EmptyMessage");
        }
    }
    
    @Override
    public boolean engineCanResolveURI(final ResourceResolverContext context) {
        return context.uriToResolve == null;
    }
}
