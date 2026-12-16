// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.utils.common;

import us.ajg0702.leaderboards.libs.configurate.loader.AbstractConfigurationLoader;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.text.DateFormat;
import java.util.Date;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.io.PrintWriter;
import java.nio.file.attribute.FileAttribute;
import java.nio.file.LinkOption;
import us.ajg0702.leaderboards.libs.configurate.yaml.NodeStyle;
import us.ajg0702.leaderboards.libs.configurate.ConfigurateException;
import java.util.Iterator;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Objects;
import java.io.InputStream;
import java.util.List;
import us.ajg0702.leaderboards.libs.configurate.serialize.SerializationException;
import java.util.logging.Logger;
import us.ajg0702.leaderboards.libs.configurate.yaml.YamlConfigurationLoader;
import us.ajg0702.leaderboards.libs.configurate.CommentedConfigurationNode;
import java.io.File;

public class ConfigFile implements ConfigInterface
{
    File f;
    CommentedConfigurationNode config;
    YamlConfigurationLoader loader;
    File pluginFolder;
    Logger logger;
    String nfm;
    private final Class<?> getDefaultFrom;
    String fileName;
    
    @Override
    public Object get(final String key) {
        Object r = null;
        try {
            r = this.config.node((Object[])key.split("\\.")).get(Object.class);
        }
        catch (final SerializationException ex) {}
        if (r == null) {
            this.logger.severe(this.nfm.replace("KEY", key));
        }
        return r;
    }
    
    @Override
    public Integer getInt(final String key) {
        final int r = this.config.node((Object[])key.split("\\.")).getInt(-38964298);
        if (r == -38964298) {
            this.logger.severe(this.nfm.replace("KEY", key));
        }
        return r;
    }
    
    @Override
    public String getString(final String key) {
        final String r = this.config.node((Object[])key.split("\\.")).getString();
        if (r == null) {
            this.logger.severe(this.nfm.replace("KEY", key));
        }
        return r;
    }
    
    @Override
    public List<String> getStringList(final String key) {
        List<String> r = null;
        try {
            r = this.config.node((Object[])key.split("\\.")).getList(String.class);
        }
        catch (final SerializationException ex) {}
        if (r == null) {
            this.logger.severe(this.nfm.replace("KEY", key));
        }
        return r;
    }
    
    @Override
    public boolean getBoolean(final String key) {
        return this.config.node((Object[])key.split("\\.")).getBoolean();
    }
    
    @Override
    public double getDouble(final String key) {
        final double d = this.config.node((Object[])key.split("\\.")).getDouble(-3.8964298E7);
        if (d == -3.8964298E7) {
            this.logger.severe(this.nfm.replace("KEY", key));
        }
        return d;
    }
    
    public boolean hasEntry(final String key) {
        return !this.config.node((Object[])key.split("\\.")).virtual();
    }
    
    public String getDefaultConfig() throws IOException {
        final BufferedReader stream = new BufferedReader(new InputStreamReader(Objects.requireNonNull(this.getDefaultFrom.getResourceAsStream("/" + this.fileName))));
        final StringBuilder configfile = new StringBuilder();
        String line;
        while ((line = stream.readLine()) != null) {
            configfile.append(line).append("\n");
        }
        return configfile.toString();
    }
    
    public String getConfigString() throws IOException {
        final List<String> lines = Files.readAllLines(Paths.get(this.pluginFolder.getPath(), this.fileName));
        final StringBuilder end = new StringBuilder();
        for (final String line : lines) {
            end.append(line).append("\n");
        }
        return end.toString();
    }
    
    public ConfigFile(final File pluginFolder, final Logger logger, final String fileName) throws ConfigurateException {
        this(pluginFolder, logger, fileName, null);
    }
    
    public ConfigFile(final File pluginFolder, final Logger logger, final String fileName, final Class<?> getDefaultFrom) throws ConfigurateException {
        this.logger = logger;
        this.fileName = fileName;
        this.getDefaultFrom = ((getDefaultFrom == null) ? this.getClass() : getDefaultFrom);
        this.pluginFolder = pluginFolder;
        this.nfm = "Could not find KEY in " + fileName + "! Try restarting the server, or deleting " + fileName + " and allowing the plugin to re-create it.";
        this.f = new File(pluginFolder, fileName);
        this.loader = ((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)YamlConfigurationLoader.builder()).file(this.f).nodeStyle(NodeStyle.BLOCK).build();
        if (!this.f.exists()) {
            if (!Files.exists(pluginFolder.toPath(), new LinkOption[0])) {
                try {
                    Files.createDirectory(pluginFolder.toPath(), (FileAttribute<?>[])new FileAttribute[0]);
                }
                catch (final IOException e) {
                    e.printStackTrace();
                }
            }
            try {
                final PrintWriter writer = new PrintWriter(pluginFolder + File.separator + fileName, "UTF-8");
                final String[] split;
                final String[] lines = split = this.getDefaultConfig().split("\n");
                for (final String line : split) {
                    writer.println(line);
                }
                writer.close();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        else {
            try {
                this.f = new File(pluginFolder, fileName);
                final YamlConfigurationLoader oldLoader = ((AbstractConfigurationLoader.Builder<YamlConfigurationLoader.Builder, L>)YamlConfigurationLoader.builder()).file(this.f).nodeStyle(NodeStyle.BLOCK).build();
                final CommentedConfigurationNode oldConfig = oldLoader.load();
                String newConfig = this.getDefaultConfig();
                final int oldver = oldConfig.node(new Object[] { "config-version" }).getInt(0);
                final String strv = newConfig.split("config-version: ")[1].split("\n")[0];
                final int newver = Integer.parseInt(strv);
                if (oldver < newver) {
                    logger.info("Starting config converter!");
                    final Date date = Calendar.getInstance().getTime();
                    final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd-hh-mm-ss");
                    final String strDate = dateFormat.format(date);
                    duplicateFile(this.f, new File(pluginFolder, fileName + ".old." + strDate));
                    final String oldConfigString = this.getConfigString();
                    this.f = new File(pluginFolder, fileName);
                    this.config = this.loader.load();
                    logger.info(oldConfig.childrenMap().size() + " children");
                    for (final Object keyObject : oldConfig.childrenMap().keySet()) {
                        final String key = keyObject.toString() + ":";
                        logger.info("Key: " + key);
                        assert key != null;
                        final String[] keyParts = key.split("\\.");
                        final String keySec = keyParts[keyParts.length - 1];
                        logger.info("keySec: " + keySec);
                        String newVal = newConfig.split(keySec)[1].split("\n")[0];
                        logger.info("newVal before: " + newVal);
                        int i = 0;
                        for (final String l : newConfig.split(keySec)[1].split("\n")) {
                            if (i == 0) {
                                ++i;
                            }
                            else {
                                ++i;
                                logger.info("Scanning: " + l);
                                if (!l.trim().startsWith("-")) {
                                    break;
                                }
                                newVal = newVal + "\n" + l;
                            }
                        }
                        logger.info("newVal after: " + newVal);
                        final String find = keySec + newVal;
                        final CommentedConfigurationNode node = oldConfig.node((Object[])key.substring(0, key.length() - 1).split("\\."));
                        final Object nodeObj = node.get(Object.class);
                        String nodeString = (nodeObj == null) ? null : nodeObj.toString();
                        if (node.isList()) {
                            node.getList(String.class);
                        }
                        logger.info("nodeString: " + nodeString);
                        if (!node.isList() && nodeString != null && (nodeString.contains(",") || nodeString.contains(".") || nodeString.isEmpty() || nodeString.contains("?")) && !nodeString.startsWith("\"") && !nodeString.startsWith("'")) {
                            nodeString = "\"" + nodeString + "\"";
                        }
                        String replace = keySec + " " + ((nodeString != null) ? nodeString : "");
                        if (!replace.endsWith("[]")) {
                            replace = replace.replaceAll("\\[", "\n- \"");
                            replace = replace.replaceAll(", ", "\"\n- \"");
                            replace = replace.replaceAll("]", "\"");
                        }
                        if (keySec.contains("config-version") || replace.contains("null")) {
                            continue;
                        }
                        logger.info("Find: " + find + " Replace w: " + replace);
                        newConfig = newConfig.replaceAll("\\Q" + Matcher.quoteReplacement(find) + "\\E", Matcher.quoteReplacement(replace));
                    }
                    final PrintWriter writer2 = new PrintWriter(this.f, "UTF-8");
                    final String[] split3;
                    final String[] lines2 = split3 = newConfig.split("\n");
                    for (final String line2 : split3) {
                        writer2.println(line2);
                    }
                    writer2.close();
                }
            }
            catch (final IOException e) {
                logger.severe("Unable to load default config! " + e.getMessage() + "\n" + Arrays.toString(e.getStackTrace()));
            }
        }
        this.f = new File(pluginFolder, fileName);
        this.config = this.loader.load();
    }
    
    @Override
    public void reload() throws ConfigurateException {
        this.config = this.loader.load();
    }
    
    public CommentedConfigurationNode getConfig() {
        return this.config;
    }
    
    public YamlConfigurationLoader getLoader() {
        return this.loader;
    }
    
    private static void duplicateFile(final File source, final File destination) throws IOException {
        try (final InputStream is = new FileInputStream(source);
             final OutputStream os = new FileOutputStream(destination)) {
            final byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) > 0) {
                os.write(buffer, 0, length);
            }
        }
    }
}
