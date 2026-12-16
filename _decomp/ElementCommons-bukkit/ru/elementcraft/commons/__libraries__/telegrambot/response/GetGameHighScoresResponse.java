// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.telegrambot.model.GameHighScore;

public class GetGameHighScoresResponse extends BaseResponse
{
    private GameHighScore[] result;
    
    public GameHighScore[] result() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetGameHighScoresResponse{result=" + Arrays.toString(this.result) + '}';
    }
}
