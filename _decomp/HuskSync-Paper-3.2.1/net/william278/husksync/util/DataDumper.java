// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.util;

import java.util.Locale;
import java.time.format.DateTimeFormatter;
import java.util.StringJoiner;
import java.io.File;
import java.io.IOException;
import java.io.FileWriter;
import java.net.URLEncoder;
import net.william278.husksync.libraries.gson.JsonObject;
import java.io.OutputStream;
import java.util.logging.Level;
import net.william278.husksync.libraries.gson.JsonParser;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.net.HttpURLConnection;
import java.net.URL;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.user.User;
import net.william278.husksync.data.DataSnapshot;
import net.william278.husksync.HuskSync;

public class DataDumper
{
    private static final String LOGS_SITE_ENDPOINT = "https://api.mclo.gs/1/log";
    private final HuskSync plugin;
    private final DataSnapshot.Packed snapshot;
    private final User user;
    
    private DataDumper(@NotNull final DataSnapshot.Packed snapshot, @NotNull final User user, @NotNull final HuskSync implementor) {
        this.snapshot = snapshot;
        this.user = user;
        this.plugin = implementor;
    }
    
    public static DataDumper create(@NotNull final DataSnapshot.Packed dataSnapshot, @NotNull final User user, @NotNull final HuskSync plugin) {
        return new DataDumper(dataSnapshot, user, plugin);
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.snapshot.asJson(this.plugin);
    }
    
    @NotNull
    public String toWeb() {
        try {
            final URL url = new URL("https://api.mclo.gs/1/log");
            final HttpURLConnection connection = (HttpURLConnection)url.openConnection();
            connection.setRequestMethod("POST");
            connection.setDoOutput(true);
            final byte[] messageBody = this.getWebContentField().getBytes(StandardCharsets.UTF_8);
            final int messageLength = messageBody.length;
            connection.setFixedLengthStreamingMode(messageLength);
            connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded; charset=UTF-8");
            connection.connect();
            try (final OutputStream messageOutputStream = connection.getOutputStream()) {
                messageOutputStream.write(messageBody);
            }
            if (connection.getResponseCode() == 200) {
                try (final BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()))) {
                    final StringBuilder response = new StringBuilder();
                    String line;
                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }
                    final JsonObject responseJson = JsonParser.parseString(response.toString()).getAsJsonObject();
                    if (responseJson.has("url")) {
                        final String asString = responseJson.get("url").getAsString();
                        reader.close();
                        return asString;
                    }
                    return "(Failed to get URL from response)";
                }
            }
            return "(Failed to upload to logs site, got: " + connection.getResponseCode();
        }
        catch (final Throwable e) {
            this.plugin.log(Level.SEVERE, "Failed to upload data to logs site", e);
            return "(Failed to upload to logs site)";
        }
    }
    
    @NotNull
    private String getWebContentField() {
        return "content=" + URLEncoder.encode(this.toString(), StandardCharsets.UTF_8);
    }
    
    @NotNull
    public String toFile() throws IOException {
        final File filePath = this.getFilePath();
        try (final FileWriter writer = new FileWriter(filePath, StandardCharsets.UTF_8, false)) {
            writer.write(this.toString());
        }
        catch (final IOException e) {
            throw new IOException("Failed to write data to file", e);
        }
        return "~/plugins/HuskSync/dumps/" + filePath.getName();
    }
    
    @NotNull
    private File getFilePath() throws IOException {
        return new File(this.getDumpsFolder(), this.getFileName());
    }
    
    @NotNull
    private File getDumpsFolder() throws IOException {
        final File dumpsFolder = new File(this.plugin.getDataFolder(), "dumps");
        if (!dumpsFolder.exists() && !dumpsFolder.mkdirs()) {
            throw new IOException("Failed to create user data dumps folder");
        }
        return dumpsFolder;
    }
    
    @NotNull
    private String getFileName() {
        return String.valueOf(new StringJoiner("_").add(this.user.getUsername()).add(this.snapshot.getTimestamp().format(DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss"))).add(this.snapshot.getSaveCause().name().toLowerCase(Locale.ENGLISH)).add(this.snapshot.getShortId())) + ".json";
    }
}
