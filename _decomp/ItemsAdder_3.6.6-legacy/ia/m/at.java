// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.io.File;

public class aT
{
    public final int kD;
    public final int kE;
    
    public aT(final File file) {
        try (final InputStream inputStream = Files.newInputStream(file.toPath(), new OpenOption[0])) {
            if (inputStream.read() == 137 && inputStream.read() == 80 && inputStream.read() == 78) {
                inputStream.skip(15L);
                this.kE = a(inputStream);
                inputStream.skip(2L);
                this.kD = a(inputStream);
            }
            else {
                this.kE = 0;
                this.kD = 0;
            }
        }
    }
    
    private static int a(final InputStream inputStream) {
        int n = 0;
        int n2 = 8;
        for (int i = 0; i < 2; ++i) {
            n |= inputStream.read() << n2;
            n2 -= 8;
        }
        return n;
    }
}
