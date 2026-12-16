// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import ru.elementcraft.commons.__libraries__.telegrambot.model.File;

public class GetFileResponse extends BaseResponse
{
    private File result;
    
    GetFileResponse() {
    }
    
    public File file() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetFileResponse{result=" + this.result + '}';
    }
}
