// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.enums;

import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;
import java.util.Comparator;
import com.google.common.collect.Lists;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardLine;
import java.util.List;

public enum Line
{
    TITLE {
        @Override
        public PlayerScoreboardLine getLine(final List<PlayerScoreboardLine> lines) {
            return lines.get(0);
        }
        
        @Override
        public int getDefaultScore() {
            return 0;
        }
    }, 
    HIGHEST {
        @Override
        public PlayerScoreboardLine getLine(final List<PlayerScoreboardLine> lines) {
            return Collections.max((Collection<? extends PlayerScoreboardLine>)lines.subList(1, lines.size()), Comparator.comparing((Function<? super PlayerScoreboardLine, ? extends Comparable>)PlayerScoreboardLine::getCurrentScore));
        }
        
        @Override
        public int getDefaultScore() {
            return 999;
        }
    }, 
    LOWEST {
        @Override
        public PlayerScoreboardLine getLine(final List<PlayerScoreboardLine> lines) {
            return Collections.min((Collection<? extends PlayerScoreboardLine>)lines.subList(1, lines.size()), Comparator.comparing((Function<? super PlayerScoreboardLine, ? extends Comparable>)PlayerScoreboardLine::getCurrentScore));
        }
        
        @Override
        public int getDefaultScore() {
            return -999;
        }
    }, 
    LINE_1(1), 
    LINE_2(2), 
    LINE_3(3), 
    LINE_4(4), 
    LINE_5(5), 
    LINE_6(6), 
    LINE_7(7), 
    LINE_8(8), 
    LINE_9(9), 
    LINE_10(10), 
    LINE_11(11), 
    LINE_12(12), 
    LINE_13(13), 
    LINE_14(14), 
    LINE_15(15);
    
    private final int score;
    
    private Line() {
        this.score = 0;
    }
    
    private Line(final int score) {
        this.score = score;
    }
    
    public PlayerScoreboardLine getLine(final List<PlayerScoreboardLine> lines) {
        if (lines.size() <= this.score) {
            return null;
        }
        final List<PlayerScoreboardLine> copy = Lists.newArrayList((Iterable)lines.subList(1, lines.size()));
        Collections.sort(copy, Comparator.comparing((Function<? super PlayerScoreboardLine, ? extends Comparable>)PlayerScoreboardLine::getCurrentScore));
        return copy.get(this.score - 1);
    }
    
    public int getDefaultScore() {
        return this.score;
    }
}
