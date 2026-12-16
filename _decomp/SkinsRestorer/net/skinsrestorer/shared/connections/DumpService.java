// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections;

import net.skinsrestorer.shadow.configme.SettingsManagerImpl;
import java.lang.reflect.Field;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shadow.google.gson.GsonBuilder;
import net.skinsrestorer.api.exception.DataRequestException;
import java.io.IOException;
import net.skinsrestorer.shared.connections.http.HttpResponse;
import java.util.Iterator;
import net.skinsrestorer.shared.connections.responses.BytebinResponse;
import java.util.Collections;
import net.skinsrestorer.shared.info.PlatformInfo;
import net.skinsrestorer.shared.info.EnvironmentInfo;
import net.skinsrestorer.shared.connections.requests.DumpInfo;
import net.skinsrestorer.shadow.google.gson.JsonElement;
import net.skinsrestorer.shared.config.APIConfig;
import net.skinsrestorer.shadow.configme.properties.Property;
import net.skinsrestorer.shadow.google.gson.JsonObject;
import net.skinsrestorer.shared.plugin.SRServerPlugin;
import java.util.Optional;
import net.skinsrestorer.shadow.google.gson.Gson;
import net.skinsrestorer.shared.connections.http.HttpClient;
import net.skinsrestorer.shadow.injector.Injector;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import net.skinsrestorer.shared.plugin.SRPlugin;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.configme.configurationdata.ConfigurationData;
import net.skinsrestorer.shadow.configme.SettingsManager;
import java.util.function.Function;
import java.net.URI;

public class DumpService
{
    private static final URI BYTEBIN_ENDPOINT;
    private static final Function<SettingsManager, ConfigurationData> DATA_EXTRACTOR;
    private final SRLogger logger;
    private final SRPlugin plugin;
    private final SRPlatformAdapter<?, ?> adapter;
    private final Injector injector;
    private final HttpClient httpClient;
    private final SettingsManager settingsManager;
    private final Gson gson;
    
    public Optional<String> dump() throws IOException, DataRequestException {
        final SRServerPlugin serverPlugin = this.injector.getIfAvailable(SRServerPlugin.class);
        Boolean proxyMode;
        if (serverPlugin == null) {
            proxyMode = null;
        }
        else {
            proxyMode = serverPlugin.isProxyMode();
        }
        final ConfigurationData configurationData = DumpService.DATA_EXTRACTOR.apply(this.settingsManager);
        final JsonObject configMap = new JsonObject();
        for (final Property<?> key : configurationData.getProperties()) {
            if (!key.getPath().startsWith("database.")) {
                if (key.getPath().equals(APIConfig.MINESKIN_API_KEY.getPath())) {
                    continue;
                }
                final String[] split = key.getPath().split("\\.");
                JsonObject jsonObject = configMap;
                final String keyName = split[split.length - 1];
                if (split.length > 1) {
                    for (int i = 0; i < split.length - 1; ++i) {
                        if (!jsonObject.has(split[i])) {
                            jsonObject.add(split[i], new JsonObject());
                        }
                        jsonObject = jsonObject.getAsJsonObject(split[i]);
                    }
                }
                jsonObject.add(keyName, this.gson.toJsonTree(configurationData.getValue(key)));
            }
        }
        final DumpInfo.PluginInfo pluginInfo = new DumpInfo.PluginInfo(proxyMode, configMap);
        final EnvironmentInfo environmentInfo = EnvironmentInfo.determineEnvironment(this.adapter);
        final PlatformInfo platformInfo = new PlatformInfo(this.adapter.getPlatformName(), this.adapter.getPlatformVendor(), this.adapter.getPlatformVersion(), this.adapter.getPlugins());
        final DumpInfo dumpInfo = new DumpInfo(new DumpInfo.BuildInfo(), pluginInfo, environmentInfo, platformInfo, new DumpInfo.OSInfo(), new DumpInfo.JavaInfo(), new DumpInfo.UserInfo());
        final HttpResponse response = this.httpClient.execute(DumpService.BYTEBIN_ENDPOINT, new HttpClient.RequestBody(this.gson.toJson(dumpInfo), HttpClient.HttpType.JSON), HttpClient.HttpType.JSON, this.plugin.getUserAgent(), HttpClient.HttpMethod.POST, Collections.emptyMap(), 20000);
        if (response.statusCode() != 201) {
            this.logger.warning("Failed to dump data to bytebin. Response code: " + response.statusCode());
            return Optional.empty();
        }
        final BytebinResponse responseObject = response.getBodyAs(BytebinResponse.class);
        return Optional.of(responseObject.getKey());
    }
    
    @Inject
    public DumpService(final SRLogger logger, final SRPlugin plugin, final SRPlatformAdapter<?, ?> adapter, final Injector injector, final HttpClient httpClient, final SettingsManager settingsManager) {
        this.gson = new GsonBuilder().serializeNulls().create();
        this.logger = logger;
        this.plugin = plugin;
        this.adapter = adapter;
        this.injector = injector;
        this.httpClient = httpClient;
        this.settingsManager = settingsManager;
    }
    
    static {
        BYTEBIN_ENDPOINT = URI.create("https://bytebin.lucko.me/post");
        try {
            final Field field = SettingsManagerImpl.class.getDeclaredField("configurationData");
            field.setAccessible(true);
            DATA_EXTRACTOR = (settingsManager -> {
                try {
                    return (Object)field.get(settingsManager);
                }
                catch (final ReflectiveOperationException e2) {
                    throw new RuntimeException(e2);
                }
            });
        }
        catch (final ReflectiveOperationException e) {
            throw new ExceptionInInitializerError(e);
        }
    }
}
