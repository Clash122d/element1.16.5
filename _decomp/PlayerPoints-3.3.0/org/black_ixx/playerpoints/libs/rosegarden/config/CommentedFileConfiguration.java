// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.config;

import java.lang.reflect.Method;
import java.io.BufferedWriter;
import java.nio.file.OpenOption;
import java.util.Scanner;
import java.io.StringReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.stream.Stream;
import org.yaml.snakeyaml.DumperOptions;
import java.io.File;
import org.bukkit.configuration.ConfigurationSection;
import java.util.concurrent.atomic.AtomicInteger;
import org.bukkit.configuration.file.YamlConfiguration;
import java.io.Reader;

public class CommentedFileConfiguration extends CommentedConfigurationSection
{
    public static final String COMMENT_KEY_PREFIX = "_COMMENT_";
    
    private CommentedFileConfiguration(final Reader configStream, final int comments) {
        super((ConfigurationSection)YamlConfiguration.loadConfiguration(configStream), new AtomicInteger(comments));
    }
    
    public void save(final File file) {
        this.save(file, false);
    }
    
    public void save(final File file, final boolean compactLines) {
        final String config = this.getConfigAsString();
        this.saveConfig(config, file, compactLines);
    }
    
    private String getConfigAsString() {
        if (!(this.config instanceof YamlConfiguration)) {
            throw new UnsupportedOperationException("Cannot get config string of non-YamlConfiguration");
        }
        final YamlConfiguration yamlConfiguration = (YamlConfiguration)this.config;
        try {
            Field field_yamlOptions;
            try {
                field_yamlOptions = YamlConfiguration.class.getDeclaredField("yamlDumperOptions");
            }
            catch (final NoSuchFieldException e) {
                field_yamlOptions = YamlConfiguration.class.getDeclaredField("yamlOptions");
            }
            field_yamlOptions.setAccessible(true);
            final DumperOptions yamlOptions = (DumperOptions)field_yamlOptions.get(yamlConfiguration);
            yamlOptions.setWidth(Integer.MAX_VALUE);
            yamlOptions.setDefaultScalarStyle(DumperOptions.ScalarStyle.PLAIN);
            if (Stream.of(DumperOptions.class.getDeclaredMethods()).anyMatch(x -> x.getName().equals("setIndicatorIndent"))) {
                yamlOptions.setIndicatorIndent(2);
            }
            if (Stream.of(DumperOptions.class.getDeclaredMethods()).anyMatch(x -> x.getName().equals("setProcessComments"))) {
                yamlOptions.setProcessComments(false);
            }
            if (Stream.of(DumperOptions.class.getDeclaredMethods()).anyMatch(x -> x.getName().equals("setSplitLines"))) {
                yamlOptions.setSplitLines(false);
            }
        }
        catch (final ReflectiveOperationException e2) {
            e2.printStackTrace();
        }
        return yamlConfiguration.saveToString();
    }
    
    public static CommentedFileConfiguration loadConfiguration(final File file) {
        if (file.isDirectory()) {
            throw new IllegalArgumentException("Cannot create configuration from directory");
        }
        final File parent = file.getParentFile();
        if (!parent.exists()) {
            parent.mkdirs();
        }
        if (!file.exists()) {
            try {
                file.createNewFile();
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
        }
        final ConfigContent content = getConfigContent(file);
        return new CommentedFileConfiguration(content.getReader(), content.getComments());
    }
    
    public static CommentedFileConfiguration loadConfiguration(final Reader reader) {
        final ConfigContent content = getConfigContent(reader);
        return new CommentedFileConfiguration(content.getReader(), content.getComments());
    }
    
    private static ConfigContent getConfigContent(final File file) {
        if (!file.exists()) {
            return ConfigContent.empty();
        }
        try (final BufferedReader reader = Files.newBufferedReader(Paths.get(file.getAbsolutePath(), new String[0]), StandardCharsets.UTF_8)) {
            return getConfigContent(reader);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return ConfigContent.empty();
        }
    }
    
    private static ConfigContent getConfigContent(final Reader reader) {
        if (reader instanceof BufferedReader) {
            return getConfigContent((BufferedReader)reader);
        }
        return getConfigContent(new BufferedReader(reader));
    }
    
    private static ConfigContent getConfigContent(final BufferedReader reader) {
        int commentNum = 0;
        final StringBuilder whole = new StringBuilder();
        try {
            String currentLine;
            while ((currentLine = reader.readLine()) != null) {
                if (currentLine.trim().startsWith("#")) {
                    final String addLine = currentLine.replaceAll(Pattern.quote("'"), Matcher.quoteReplacement("''")).replaceFirst("#", "_COMMENT_" + commentNum++ + ": '") + "'";
                    whole.append(addLine).append("\n");
                }
                else {
                    whole.append(currentLine).append("\n");
                }
            }
            return new ConfigContent((Reader)new StringReader(whole.toString()), commentNum);
        }
        catch (final IOException e) {
            e.printStackTrace();
            return ConfigContent.empty();
        }
    }
    
    private String prepareConfigString(final String configString) {
        boolean lastLine = false;
        final String[] lines = configString.split("\n");
        final StringBuilder config = new StringBuilder();
        for (final String line : lines) {
            if (line.trim().startsWith("_COMMENT_")) {
                final int whitespaceIndex = line.indexOf(line.trim());
                final String comment = line.substring(0, whitespaceIndex) + "#" + line.substring(line.indexOf(":") + 3, line.length() - 1);
                String normalComment;
                if (comment.trim().startsWith("#'")) {
                    normalComment = comment.substring(0, comment.length() - 1).replaceFirst("#'", "# ");
                }
                else {
                    normalComment = comment;
                }
                normalComment = normalComment.replaceAll("''", "'");
                if (!lastLine) {
                    config.append(normalComment).append("\n");
                }
                else {
                    config.append("\n").append(normalComment).append("\n");
                }
                lastLine = false;
            }
            else {
                config.append(line).append("\n");
                lastLine = true;
            }
        }
        return config.toString();
    }
    
    private void saveConfig(final String configString, final File file, final boolean compactLines) {
        final String configuration = this.prepareConfigString(configString);
        final StringBuilder stringBuilder = new StringBuilder();
        try (final Scanner scanner = new Scanner(configuration)) {
            boolean lastLineHadContent = false;
            int lastCommentSpacing = -1;
            int lastLineSpacing = -1;
            boolean forceCompact = false;
            while (scanner.hasNextLine()) {
                final String line = scanner.nextLine();
                boolean lineHadContent = false;
                boolean lineWasComment = false;
                int commentSpacing = -1;
                final int lineSpacing = line.indexOf(line.trim());
                if (line.trim().startsWith("#")) {
                    lineWasComment = true;
                    final String trimmed = line.trim().replaceFirst("#", "");
                    commentSpacing = trimmed.indexOf(trimmed.trim());
                }
                else if (!line.trim().isEmpty()) {
                    lineHadContent = true;
                    if (line.trim().startsWith("-")) {
                        forceCompact = true;
                    }
                }
                if (!compactLines && !forceCompact && ((lastLineSpacing != -1 && lineSpacing != lastLineSpacing) || (commentSpacing != -1 && commentSpacing <= 3 && lastCommentSpacing > 3) || (lastLineHadContent && lineHadContent) || (lineWasComment && lastLineHadContent)) && (!lastLineHadContent || lineWasComment)) {
                    stringBuilder.append('\n');
                }
                stringBuilder.append(line).append('\n');
                lastLineHadContent = lineHadContent;
                lastCommentSpacing = commentSpacing;
                lastLineSpacing = lineSpacing;
                forceCompact = false;
            }
        }
        final StringBuilder compactedBuilder = new StringBuilder();
        try (final Scanner scanner2 = new Scanner(stringBuilder.toString())) {
            int consecutiveNewlines = 0;
            while (scanner2.hasNextLine()) {
                final String line2 = scanner2.nextLine();
                if (line2.trim().isEmpty()) {
                    if (++consecutiveNewlines >= 2) {
                        continue;
                    }
                    compactedBuilder.append('\n');
                }
                else {
                    consecutiveNewlines = 0;
                    compactedBuilder.append(line2).append('\n');
                }
            }
        }
        try (final BufferedWriter writer = Files.newBufferedWriter(Paths.get(file.getAbsolutePath(), new String[0]), StandardCharsets.UTF_8, new OpenOption[0])) {
            writer.write(compactedBuilder.toString());
            writer.flush();
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private static class ConfigContent
    {
        private final Reader reader;
        private final int comments;
        
        private ConfigContent(final Reader reader, final int comments) {
            this.reader = reader;
            this.comments = comments;
        }
        
        public Reader getReader() {
            return this.reader;
        }
        
        public int getComments() {
            return this.comments;
        }
        
        public static ConfigContent empty() {
            return new ConfigContent(new StringReader(""), 0);
        }
    }
}
