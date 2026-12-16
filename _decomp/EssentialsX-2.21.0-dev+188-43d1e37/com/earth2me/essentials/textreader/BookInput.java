// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import java.io.IOException;
import java.io.Reader;
import java.io.OutputStream;
import java.util.Locale;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.io.FileOutputStream;
import java.io.File;
import net.ess3.api.IEssentials;
import java.util.Map;
import java.util.List;
import java.lang.ref.SoftReference;
import java.util.HashMap;

public class BookInput implements IText
{
    private static final HashMap<String, SoftReference<BookInput>> cache;
    private final transient List<String> lines;
    private final transient List<String> chapters;
    private final transient Map<String, Integer> bookmarks;
    private final transient long lastChange;
    
    public BookInput(final String filename, final boolean createFile, final IEssentials ess) throws IOException {
        File file = null;
        if (file == null || !file.exists()) {
            file = new File(ess.getDataFolder(), filename + ".txt");
        }
        if (!file.exists() && createFile) {
            try (final InputStream input = ess.getResource(filename + ".txt");
                 final OutputStream output = new FileOutputStream(file)) {
                final byte[] buffer = new byte[1024];
                for (int length = input.read(buffer); length > 0; length = input.read(buffer)) {
                    output.write(buffer, 0, length);
                }
            }
            ess.getLogger().info("File " + filename + ".txt does not exist. Creating one for you.");
        }
        if (!file.exists()) {
            this.lastChange = 0L;
            this.lines = Collections.emptyList();
            this.chapters = Collections.emptyList();
            this.bookmarks = Collections.emptyMap();
            throw new FileNotFoundException("Could not create " + filename + ".txt");
        }
        this.lastChange = file.lastModified();
        boolean readFromfile;
        synchronized (BookInput.cache) {
            final SoftReference<BookInput> inputRef = BookInput.cache.get(file.getName());
            final BookInput input2;
            if (inputRef == null || (input2 = inputRef.get()) == null || input2.lastChange < this.lastChange) {
                this.lines = new ArrayList<String>();
                this.chapters = new ArrayList<String>();
                this.bookmarks = new HashMap<String, Integer>();
                BookInput.cache.put(file.getName(), new SoftReference<BookInput>(this));
                readFromfile = true;
            }
            else {
                this.lines = Collections.unmodifiableList((List<? extends String>)input2.getLines());
                this.chapters = Collections.unmodifiableList((List<? extends String>)input2.getChapters());
                this.bookmarks = Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)input2.getBookmarks());
                readFromfile = false;
            }
        }
        if (readFromfile) {
            final Reader reader = new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8);
            final BufferedReader bufferedReader = new BufferedReader(reader);
            try {
                int lineNumber = 0;
                while (bufferedReader.ready()) {
                    final String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    if (line.length() > 0 && line.charAt(0) == '#') {
                        this.bookmarks.put(line.substring(1).toLowerCase(Locale.ENGLISH).replaceAll("&[0-9a-fk]", ""), lineNumber);
                        this.chapters.add(line.substring(1).replace('&', '§').replace("§§", "&"));
                    }
                    this.lines.add(line.replace('&', '§').replace("§§", "&"));
                    ++lineNumber;
                }
            }
            finally {
                reader.close();
                bufferedReader.close();
            }
        }
    }
    
    @Override
    public List<String> getLines() {
        return this.lines;
    }
    
    @Override
    public List<String> getChapters() {
        return this.chapters;
    }
    
    @Override
    public Map<String, Integer> getBookmarks() {
        return this.bookmarks;
    }
    
    static {
        cache = new HashMap<String, SoftReference<BookInput>>();
    }
}
