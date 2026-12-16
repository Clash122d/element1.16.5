// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.eclipse.angus.activation;

import java.util.StringTokenizer;
import java.io.StringReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MimeTypeEntry;
import java.util.Hashtable;
import ru.elementcraft.commons.__libraries__.jakarta.activation.MimeTypeRegistry;

public class MimeTypeFile implements MimeTypeRegistry
{
    private String fname;
    private Hashtable<String, MimeTypeEntry> type_hash;
    
    public MimeTypeFile(final String new_fname) throws IOException {
        this.fname = null;
        this.type_hash = new Hashtable<String, MimeTypeEntry>();
        File mime_file = null;
        FileReader fr = null;
        this.fname = new_fname;
        mime_file = new File(this.fname);
        fr = new FileReader(mime_file);
        try {
            this.parse(new BufferedReader(fr));
        }
        finally {
            try {
                fr.close();
            }
            catch (final IOException ex) {}
        }
    }
    
    public MimeTypeFile(final InputStream is) throws IOException {
        this.fname = null;
        this.type_hash = new Hashtable<String, MimeTypeEntry>();
        this.parse(new BufferedReader(new InputStreamReader(is, StandardCharsets.ISO_8859_1)));
    }
    
    public MimeTypeFile() {
        this.fname = null;
        this.type_hash = new Hashtable<String, MimeTypeEntry>();
    }
    
    @Override
    public MimeTypeEntry getMimeTypeEntry(final String file_ext) {
        return this.type_hash.get(file_ext);
    }
    
    @Override
    public String getMIMETypeString(final String file_ext) {
        final MimeTypeEntry entry = this.getMimeTypeEntry(file_ext);
        if (entry != null) {
            return entry.getMIMEType();
        }
        return null;
    }
    
    @Override
    public void appendToRegistry(final String mime_types) {
        try {
            this.parse(new BufferedReader(new StringReader(mime_types)));
        }
        catch (final IOException ex) {}
    }
    
    private void parse(final BufferedReader buf_reader) throws IOException {
        String line = null;
        String prev = null;
        while ((line = buf_reader.readLine()) != null) {
            if (prev == null) {
                prev = line;
            }
            else {
                prev += line;
            }
            final int end = prev.length();
            if (prev.length() > 0 && prev.charAt(end - 1) == '\\') {
                prev = prev.substring(0, end - 1);
            }
            else {
                this.parseEntry(prev);
                prev = null;
            }
        }
        if (prev != null) {
            this.parseEntry(prev);
        }
    }
    
    private void parseEntry(String line) {
        String mime_type = null;
        String file_ext = null;
        line = line.trim();
        if (line.length() == 0) {
            return;
        }
        if (line.charAt(0) == '#') {
            return;
        }
        if (line.indexOf(61) > 0) {
            final LineTokenizer lt = new LineTokenizer(line);
            while (lt.hasMoreTokens()) {
                final String name = lt.nextToken();
                String value = null;
                if (lt.hasMoreTokens() && lt.nextToken().equals("=") && lt.hasMoreTokens()) {
                    value = lt.nextToken();
                }
                if (value == null) {
                    LogSupport.log("Bad .mime.types entry: " + line);
                    return;
                }
                if (name.equals("type")) {
                    mime_type = value;
                }
                else {
                    if (!name.equals("exts")) {
                        continue;
                    }
                    final StringTokenizer st = new StringTokenizer(value, ",");
                    while (st.hasMoreTokens()) {
                        file_ext = st.nextToken();
                        final MimeTypeEntry entry = new MimeTypeEntry(mime_type, file_ext);
                        this.type_hash.put(file_ext, entry);
                        LogSupport.log("Added: " + entry);
                    }
                }
            }
        }
        else {
            final StringTokenizer strtok = new StringTokenizer(line);
            final int num_tok = strtok.countTokens();
            if (num_tok == 0) {
                return;
            }
            mime_type = strtok.nextToken();
            while (strtok.hasMoreTokens()) {
                MimeTypeEntry entry2 = null;
                file_ext = strtok.nextToken();
                entry2 = new MimeTypeEntry(mime_type, file_ext);
                this.type_hash.put(file_ext, entry2);
                LogSupport.log("Added: " + entry2);
            }
        }
    }
}
