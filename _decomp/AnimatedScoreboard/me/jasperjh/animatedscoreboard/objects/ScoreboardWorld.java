// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.objects;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import me.jasperjh.animatedscoreboard.core.PlayerScoreboardHandler;

public class ScoreboardWorld
{
    private final PlayerScoreboardHandler scoreboardHandler;
    private List<String> boards;
    
    public ScoreboardWorld(final PlayerScoreboardHandler scoreboardHandler) {
        this.scoreboardHandler = scoreboardHandler;
        this.boards = new ArrayList<String>();
    }
    
    public void addBoard(final PlayerScoreboardTemplate board) {
        this.boards.add(board.getName());
    }
    
    public void addBoard(final String name) {
        this.boards.add(name);
    }
    
    public boolean hasScoreboard(final PlayerScoreboardTemplate board) {
        return this.hasScoreboard(board.getName());
    }
    
    public boolean hasScoreboard(final String board) {
        return this.boards.contains(board);
    }
    
    public PlayerScoreboardTemplate chooseBest(final ScoreboardPlayer player) {
        if (!player.isScoreboardEnabled()) {
            return null;
        }
        for (final String name : this.boards) {
            final PlayerScoreboardTemplate board = this.scoreboardHandler.getScoreboardByName(name);
            if ((board.hasPermission() && player.getPlayer().hasPermission(board.getPermission())) || !board.hasPermission()) {
                return board;
            }
        }
        return null;
    }
    
    public void clearScoreboards() {
        this.boards.clear();
    }
    
    public PlayerScoreboardHandler getScoreboardHandler() {
        return this.scoreboardHandler;
    }
    
    public List<String> getBoards() {
        return this.boards;
    }
}
