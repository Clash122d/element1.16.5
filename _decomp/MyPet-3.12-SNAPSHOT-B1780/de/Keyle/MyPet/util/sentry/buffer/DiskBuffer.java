// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.buffer;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.io.File;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class DiskBuffer implements Buffer
{
    public static final String FILE_SUFFIX = ".sentry-event";
    private static final Logger logger;
    private int maxEvents;
    private final File bufferDir;
    
    public DiskBuffer(final File bufferDir, final int maxEvents) {
        this.bufferDir = bufferDir;
        this.maxEvents = maxEvents;
        final String errMsg = "Could not create or write to disk buffer dir: " + bufferDir.getAbsolutePath();
        try {
            bufferDir.mkdirs();
            if (!bufferDir.isDirectory() || !bufferDir.canWrite()) {
                throw new RuntimeException(errMsg);
            }
        }
        catch (final RuntimeException e) {
            throw new RuntimeException(errMsg, e);
        }
        DiskBuffer.logger.debug(Integer.toString(this.getNumStoredEvents()) + " stored events found in dir: " + bufferDir.getAbsolutePath());
    }
    
    @Override
    public void add(final Event event) {
        if (this.getNumStoredEvents() >= this.maxEvents) {
            DiskBuffer.logger.warn("Not adding Event because at least " + Integer.toString(this.maxEvents) + " events are already stored: " + event.getId());
            return;
        }
        final File eventFile = new File(this.bufferDir.getAbsolutePath(), event.getId().toString() + ".sentry-event");
        if (eventFile.exists()) {
            DiskBuffer.logger.trace("Not adding Event to offline storage because it already exists: " + eventFile.getAbsolutePath());
            return;
        }
        DiskBuffer.logger.debug("Adding Event to offline storage: " + eventFile.getAbsolutePath());
        try (final FileOutputStream fileOutputStream = new FileOutputStream(eventFile);
             final ObjectOutputStream objectOutputStream = new ObjectOutputStream(fileOutputStream)) {
            objectOutputStream.writeObject(event);
        }
        catch (final IOException | RuntimeException e) {
            DiskBuffer.logger.error("Error writing Event to offline storage: " + event.getId(), e);
        }
        DiskBuffer.logger.debug(Integer.toString(this.getNumStoredEvents()) + " stored events are now in dir: " + this.bufferDir.getAbsolutePath());
    }
    
    @Override
    public void discard(final Event event) {
        final File eventFile = new File(this.bufferDir, event.getId().toString() + ".sentry-event");
        if (eventFile.exists()) {
            DiskBuffer.logger.debug("Discarding Event from offline storage: " + eventFile.getAbsolutePath());
            if (!eventFile.delete()) {
                DiskBuffer.logger.warn("Failed to delete Event: " + eventFile.getAbsolutePath());
            }
        }
    }
    
    private Event fileToEvent(final File eventFile) {
        Object eventObj;
        try (final FileInputStream fileInputStream = new FileInputStream(new File(eventFile.getAbsolutePath()));
             final ObjectInputStream ois = new ObjectInputStream(fileInputStream)) {
            eventObj = ois.readObject();
        }
        catch (final FileNotFoundException e) {
            return null;
        }
        catch (final IOException | ClassNotFoundException | RuntimeException e2) {
            DiskBuffer.logger.error("Error reading Event file: " + eventFile.getAbsolutePath(), e2);
            if (!eventFile.delete()) {
                DiskBuffer.logger.warn("Failed to delete Event: " + eventFile.getAbsolutePath());
            }
            return null;
        }
        try {
            return (Event)eventObj;
        }
        catch (final RuntimeException e3) {
            DiskBuffer.logger.error("Error casting Object to Event: " + eventFile.getAbsolutePath(), e3);
            if (!eventFile.delete()) {
                DiskBuffer.logger.warn("Failed to delete Event: " + eventFile.getAbsolutePath());
            }
            return null;
        }
    }
    
    private Event getNextEvent(final Iterator<File> files) {
        while (files.hasNext()) {
            final File file = files.next();
            if (!file.getAbsolutePath().endsWith(".sentry-event")) {
                continue;
            }
            final Event event = this.fileToEvent(file);
            if (event != null) {
                return event;
            }
        }
        return null;
    }
    
    @Override
    public Iterator<Event> getEvents() {
        final File[] fileArray = this.bufferDir.listFiles();
        if (fileArray == null) {
            return Collections.emptyList().iterator();
        }
        final Iterator<File> files = Arrays.asList(fileArray).iterator();
        return new Iterator<Event>() {
            private Event next = DiskBuffer.this.getNextEvent(files);
            
            @Override
            public boolean hasNext() {
                return this.next != null;
            }
            
            @Override
            public Event next() {
                final Event toReturn = this.next;
                this.next = DiskBuffer.this.getNextEvent(files);
                return toReturn;
            }
            
            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }
    
    private int getNumStoredEvents() {
        int count = 0;
        for (final File file : this.bufferDir.listFiles()) {
            if (file.getAbsolutePath().endsWith(".sentry-event")) {
                ++count;
            }
        }
        return count;
    }
    
    static {
        logger = LoggerFactory.getLogger(DiskBuffer.class);
    }
}
