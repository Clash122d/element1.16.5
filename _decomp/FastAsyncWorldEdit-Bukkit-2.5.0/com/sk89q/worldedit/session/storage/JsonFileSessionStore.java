// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.session.storage;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import com.google.gson.JsonIOException;
import java.io.Writer;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.FileNotFoundException;
import com.google.gson.JsonParseException;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import com.sk89q.worldedit.util.io.Closer;
import com.sk89q.worldedit.LocalSession;
import java.util.UUID;
import com.google.gson.GsonBuilder;
import com.sk89q.worldedit.util.gson.GsonUtil;
import com.google.common.base.Preconditions;
import java.io.File;
import com.google.gson.Gson;
import org.apache.logging.log4j.Logger;

public class JsonFileSessionStore implements SessionStore
{
    private static final Logger LOGGER;
    private final Gson gson;
    private final File dir;
    
    public JsonFileSessionStore(final File dir) {
        Preconditions.checkNotNull((Object)dir);
        if (!dir.isDirectory() && !dir.mkdirs()) {
            JsonFileSessionStore.LOGGER.warn("Failed to create directory '" + dir.getPath() + "' for sessions");
        }
        this.dir = dir;
        final GsonBuilder builder = GsonUtil.createBuilder();
        this.gson = builder.create();
    }
    
    private File getPath(final UUID id) {
        Preconditions.checkNotNull((Object)id);
        return new File(this.dir, id + ".json");
    }
    
    @Override
    public LocalSession load(final UUID id) throws IOException {
        final File file = this.getPath(id);
        try (final Closer closer = Closer.create()) {
            final FileReader fr = closer.register(new FileReader(file));
            final BufferedReader br = closer.register(new BufferedReader(fr));
            LocalSession session = (LocalSession)this.gson.fromJson((Reader)br, (Class)LocalSession.class);
            if (session == null) {
                JsonFileSessionStore.LOGGER.warn("Loaded a null session from {}, creating new session", (Object)file);
                if (!file.delete()) {
                    JsonFileSessionStore.LOGGER.warn("Failed to delete corrupted session {}", (Object)file);
                }
                session = new LocalSession();
            }
            return session;
        }
        catch (final JsonParseException e) {
            throw new IOException((Throwable)e);
        }
        catch (final FileNotFoundException e2) {
            return new LocalSession();
        }
    }
    
    @Override
    public void save(final UUID id, final LocalSession session) throws IOException {
        Preconditions.checkNotNull((Object)session);
        final File finalFile = this.getPath(id);
        final File tempFile = new File(finalFile.getParentFile(), finalFile.getName() + ".tmp");
        try (final Closer closer = Closer.create()) {
            final FileWriter fr = closer.register(new FileWriter(tempFile));
            final BufferedWriter bw = closer.register(new BufferedWriter(fr));
            this.gson.toJson((Object)session, (Appendable)bw);
        }
        catch (final JsonIOException e) {
            throw new IOException((Throwable)e);
        }
        if (finalFile.exists() && !finalFile.delete()) {
            JsonFileSessionStore.LOGGER.warn("Failed to delete " + finalFile.getPath() + " so the .tmp file can replace it");
        }
        if (tempFile.length() == 0L) {
            throw new IllegalStateException("Gson wrote zero bytes");
        }
        if (!tempFile.renameTo(finalFile)) {
            JsonFileSessionStore.LOGGER.warn("Failed to rename temporary session file to " + finalFile.getPath());
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
