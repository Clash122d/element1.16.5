// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.paster;

import java.io.OutputStream;
import java.net.URLConnection;
import java.io.InputStreamReader;
import com.google.common.base.Charsets;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.lang.management.RuntimeMXBean;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.util.concurrent.TimeUnit;
import java.lang.management.ManagementFactory;
import java.util.List;
import java.io.IOException;
import java.util.Arrays;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import java.io.File;
import java.util.Locale;
import java.util.ArrayList;
import java.util.Collection;

public class IncendoPaster
{
    public static final String UPLOAD_PATH = "https://athion.net/ISPaster/paste/upload";
    public static final Collection<String> VALID_APPLICATIONS;
    private final Collection<PasteFile> files;
    private final String pasteApplication;
    
    public IncendoPaster(final String pasteApplication) {
        this.files = new ArrayList<PasteFile>();
        if (pasteApplication == null || pasteApplication.isEmpty()) {
            throw new IllegalArgumentException("paste application cannot be null, nor empty");
        }
        if (!IncendoPaster.VALID_APPLICATIONS.contains(pasteApplication.toLowerCase(Locale.ROOT))) {
            throw new IllegalArgumentException(String.format("Unknown application name: %s", pasteApplication));
        }
        this.pasteApplication = pasteApplication;
    }
    
    public static String debugPaste(@Nonnull final File logFile, @Nullable final String debugInfo, @Nullable final File... extraFiles) throws IOException {
        return debugPaste(logFile, debugInfo, (extraFiles == null) ? null : Arrays.asList(extraFiles));
    }
    
    public static String debugPaste(@Nonnull final File logFile, @Nullable final String debugInfo, @Nullable final List<File> extraFiles) throws IOException {
        final IncendoPaster incendoPaster = new IncendoPaster("fastasyncworldedit");
        final StringBuilder b = new StringBuilder();
        b.append("# Welcome to this paste\n# It is meant to provide us at IntellectualSites with better information about your problem\n");
        b.append("\n# Server Information\n");
        b.append(debugInfo);
        b.append("\n# YAY! Now, let's see what we can find in your JVM\n");
        final Runtime runtime = Runtime.getRuntime();
        final RuntimeMXBean rb = ManagementFactory.getRuntimeMXBean();
        b.append("Uptime: ").append(TimeUnit.MINUTES.convert(rb.getUptime(), TimeUnit.MILLISECONDS)).append(" minutes").append('\n');
        b.append("JVM Flags: ").append(rb.getInputArguments()).append('\n');
        b.append("Free Memory: ").append(runtime.freeMemory() / 1024L / 1024L).append(" MB").append('\n');
        b.append("Max Memory: ").append(runtime.maxMemory() / 1024L / 1024L).append(" MB").append('\n');
        b.append("Total Memory: ").append(runtime.totalMemory() / 1024L / 1024L).append(" MB").append('\n');
        b.append("Available Processors: ").append(runtime.availableProcessors()).append('\n');
        b.append("Java Name: ").append(rb.getVmName()).append('\n');
        b.append("Java Version: '").append(System.getProperty("java.version")).append("'\n");
        b.append("Java Vendor: '").append(System.getProperty("java.vendor")).append("'\n");
        b.append("Operating System: '").append(System.getProperty("os.name")).append("'\n");
        b.append("OS Version: ").append(System.getProperty("os.version")).append('\n');
        b.append("OS Arch: ").append(System.getProperty("os.arch")).append('\n');
        b.append("# Okay :D Great. The paste has been created successfully.");
        incendoPaster.addFile(new PasteFile("information", b.toString()));
        try {
            String file;
            if (Files.size(logFile.toPath()) > 14000000L) {
                file = "latest.log is larger than 14 MB. Not uploading.";
            }
            else {
                file = readFile(logFile, true);
            }
            incendoPaster.addFile(new PasteFile("latest.log", file));
        }
        catch (final IOException ex) {}
        if (extraFiles != null) {
            for (final File f : extraFiles) {
                incendoPaster.addFile(f);
            }
        }
        String rawResponse;
        try {
            rawResponse = incendoPaster.upload();
        }
        catch (final Throwable throwable) {
            throw new IOException(String.format("Failed to upload files: %s", throwable.getMessage()), throwable);
        }
        final JsonObject jsonObject = new JsonParser().parse(rawResponse).getAsJsonObject();
        if (jsonObject.has("created")) {
            final String pasteId = jsonObject.get("paste_id").getAsString();
            return String.format("https://athion.net/ISPaster/paste/view/%s", pasteId);
        }
        throw new IOException(String.format("Failed to upload files: %s", jsonObject.get("response").getAsString()));
    }
    
    private static String readFile(final File file, final boolean cleanIPs) throws IOException {
        final StringBuilder content = new StringBuilder();
        final List<String> lines = new ArrayList<String>();
        try (final BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }
        for (int i = Math.max(0, lines.size() - 1000); i < lines.size(); ++i) {
            content.append(lines.get(i)).append("\n");
        }
        String contentStr = content.toString();
        if (cleanIPs) {
            contentStr = contentStr.replaceAll("\\b(1?[0-9]{1,2}|2[0-4][0-9]|25[0-5])\\.(1?[0-9]{1,2}|2[0-4][0-9]|25[0-5])\\.(1?[0-9]{1,2}|2[0-4][0-9]|25[0-5])\\.(1?[0-9]{1,2}|2[0-4][0-9]|25[0-5])\\b", "*");
        }
        return contentStr;
    }
    
    public final Collection<PasteFile> getFiles() {
        return Collections.unmodifiableCollection((Collection<? extends PasteFile>)this.files);
    }
    
    public void addFile(final File file) throws IOException {
        this.addFile(file, null);
    }
    
    public void addFile(final File file, @Nullable final String name) throws IOException {
        final String fileName = (name != null) ? name : file.getName();
        final boolean cleanIPS = fileName.endsWith(".log") || fileName.endsWith(".txt") || !fileName.contains(".");
        this.addFile(new PasteFile(fileName, readFile(file, cleanIPS)));
    }
    
    public void addFile(final PasteFile file) {
        if (file == null) {
            throw new IllegalArgumentException("File cannot be null");
        }
        for (final PasteFile pasteFile : this.files) {
            if (pasteFile.fileName.equalsIgnoreCase(file.getFileName())) {
                throw new IllegalArgumentException(String.format("Found duplicate file with name %s", file.getFileName()));
            }
        }
        this.files.add(file);
    }
    
    private String toJsonString() {
        final StringBuilder builder = new StringBuilder("{\n");
        builder.append("\"paste_application\": \"").append(this.pasteApplication).append("\",\n\"files\": \"");
        Iterator<PasteFile> fileIterator = this.files.iterator();
        while (fileIterator.hasNext()) {
            final PasteFile file = fileIterator.next();
            builder.append(file.getFileName());
            if (fileIterator.hasNext()) {
                builder.append(",");
            }
        }
        builder.append("\",\n");
        fileIterator = this.files.iterator();
        while (fileIterator.hasNext()) {
            final PasteFile file = fileIterator.next();
            builder.append("\"file-").append(file.getFileName()).append("\": \"").append(file.getContent().replaceAll("\"", "\\\\\"")).append("\"");
            if (fileIterator.hasNext()) {
                builder.append(",\n");
            }
        }
        builder.append("\n}");
        return builder.toString();
    }
    
    public final String upload() throws Throwable {
        final URL url = new URL("https://athion.net/ISPaster/paste/upload");
        final URLConnection connection = url.openConnection();
        final HttpURLConnection httpURLConnection = (HttpURLConnection)connection;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        final byte[] content = this.toJsonString().getBytes(Charsets.UTF_8);
        httpURLConnection.setFixedLengthStreamingMode(content.length);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "*/*");
        httpURLConnection.connect();
        try (final OutputStream stream = httpURLConnection.getOutputStream()) {
            stream.write(content);
        }
        if (!httpURLConnection.getResponseMessage().contains("OK")) {
            throw new IllegalStateException(String.format("Server returned status: %d %s", httpURLConnection.getResponseCode(), httpURLConnection.getResponseMessage()));
        }
        final StringBuilder input = new StringBuilder();
        try (final BufferedReader inputStream = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()))) {
            String line;
            while ((line = inputStream.readLine()) != null) {
                input.append(line).append("\n");
            }
        }
        return input.toString();
    }
    
    static {
        VALID_APPLICATIONS = Arrays.asList("plotsquared", "fastasyncworldedit", "incendopermissions", "kvantum");
    }
    
    public static class PasteFile
    {
        private final String fileName;
        private final String content;
        
        public PasteFile(final String fileName, final String content) {
            if (fileName == null || fileName.isEmpty()) {
                throw new IllegalArgumentException("file name cannot be null, nor empty");
            }
            if (content == null || content.isEmpty()) {
                throw new IllegalArgumentException("content cannot be null, nor empty");
            }
            this.fileName = fileName;
            this.content = content;
        }
        
        public String getFileName() {
            return this.fileName;
        }
        
        public String getContent() {
            return this.content;
        }
    }
}
