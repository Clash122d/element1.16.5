// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.utility.BotUtils;
import org.jetbrains.annotations.NotNull;
import java.util.LinkedHashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;

public abstract class BaseRequest<T extends BaseRequest<T, R>, R extends BaseResponse>
{
    protected final T thisAsT;
    private final Class<? extends R> responseClass;
    private final Map<String, Object> parameters;
    
    public BaseRequest(final Class<? extends R> responseClass) {
        this.thisAsT = (T)this;
        this.responseClass = responseClass;
        this.parameters = new LinkedHashMap<String, Object>();
    }
    
    @NotNull
    protected T add(final String name, final Object val) {
        this.parameters.put(name, val);
        return this.thisAsT;
    }
    
    @NotNull
    protected T addAll(final Map<String, Object> values) {
        this.parameters.putAll(values);
        return this.thisAsT;
    }
    
    public String getMethod() {
        final String className = this.getClass().getSimpleName();
        return Character.toLowerCase(className.charAt(0)) + className.substring(1);
    }
    
    public Map<String, Object> getParameters() {
        return this.parameters;
    }
    
    public Class<? extends R> getResponseType() {
        return this.responseClass;
    }
    
    public boolean isMultipart() {
        return false;
    }
    
    public String getFileName() {
        return "file.txt";
    }
    
    public String getContentType() {
        return "application/x-www-form-urlencoded";
    }
    
    public int getTimeoutSeconds() {
        return 0;
    }
    
    public String toWebhookResponse() {
        final Map<String, Object> fullMap = new LinkedHashMap<String, Object>(this.parameters);
        fullMap.put("method", this.getMethod());
        return BotUtils.toJson(fullMap);
    }
}
