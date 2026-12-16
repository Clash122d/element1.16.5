// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import java.util.stream.Collectors;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonArray;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonObject;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.deserializers.GsonDeserializer;
import ru.elementcraft.commons.__libraries__.com.google.gson.Gson;
import ru.elementcraft.commons.__libraries__.com.google.gson.JsonElement;
import java.util.Map;

public class ClientResponseTypeable<T>
{
    private int statusCode;
    private T content;
    private Map<String, String> headers;
    
    public ClientResponseTypeable(final int statusCode, final T content, final Map<String, String> headers) {
        this.statusCode = statusCode;
        this.content = content;
        this.headers = headers;
    }
    
    public int getStatusCode() {
        return this.statusCode;
    }
    
    public T getContent() {
        return this.content;
    }
    
    public JsonElement getJson() {
        return GsonDeserializer.deserialize(new Gson().toJson(this.content), JsonElement.class);
    }
    
    public JsonObject getJsonObject() {
        return GsonDeserializer.deserialize(new Gson().toJson(this.content), JsonObject.class);
    }
    
    public JsonArray getJsonArray() {
        return GsonDeserializer.deserialize(new Gson().toJson(this.content), JsonArray.class);
    }
    
    public Map<String, String> getHeaders() {
        return this.headers;
    }
    
    public String getCookie(final String header, final String cookie) {
        return Arrays.stream(this.getHeaders().get(header).split(";")).filter(entry -> entry.contains(cookie)).map(entry -> entry.split("=")[1]).findFirst().orElse(null);
    }
    
    public Map<String, String> getCookies(final String header) {
        return Arrays.stream(this.getHeaders().get(header).split(";")).map(entry -> entry.split("=")).collect(Collectors.toMap(cookieArr -> cookieArr[0], cookieArr -> cookieArr[1]));
    }
    
    public Map<String, String> getCookies() {
        return this.getCookies("Cookie");
    }
}
