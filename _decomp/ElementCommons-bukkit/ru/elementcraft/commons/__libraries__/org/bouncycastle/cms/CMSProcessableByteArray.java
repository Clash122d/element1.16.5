// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.Arrays;
import java.io.IOException;
import java.io.OutputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.cms.CMSObjectIdentifiers;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;

public class CMSProcessableByteArray implements CMSTypedData, CMSReadable
{
    private final ASN1ObjectIdentifier type;
    private final byte[] bytes;
    
    public CMSProcessableByteArray(final byte[] array) {
        this(CMSObjectIdentifiers.data, array);
    }
    
    public CMSProcessableByteArray(final ASN1ObjectIdentifier type, final byte[] bytes) {
        this.type = type;
        this.bytes = bytes;
    }
    
    public InputStream getInputStream() {
        return new ByteArrayInputStream(this.bytes);
    }
    
    public void write(final OutputStream outputStream) throws IOException, CMSException {
        outputStream.write(this.bytes);
    }
    
    public Object getContent() {
        return Arrays.clone(this.bytes);
    }
    
    public ASN1ObjectIdentifier getContentType() {
        return this.type;
    }
}
