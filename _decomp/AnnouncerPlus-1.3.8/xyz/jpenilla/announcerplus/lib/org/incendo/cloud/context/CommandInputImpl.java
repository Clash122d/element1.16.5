// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context;

final class CommandInputImpl implements CommandInput
{
    private final String input;
    private int cursor;
    
    CommandInputImpl(final String input) {
        this(input, 0);
    }
    
    CommandInputImpl(final String input, final int cursor) {
        this.input = input;
        this.cursor = cursor;
    }
    
    @Override
    public String input() {
        return this.input;
    }
    
    @Override
    public CommandInput appendString(final String string) {
        if (this.hasRemainingInput() && !this.remainingInput().endsWith(" ")) {
            return new CommandInputImpl(String.format("%s %s", this.input, string), this.cursor);
        }
        return new CommandInputImpl(this.input + string, this.cursor);
    }
    
    @Override
    public int cursor() {
        return this.cursor;
    }
    
    @Override
    public void moveCursor(final int chars) {
        if (this.cursor() + chars > this.length()) {
            throw new CursorOutOfBoundsException(this.cursor() + chars, this.length());
        }
        this.cursor += chars;
    }
    
    @Override
    public CommandInput cursor(final int cursor) {
        if (cursor < 0 || cursor > this.length()) {
            throw new CursorOutOfBoundsException(cursor, this.length());
        }
        this.cursor = cursor;
        return this;
    }
    
    @Override
    public CommandInput copy() {
        return new CommandInputImpl(this.input, this.cursor);
    }
}
