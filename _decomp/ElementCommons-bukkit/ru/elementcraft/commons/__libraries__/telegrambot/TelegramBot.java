// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot;

import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.okhttp3.logging.HttpLoggingInterceptor;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.okhttp3.Interceptor;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;
import ru.elementcraft.commons.__libraries__.telegrambot.request.GetUpdates;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;
import ru.elementcraft.commons.__libraries__.telegrambot.utility.BotUtils;
import java.net.URL;
import ru.elementcraft.commons.__libraries__.telegrambot.model.File;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.request.BaseRequest;
import ru.elementcraft.commons.__libraries__.telegrambot.impl.UpdatesHandler;
import ru.elementcraft.commons.__libraries__.telegrambot.impl.FileApi;
import ru.elementcraft.commons.__libraries__.telegrambot.impl.TelegramBotClient;

public class TelegramBot
{
    private final String token;
    private final TelegramBotClient api;
    private final FileApi fileApi;
    private final UpdatesHandler updatesHandler;
    
    public TelegramBot(final String botToken) {
        this(new Builder(botToken));
    }
    
    TelegramBot(final Builder builder) {
        this.token = builder.botToken;
        this.api = builder.api;
        this.fileApi = builder.fileApi;
        this.updatesHandler = builder.updatesHandler;
    }
    
    public <T extends BaseRequest<T, R>, R extends BaseResponse> R execute(final BaseRequest<T, R> request) {
        return this.api.send(request);
    }
    
    public <T extends BaseRequest<T, R>, R extends BaseResponse> Cancellable execute(final T request, final Callback<T, R> callback) {
        return this.api.send(request, callback);
    }
    
    public String getToken() {
        return this.token;
    }
    
    public String getFullFilePath(final File file) {
        return this.fileApi.getFullFilePath(file.filePath());
    }
    
    public byte[] getFileContent(final File file) throws IOException {
        final String fileUrl = this.getFullFilePath(file);
        final URLConnection connection = new URL(fileUrl).openConnection();
        try (final InputStream is = connection.getInputStream()) {
            return BotUtils.getBytesFromInputStream(is);
        }
    }
    
    public void setUpdatesListener(final UpdatesListener listener) {
        this.setUpdatesListener(listener, new GetUpdates());
    }
    
    public void setUpdatesListener(final UpdatesListener listener, final GetUpdates request) {
        this.setUpdatesListener(listener, null, request);
    }
    
    public void setUpdatesListener(final UpdatesListener listener, final ExceptionHandler exceptionHandler) {
        this.setUpdatesListener(listener, exceptionHandler, new GetUpdates());
    }
    
    public void setUpdatesListener(final UpdatesListener listener, final ExceptionHandler exceptionHandler, final GetUpdates request) {
        this.updatesHandler.stop();
        this.updatesHandler.start(this, listener, exceptionHandler, request);
    }
    
    public void removeGetUpdatesListener() {
        this.updatesHandler.stop();
    }
    
    public void shutdown() {
        this.api.shutdown();
    }
    
    public static final class Builder
    {
        static final String API_URL = "https://api.telegram.org/bot";
        private final String botToken;
        private FileApi fileApi;
        private TelegramBotClient api;
        private UpdatesHandler updatesHandler;
        private OkHttpClient okHttpClient;
        private String apiUrl;
        private String fileApiUrl;
        private boolean useTestServer;
        
        public Builder(final String botToken) {
            this.useTestServer = false;
            this.botToken = botToken;
            this.api = new TelegramBotClient(client(null), gson(), apiUrl("https://api.telegram.org/bot", botToken, this.useTestServer));
            this.fileApi = new FileApi(botToken);
            this.updatesHandler = new UpdatesHandler(100L);
        }
        
        public Builder debug() {
            this.okHttpClient = client(httpLoggingInterceptor());
            return this;
        }
        
        public Builder okHttpClient(final OkHttpClient client) {
            this.okHttpClient = client;
            return this;
        }
        
        public Builder apiUrl(final String apiUrl) {
            this.apiUrl = apiUrl;
            return this;
        }
        
        public Builder fileApiUrl(final String fileApiUrl) {
            this.fileApiUrl = fileApiUrl;
            return this;
        }
        
        public Builder updateListenerSleep(final long millis) {
            this.updatesHandler = new UpdatesHandler(millis);
            return this;
        }
        
        public Builder useTestServer(final boolean useTestServer) {
            this.useTestServer = useTestServer;
            return this;
        }
        
        public TelegramBot build() {
            if (this.okHttpClient != null || this.apiUrl != null) {
                final OkHttpClient client = (this.okHttpClient != null) ? this.okHttpClient : client(null);
                final String baseUrl = apiUrl((this.apiUrl != null) ? this.apiUrl : "https://api.telegram.org/bot", this.botToken, this.useTestServer);
                this.api = new TelegramBotClient(client, gson(), baseUrl);
            }
            if (this.fileApiUrl != null) {
                this.fileApi = new FileApi(this.fileApiUrl, this.botToken);
            }
            return new TelegramBot(this);
        }
        
        private static OkHttpClient client(final Interceptor interceptor) {
            final OkHttpClient.Builder builder = new OkHttpClient.Builder().connectTimeout(75L, TimeUnit.SECONDS).writeTimeout(75L, TimeUnit.SECONDS).readTimeout(75L, TimeUnit.SECONDS);
            if (interceptor != null) {
                builder.addInterceptor(interceptor);
            }
            return builder.build();
        }
        
        private static Interceptor httpLoggingInterceptor() {
            return new HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY);
        }
        
        private static Gson gson() {
            return BotUtils.GSON;
        }
        
        private static String apiUrl(final String apiUrl, final String botToken, final boolean useTestServer) {
            return apiUrl + botToken + (useTestServer ? "/test/" : "/");
        }
    }
}
