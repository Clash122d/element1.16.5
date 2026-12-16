// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.marshaller.gson;

import java.util.TimeZone;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.UUID;
import de.Keyle.MyPet.util.sentry.event.Breadcrumb;
import java.util.List;
import de.Keyle.MyPet.util.sentry.event.Sdk;
import de.Keyle.MyPet.util.gson.JsonArray;
import java.util.Iterator;
import java.util.Collection;
import de.Keyle.MyPet.util.sentry.util.Util;
import java.io.IOException;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.JsonObject;
import java.util.zip.GZIPOutputStream;
import java.io.OutputStream;
import de.Keyle.MyPet.util.sentry.event.Event;
import java.util.HashMap;
import de.Keyle.MyPet.util.gson.GsonBuilder;
import de.Keyle.MyPet.util.sentry.marshaller.gson.bindings.InterfaceBinding;
import de.Keyle.MyPet.util.sentry.event.interfaces.SentryInterface;
import java.util.Map;
import de.Keyle.MyPet.util.gson.Gson;
import java.text.DateFormat;
import de.Keyle.MyPet.util.sentry.marshaller.Marshaller;

public class GsonMarshaller implements Marshaller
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
    public static final String EXTRA = "extra";
    public static final String CHECKSUM = "checksum";
    public static final int DEFAULT_MAX_MESSAGE_LENGTH = 1000;
    private static final ThreadLocal<DateFormat> ISO_FORMAT;
    private final Gson gson;
    private final Map<Class<? extends SentryInterface>, InterfaceBinding<?>> interfaceBindings;
    private boolean compression;
    private final int maxMessageLength;
    
    public GsonMarshaller(final int maxMessageLength) {
        this.gson = new GsonBuilder().serializeNulls().create();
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
        try {
            final JsonObject json = new JsonObject();
            this.writeContent(json, event);
            destination.write(this.gson.toJson(json).getBytes());
        }
        catch (final IOException e) {
            System.err.println("An exception occurred while serialising the event.");
            e.printStackTrace();
            try {
                destination.close();
            }
            catch (final IOException e) {
                System.err.println("An exception occurred while serialising the event.");
                e.printStackTrace();
            }
        }
        finally {
            try {
                destination.close();
            }
            catch (final IOException e2) {
                System.err.println("An exception occurred while serialising the event.");
                e2.printStackTrace();
            }
        }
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
    
    private void writeContent(final JsonObject generator, final Event event) throws IOException {
        generator.addProperty("event_id", this.formatId(event.getId()));
        generator.addProperty("message", Util.trimString(event.getMessage(), this.maxMessageLength));
        generator.addProperty("timestamp", GsonMarshaller.ISO_FORMAT.get().format(event.getTimestamp()));
        generator.addProperty("level", this.formatLevel(event.getLevel()));
        generator.addProperty("logger", event.getLogger());
        generator.addProperty("platform", event.getPlatform());
        generator.addProperty("culprit", event.getCulprit());
        generator.addProperty("transaction", event.getTransaction());
        generator.add("sdk", this.writeSdk(event.getSdk()));
        generator.add("tags", this.writeTags(event.getTags()));
        generator.add("breadcrumbs", this.writeBreadcumbs(event.getBreadcrumbs()));
        generator.add("contexts", this.writeContexts(event.getContexts()));
        generator.addProperty("server_name", event.getServerName());
        generator.addProperty("release", event.getRelease());
        generator.addProperty("dist", event.getDist());
        generator.addProperty("environment", event.getEnvironment());
        generator.add("extra", this.writeExtras(event.getExtra()));
        generator.add("fingerprint", this.writeCollection(event.getFingerprint()));
        generator.addProperty("checksum", event.getChecksum());
        this.writeInterfaces(generator, event.getSentryInterfaces());
    }
    
    private void writeInterfaces(final JsonObject generator, final Map<String, SentryInterface> sentryInterfaces) throws IOException {
        for (final Map.Entry<String, SentryInterface> interfaceEntry : sentryInterfaces.entrySet()) {
            final SentryInterface sentryInterface = interfaceEntry.getValue();
            if (this.interfaceBindings.containsKey(sentryInterface.getClass())) {
                final JsonElement interfaceData = this.getInterfaceBinding(sentryInterface).writeInterface(interfaceEntry.getValue());
                generator.add(interfaceEntry.getKey(), interfaceData);
            }
            else {
                System.err.println("Couldn't parse the content of '" + interfaceEntry.getKey() + "' provided in " + sentryInterface + ".");
            }
        }
    }
    
    private <T extends SentryInterface> InterfaceBinding<? super T> getInterfaceBinding(final T sentryInterface) {
        return (InterfaceBinding)this.interfaceBindings.get(sentryInterface.getClass());
    }
    
    private JsonObject writeExtras(final Map<String, Object> extras) {
        final JsonObject generator = new JsonObject();
        for (final Map.Entry<String, Object> extra : extras.entrySet()) {
            generator.addProperty(extra.getKey(), extra.getValue().toString());
        }
        return generator;
    }
    
    private JsonArray writeCollection(final Collection<String> value) {
        final JsonArray generator = new JsonArray();
        if (value != null && !value.isEmpty()) {
            for (final String element : value) {
                generator.add(element);
            }
        }
        return generator;
    }
    
    private JsonObject writeSdk(final Sdk sdk) {
        final JsonObject generator = new JsonObject();
        generator.addProperty("name", sdk.getName() + "-gson");
        generator.addProperty("version", sdk.getVersion());
        if (sdk.getIntegrations() != null && !sdk.getIntegrations().isEmpty()) {
            final JsonArray integrations = new JsonArray();
            for (final String integration : sdk.getIntegrations()) {
                integrations.add(integration);
            }
            generator.add("integrations", integrations);
        }
        return generator;
    }
    
    private JsonObject writeTags(final Map<String, String> tags) throws IOException {
        final JsonObject generator = new JsonObject();
        for (final Map.Entry<String, String> tag : tags.entrySet()) {
            generator.addProperty(tag.getKey(), tag.getValue());
        }
        return generator;
    }
    
    private JsonObject writeBreadcumbs(final List<Breadcrumb> breadcrumbs) {
        final JsonObject generator = new JsonObject();
        if (breadcrumbs.isEmpty()) {
            return generator;
        }
        final JsonArray values = new JsonArray();
        for (final Breadcrumb breadcrumb : breadcrumbs) {
            final JsonObject breadcrumbObject = new JsonObject();
            breadcrumbObject.addProperty("timestamp", breadcrumb.getTimestamp().getTime() / 1000L);
            if (breadcrumb.getType() != null) {
                breadcrumbObject.addProperty("type", breadcrumb.getType().getValue());
            }
            if (breadcrumb.getLevel() != null) {
                breadcrumbObject.addProperty("level", breadcrumb.getLevel().getValue());
            }
            if (breadcrumb.getMessage() != null) {
                breadcrumbObject.addProperty("message", breadcrumb.getMessage());
            }
            if (breadcrumb.getCategory() != null) {
                breadcrumbObject.addProperty("category", breadcrumb.getCategory());
            }
            if (breadcrumb.getData() != null && !breadcrumb.getData().isEmpty()) {
                final JsonObject data = new JsonObject();
                for (final Map.Entry<String, String> entry : breadcrumb.getData().entrySet()) {
                    data.addProperty(entry.getKey(), entry.getValue());
                }
                breadcrumbObject.add("data", data);
            }
        }
        generator.add("values", values);
        return generator;
    }
    
    public static void writeObject(final JsonObject jsonObject, final String key, final Object value) {
        if (value == null) {
            jsonObject.addProperty(key, (String)null);
        }
        else if (value instanceof Number) {
            jsonObject.addProperty(key, (Number)value);
        }
        else if (value instanceof Boolean) {
            jsonObject.addProperty(key, (Boolean)value);
        }
        else {
            jsonObject.addProperty(key, String.valueOf(value));
        }
    }
    
    private JsonObject writeContexts(final Map<String, Map<String, Object>> contexts) {
        final JsonObject generator = new JsonObject();
        for (final Map.Entry<String, Map<String, Object>> contextEntry : contexts.entrySet()) {
            final JsonObject context = new JsonObject();
            for (final Map.Entry<String, Object> innerContextEntry : contextEntry.getValue().entrySet()) {
                writeObject(context, innerContextEntry.getKey(), innerContextEntry.getValue());
            }
            generator.add(contextEntry.getKey(), context);
        }
        return generator;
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
                System.err.println("The level '{}' isn't supported, this should NEVER happen, contact Sentry developers -> " + level.name());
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
        ISO_FORMAT = ThreadLocal.withInitial(() -> {
            final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.ENGLISH);
            dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            return dateFormat;
        });
    }
}
