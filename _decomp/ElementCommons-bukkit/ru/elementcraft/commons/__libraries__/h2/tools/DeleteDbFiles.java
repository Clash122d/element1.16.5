// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import ru.elementcraft.commons.__libraries__.h2.store.fs.FileUtils;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.h2.store.FileLister;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.h2.util.Tool;

public class DeleteDbFiles extends Tool
{
    public static void main(final String... array) throws SQLException {
        new DeleteDbFiles().runTool(array);
    }
    
    @Override
    public void runTool(final String... array) throws SQLException {
        String s = ".";
        String s2 = null;
        boolean b = false;
        for (int n = 0; array != null && n < array.length; ++n) {
            final String s3 = array[n];
            if (s3.equals("-dir")) {
                s = array[++n];
            }
            else if (s3.equals("-db")) {
                s2 = array[++n];
            }
            else if (s3.equals("-quiet")) {
                b = true;
            }
            else {
                if (s3.equals("-help") || s3.equals("-?")) {
                    this.showUsage();
                    return;
                }
                this.showUsageAndThrowUnsupportedOption(s3);
            }
        }
        this.process(s, s2, b);
    }
    
    public static void execute(final String s, final String s2, final boolean b) {
        new DeleteDbFiles().process(s, s2, b);
    }
    
    private void process(final String s, final String s2, final boolean b) {
        final ArrayList<String> databaseFiles = FileLister.getDatabaseFiles(s, s2, true);
        if (databaseFiles.isEmpty() && !b) {
            this.printNoDatabaseFilesFound(s, s2);
        }
        for (final String str : databaseFiles) {
            process(str, b);
            if (!b) {
                this.out.println("Processed: " + str);
            }
        }
    }
    
    private static void process(final String s, final boolean b) {
        if (FileUtils.isDirectory(s)) {
            FileUtils.tryDelete(s);
        }
        else if (b || s.endsWith(".temp.db") || s.endsWith(".trace.db")) {
            FileUtils.tryDelete(s);
        }
        else {
            FileUtils.delete(s);
        }
    }
}
