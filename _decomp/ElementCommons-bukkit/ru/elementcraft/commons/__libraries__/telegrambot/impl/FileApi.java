// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.impl;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

public class FileApi
{
    public static final String FILE_API = "https://api.telegram.org/file/bot";
    private final String apiUrl;
    
    public FileApi(final String token) {
        this("https://api.telegram.org/file/bot", token);
    }
    
    public FileApi(final String apiUrl, final String token) {
        this.apiUrl = apiUrl + token + "/";
    }
    
    public String getFullFilePath(final String filePath) {
        final int slash = filePath.lastIndexOf(47) + 1;
        final String path = filePath.substring(0, slash);
        final String fileName = filePath.substring(slash);
        try {
            return this.apiUrl + path + URLEncoder.encode(fileName, "UTF-8").replace("+", "%20");
        }
        catch (final UnsupportedEncodingException e) {
            return this.apiUrl + filePath;
        }
    }
}
