// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.mime.smime;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.mime.Headers;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.mime.MimeParserContext;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.mime.BasicMimeParser;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.mime.MimeParser;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.DigestCalculatorProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.mime.MimeParserProvider;

public class SMimeParserProvider implements MimeParserProvider
{
    private final String defaultContentTransferEncoding;
    private final DigestCalculatorProvider digestCalculatorProvider;
    
    public SMimeParserProvider(final String defaultContentTransferEncoding, final DigestCalculatorProvider digestCalculatorProvider) {
        this.defaultContentTransferEncoding = defaultContentTransferEncoding;
        this.digestCalculatorProvider = digestCalculatorProvider;
    }
    
    public MimeParser createParser(final InputStream inputStream) throws IOException {
        return new BasicMimeParser(new SMimeParserContext(this.defaultContentTransferEncoding, this.digestCalculatorProvider), SMimeUtils.autoBuffer(inputStream));
    }
    
    public MimeParser createParser(final Headers headers, final InputStream inputStream) throws IOException {
        return new BasicMimeParser(new SMimeParserContext(this.defaultContentTransferEncoding, this.digestCalculatorProvider), headers, SMimeUtils.autoBuffer(inputStream));
    }
}
