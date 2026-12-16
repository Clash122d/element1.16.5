// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.spi;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.TransformerException;
import java.security.ProtectionDomain;

public interface ClassTransformer extends ru.elementcraft.commons.__libraries__.jakarta.persistence.spi.ClassTransformer
{
    byte[] transform(final ClassLoader p0, final String p1, final Class<?> p2, final ProtectionDomain p3, final byte[] p4) throws TransformerException;
    
    void discoverTypes(final ClassLoader p0, final String p1);
}
