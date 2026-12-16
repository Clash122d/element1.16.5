// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.encrypt;

import java.nio.channels.ReadableByteChannel;
import java.nio.channels.Channels;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.nio.charset.StandardCharsets;
import java.nio.channels.FileChannel;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePathWrapper;

public class FilePathEncrypt extends FilePathWrapper
{
    private static final String SCHEME = "encrypt";
    
    public static void register() {
        FilePath.register(new FilePathEncrypt());
    }
    
    @Override
    public FileChannel open(final String s) throws IOException {
        final String[] parse = this.parse(this.name);
        return new FileEncrypt(this.name, parse[0].getBytes(StandardCharsets.UTF_8), FileUtils.open(parse[1], s));
    }
    
    @Override
    public String getScheme() {
        return "encrypt";
    }
    
    @Override
    protected String getPrefix() {
        return this.getScheme() + ":" + this.parse(this.name)[0] + ":";
    }
    
    public FilePath unwrap(final String s) {
        return FilePath.get(this.parse(s)[1]);
    }
    
    @Override
    public long size() {
        long max = Math.max(0L, this.getBase().size() - 4096L);
        if ((max & 0xFFFL) != 0x0L) {
            max -= 4096L;
        }
        return max;
    }
    
    @Override
    public OutputStream newOutputStream(final boolean b) throws IOException {
        return FilePath.newFileChannelOutputStream(this.open("rw"), b);
    }
    
    @Override
    public InputStream newInputStream() throws IOException {
        return Channels.newInputStream(this.open("r"));
    }
    
    private String[] parse(String s) {
        if (!s.startsWith(this.getScheme())) {
            throw new IllegalArgumentException(s + " doesn't start with " + this.getScheme());
        }
        s = s.substring(this.getScheme().length() + 1);
        final int index = s.indexOf(58);
        if (index < 0) {
            throw new IllegalArgumentException(s + " doesn't contain encryption algorithm and password");
        }
        final String substring = s.substring(0, index);
        s = s.substring(index + 1);
        return new String[] { substring, s };
    }
    
    public static byte[] getPasswordBytes(final char[] array) {
        final int length = array.length;
        final byte[] array2 = new byte[length * 2];
        for (int i = 0; i < length; ++i) {
            final char c = array[i];
            array2[i + i] = (byte)(c >>> 8);
            array2[i + i + 1] = (byte)c;
        }
        return array2;
    }
}
