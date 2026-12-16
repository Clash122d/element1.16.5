// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Reader;
import com.earth2me.essentials.User;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Locale;
import com.earth2me.essentials.utils.FormatUtil;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.ArrayList;
import java.io.File;
import com.earth2me.essentials.utils.StringUtil;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.CommandSource;
import java.util.Map;
import java.util.List;
import java.lang.ref.SoftReference;
import java.util.HashMap;

public class TextInput implements IText
{
    private static final HashMap<String, SoftReference<TextInput>> cache;
    private final transient List<String> lines;
    private final transient List<String> chapters;
    private final transient Map<String, Integer> bookmarks;
    private final transient long lastChange;
    
    public TextInput(final CommandSource sender, final String filename, final boolean createFile, final IEssentials ess) throws IOException {
        File file = null;
        if (sender.isPlayer()) {
            final User user = ess.getUser(sender.getPlayer());
            file = new File(ess.getDataFolder(), filename + "_" + StringUtil.sanitizeFileName(user.getName()) + ".txt");
            if (!file.exists()) {
                file = new File(ess.getDataFolder(), filename + "_" + StringUtil.sanitizeFileName(user.getGroup()) + ".txt");
            }
        }
        if (file == null || !file.exists()) {
            file = new File(ess.getDataFolder(), filename + ".txt");
        }
        if (file.exists()) {
            this.lastChange = file.lastModified();
            boolean readFromfile;
            synchronized (TextInput.cache) {
                final SoftReference<TextInput> inputRef = TextInput.cache.get(file.getName());
                final TextInput input;
                if (inputRef == null || (input = inputRef.get()) == null || input.lastChange < this.lastChange) {
                    this.lines = new ArrayList<String>();
                    this.chapters = new ArrayList<String>();
                    this.bookmarks = new HashMap<String, Integer>();
                    TextInput.cache.put(file.getName(), new SoftReference<TextInput>(this));
                    readFromfile = true;
                }
                else {
                    this.lines = Collections.unmodifiableList((List<? extends String>)input.getLines());
                    this.chapters = Collections.unmodifiableList((List<? extends String>)input.getChapters());
                    this.bookmarks = Collections.unmodifiableMap((Map<? extends String, ? extends Integer>)input.getBookmarks());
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
                        if (line.length() > 1 && line.charAt(0) == '#') {
                            final String[] titles = line.substring(1).trim().replace(" ", "_").split(",");
                            this.chapters.add(FormatUtil.replaceFormat(titles[0]));
                            for (final String title : titles) {
                                this.bookmarks.put(FormatUtil.stripEssentialsFormat(title.toLowerCase(Locale.ENGLISH)), lineNumber);
                            }
                        }
                        this.lines.add(FormatUtil.replaceFormat(line));
                        ++lineNumber;
                    }
                }
                finally {
                    reader.close();
                    bufferedReader.close();
                }
            }
        }
        else {
            this.lastChange = 0L;
            this.lines = Collections.emptyList();
            this.chapters = Collections.emptyList();
            this.bookmarks = Collections.emptyMap();
            if (createFile) {
                try (final InputStream input2 = ess.getResource(filename + ".txt");
                     final OutputStream output = new FileOutputStream(file)) {
                    final byte[] buffer = new byte[1024];
                    for (int length = input2.read(buffer); length > 0; length = input2.read(buffer)) {
                        output.write(buffer, 0, length);
                    }
                }
                throw new FileNotFoundException("File " + filename + ".txt does not exist. Creating one for you.");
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
        cache = new HashMap<String, SoftReference<TextInput>>();
    }
}
