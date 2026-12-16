// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.io;

import java.io.FileFilter;
import java.io.FilenameFilter;
import java.util.Arrays;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.File;

final class Win32Lnk extends File
{
    private static final byte[] LNK_MAGIC;
    private static final byte[] LNK_GUID;
    private final File target;
    private static final int FLAG_ITEM_ID_LIST = 1;
    private static final int FLAG_FILE_LOC_INFO = 2;
    private static final int FLAG_DESC_STRING = 4;
    private static final int FLAG_REL_PATH_STRING = 8;
    private static final int FLAG_WORKING_DIRECTORY = 16;
    private static final int FLAG_COMMAND_LINE_ARGS = 32;
    private static final int FLAG_ICON_FILENAME = 64;
    private static final int FLAG_ADDITIONAL_INFO = 128;
    
    private Win32Lnk(final String s) throws IOException {
        super(s);
        File parse = parse(this);
        if (parse == this) {
            parse = new File(s);
        }
        this.target = parse;
    }
    
    Win32Lnk(final File file) throws IOException {
        this(file.getPath());
    }
    
    static File parse(final File file) throws IOException {
        if (!file.getName().endsWith(".lnk")) {
            return file;
        }
        File file2 = file;
        final LittleEndianDataInputStream littleEndianDataInputStream = new LittleEndianDataInputStream(new BufferedInputStream(new FileInputStream(file)));
        try {
            final byte[] a2 = new byte[4];
            littleEndianDataInputStream.readFully(a2);
            final byte[] a3 = new byte[16];
            littleEndianDataInputStream.readFully(a3);
            if (!Arrays.equals(Win32Lnk.LNK_MAGIC, a2) || !Arrays.equals(Win32Lnk.LNK_GUID, a3)) {
                return file;
            }
            final int int1 = littleEndianDataInputStream.readInt();
            littleEndianDataInputStream.readInt();
            littleEndianDataInputStream.skipBytes(48);
            if ((int1 & 0x1) != 0x0) {
                littleEndianDataInputStream.skipBytes(littleEndianDataInputStream.readShort());
            }
            if ((int1 & 0x2) != 0x0) {
                final int int2 = littleEndianDataInputStream.readInt();
                littleEndianDataInputStream.readInt();
                final int int3 = littleEndianDataInputStream.readInt();
                if ((int3 & 0x1) != 0x0) {}
                if ((int3 & 0x2) != 0x0) {}
                littleEndianDataInputStream.skipBytes(4);
                final int int4 = littleEndianDataInputStream.readInt();
                littleEndianDataInputStream.skipBytes(int4 - 20);
                final byte[] bytes = new byte[int2 - int4 - 1];
                littleEndianDataInputStream.readFully(bytes, 0, bytes.length);
                final String pathname = new String(bytes, 0, bytes.length - 1);
                try {
                    file2 = parse(new File(pathname));
                }
                catch (final StackOverflowError stackOverflowError) {
                    throw new IOException("Cannot resolve cyclic link: " + stackOverflowError.getMessage());
                }
            }
            if ((int1 & 0x4) != 0x0) {
                final short short1 = littleEndianDataInputStream.readShort();
                littleEndianDataInputStream.readFully(new byte[short1], 0, short1);
            }
            if ((int1 & 0x8) != 0x0) {
                final short short2 = littleEndianDataInputStream.readShort();
                final byte[] bytes2 = new byte[short2];
                littleEndianDataInputStream.readFully(bytes2, 0, short2);
                final String child = new String(bytes2, 0, short2);
                if (file2 == file) {
                    try {
                        file2 = parse(new File(file.getParentFile(), child));
                    }
                    catch (final StackOverflowError stackOverflowError2) {
                        throw new IOException("Cannot resolve cyclic link: " + stackOverflowError2.getMessage());
                    }
                }
            }
            if ((int1 & 0x10) != 0x0) {}
            if ((int1 & 0x20) != 0x0) {
                file2 = file;
            }
            if ((int1 & 0x40) != 0x0) {}
            if ((int1 & 0x80) != 0x0) {}
        }
        finally {
            littleEndianDataInputStream.close();
        }
        return file2;
    }
    
    public File getTarget() {
        return this.target;
    }
    
    @Override
    public boolean isDirectory() {
        return this.target.isDirectory();
    }
    
    @Override
    public boolean canRead() {
        return this.target.canRead();
    }
    
    @Override
    public boolean canWrite() {
        return this.target.canWrite();
    }
    
    @Override
    public boolean exists() {
        return this.target.exists();
    }
    
    @Override
    public File getCanonicalFile() throws IOException {
        return this.target.getCanonicalFile();
    }
    
    @Override
    public String getCanonicalPath() throws IOException {
        return this.target.getCanonicalPath();
    }
    
    @Override
    public boolean isFile() {
        return this.target.isFile();
    }
    
    @Override
    public boolean isHidden() {
        return this.target.isHidden();
    }
    
    @Override
    public long lastModified() {
        return this.target.lastModified();
    }
    
    @Override
    public long length() {
        return this.target.length();
    }
    
    @Override
    public String[] list() {
        return this.target.list();
    }
    
    @Override
    public String[] list(final FilenameFilter filter) {
        return this.target.list(filter);
    }
    
    @Override
    public File[] listFiles() {
        return Win32File.wrap(this.target.listFiles());
    }
    
    @Override
    public File[] listFiles(final FileFilter filter) {
        return Win32File.wrap(this.target.listFiles(filter));
    }
    
    @Override
    public File[] listFiles(final FilenameFilter filter) {
        return Win32File.wrap(this.target.listFiles(filter));
    }
    
    @Override
    public boolean setLastModified(final long lastModified) {
        return this.target.setLastModified(lastModified);
    }
    
    @Override
    public boolean setReadOnly() {
        return this.target.setReadOnly();
    }
    
    @Override
    public String toString() {
        if (this.target.equals(this)) {
            return super.toString();
        }
        return super.toString() + " -> " + this.target.toString();
    }
    
    static {
        LNK_MAGIC = new byte[] { 76, 0, 0, 0 };
        LNK_GUID = new byte[] { 1, 20, 2, 0, 0, 0, 0, 0, -64, 0, 0, 0, 0, 0, 0, 70 };
    }
}
