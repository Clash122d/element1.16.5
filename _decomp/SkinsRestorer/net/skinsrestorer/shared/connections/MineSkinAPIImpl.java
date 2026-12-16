// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.connections;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.Map;
import net.skinsrestorer.shared.connections.requests.mineskin.MineSkinUrlRequest;
import java.util.HashMap;
import net.skinsrestorer.shared.connections.responses.mineskin.MineSkinTexture;
import net.skinsrestorer.shared.connections.http.HttpResponse;
import java.time.temporal.Temporal;
import java.time.Duration;
import java.time.Instant;
import net.skinsrestorer.shared.connections.responses.mineskin.MineSkinErrorDelayResponse;
import net.skinsrestorer.shared.config.APIConfig;
import java.util.concurrent.TimeUnit;
import net.skinsrestorer.shared.connections.responses.mineskin.MineSkinErrorResponse;
import net.skinsrestorer.api.PropertyUtils;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shared.connections.responses.mineskin.MineSkinUrlResponse;
import net.skinsrestorer.api.exception.MineSkinException;
import net.skinsrestorer.api.exception.DataRequestException;
import java.util.Optional;
import net.skinsrestorer.shared.exception.MineSkinExceptionShared;
import net.skinsrestorer.shadow.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.skinsrestorer.shared.subjects.messages.Message;
import java.io.IOException;
import net.skinsrestorer.shared.exception.DataRequestExceptionShared;
import net.skinsrestorer.shared.log.SRLogLevel;
import net.skinsrestorer.api.connections.model.MineSkinResponse;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.shared.connections.http.HttpClient;
import net.skinsrestorer.shadow.configme.SettingsManager;
import net.skinsrestorer.shared.utils.MetricsCounter;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shadow.google.gson.Gson;
import java.util.concurrent.locks.ReentrantLock;
import java.net.URI;
import net.skinsrestorer.api.connections.MineSkinAPI;

public class MineSkinAPIImpl implements MineSkinAPI
{
    private static final int MAX_RETRIES = 5;
    private static final String MINESKIN_USER_AGENT = "SkinsRestorer/MineSkinAPI";
    private static final URI MINESKIN_ENDPOINT;
    private static final String NAMEMC_BASE_DOMAIN = "namemc.com";
    private static final String NAMEMC_SKIN_PATH = "/skin/";
    private static final String NAMEMC_IMG_URL = "https://s.namemc.com/i/%s.png";
    private final ReentrantLock lock;
    private final Gson gson;
    private final SRLogger logger;
    private final MetricsCounter metricsCounter;
    private final SettingsManager settings;
    private final HttpClient httpClient;
    
    @Override
    public MineSkinResponse genSkin(String imageUrl, @Nullable final SkinVariant skinVariant) throws DataRequestException, MineSkinException {
        if (imageUrl.contains("namemc.com") && imageUrl.contains("/skin/")) {
            imageUrl = "https://s.namemc.com/i/%s.png".replace("%s", imageUrl.substring(imageUrl.indexOf("/skin/") + "/skin/".length()));
        }
        int retryAttempts = 0;
        do {
            this.lock.lock();
            try {
                final Optional<MineSkinResponse> optional = this.genSkinInternal(imageUrl, skinVariant);
                if (optional.isPresent()) {
                    return optional.get();
                }
                continue;
            }
            catch (final InterruptedException e) {
                throw new RuntimeException(e);
            }
            catch (final IOException e2) {
                this.logger.debug(SRLogLevel.WARNING, "[ERROR] MineSkin Failed! IOException (connection/disk): (" + (Object)imageUrl + ")", e2);
                throw new DataRequestExceptionShared(e2);
            }
            finally {
                this.lock.unlock();
            }
        } while (++retryAttempts < 5);
        throw new MineSkinExceptionShared(Message.ERROR_MS_API_FAILED, new TagResolver[0]);
    }
    
    private Optional<MineSkinResponse> genSkinInternal(final String imageUrl, @Nullable final SkinVariant skinVariant) throws DataRequestException, MineSkinException, IOException, InterruptedException {
        final HttpResponse httpResponse = this.queryURL(imageUrl, skinVariant);
        this.logger.debug("MineSkinAPI: Response: " + httpResponse);
        switch (httpResponse.statusCode()) {
            case 200: {
                final MineSkinUrlResponse response = httpResponse.getBodyAs(MineSkinUrlResponse.class);
                final MineSkinTexture texture = response.getData().getTexture();
                final SkinProperty property = SkinProperty.of(texture.getValue(), texture.getSignature());
                return Optional.of(MineSkinResponse.of(property, response.getIdStr(), skinVariant, PropertyUtils.getSkinVariant(property)));
            }
            case 400:
            case 500: {
                final MineSkinErrorResponse response2 = httpResponse.getBodyAs(MineSkinErrorResponse.class);
                final String error = response2.getErrorCode();
                this.logger.debug(String.format("[ERROR] MineSkin Failed! Reason: %s Image URL: %s", error, imageUrl));
                final String s = error;
                switch (s) {
                    case "failed_to_create_id":
                    case "skin_change_failed": {
                        this.logger.debug("Trying again in 6 seconds...");
                        TimeUnit.SECONDS.sleep(6L);
                        return Optional.empty();
                    }
                    case "no_account_available": {
                        throw new MineSkinExceptionShared(Message.ERROR_MS_FULL, new TagResolver[0]);
                    }
                    default: {
                        throw new MineSkinExceptionShared(Message.ERROR_INVALID_URLSKIN, new TagResolver[0]);
                    }
                }
                break;
            }
            case 403: {
                final MineSkinErrorResponse response2 = httpResponse.getBodyAs(MineSkinErrorResponse.class);
                final String errorCode = response2.getErrorCode();
                final String error2 = response2.getError();
                if (errorCode.equals("invalid_api_key")) {
                    this.logger.severe("[ERROR] MineSkin API key is not invalid! Reason: " + (Object)error2);
                    final String s2 = error2;
                    switch (s2) {
                        case "Invalid API Key": {
                            this.logger.severe(String.format("The API Key provided is not registered on MineSkin! Please empty \"%s\" in plugins/SkinsRestorer/config.yml and run /sr reload", APIConfig.MINESKIN_API_KEY.getPath()));
                            break;
                        }
                        case "Client not allowed": {
                            this.logger.severe("This server ip is not on the api key allowed IPs list!");
                            break;
                        }
                        case "Origin not allowed": {
                            this.logger.severe("This server Origin is not on the api key allowed Origins list!");
                            break;
                        }
                        case "Agent not allowed": {
                            this.logger.severe(String.format("SkinsRestorer's agent \"%s\" is not on the api key allowed agents list!", "SkinsRestorer/MineSkinAPI"));
                            break;
                        }
                        default: {
                            this.logger.severe("Unknown error, please report this to SkinsRestorer's discord!");
                            break;
                        }
                    }
                    throw new MineSkinExceptionShared(Message.ERROR_MS_API_KEY_INVALID, new TagResolver[0]);
                }
                throw new MineSkinExceptionShared(Message.ERROR_MS_UNKNOWN, new TagResolver[0]);
            }
            case 429: {
                final MineSkinErrorDelayResponse response3 = httpResponse.getBodyAs(MineSkinErrorDelayResponse.class);
                if (response3.getDelay() != null) {
                    TimeUnit.SECONDS.sleep(response3.getDelay());
                }
                else if (response3.getNextRequest() != null) {
                    final Instant nextRequestInstant = Instant.ofEpochSecond(response3.getNextRequest());
                    final int delay = (int)Duration.between(Instant.now(), nextRequestInstant).getSeconds();
                    if (delay > 0) {
                        TimeUnit.SECONDS.sleep(delay);
                    }
                }
                else {
                    TimeUnit.SECONDS.sleep(6L);
                }
                return Optional.empty();
            }
            default: {
                this.logger.debug("[ERROR] MineSkin Failed! Unknown error: (Image URL: " + (Object)imageUrl + ") " + httpResponse.statusCode());
                throw new MineSkinExceptionShared(Message.ERROR_MS_API_FAILED, new TagResolver[0]);
            }
        }
    }
    
    private HttpResponse queryURL(final String url, @Nullable final SkinVariant skinVariant) throws IOException {
        int i = 0;
        while (true) {
            try {
                this.metricsCounter.increment(MetricsCounter.Service.MINE_SKIN);
                final Map<String, String> headers = new HashMap<String, String>();
                final Optional<String> apiKey = this.getApiKey(this.settings);
                if (apiKey.isPresent()) {
                    headers.put("Authorization", String.format("Bearer %s", apiKey));
                }
                return this.httpClient.execute(MineSkinAPIImpl.MINESKIN_ENDPOINT, new HttpClient.RequestBody(this.gson.toJson(new MineSkinUrlRequest(skinVariant, null, null, url)), HttpClient.HttpType.JSON), HttpClient.HttpType.JSON, "SkinsRestorer/MineSkinAPI", HttpClient.HttpMethod.POST, headers, 90000);
            }
            catch (final IOException e) {
                if (i >= 2) {
                    throw new IOException(e);
                }
                ++i;
                continue;
            }
            break;
        }
    }
    
    private Optional<String> getApiKey(final SettingsManager settings) {
        final String apiKey = settings.getProperty(APIConfig.MINESKIN_API_KEY);
        if (apiKey.isEmpty() || apiKey.equals("key")) {
            return Optional.empty();
        }
        return Optional.of(apiKey);
    }
    
    @Inject
    public MineSkinAPIImpl(final SRLogger logger, final MetricsCounter metricsCounter, final SettingsManager settings, final HttpClient httpClient) {
        this.lock = new ReentrantLock();
        this.gson = new Gson();
        this.logger = logger;
        this.metricsCounter = metricsCounter;
        this.settings = settings;
        this.httpClient = httpClient;
    }
    
    static {
        MINESKIN_ENDPOINT = URI.create("https://api.mineskin.org/generate/url");
    }
}
