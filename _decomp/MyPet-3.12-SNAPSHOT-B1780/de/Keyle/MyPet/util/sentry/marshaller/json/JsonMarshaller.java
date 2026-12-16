// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.json;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.util.Locale;
import java.util.UUID;
import java.text.SimpleDateFormat;
import java.util.TimeZone;
import de.Keyle.MyPet.util.sentry.event.Breadcrumb;
import java.util.List;
import de.Keyle.MyPet.util.sentry.event.Sdk;
import java.util.Iterator;
import java.util.Collection;
import de.Keyle.MyPet.util.sentry.util.Util;
import com.fasterxml.jackson.core.JsonGenerator;
import java.io.IOException;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.util.HashMap;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.util.Map;
import com.fasterxml.jackson.core.JsonFactory;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;
import java.text.DateFormat;
import de.Keyle.MyPet.util.sentry.marshaller.Marshaller;

public class JsonMarshaller implements Marshaller
{
    public static final String EVENT_ID = "event_id";
    public static final String MESSAGE = "message";
    public static final String TIMESTAMP = "timestamp";
    public static final String LEVEL = "level";
    public static final String LOGGER = "logger";
    public static final String PLATFORM = "platform";
    public static final String CULPRIT = "culprit";
    public static final String TRANSACTION = "transaction";
    public static final String SDK = "sdk";
    public static final String TAGS = "tags";
    public static final String BREADCRUMBS = "breadcrumbs";
    public static final String CONTEXTS = "contexts";
    public static final String SERVER_NAME = "server_name";
    public static final String RELEASE = "release";
    public static final String DIST = "dist";
    public static final String ENVIRONMENT = "environment";
    public static final String FINGERPRINT = "fingerprint";
    public static final String MODULES = "modules";
    public static final String EXTRA = "extra";
    public static final String CHECKSUM = "checksum";
    public static final int DEFAULT_MAX_MESSAGE_LENGTH = 1000;
    private static final ThreadLocal<DateFormat> ISO_FORMAT;
    private static final Logger logger;
    private final JsonFactory jsonFactory;
    private final Map<Class<? extends SentryInterface>, InterfaceBinding<?>> interfaceBindings;
    private boolean compression;
    private final int maxMessageLength;
    
    public JsonMarshaller() {
        this(1000);
    }
    
    public JsonMarshaller(final int maxMessageLength) {
        this.jsonFactory = new JsonFactory();
        this.interfaceBindings = new HashMap<Class<? extends SentryInterface>, InterfaceBinding<?>>();
        this.compression = true;
        this.maxMessageLength = maxMessageLength;
    }
    
    @Override
    public void marshall(final Event event, OutputStream destination) throws IOException {
        destination = new UncloseableOutputStream(destination);
        if (this.compression) {
            destination = new GZIPOutputStream(destination);
        }
        try (final JsonGenerator generator = this.createJsonGenerator(destination)) {
            this.writeContent(generator, event);
        }
        catch (final IOException e) {
            JsonMarshaller.logger.error("An exception occurred while serialising the event.", e);
            try {
                destination.close();
            }
            catch (final IOException e) {
                JsonMarshaller.logger.error("An exception occurred while serialising the event.", e);
            }
        }
        finally {
            try {
                destination.close();
            }
            catch (final IOException e2) {
                JsonMarshaller.logger.error("An exception occurred while serialising the event.", e2);
            }
        }
    }
    
    protected JsonGenerator createJsonGenerator(final OutputStream destination) throws IOException {
        return new SentryJsonGenerator(this.jsonFactory.createGenerator(destination));
    }
    
    @Override
    public String getContentType() {
        return "application/json";
    }
    
    @Override
    public String getContentEncoding() {
        if (this.isCompressed()) {
            return "gzip";
        }
        return null;
    }
    
    private void writeContent(final JsonGenerator generator, final Event event) throws IOException {
        generator.writeStartObject();
        generator.writeStringField("event_id", this.formatId(event.getId()));
        generator.writeStringField("message", Util.trimString(event.getMessage(), this.maxMessageLength));
        generator.writeStringField("timestamp", JsonMarshaller.ISO_FORMAT.get().format(event.getTimestamp()));
        generator.writeStringField("level", this.formatLevel(event.getLevel()));
        generator.writeStringField("logger", event.getLogger());
        generator.writeStringField("platform", event.getPlatform());
        generator.writeStringField("culprit", event.getCulprit());
        generator.writeStringField("transaction", event.getTransaction());
        this.writeSdk(generator, event.getSdk());
        this.writeTags(generator, event.getTags());
        this.writeBreadcumbs(generator, event.getBreadcrumbs());
        this.writeContexts(generator, event.getContexts());
        generator.writeStringField("server_name", event.getServerName());
        generator.writeStringField("release", event.getRelease());
        generator.writeStringField("dist", event.getDist());
        generator.writeStringField("environment", event.getEnvironment());
        this.writeExtras(generator, event.getExtra());
        this.writeCollection(generator, "fingerprint", event.getFingerprint());
        generator.writeStringField("checksum", event.getChecksum());
        this.writeInterfaces(generator, event.getSentryInterfaces());
        generator.writeEndObject();
    }
    
    private void writeInterfaces(final JsonGenerator generator, final Map<String, SentryInterface> sentryInterfaces) throws IOException {
        for (final Map.Entry<String, SentryInterface> interfaceEntry : sentryInterfaces.entrySet()) {
            final SentryInterface sentryInterface = interfaceEntry.getValue();
            if (this.interfaceBindings.containsKey(sentryInterface.getClass())) {
                generator.writeFieldName((String)interfaceEntry.getKey());
                this.getInterfaceBinding(sentryInterface).writeInterface(generator, interfaceEntry.getValue());
            }
            else {
                JsonMarshaller.logger.error("Couldn't parse the content of '{}' provided in {}.", interfaceEntry.getKey(), sentryInterface);
            }
        }
    }
    
    private <T extends SentryInterface> InterfaceBinding<? super T> getInterfaceBinding(final T sentryInterface) {
        return (InterfaceBinding)this.interfaceBindings.get(sentryInterface.getClass());
    }
    
    private void writeExtras(final JsonGenerator generator, final Map<String, Object> extras) throws IOException {
        generator.writeObjectFieldStart("extra");
        for (final Map.Entry<String, Object> extra : extras.entrySet()) {
            generator.writeFieldName((String)extra.getKey());
            generator.writeObject(extra.getValue());
        }
        generator.writeEndObject();
    }
    
    private void writeCollection(final JsonGenerator generator, final String name, final Collection<String> value) throws IOException {
        if (value != null && !value.isEmpty()) {
            generator.writeArrayFieldStart(name);
            for (final String element : value) {
                generator.writeString(element);
            }
            generator.writeEndArray();
        }
    }
    
    private void writeSdk(final JsonGenerator generator, final Sdk sdk) throws IOException {
        generator.writeObjectFieldStart("sdk");
        generator.writeStringField("name", sdk.getName());
        generator.writeStringField("version", sdk.getVersion());
        if (sdk.getIntegrations() != null && !sdk.getIntegrations().isEmpty()) {
            generator.writeArrayFieldStart("integrations");
            for (final String integration : sdk.getIntegrations()) {
                generator.writeString(integration);
            }
            generator.writeEndArray();
        }
        generator.writeEndObject();
    }
    
    private void writeTags(final JsonGenerator generator, final Map<String, String> tags) throws IOException {
        generator.writeObjectFieldStart("tags");
        for (final Map.Entry<String, String> tag : tags.entrySet()) {
            generator.writeStringField((String)tag.getKey(), (String)tag.getValue());
        }
        generator.writeEndObject();
    }
    
    private void writeBreadcumbs(final JsonGenerator generator, final List<Breadcrumb> breadcrumbs) throws IOException {
        if (breadcrumbs.isEmpty()) {
            return;
        }
        generator.writeObjectFieldStart("breadcrumbs");
        generator.writeArrayFieldStart("values");
        for (final Breadcrumb breadcrumb : breadcrumbs) {
            generator.writeStartObject();
            final TimeZone tz = TimeZone.getTimeZone("UTC");
            final DateFormat df = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
            df.setTimeZone(tz);
            generator.writeStringField("timestamp", df.format(breadcrumb.getTimestamp()));
            if (breadcrumb.getType() != null) {
                generator.writeStringField("type", breadcrumb.getType().getValue());
            }
            if (breadcrumb.getLevel() != null) {
                generator.writeStringField("level", breadcrumb.getLevel().getValue());
            }
            if (breadcrumb.getMessage() != null) {
                generator.writeStringField("message", breadcrumb.getMessage());
            }
            if (breadcrumb.getCategory() != null) {
                generator.writeStringField("category", breadcrumb.getCategory());
            }
            if (breadcrumb.getData() != null && !breadcrumb.getData().isEmpty()) {
                generator.writeObjectFieldStart("data");
                for (final Map.Entry<String, String> entry : breadcrumb.getData().entrySet()) {
                    generator.writeStringField((String)entry.getKey(), (String)entry.getValue());
                }
                generator.writeEndObject();
            }
            generator.writeEndObject();
        }
        generator.writeEndArray();
        generator.writeEndObject();
    }
    
    private void writeContexts(final JsonGenerator generator, final Map<String, Map<String, Object>> contexts) throws IOException {
        if (contexts.isEmpty()) {
            return;
        }
        generator.writeObjectFieldStart("contexts");
        for (final Map.Entry<String, Map<String, Object>> contextEntry : contexts.entrySet()) {
            generator.writeObjectFieldStart((String)contextEntry.getKey());
            for (final Map.Entry<String, Object> innerContextEntry : contextEntry.getValue().entrySet()) {
                generator.writeObjectField((String)innerContextEntry.getKey(), innerContextEntry.getValue());
            }
            generator.writeEndObject();
        }
        generator.writeEndObject();
    }
    
    private String formatId(final UUID id) {
        return id.toString().replaceAll("-", "");
    }
    
    private String formatLevel(final Event.Level level) {
        if (level == null) {
            return null;
        }
        switch (level) {
            case DEBUG: {
                return "debug";
            }
            case FATAL: {
                return "fatal";
            }
            case WARNING: {
                return "warning";
            }
            case INFO: {
                return "info";
            }
            case ERROR: {
                return "error";
            }
            default: {
                JsonMarshaller.logger.error("The level '{}' isn't supported, this should NEVER happen, contact Sentry developers", level.name());
                return null;
            }
        }
    }
    
    public <T extends SentryInterface, F extends T> void addInterfaceBinding(final Class<F> sentryInterfaceClass, final InterfaceBinding<T> binding) {
        this.interfaceBindings.put(sentryInterfaceClass, binding);
    }
    
    public void setCompression(final boolean compression) {
        this.compression = compression;
    }
    
    public boolean isCompressed() {
        return this.compression;
    }
    
    static {
        ISO_FORMAT = new ThreadLocal<DateFormat>() {
            @Override
            protected DateFormat initialValue() {
                final DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
                dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                return dateFormat;
            }
        };
        logger = LoggerFactory.getLogger(JsonMarshaller.class);
    }
}
