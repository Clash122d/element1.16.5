// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.schemagen;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.Utils;
import java.io.IOException;
import javax.xml.transform.Result;
import java.util.logging.Logger;
import ru.elementcraft.commons.__libraries__.jakarta.xml.bind.SchemaOutputResolver;

final class FoolProofResolver extends SchemaOutputResolver
{
    private static final Logger logger;
    private final SchemaOutputResolver resolver;
    
    public FoolProofResolver(final SchemaOutputResolver resolver) {
        assert resolver != null;
        this.resolver = resolver;
    }
    
    @Override
    public Result createOutput(final String namespaceUri, final String suggestedFileName) throws IOException {
        FoolProofResolver.logger.entering(this.getClass().getName(), "createOutput", new Object[] { namespaceUri, suggestedFileName });
        final Result r = this.resolver.createOutput(namespaceUri, suggestedFileName);
        if (r != null) {
            final String sysId = r.getSystemId();
            FoolProofResolver.logger.finer("system ID = " + sysId);
            if (sysId == null) {
                throw new AssertionError((Object)"system ID cannot be null");
            }
        }
        FoolProofResolver.logger.exiting(this.getClass().getName(), "createOutput", r);
        return r;
    }
    
    static {
        logger = Utils.getClassLogger();
    }
}
