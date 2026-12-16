// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cms;

import java.io.OutputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputAEADDecryptor;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.util.io.TeeInputStream;
import java.io.InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.MacCalculator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.InputDecryptor;

public class RecipientOperator
{
    private final Object operator;
    
    public RecipientOperator(final InputDecryptor operator) {
        this.operator = operator;
    }
    
    public RecipientOperator(final MacCalculator operator) {
        this.operator = operator;
    }
    
    public InputStream getInputStream(final InputStream inputStream) {
        if (this.operator instanceof InputDecryptor) {
            return ((InputDecryptor)this.operator).getInputStream(inputStream);
        }
        return new TeeInputStream(inputStream, ((MacCalculator)this.operator).getOutputStream());
    }
    
    public boolean isAEADBased() {
        return this.operator instanceof InputAEADDecryptor;
    }
    
    public OutputStream getAADStream() {
        return ((InputAEADDecryptor)this.operator).getAADStream();
    }
    
    public boolean isMacBased() {
        return this.operator instanceof MacCalculator;
    }
    
    public byte[] getMac() {
        return ((MacCalculator)this.operator).getMac();
    }
}
