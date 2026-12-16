// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.text.lookup;

import java.nio.file.Files;
import ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.StringUtils;
import java.nio.file.Path;

final class FileStringLookup extends AbstractPathFencedLookup
{
    static final AbstractStringLookup INSTANCE;
    
    FileStringLookup(final Path... fences) {
        super(fences);
    }
    
    @Override
    public String lookup(final String key) {
        if (key == null) {
            return null;
        }
        final String[] keys = key.split(String.valueOf(':'));
        final int keyLen = keys.length;
        if (keyLen < 2) {
            throw IllegalArgumentExceptions.format("Bad file key format [%s], expected format is CharsetName:DocumentPath.", key);
        }
        final String charsetName = keys[0];
        final String fileName = StringUtils.substringAfter(key, 58);
        try {
            return new String(Files.readAllBytes(this.getPath(fileName)), charsetName);
        }
        catch (final Exception e) {
            throw IllegalArgumentExceptions.format(e, "Error looking up file [%s] with charset [%s].", fileName, charsetName);
        }
    }
    
    static {
        INSTANCE = new FileStringLookup((Path[])null);
    }
}
