// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.snakeyaml.composer;

import us.ajg0702.leaderboards.libs.snakeyaml.error.Mark;
import us.ajg0702.leaderboards.libs.snakeyaml.error.MarkedYAMLException;

public class ComposerException extends MarkedYAMLException
{
    private static final long serialVersionUID = 2146314636913113935L;
    
    protected ComposerException(final String context, final Mark contextMark, final String problem, final Mark problemMark) {
        super(context, contextMark, problem, problemMark);
    }
}
