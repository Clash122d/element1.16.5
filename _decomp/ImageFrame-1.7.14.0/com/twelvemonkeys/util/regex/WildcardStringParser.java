// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.regex;

import java.io.PrintStream;

@Deprecated
public class WildcardStringParser
{
    public static final char[] ALPHABET;
    public static final char FREE_RANGE_CHARACTER = '*';
    public static final char FREE_PASS_CHARACTER = '?';
    boolean initialized;
    String stringMask;
    WildcardStringParserState initialState;
    int totalNumberOfStringsParsed;
    boolean debugging;
    PrintStream out;
    
    public WildcardStringParser(final String s) {
        this(s, false);
    }
    
    public WildcardStringParser(final String s, final boolean b) {
        this(s, b, System.out);
    }
    
    public WildcardStringParser(final String stringMask, final boolean debugging, final PrintStream out) {
        this.stringMask = stringMask;
        this.debugging = debugging;
        this.out = out;
        this.initialized = this.buildAutomaton();
    }
    
    private boolean checkIfStateInWildcardRange(final WildcardStringParserState wildcardStringParserState) {
        WildcardStringParserState previousState = wildcardStringParserState;
        while (previousState.previousState != null) {
            previousState = previousState.previousState;
            if (isFreeRangeCharacter(previousState.character)) {
                return true;
            }
            if (!isFreePassCharacter(previousState.character)) {
                return false;
            }
        }
        return false;
    }
    
    private boolean checkIfLastFreeRangeState(final WildcardStringParserState wildcardStringParserState) {
        return isFreeRangeCharacter(wildcardStringParserState.character) || (isFreePassCharacter(wildcardStringParserState.character) && this.checkIfStateInWildcardRange(wildcardStringParserState));
    }
    
    private boolean isTrivialAutomaton() {
        for (int i = 0; i < this.stringMask.length(); ++i) {
            if (!isFreeRangeCharacter(this.stringMask.charAt(i))) {
                return false;
            }
        }
        return true;
    }
    
    private boolean buildAutomaton() {
        WildcardStringParserState wildcardStringParserState = null;
        if (this.stringMask != null && this.stringMask.length() > 0) {
            final WildcardStringParserState wildcardStringParserState2 = new WildcardStringParserState(this.stringMask.charAt(0));
            wildcardStringParserState2.automatonStateNumber = 0;
            wildcardStringParserState2.previousState = null;
            if (this.checkIfLastFreeRangeState(wildcardStringParserState2)) {
                wildcardStringParserState = wildcardStringParserState2;
            }
            WildcardStringParserState wildcardStringParserState3 = wildcardStringParserState2;
            this.initialState = wildcardStringParserState3;
            this.initialState.automatonStateNumber = 0;
            for (int i = 1; i < this.stringMask.length(); ++i) {
                final char char1 = this.stringMask.charAt(i);
                if (!isInAlphabet(char1) && !isWildcardCharacter(char1)) {
                    System.err.println("one or more characters in string mask are not legal characters - aborting!");
                    return false;
                }
                wildcardStringParserState3.lastFreeRangeState = wildcardStringParserState;
                final WildcardStringParserState nextState = new WildcardStringParserState(char1);
                nextState.automatonStateNumber = i;
                nextState.previousState = wildcardStringParserState3;
                if (this.checkIfLastFreeRangeState(nextState)) {
                    wildcardStringParserState = nextState;
                }
                wildcardStringParserState3.nextState = nextState;
                wildcardStringParserState3 = nextState;
                if (wildcardStringParserState3.automatonStateNumber == this.stringMask.length() - 1) {
                    wildcardStringParserState3.lastFreeRangeState = wildcardStringParserState;
                }
            }
            this.totalNumberOfStringsParsed = 0;
            return true;
        }
        System.err.println("string mask provided are null or empty - aborting!");
        return false;
    }
    
    public static boolean isInAlphabet(final char c) {
        for (int i = 0; i < WildcardStringParser.ALPHABET.length; ++i) {
            if (c == WildcardStringParser.ALPHABET[i]) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isFreeRangeCharacter(final char c) {
        return c == '*';
    }
    
    public static boolean isFreePassCharacter(final char c) {
        return c == '?';
    }
    
    public static boolean isWildcardCharacter(final char c) {
        return isFreeRangeCharacter(c) || isFreePassCharacter(c);
    }
    
    public String getStringMask() {
        return this.stringMask;
    }
    
    public boolean parseString(final String str) {
        if (this.debugging) {
            this.out.println("parsing \"" + str + "\"...");
        }
        ++this.totalNumberOfStringsParsed;
        if (str == null) {
            if (this.debugging) {
                this.out.println("string to be parsed is null - rejection!");
            }
            return false;
        }
        final ParsableString parsableString = new ParsableString(str);
        if (!parsableString.checkString()) {
            if (this.debugging) {
                this.out.println("one or more characters in string to be parsed are not legal characters - rejection!");
            }
            return false;
        }
        if (!this.initialized) {
            System.err.println("automaton is not initialized - rejection!");
            return false;
        }
        if (this.isTrivialAutomaton()) {
            if (this.debugging) {
                this.out.println("automaton represents a trivial string mask (accepts all strings) - acceptance!");
            }
            return true;
        }
        if (parsableString.isEmpty()) {
            if (this.debugging) {
                this.out.println("string to be parsed is empty and not trivial automaton - rejection!");
            }
            return false;
        }
        boolean b = false;
        int n = 0;
        int n2 = 0;
        if (parsableString.charArray[0] == this.initialState.character || isWildcardCharacter(this.initialState.character)) {
            WildcardStringParserState wildcardStringParserState = this.initialState;
            parsableString.index = 0;
            if (isFreePassCharacter(wildcardStringParserState.character)) {
                ++n;
            }
            for (int i = 0; i < parsableString.length(); ++i) {
                if (this.debugging) {
                    this.out.println();
                }
                if (this.debugging) {
                    this.out.println("parsing - index number " + i + ", active char: '" + parsableString.getActiveChar() + "' char string index: " + parsableString.index + " number of chars since last free-range state: " + n2);
                }
                if (this.debugging) {
                    this.out.println("parsing - state: " + wildcardStringParserState.automatonStateNumber + " '" + wildcardStringParserState.character + "' - no of free-pass chars read: " + n);
                }
                if (this.debugging) {
                    this.out.println("parsing - hasPerformedFreeRangeMovement: " + b);
                }
                if (wildcardStringParserState.nextState == null) {
                    if (this.debugging) {
                        this.out.println("parsing - runnerState.nextState == null");
                    }
                    if (isFreeRangeCharacter(wildcardStringParserState.character)) {
                        if (!b) {
                            if (this.debugging) {
                                this.out.println("no subsequent state (final state) and the state represents '*' - no skipping performed - acceptance!");
                            }
                            return true;
                        }
                        if (parsableString.reachedEndOfString()) {
                            if (n > n2) {
                                if (this.debugging) {
                                    this.out.println("no subsequent state (final state) and the state represents '*' - end of parsing string, but not enough characters read - rejection!");
                                }
                                return false;
                            }
                            if (this.debugging) {
                                this.out.println("no subsequent state (final state) and the state represents '*' - end of parsing string and enough characters read - acceptance!");
                            }
                            return true;
                        }
                        else {
                            if (n <= n2) {
                                if (this.debugging) {
                                    this.out.println("no subsequent state (final state) and the state represents '*' - not the end of parsing string, but enough characters read - acceptance!");
                                }
                                return true;
                            }
                            if (this.debugging) {
                                this.out.println("no subsequent state (final state) and the state represents '*' - not the end of parsing string and not enough characters read - read next character");
                            }
                            final ParsableString parsableString2 = parsableString;
                            ++parsableString2.index;
                            ++n2;
                        }
                    }
                    else if (parsableString.reachedEndOfString()) {
                        if (b && n > n2) {
                            if (this.debugging) {
                                this.out.println("no subsequent state (final state) and skipping has been performed and end of parsing string, but not enough characters read - rejection!");
                            }
                            return false;
                        }
                        if (this.debugging) {
                            this.out.println("no subsequent state (final state) and the end of the string to test is reached - acceptance!");
                        }
                        return true;
                    }
                    else if (this.debugging) {
                        this.out.println("parsing - escaping process...");
                    }
                }
                else {
                    if (this.debugging) {
                        this.out.println("parsing - runnerState.nextState != null");
                    }
                    if (isFreeRangeCharacter(wildcardStringParserState.character)) {
                        n = 0;
                        n2 = 0;
                        for (WildcardStringParserState wildcardStringParserState2 = wildcardStringParserState.nextState; wildcardStringParserState2 != null && isFreePassCharacter(wildcardStringParserState2.character); wildcardStringParserState2 = wildcardStringParserState2.nextState) {
                            wildcardStringParserState = wildcardStringParserState2;
                            b = true;
                            ++n;
                        }
                        if (wildcardStringParserState.nextState == null) {
                            if (this.debugging) {
                                this.out.println();
                            }
                            if (this.debugging) {
                                this.out.println("parsing - index number " + i + ", active char: '" + parsableString.getActiveChar() + "' char string index: " + parsableString.index + " number of chars since last free-range state: " + n2);
                            }
                            if (this.debugging) {
                                this.out.println("parsing - state: " + wildcardStringParserState.automatonStateNumber + " '" + wildcardStringParserState.character + "' - no of free-pass chars read: " + n);
                            }
                            if (this.debugging) {
                                this.out.println("parsing - hasPerformedFreeRangeMovement: " + b);
                            }
                            return b && n >= n2;
                        }
                    }
                    if (isFreeRangeCharacter(wildcardStringParserState.nextState.character)) {
                        wildcardStringParserState = wildcardStringParserState.nextState;
                        final ParsableString parsableString3 = parsableString;
                        ++parsableString3.index;
                        ++n2;
                    }
                    else if (isFreePassCharacter(wildcardStringParserState.nextState.character)) {
                        wildcardStringParserState = wildcardStringParserState.nextState;
                        final ParsableString parsableString4 = parsableString;
                        ++parsableString4.index;
                        ++n;
                        ++n2;
                    }
                    else if (!parsableString.reachedEndOfString() && wildcardStringParserState.nextState.character == parsableString.getSubsequentChar()) {
                        wildcardStringParserState = wildcardStringParserState.nextState;
                        final ParsableString parsableString5 = parsableString;
                        ++parsableString5.index;
                        ++n2;
                    }
                    else {
                        if (wildcardStringParserState.lastFreeRangeState == null) {
                            if (this.debugging) {
                                this.out.println("the next state does not represent the same character as the next character in the string to test, and there are no last-free-range-state - rejection!");
                            }
                            return false;
                        }
                        wildcardStringParserState = wildcardStringParserState.lastFreeRangeState;
                        final ParsableString parsableString6 = parsableString;
                        ++parsableString6.index;
                        ++n2;
                    }
                }
            }
            if (this.debugging) {
                this.out.println("finished reading parsing string and not at any final state - rejection!");
            }
            return false;
        }
        if (this.debugging) {
            this.out.println("cannot enter first automaton state - rejection!");
        }
        return false;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        if (!this.initialized) {
            sb.append(this.getClass().getName());
            sb.append(":  Not initialized properly!");
            sb.append("\n");
            sb.append("\n");
        }
        else {
            WildcardStringParserState wildcardStringParserState = this.initialState;
            sb.append(this.getClass().getName());
            sb.append(":  String mask ");
            sb.append(this.stringMask);
            sb.append("\n");
            sb.append("\n");
            sb.append("      Automaton: ");
            while (wildcardStringParserState != null) {
                sb.append(wildcardStringParserState.automatonStateNumber);
                sb.append(": ");
                sb.append(wildcardStringParserState.character);
                sb.append(" (");
                if (wildcardStringParserState.lastFreeRangeState != null) {
                    sb.append(wildcardStringParserState.lastFreeRangeState.automatonStateNumber);
                }
                else {
                    sb.append("-");
                }
                sb.append(")");
                if (wildcardStringParserState.nextState != null) {
                    sb.append("   -->   ");
                }
                wildcardStringParserState = wildcardStringParserState.nextState;
            }
            sb.append("\n");
            sb.append("      Format: <state index>: <character> (<last free state>)");
            sb.append("\n");
            sb.append("      Number of strings parsed: ").append(this.totalNumberOfStringsParsed);
            sb.append("\n");
        }
        return sb.toString();
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj instanceof WildcardStringParser) {
            final WildcardStringParser wildcardStringParser = (WildcardStringParser)obj;
            return wildcardStringParser.initialized == this.initialized && wildcardStringParser.stringMask == this.stringMask;
        }
        return super.equals(obj);
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
    
    @Override
    protected Object clone() throws CloneNotSupportedException {
        if (this.initialized) {
            return new WildcardStringParser(this.stringMask);
        }
        return null;
    }
    
    @Override
    protected void finalize() throws Throwable {
    }
    
    static {
        ALPHABET = new char[] { 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '\u00e6', '\u00f8', '\u00e5', 'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'N', 'M', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '\u00c6', '\u00d8', '\u00c5', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '.', '_', '-' };
    }
    
    class WildcardStringParserState
    {
        int automatonStateNumber;
        char character;
        WildcardStringParserState previousState;
        WildcardStringParserState nextState;
        WildcardStringParserState lastFreeRangeState;
        
        public WildcardStringParserState(final char character) {
            this.character = character;
        }
    }
    
    class ParsableString
    {
        char[] charArray;
        int index;
        
        ParsableString(final String s) {
            if (s != null) {
                this.charArray = s.toCharArray();
            }
            this.index = -1;
        }
        
        boolean reachedEndOfString() {
            return this.index == this.charArray.length - 1;
        }
        
        int length() {
            return this.charArray.length;
        }
        
        char getActiveChar() {
            if (this.index > -1 && this.index < this.charArray.length) {
                return this.charArray[this.index];
            }
            System.err.println(this.getClass().getName() + ": trying to access character outside character array!");
            return ' ';
        }
        
        char getSubsequentChar() {
            if (this.index > -1 && this.index + 1 < this.charArray.length) {
                return this.charArray[this.index + 1];
            }
            System.err.println(this.getClass().getName() + ": trying to access character outside character array!");
            return ' ';
        }
        
        boolean checkString() {
            if (!this.isEmpty()) {
                for (int i = 0; i < this.charArray.length; ++i) {
                    if (!WildcardStringParser.isInAlphabet(this.charArray[i])) {
                        return false;
                    }
                }
            }
            return true;
        }
        
        boolean isEmpty() {
            return this.charArray == null || this.charArray.length == 0;
        }
        
        @Override
        public String toString() {
            return new String(this.charArray);
        }
    }
}
