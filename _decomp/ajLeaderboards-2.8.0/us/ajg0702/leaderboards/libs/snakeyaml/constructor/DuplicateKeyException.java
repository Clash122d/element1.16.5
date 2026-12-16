// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.snakeyaml.constructor;

import us.ajg0702.leaderboards.libs.snakeyaml.error.Mark;

public class DuplicateKeyException extends ConstructorException
{
    protected DuplicateKeyException(final Mark contextMark, final Object key, final Mark problemMark) {
        super("while constructing a mapping", contextMark, "found duplicate key " + String.valueOf(key), problemMark);
    }
}
