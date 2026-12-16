// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.impl;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.okhttp3.FormBody;
import ru.elementcraft.commons.__libraries__.telegrambot.model.request.InputFile;
import java.io.File;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.okhttp3.MultipartBody;
import ru.elementcraft.commons.__libraries__.okhttp3.MediaType;
import ru.elementcraft.commons.__libraries__.okhttp3.RequestBody;
import ru.elementcraft.commons.__libraries__.okhttp3.Request;
import java.util.concurrent.TimeUnit;
import java.util.Objects;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.okhttp3.Response;
import ru.elementcraft.commons.__libraries__.okhttp3.Call;
import ru.elementcraft.commons.__libraries__.telegrambot.Cancellable;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.request.BaseRequest;
import ru.elementcraft.commons.__libraries__.telegrambot.Callback;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.okhttp3.OkHttpClient;

public class TelegramBotClient
{
    private final OkHttpClient client;
    private OkHttpClient clientWithTimeout;
    private final Gson gson;
    private final String baseUrl;
    
    public TelegramBotClient(final OkHttpClient client, final Gson gson, final String baseUrl) {
        this.client = client;
        this.gson = gson;
        this.baseUrl = baseUrl;
        this.clientWithTimeout = client;
    }
    
    public <T extends BaseRequest<T, R>, R extends BaseResponse> Cancellable send(final T request, final Callback<T, R> callback) {
        final OkHttpClient client = this.getOkHttpClient(request);
        final Call call = client.newCall(this.createRequest(request));
        call.enqueue(new ru.elementcraft.commons.__libraries__.okhttp3.Callback() {
            @Override
            public void onResponse(final Call call, final Response response) {
                R result = null;
                Exception exception = null;
                try {
                    result = TelegramBotClient.this.gson.fromJson(response.body().string(), (Class<R>)request.getResponseType());
                }
                catch (final Exception e) {
                    exception = e;
                }
                if (result != null) {
                    callback.onResponse(request, result);
                }
                else if (exception != null) {
                    final IOException ioEx = (IOException)((exception instanceof IOException) ? exception : new IOException(exception));
                    callback.onFailure(request, ioEx);
                }
                else {
                    callback.onFailure(request, new IOException("Empty response"));
                }
            }
            
            @Override
            public void onFailure(final Call call, final IOException e) {
                callback.onFailure(request, e);
            }
        });
        final Call obj = call;
        Objects.requireNonNull(obj);
        return obj::cancel;
    }
    
    public <T extends BaseRequest<T, R>, R extends BaseResponse> R send(final BaseRequest<T, R> request) {
        try {
            final OkHttpClient client = this.getOkHttpClient(request);
            final Response response = client.newCall(this.createRequest(request)).execute();
            return this.gson.fromJson(response.body().string(), (Class<R>)request.getResponseType());
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void shutdown() {
        this.client.dispatcher().executorService().shutdown();
    }
    
    private OkHttpClient getOkHttpClient(final BaseRequest<?, ?> request) {
        final int timeoutMillis = request.getTimeoutSeconds() * 1000;
        if (this.client.readTimeoutMillis() == 0 || this.client.readTimeoutMillis() > timeoutMillis) {
            return this.client;
        }
        if (this.clientWithTimeout.readTimeoutMillis() > timeoutMillis) {
            return this.clientWithTimeout;
        }
        return this.clientWithTimeout = this.client.newBuilder().readTimeout(timeoutMillis + 1000, TimeUnit.MILLISECONDS).build();
    }
    
    private Request createRequest(final BaseRequest<?, ?> request) {
        return new Request.Builder().url(this.baseUrl + request.getMethod()).post(this.createRequestBody(request)).build();
    }
    
    private RequestBody createRequestBody(final BaseRequest<?, ?> request) {
        if (request.isMultipart()) {
            MediaType contentType = MediaType.parse(request.getContentType());
            final MultipartBody.Builder builder = new MultipartBody.Builder().setType(MultipartBody.FORM);
            for (final Map.Entry<String, Object> parameter : request.getParameters().entrySet()) {
                final String name = parameter.getKey();
                final Object value = parameter.getValue();
                if (value instanceof byte[]) {
                    builder.addFormDataPart(name, request.getFileName(), RequestBody.create((byte[])value, contentType));
                }
                else if (value instanceof File) {
                    builder.addFormDataPart(name, request.getFileName(), RequestBody.create((File)value, contentType));
                }
                else if (value instanceof InputFile) {
                    final InputFile inputFile = (InputFile)value;
                    contentType = MediaType.parse(inputFile.getContentType());
                    RequestBody body;
                    if (inputFile.getFile() != null) {
                        body = RequestBody.create(inputFile.getFile(), contentType);
                    }
                    else {
                        body = RequestBody.create(inputFile.getBytes(), contentType);
                    }
                    builder.addFormDataPart(name, ((InputFile)value).getFileName(), body);
                }
                else {
                    builder.addFormDataPart(name, this.toParamValue(value));
                }
            }
            return builder.build();
        }
        final FormBody.Builder builder2 = new FormBody.Builder();
        for (final Map.Entry<String, Object> parameter2 : request.getParameters().entrySet()) {
            builder2.add(parameter2.getKey(), this.toParamValue(parameter2.getValue()));
        }
        return builder2.build();
    }
    
    private String toParamValue(final Object obj) {
        if (obj.getClass().isPrimitive() || obj.getClass().isEnum() || obj.getClass().getName().startsWith("java.lang")) {
            return String.valueOf(obj);
        }
        return this.gson.toJson(obj);
    }
}
