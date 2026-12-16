// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.split;

import ru.elementcraft.commons.__libraries__.h2.engine.SysProperties;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.io.IOException;
import java.io.SequenceInputStream;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePathWrapper;

public class FilePathSplit extends FilePathWrapper
{
    private static final String PART_SUFFIX = ".part";
    
    @Override
    protected String getPrefix() {
        return this.getScheme() + ":" + this.parse(this.name)[0] + ":";
    }
    
    public FilePath unwrap(final String s) {
        return FilePath.get(this.parse(s)[1]);
    }
    
    @Override
    public boolean setReadOnly() {
        boolean setReadOnly = false;
        int n = 0;
        while (true) {
            final FilePath base = this.getBase(n);
            if (!base.exists()) {
                break;
            }
            setReadOnly = base.setReadOnly();
            ++n;
        }
        return setReadOnly;
    }
    
    @Override
    public void delete() {
        int n = 0;
        while (true) {
            final FilePath base = this.getBase(n);
            if (!base.exists()) {
                break;
            }
            base.delete();
            ++n;
        }
    }
    
    @Override
    public long lastModified() {
        long max = 0L;
        int n = 0;
        while (true) {
            final FilePath base = this.getBase(n);
            if (!base.exists()) {
                break;
            }
            max = Math.max(max, base.lastModified());
            ++n;
        }
        return max;
    }
    
    @Override
    public long size() {
        long n = 0L;
        int n2 = 0;
        while (true) {
            final FilePath base = this.getBase(n2);
            if (!base.exists()) {
                break;
            }
            n += base.size();
            ++n2;
        }
        return n;
    }
    
    @Override
    public ArrayList<FilePath> newDirectoryStream() {
        final List<FilePath> directoryStream = this.getBase().newDirectoryStream();
        final ArrayList list = new ArrayList();
        for (final FilePath filePath : directoryStream) {
            if (!filePath.getName().endsWith(".part")) {
                list.add(this.wrap(filePath));
            }
        }
        return list;
    }
    
    @Override
    public InputStream newInputStream() throws IOException {
        InputStream inputStream = this.getBase().newInputStream();
        int n = 1;
        while (true) {
            final FilePath base = this.getBase(n);
            if (!base.exists()) {
                break;
            }
            inputStream = new SequenceInputStream(inputStream, base.newInputStream());
            ++n;
        }
        return inputStream;
    }
    
    @Override
    public FileChannel open(final String s) throws IOException {
        final ArrayList list = new ArrayList();
        list.add(this.getBase().open(s));
        int n = 1;
        while (true) {
            final FilePath base = this.getBase(n);
            if (!base.exists()) {
                break;
            }
            list.add(base.open(s));
            ++n;
        }
        final FileChannel[] array = list.toArray(new FileChannel[0]);
        long size;
        long n2 = size = array[0].size();
        if (array.length == 1) {
            final long defaultMaxLength = this.getDefaultMaxLength();
            if (n2 < defaultMaxLength) {
                n2 = defaultMaxLength;
            }
        }
        else {
            if (n2 == 0L) {
                this.closeAndThrow(0, array, array[0], n2);
            }
            for (int i = 1; i < array.length - 1; ++i) {
                final FileChannel fileChannel = array[i];
                final long size2 = fileChannel.size();
                size += size2;
                if (size2 != n2) {
                    this.closeAndThrow(i, array, fileChannel, n2);
                }
            }
            final FileChannel fileChannel2 = array[array.length - 1];
            final long size3 = fileChannel2.size();
            size += size3;
            if (size3 > n2) {
                this.closeAndThrow(array.length - 1, array, fileChannel2, n2);
            }
        }
        return new FileSplit(this, s, array, size, n2);
    }
    
    private long getDefaultMaxLength() {
        return 1L << (int)Integer.decode(this.parse(this.name)[0]);
    }
    
    private void closeAndThrow(final int n, final FileChannel[] array, final FileChannel fileChannel, final long lng) throws IOException {
        final String string = "Expected file length: " + lng + " got: " + fileChannel.size() + " for " + this.getName(n);
        for (int length = array.length, i = 0; i < length; ++i) {
            array[i].close();
        }
        throw new IOException(string);
    }
    
    @Override
    public OutputStream newOutputStream(final boolean b) throws IOException {
        return FilePath.newFileChannelOutputStream(this.open("rw"), b);
    }
    
    @Override
    public void moveTo(final FilePath filePath, final boolean b) {
        final FilePathSplit filePathSplit = (FilePathSplit)filePath;
        int n = 0;
        while (true) {
            final FilePath base = this.getBase(n);
            if (base.exists()) {
                base.moveTo(filePathSplit.getBase(n), b);
            }
            else {
                if (!filePathSplit.getBase(n).exists()) {
                    break;
                }
                filePathSplit.getBase(n).delete();
            }
            ++n;
        }
    }
    
    private String[] parse(String str) {
        if (!str.startsWith(this.getScheme())) {
            throw DbException.getInternalError(str + " doesn't start with " + this.getScheme());
        }
        str = str.substring(this.getScheme().length() + 1);
        String s;
        if (str.length() > 0 && Character.isDigit(str.charAt(0))) {
            final int index = str.indexOf(58);
            s = str.substring(0, index);
            try {
                str = str.substring(index + 1);
            }
            catch (final NumberFormatException ex) {}
        }
        else {
            s = Long.toString(SysProperties.SPLIT_FILE_SIZE_SHIFT);
        }
        return new String[] { s, str };
    }
    
    FilePath getBase(final int n) {
        return FilePath.get(this.getName(n));
    }
    
    private String getName(final int i) {
        return (i > 0) ? (this.getBase().name + "." + i + ".part") : this.getBase().name;
    }
    
    @Override
    public String getScheme() {
        return "split";
    }
}
