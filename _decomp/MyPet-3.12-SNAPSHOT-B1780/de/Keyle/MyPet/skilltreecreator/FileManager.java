// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skilltreecreator;

import java.util.function.Predicate;
import java.util.TimerTask;
import java.util.Timer;
import java.util.Collections;
import java.util.HashSet;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.NanoHTTPD;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Set;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles.ITempFile;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles.ITempFileManager;
import java.io.File;
import de.Keyle.MyPet.util.nanohttpd.protocols.http.tempfiles.DefaultTempFileManagerFactory;

public class FileManager extends DefaultTempFileManagerFactory
{
    File tmpdir;
    
    public FileManager() {
        this.tmpdir = new File(System.getProperty("java.io.tmpdir"));
    }
    
    @Override
    public ITempFileManager create() {
        return new TempFileManager();
    }
    
    class TempFileManager implements ITempFileManager
    {
        private final List<TimerTempFile> tempFiles;
        
        public TempFileManager() {
            if (!FileManager.this.tmpdir.exists()) {
                FileManager.this.tmpdir.mkdirs();
            }
            this.tempFiles = new ArrayList<TimerTempFile>();
        }
        
        @Override
        public void clear() {
            for (final TimerTempFile file : this.tempFiles) {
                file.delete();
            }
            this.tempFiles.clear();
        }
        
        @Override
        public TimerTempFile createTempFile(final String filename_hint) throws Exception {
            final TimerTempFile tempFile = new TimerTempFile(FileManager.this.tmpdir);
            this.tempFiles.add(tempFile);
            return tempFile;
        }
    }
    
    static class TimerTempFile implements ITempFile
    {
        private static Set<File> undeletedFiles;
        private final File file;
        private final OutputStream fstream;
        
        public TimerTempFile(final File tempdir) throws IOException {
            this.file = File.createTempFile("NanoHTTPD-", "", tempdir);
            this.fstream = new FileOutputStream(this.file);
        }
        
        @Override
        public void delete() {
            try {
                NanoHTTPD.safeClose(this.fstream);
            }
            catch (final Exception ex) {}
            TimerTempFile.undeletedFiles.add(this.file);
        }
        
        @Override
        public String getName() {
            return this.file.getAbsolutePath();
        }
        
        @Override
        public OutputStream open() {
            return this.fstream;
        }
        
        static {
            TimerTempFile.undeletedFiles = Collections.synchronizedSet(new HashSet<File>());
            final Timer timer = new Timer(true);
            timer.schedule(new DeleteTempFileTask(), 1000L, 1000L);
        }
        
        static class DeleteTempFileTask extends TimerTask
        {
            @Override
            public void run() {
                System.gc();
                TimerTempFile.undeletedFiles.removeIf(File::delete);
            }
        }
    }
}
