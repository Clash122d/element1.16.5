// 
// Decompiled by Procyon v0.6.0
// 

package buscript.util;

import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.logging.Logger;
import java.io.File;

public class FileTools
{
    public static String readFileAsString(final File file, final Logger log) {
        if (file == null) {
            throw new IllegalArgumentException("File may not be null!");
        }
        if (file.isDirectory()) {
            throw new IllegalArgumentException("File may not be directory!");
        }
        final StringBuilder fileData = new StringBuilder(1000);
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(file));
            char[] buf = new char[1024];
            int numRead = 0;
            while ((numRead = reader.read(buf)) != -1) {
                final String readData = String.valueOf(buf, 0, numRead);
                fileData.append(readData);
                buf = new char[1024];
            }
        }
        catch (final IOException e) {
            log.warning("Error reading file '" + file + "': " + e.getMessage());
        }
        finally {
            if (reader != null) {
                try {
                    reader.close();
                }
                catch (final IOException ex) {}
            }
        }
        if (reader != null) {
            try {
                reader.close();
            }
            catch (final IOException ex2) {}
        }
        return fileData.toString();
    }
}
