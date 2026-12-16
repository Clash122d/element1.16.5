// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.FileHandler;

import org.bukkit.Location;
import java.util.Iterator;
import net.Zrips.CMILib.Messages.CMIMessages;
import java.text.SimpleDateFormat;
import java.util.Date;
import net.Zrips.CMILib.CMILib;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.io.FileInputStream;
import net.Zrips.CMILib.Version.Version;
import java.util.List;
import java.io.PrintWriter;
import com.google.common.io.Files;
import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import org.bukkit.plugin.Plugin;
import java.io.File;
import java.util.HashMap;
import org.bukkit.configuration.file.YamlConfiguration;

public class ConfigReader extends YamlConfiguration
{
    private HashMap<String, String> comments;
    private HashMap<String, Object> contents;
    YamlConfiguration config;
    private String p;
    private File file;
    private boolean recordContents;
    private Plugin plugin;
    String[] waitingComment;
    
    public ConfigReader(final Plugin plugin, final String fileName) throws Exception {
        this(new File(plugin.getDataFolder(), fileName));
        this.plugin = plugin;
    }
    
    public ConfigReader(final File file) throws Exception {
        this.p = null;
        this.file = null;
        this.recordContents = false;
        this.waitingComment = null;
        this.comments = new HashMap<String, String>();
        this.contents = new HashMap<String, Object>();
        this.file = file;
        this.config = this.getyml(file);
    }
    
    public void load() {
        try {
            if (this.file.isFile()) {
                try {
                    this.options().parseComments(false);
                }
                catch (final Throwable t) {}
                this.load(this.file);
                try {
                    this.options().parseComments(true);
                }
                catch (final Throwable t2) {}
            }
        }
        catch (final IOException | InvalidConfigurationException e) {
            e.printStackTrace();
        }
    }
    
    public void save(final String file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("File cannot be null");
        }
        this.save(new File(file));
    }
    
    public void save(final File file) throws IOException {
        if (file == null) {
            throw new IllegalArgumentException("File cannot be null");
        }
        Files.createParentDirs(file);
        final String data = this.insertComments(this.saveToString());
        final PrintWriter writer = new PrintWriter(file, "UTF-8");
        try {
            writer.write(data);
        }
        finally {
            writer.close();
        }
    }
    
    private String insertComments(final String yaml) {
        if (!this.comments.isEmpty()) {
            final String[] yamlContents = yaml.split("[" + System.getProperty("line.separator") + "]");
            final StringBuilder newContents = new StringBuilder();
            StringBuilder currentPath = new StringBuilder();
            boolean commentedPath = false;
            boolean node = false;
            int depth = 0;
            boolean firstLine = true;
            for (final String line : yamlContents) {
                Label_0753: {
                    if (firstLine) {
                        firstLine = false;
                        if (line.startsWith("#")) {
                            break Label_0753;
                        }
                    }
                    boolean keyOk = true;
                    if (line.contains(": ")) {
                        int index = 0;
                        index = line.indexOf(": ");
                        if (index < 0) {
                            index = line.length() - 1;
                        }
                        int whiteSpace = 0;
                        for (int n = 0; n < line.length() && line.charAt(n) == ' '; ++n) {
                            ++whiteSpace;
                        }
                        final String key = line.substring(whiteSpace, index);
                        if (key.contains(" ")) {
                            keyOk = false;
                        }
                        else if (key.contains("&")) {
                            keyOk = false;
                        }
                        else if (key.contains(".")) {
                            keyOk = false;
                        }
                        else if (key.contains("'")) {
                            keyOk = false;
                        }
                        else if (key.contains("\"")) {
                            keyOk = false;
                        }
                    }
                    if ((line.contains(": ") && keyOk) || (line.length() > 1 && line.charAt(line.length() - 1) == ':')) {
                        commentedPath = false;
                        node = true;
                        int index = line.indexOf(": ");
                        if (index < 0) {
                            index = line.length() - 1;
                        }
                        if (currentPath.toString().isEmpty()) {
                            currentPath = new StringBuilder(line.substring(0, index));
                        }
                        else {
                            int whiteSpace = 0;
                            for (int n = 0; n < line.length() && line.charAt(n) == ' '; ++n) {
                                ++whiteSpace;
                            }
                            if (whiteSpace / 2 > depth) {
                                currentPath.append(".").append(line.substring(whiteSpace, index));
                                ++depth;
                            }
                            else if (whiteSpace / 2 < depth) {
                                final int newDepth = whiteSpace / 2;
                                for (int i = 0; i < depth - newDepth; ++i) {
                                    currentPath.replace(currentPath.lastIndexOf("."), currentPath.length(), "");
                                }
                                final int lastIndex = currentPath.lastIndexOf(".");
                                if (lastIndex < 0) {
                                    currentPath = new StringBuilder();
                                }
                                else {
                                    currentPath.replace(currentPath.lastIndexOf("."), currentPath.length(), "").append(".");
                                }
                                currentPath.append(line.substring(whiteSpace, index));
                                depth = newDepth;
                            }
                            else {
                                final int lastIndex2 = currentPath.lastIndexOf(".");
                                if (lastIndex2 < 0) {
                                    currentPath = new StringBuilder();
                                }
                                else {
                                    currentPath.replace(currentPath.lastIndexOf("."), currentPath.length(), "").append(".");
                                }
                                currentPath.append(line.substring(whiteSpace, index));
                            }
                        }
                    }
                    else {
                        node = false;
                    }
                    final StringBuilder newLine = new StringBuilder(line);
                    if (node) {
                        String comment = null;
                        if (!commentedPath) {
                            comment = this.comments.get(currentPath.toString());
                        }
                        if (comment != null && !comment.isEmpty()) {
                            newLine.insert(0, System.getProperty("line.separator")).insert(0, comment);
                            comment = null;
                            commentedPath = true;
                        }
                    }
                    newLine.append(System.getProperty("line.separator"));
                    newContents.append(newLine.toString());
                }
            }
            return newContents.toString();
        }
        return yaml;
    }
    
    public void addHeaderComments(final List<String> comments) {
        if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
            try {
                this.getC().options().setHeader((List)comments);
                return;
            }
            catch (final Throwable t) {}
        }
        this.getC().options().header(formStringBuilder(comments).toString());
    }
    
    public void appendComment(final String path, final String... commentLines) {
        this.addComment(path, true, commentLines);
    }
    
    public void addComment(final String path, final String... commentLines) {
        this.addComment(path, false, commentLines);
    }
    
    public void addComment(String path, final boolean append, final String... commentLines) {
        if (this.p != null) {
            path = this.p + path;
        }
        final StringBuilder commentstring = new StringBuilder();
        if (append && this.comments.containsKey(path)) {
            commentstring.append(this.comments.get(path));
        }
        String leadingSpaces = "";
        for (int n = 0; n < path.length(); ++n) {
            if (path.charAt(n) == '.') {
                leadingSpaces += "  ";
            }
        }
        for (String line : commentLines) {
            if (!line.isEmpty()) {
                line = leadingSpaces + "# " + line;
            }
            if (commentstring.length() > 0) {
                commentstring.append(System.getProperty("line.separator"));
            }
            commentstring.append(line);
        }
        this.comments.put(path, commentstring.toString());
    }
    
    public YamlConfiguration getyml(final File file) throws Exception {
        final YamlConfiguration config = new YamlConfiguration();
        FileInputStream fileinputstream = null;
        try {
            fileinputstream = new FileInputStream(file);
            final InputStreamReader str = new InputStreamReader(fileinputstream, Charset.forName("UTF-8"));
            config.load((Reader)str);
            str.close();
        }
        catch (final FileNotFoundException ex) {}
        catch (final InvalidConfigurationException | IOException e) {
            e.printStackTrace();
            this.saveToBackup();
            throw e;
        }
        finally {
            if (fileinputstream != null) {
                try {
                    fileinputstream.close();
                }
                catch (final IOException e2) {
                    e2.printStackTrace();
                }
            }
        }
        return config;
    }
    
    public void saveToBackup() {
        this.saveToBackup(true);
    }
    
    public void saveToBackup(final boolean inform) {
        final File dataFolder = (this.plugin == null) ? CMILib.getInstance().getDataFolder() : this.plugin.getDataFolder();
        final File cc = new File(dataFolder, "FileBackups");
        if (!cc.isDirectory()) {
            cc.mkdir();
        }
        final Date date = new Date();
        final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH-mm-ss ");
        final String newFileName = dateFormat.format(date) + this.file.getName();
        if (inform) {
            CMIMessages.consoleMessage("&cFailed to load " + this.file.getName() + "! Backup have been saved into " + dataFolder.getPath() + File.separator + "FileBackups" + File.separator + newFileName);
        }
        final File f = new File(dataFolder, "FileBackups" + File.separator + newFileName);
        try {
            Files.copy(this.file, f);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    public void save() {
        try {
            this.save(this.file);
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private static void newLn(final StringBuilder header) {
        header.append(System.lineSeparator());
    }
    
    private static StringBuilder formStringBuilder(final List<String> list) {
        final StringBuilder header = new StringBuilder();
        for (final String one : list) {
            header.append(one);
            newLn(header);
        }
        return header;
    }
    
    public void header(final List<String> list) {
        if (Version.isCurrentEqualOrHigher(Version.v1_18_R1)) {
            try {
                this.options().setHeader((List)list);
                return;
            }
            catch (final Throwable t) {}
        }
        this.options().header(formStringBuilder(list).toString());
    }
    
    private void checkWaitingComment(final String path) {
        if (this.waitingComment == null) {
            return;
        }
        this.addComment(path, this.waitingComment);
        this.waitingComment = null;
    }
    
    public YamlConfiguration getC() {
        return this.config;
    }
    
    public void copyDefaults(final boolean value) {
        this.getC().options().copyDefaults(value);
    }
    
    public String process(String path, final Object value) {
        if (this.p != null) {
            path = this.p + path;
        }
        this.checkWaitingComment(path);
        this.config.addDefault(path, value);
        this.copySetting(path);
        return path;
    }
    
    public Object get(String path, final Location boo) {
        path = this.process(path, boo);
        return this.config.get(path);
    }
    
    public Boolean get(String path, final Boolean boo) {
        path = this.process(path, boo);
        return this.config.getBoolean(path);
    }
    
    public int get(String path, final int boo) {
        path = this.process(path, boo);
        return this.config.getInt(path);
    }
    
    public int get(String path, final Integer boo) {
        path = this.process(path, boo);
        return this.config.getInt(path);
    }
    
    public List<Integer> getIntList(String path, final List<Integer> list) {
        path = this.process(path, list);
        return this.config.getIntegerList(path);
    }
    
    private static String convertUnicode(final String st) {
        try {
            if (st == null) {
                return st;
            }
            if (!st.contains("\\u")) {
                return st;
            }
            final StringBuilder sb = new StringBuilder(st.length());
            for (int i = 0; i < st.length(); ++i) {
                char ch = st.charAt(i);
                if (ch == '\\') {
                    final char nextChar = (i == st.length() - 1) ? '\\' : st.charAt(i + 1);
                    if (nextChar >= '0' && nextChar <= '7') {
                        String code = "" + nextChar;
                        if (++i < st.length() - 1 && st.charAt(i + 1) >= '0' && st.charAt(i + 1) <= '7') {
                            code += st.charAt(i + 1);
                            if (++i < st.length() - 1 && st.charAt(i + 1) >= '0' && st.charAt(i + 1) <= '7') {
                                code += st.charAt(i + 1);
                                ++i;
                            }
                        }
                        sb.append((char)Integer.parseInt(code, 8));
                        continue;
                    }
                    switch (nextChar) {
                        case 'u': {
                            if (i >= st.length() - 5) {
                                ch = 'u';
                                ++i;
                                break;
                            }
                            try {
                                final int code2 = Integer.parseInt("" + st.charAt(i + 2) + st.charAt(i + 3) + st.charAt(i + 4) + st.charAt(i + 5), 16);
                                sb.append(Character.toChars(code2));
                            }
                            catch (final NumberFormatException e) {
                                sb.append("\\");
                                continue;
                            }
                            i += 5;
                            continue;
                        }
                        default: {
                            sb.append("\\");
                            continue;
                        }
                    }
                }
                sb.append(ch);
            }
            return sb.toString();
        }
        catch (final Exception e2) {
            e2.printStackTrace();
            return st;
        }
    }
    
    public List<String> get(String path, final List<String> list) {
        path = this.process(path, list);
        if (this.recordContents) {
            this.contents.put(path, this.config.isList(path) ? this.config.getStringList(path) : list);
        }
        final List<String> ls = this.config.getStringList(path);
        for (int p = 0; p < ls.size(); ++p) {
            final String st = convertUnicode(ls.get(p));
            ls.set(p, st);
        }
        return ls;
    }
    
    public String get(String path, final String boo) {
        path = this.process(path, boo);
        if (this.recordContents) {
            this.contents.put(path, this.config.isString(path) ? this.config.getString(path) : boo);
        }
        return convertUnicode(this.config.getString(path));
    }
    
    public Double get(String path, final Double boo) {
        path = this.process(path, boo);
        return this.config.getDouble(path);
    }
    
    private synchronized void copySetting(final String path) {
        this.set(path, this.config.get(path));
    }
    
    public void resetP() {
        this.p = null;
    }
    
    @Deprecated
    public void setP(final String cmd) {
        this.p = "command." + cmd + ".info.";
    }
    
    public void setFullPath(final String path) {
        this.p = path;
    }
    
    public String getPath() {
        return this.p;
    }
    
    public void setRecordContents(final boolean recordContents) {
        this.recordContents = recordContents;
    }
    
    public HashMap<String, Object> getContents() {
        return this.contents;
    }
    
    public File getFile() {
        return this.file;
    }
    
    public void copyDefaults() {
        this.getC().options().copyDefaults(true);
    }
    
    public void forceSet(final String path, final Object obj) {
        this.config.set(path, obj);
        this.copySetting(path);
    }
    
    public String getObject(String path, final Object boo) {
        if (path == null) {
            return convertUnicode(this.config.getString(path));
        }
        path = this.process(path, boo);
        if (this.recordContents) {
            this.contents.put(path, this.config.isString(path) ? this.config.getString(path) : boo);
        }
        return convertUnicode(this.config.getString(path));
    }
}
