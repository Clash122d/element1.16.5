// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.ResponseParameters;

public class BaseResponse
{
    private boolean ok;
    private int error_code;
    private String description;
    private ResponseParameters parameters;
    
    BaseResponse() {
    }
    
    public boolean isOk() {
        return this.ok;
    }
    
    public int errorCode() {
        return this.error_code;
    }
    
    public String description() {
        return this.description;
    }
    
    public ResponseParameters parameters() {
        return this.parameters;
    }
    
    @Override
    public String toString() {
        return "BaseResponse{ok=" + this.ok + ", error_code=" + this.error_code + ", description='" + this.description + '\'' + ", parameters=" + this.parameters + '}';
    }
}
