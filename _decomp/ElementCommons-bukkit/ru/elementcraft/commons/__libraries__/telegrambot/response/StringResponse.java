// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

public class StringResponse extends BaseResponse
{
    private String result;
    
    public String result() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "StringResponse{result='" + this.result + '\'' + ", base=" + super.toString() + '}';
    }
}
