// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.store.fs.rec;

import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePath;
import ru.elementcraft.commons.__libraries__.h2.store.fs.Recorder;
import ru.elementcraft.commons.__libraries__.h2.store.fs.FilePathWrapper;

public class FilePathRec extends FilePathWrapper
{
    private static final FilePathRec INSTANCE;
    private static Recorder recorder;
    private boolean trace;
    
    public static void register() {
        FilePath.register(FilePathRec.INSTANCE);
    }
    
    public static void setRecorder(final Recorder recorder) {
        FilePathRec.recorder = recorder;
    }
    
    @Override
    public boolean createFile() {
        this.log(2, this.name);
        return super.createFile();
    }
    
    @Override
    public FilePath createTempFile(final String str, final boolean b) throws IOException {
        this.log(3, this.unwrap(this.name) + ":" + str + ":" + b);
        return super.createTempFile(str, b);
    }
    
    @Override
    public void delete() {
        this.log(4, this.name);
        super.delete();
    }
    
    @Override
    public FileChannel open(final String s) throws IOException {
        return new FileRec(this, super.open(s), this.name);
    }
    
    @Override
    public OutputStream newOutputStream(final boolean b) throws IOException {
        this.log(5, this.name);
        return super.newOutputStream(b);
    }
    
    @Override
    public void moveTo(final FilePath filePath, final boolean b) {
        this.log(6, this.unwrap(this.name) + ":" + this.unwrap(filePath.name));
        super.moveTo(filePath, b);
    }
    
    public boolean isTrace() {
        return this.trace;
    }
    
    public void setTrace(final boolean trace) {
        this.trace = trace;
    }
    
    void log(final int n, final String s) {
        this.log(n, s, null, 0L);
    }
    
    void log(final int n, final String s, final byte[] array, final long n2) {
        if (FilePathRec.recorder != null) {
            FilePathRec.recorder.log(n, s, array, n2);
        }
    }
    
    @Override
    public String getScheme() {
        return "rec";
    }
    
    static {
        INSTANCE = new FilePathRec();
    }
}
