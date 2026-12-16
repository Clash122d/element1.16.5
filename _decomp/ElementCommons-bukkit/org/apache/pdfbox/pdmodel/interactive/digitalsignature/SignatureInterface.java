// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.pdmodel.interactive.digitalsignature;

import java.io.IOException;
import java.io.InputStream;

public interface SignatureInterface
{
    byte[] sign(final InputStream p0) throws IOException;
}
