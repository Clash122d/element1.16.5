// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.atn;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.IntegerList;
import java.util.Iterator;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.IntervalSet;
import ru.elementcraft.commons.__libraries__.org.antlr.v4.runtime.misc.Pair;
import java.util.ArrayList;
import java.io.InvalidClassException;
import java.util.Locale;

public class ATNDeserializer
{
    public static final int SERIALIZED_VERSION;
    private final ATNDeserializationOptions deserializationOptions;
    
    public ATNDeserializer() {
        this(ATNDeserializationOptions.getDefaultOptions());
    }
    
    public ATNDeserializer(ATNDeserializationOptions deserializationOptions) {
        if (deserializationOptions == null) {
            deserializationOptions = ATNDeserializationOptions.getDefaultOptions();
        }
        this.deserializationOptions = deserializationOptions;
    }
    
    public ATN deserialize(final char[] data) {
        return this.deserialize(decodeIntsEncodedAs16BitWords(data));
    }
    
    public ATN deserialize(final int[] data) {
        int p = 0;
        final int version = data[p++];
        if (version != ATNDeserializer.SERIALIZED_VERSION) {
            final String reason = String.format(Locale.getDefault(), "Could not deserialize ATN with version %d (expected %d).", version, ATNDeserializer.SERIALIZED_VERSION);
            throw new UnsupportedOperationException(new InvalidClassException(ATN.class.getName(), reason));
        }
        final ATNType grammarType = ATNType.values()[data[p++]];
        final int maxTokenType = data[p++];
        final ATN atn = new ATN(grammarType, maxTokenType);
        final List<Pair<LoopEndState, Integer>> loopBackStateNumbers = new ArrayList<Pair<LoopEndState, Integer>>();
        final List<Pair<BlockStartState, Integer>> endStateNumbers = new ArrayList<Pair<BlockStartState, Integer>>();
        for (int nstates = data[p++], i = 0; i < nstates; ++i) {
            final int stype = data[p++];
            if (stype == 0) {
                atn.addState(null);
            }
            else {
                final int ruleIndex = data[p++];
                final ATNState s = this.stateFactory(stype, ruleIndex);
                if (stype == 12) {
                    final int loopBackStateNumber = data[p++];
                    loopBackStateNumbers.add(new Pair<LoopEndState, Integer>((LoopEndState)s, loopBackStateNumber));
                }
                else if (s instanceof BlockStartState) {
                    final int endStateNumber = data[p++];
                    endStateNumbers.add(new Pair<BlockStartState, Integer>((BlockStartState)s, endStateNumber));
                }
                atn.addState(s);
            }
        }
        for (final Pair<LoopEndState, Integer> pair : loopBackStateNumbers) {
            pair.a.loopBackState = atn.states.get(pair.b);
        }
        for (final Pair<BlockStartState, Integer> pair2 : endStateNumbers) {
            pair2.a.endState = atn.states.get(pair2.b);
        }
        for (int numNonGreedyStates = data[p++], j = 0; j < numNonGreedyStates; ++j) {
            final int stateNumber = data[p++];
            atn.states.get(stateNumber).nonGreedy = true;
        }
        for (int numPrecedenceStates = data[p++], k = 0; k < numPrecedenceStates; ++k) {
            final int stateNumber2 = data[p++];
            atn.states.get(stateNumber2).isLeftRecursiveRule = true;
        }
        final int nrules = data[p++];
        if (atn.grammarType == ATNType.LEXER) {
            atn.ruleToTokenType = new int[nrules];
        }
        atn.ruleToStartState = new RuleStartState[nrules];
        for (int l = 0; l < nrules; ++l) {
            final int s2 = data[p++];
            final RuleStartState startState = atn.states.get(s2);
            atn.ruleToStartState[l] = startState;
            if (atn.grammarType == ATNType.LEXER) {
                final int tokenType = data[p++];
                atn.ruleToTokenType[l] = tokenType;
            }
        }
        atn.ruleToStopState = new RuleStopState[nrules];
        for (final ATNState state : atn.states) {
            if (!(state instanceof RuleStopState)) {
                continue;
            }
            final RuleStopState stopState = (RuleStopState)state;
            atn.ruleToStopState[state.ruleIndex] = stopState;
            atn.ruleToStartState[state.ruleIndex].stopState = stopState;
        }
        for (int nmodes = data[p++], m = 0; m < nmodes; ++m) {
            final int s3 = data[p++];
            atn.modeToStartState.add(atn.states.get(s3));
        }
        final List<IntervalSet> sets = new ArrayList<IntervalSet>();
        p = this.deserializeSets(data, p, sets);
        for (int nedges = data[p++], i2 = 0; i2 < nedges; ++i2) {
            final int src = data[p];
            final int trg = data[p + 1];
            final int ttype = data[p + 2];
            final int arg1 = data[p + 3];
            final int arg2 = data[p + 4];
            final int arg3 = data[p + 5];
            final Transition trans = this.edgeFactory(atn, ttype, src, trg, arg1, arg2, arg3, sets);
            final ATNState srcState = atn.states.get(src);
            srcState.addTransition(trans);
            p += 6;
        }
        for (final ATNState state2 : atn.states) {
            for (int i3 = 0; i3 < state2.getNumberOfTransitions(); ++i3) {
                final Transition t = state2.transition(i3);
                if (t instanceof RuleTransition) {
                    final RuleTransition ruleTransition = (RuleTransition)t;
                    int outermostPrecedenceReturn = -1;
                    if (atn.ruleToStartState[ruleTransition.target.ruleIndex].isLeftRecursiveRule && ruleTransition.precedence == 0) {
                        outermostPrecedenceReturn = ruleTransition.target.ruleIndex;
                    }
                    final EpsilonTransition returnTransition = new EpsilonTransition(ruleTransition.followState, outermostPrecedenceReturn);
                    atn.ruleToStopState[ruleTransition.target.ruleIndex].addTransition(returnTransition);
                }
            }
        }
        for (final ATNState state2 : atn.states) {
            if (state2 instanceof BlockStartState) {
                if (((BlockStartState)state2).endState == null) {
                    throw new IllegalStateException();
                }
                if (((BlockStartState)state2).endState.startState != null) {
                    throw new IllegalStateException();
                }
                ((BlockStartState)state2).endState.startState = (BlockStartState)state2;
            }
            if (state2 instanceof PlusLoopbackState) {
                final PlusLoopbackState loopbackState = (PlusLoopbackState)state2;
                for (int i4 = 0; i4 < loopbackState.getNumberOfTransitions(); ++i4) {
                    final ATNState target = loopbackState.transition(i4).target;
                    if (target instanceof PlusBlockStartState) {
                        ((PlusBlockStartState)target).loopBackState = loopbackState;
                    }
                }
            }
            else {
                if (!(state2 instanceof StarLoopbackState)) {
                    continue;
                }
                final StarLoopbackState loopbackState2 = (StarLoopbackState)state2;
                for (int i4 = 0; i4 < loopbackState2.getNumberOfTransitions(); ++i4) {
                    final ATNState target = loopbackState2.transition(i4).target;
                    if (target instanceof StarLoopEntryState) {
                        ((StarLoopEntryState)target).loopBackState = loopbackState2;
                    }
                }
            }
        }
        for (int ndecisions = data[p++], i5 = 1; i5 <= ndecisions; ++i5) {
            final int s4 = data[p++];
            final DecisionState decState = atn.states.get(s4);
            atn.decisionToState.add(decState);
            decState.decision = i5 - 1;
        }
        if (atn.grammarType == ATNType.LEXER) {
            atn.lexerActions = new LexerAction[data[p++]];
            for (int i5 = 0; i5 < atn.lexerActions.length; ++i5) {
                final LexerActionType actionType = LexerActionType.values()[data[p++]];
                final int data2 = data[p++];
                final int data3 = data[p++];
                final LexerAction lexerAction = this.lexerActionFactory(actionType, data2, data3);
                atn.lexerActions[i5] = lexerAction;
            }
        }
        this.markPrecedenceDecisions(atn);
        if (this.deserializationOptions.isVerifyATN()) {
            this.verifyATN(atn);
        }
        if (this.deserializationOptions.isGenerateRuleBypassTransitions() && atn.grammarType == ATNType.PARSER) {
            atn.ruleToTokenType = new int[atn.ruleToStartState.length];
            for (int i5 = 0; i5 < atn.ruleToStartState.length; ++i5) {
                atn.ruleToTokenType[i5] = atn.maxTokenType + i5 + 1;
            }
            for (int i5 = 0; i5 < atn.ruleToStartState.length; ++i5) {
                final BasicBlockStartState bypassStart = new BasicBlockStartState();
                bypassStart.ruleIndex = i5;
                atn.addState(bypassStart);
                final BlockEndState bypassStop = new BlockEndState();
                bypassStop.ruleIndex = i5;
                atn.addState(bypassStop);
                bypassStart.endState = bypassStop;
                atn.defineDecisionState(bypassStart);
                bypassStop.startState = bypassStart;
                Transition excludeTransition = null;
                ATNState endState;
                if (atn.ruleToStartState[i5].isLeftRecursiveRule) {
                    endState = null;
                    for (final ATNState state3 : atn.states) {
                        if (state3.ruleIndex != i5) {
                            continue;
                        }
                        if (!(state3 instanceof StarLoopEntryState)) {
                            continue;
                        }
                        final ATNState maybeLoopEndState = state3.transition(state3.getNumberOfTransitions() - 1).target;
                        if (!(maybeLoopEndState instanceof LoopEndState)) {
                            continue;
                        }
                        if (maybeLoopEndState.epsilonOnlyTransitions && maybeLoopEndState.transition(0).target instanceof RuleStopState) {
                            endState = state3;
                            break;
                        }
                    }
                    if (endState == null) {
                        throw new UnsupportedOperationException("Couldn't identify final state of the precedence rule prefix section.");
                    }
                    excludeTransition = ((StarLoopEntryState)endState).loopBackState.transition(0);
                }
                else {
                    endState = atn.ruleToStopState[i5];
                }
                for (final ATNState state3 : atn.states) {
                    for (final Transition transition : state3.transitions) {
                        if (transition == excludeTransition) {
                            continue;
                        }
                        if (transition.target != endState) {
                            continue;
                        }
                        transition.target = bypassStop;
                    }
                }
                while (atn.ruleToStartState[i5].getNumberOfTransitions() > 0) {
                    final Transition transition2 = atn.ruleToStartState[i5].removeTransition(atn.ruleToStartState[i5].getNumberOfTransitions() - 1);
                    bypassStart.addTransition(transition2);
                }
                atn.ruleToStartState[i5].addTransition(new EpsilonTransition(bypassStart));
                bypassStop.addTransition(new EpsilonTransition(endState));
                final ATNState matchState = new BasicState();
                atn.addState(matchState);
                matchState.addTransition(new AtomTransition(bypassStop, atn.ruleToTokenType[i5]));
                bypassStart.addTransition(new EpsilonTransition(matchState));
            }
            if (this.deserializationOptions.isVerifyATN()) {
                this.verifyATN(atn);
            }
        }
        return atn;
    }
    
    private int deserializeSets(final int[] data, int p, final List<IntervalSet> sets) {
        for (int nsets = data[p++], i = 0; i < nsets; ++i) {
            final int nintervals = data[p];
            ++p;
            final IntervalSet set = new IntervalSet(new int[0]);
            sets.add(set);
            final boolean containsEof = data[p++] != 0;
            if (containsEof) {
                set.add(-1);
            }
            for (int j = 0; j < nintervals; ++j) {
                final int a = data[p++];
                final int b = data[p++];
                set.add(a, b);
            }
        }
        return p;
    }
    
    protected void markPrecedenceDecisions(final ATN atn) {
        for (final ATNState state : atn.states) {
            if (!(state instanceof StarLoopEntryState)) {
                continue;
            }
            if (!atn.ruleToStartState[state.ruleIndex].isLeftRecursiveRule) {
                continue;
            }
            final ATNState maybeLoopEndState = state.transition(state.getNumberOfTransitions() - 1).target;
            if (!(maybeLoopEndState instanceof LoopEndState) || !maybeLoopEndState.epsilonOnlyTransitions || !(maybeLoopEndState.transition(0).target instanceof RuleStopState)) {
                continue;
            }
            ((StarLoopEntryState)state).isPrecedenceDecision = true;
        }
    }
    
    protected void verifyATN(final ATN atn) {
        for (final ATNState state : atn.states) {
            if (state == null) {
                continue;
            }
            this.checkCondition(state.onlyHasEpsilonTransitions() || state.getNumberOfTransitions() <= 1);
            if (state instanceof PlusBlockStartState) {
                this.checkCondition(((PlusBlockStartState)state).loopBackState != null);
            }
            if (state instanceof StarLoopEntryState) {
                final StarLoopEntryState starLoopEntryState = (StarLoopEntryState)state;
                this.checkCondition(starLoopEntryState.loopBackState != null);
                this.checkCondition(starLoopEntryState.getNumberOfTransitions() == 2);
                if (starLoopEntryState.transition(0).target instanceof StarBlockStartState) {
                    this.checkCondition(starLoopEntryState.transition(1).target instanceof LoopEndState);
                    this.checkCondition(!starLoopEntryState.nonGreedy);
                }
                else {
                    if (!(starLoopEntryState.transition(0).target instanceof LoopEndState)) {
                        throw new IllegalStateException();
                    }
                    this.checkCondition(starLoopEntryState.transition(1).target instanceof StarBlockStartState);
                    this.checkCondition(starLoopEntryState.nonGreedy);
                }
            }
            if (state instanceof StarLoopbackState) {
                this.checkCondition(state.getNumberOfTransitions() == 1);
                this.checkCondition(state.transition(0).target instanceof StarLoopEntryState);
            }
            if (state instanceof LoopEndState) {
                this.checkCondition(((LoopEndState)state).loopBackState != null);
            }
            if (state instanceof RuleStartState) {
                this.checkCondition(((RuleStartState)state).stopState != null);
            }
            if (state instanceof BlockStartState) {
                this.checkCondition(((BlockStartState)state).endState != null);
            }
            if (state instanceof BlockEndState) {
                this.checkCondition(((BlockEndState)state).startState != null);
            }
            if (state instanceof DecisionState) {
                final DecisionState decisionState = (DecisionState)state;
                this.checkCondition(decisionState.getNumberOfTransitions() <= 1 || decisionState.decision >= 0);
            }
            else {
                this.checkCondition(state.getNumberOfTransitions() <= 1 || state instanceof RuleStopState);
            }
        }
    }
    
    protected void checkCondition(final boolean condition) {
        this.checkCondition(condition, null);
    }
    
    protected void checkCondition(final boolean condition, final String message) {
        if (!condition) {
            throw new IllegalStateException(message);
        }
    }
    
    protected static int toInt(final char c) {
        return c;
    }
    
    protected static int toInt32(final char[] data, final int offset) {
        return data[offset] | data[offset + 1] << 16;
    }
    
    protected static int toInt32(final int[] data, final int offset) {
        return data[offset] | data[offset + 1] << 16;
    }
    
    protected Transition edgeFactory(final ATN atn, final int type, final int src, final int trg, final int arg1, final int arg2, final int arg3, final List<IntervalSet> sets) {
        final ATNState target = atn.states.get(trg);
        switch (type) {
            case 1: {
                return new EpsilonTransition(target);
            }
            case 2: {
                if (arg3 != 0) {
                    return new RangeTransition(target, -1, arg2);
                }
                return new RangeTransition(target, arg1, arg2);
            }
            case 3: {
                final RuleTransition rt = new RuleTransition(atn.states.get(arg1), arg2, arg3, target);
                return rt;
            }
            case 4: {
                final PredicateTransition pt = new PredicateTransition(target, arg1, arg2, arg3 != 0);
                return pt;
            }
            case 10: {
                return new PrecedencePredicateTransition(target, arg1);
            }
            case 5: {
                if (arg3 != 0) {
                    return new AtomTransition(target, -1);
                }
                return new AtomTransition(target, arg1);
            }
            case 6: {
                final ActionTransition a = new ActionTransition(target, arg1, arg2, arg3 != 0);
                return a;
            }
            case 7: {
                return new SetTransition(target, sets.get(arg1));
            }
            case 8: {
                return new NotSetTransition(target, sets.get(arg1));
            }
            case 9: {
                return new WildcardTransition(target);
            }
            default: {
                throw new IllegalArgumentException("The specified transition type is not valid.");
            }
        }
    }
    
    protected ATNState stateFactory(final int type, final int ruleIndex) {
        ATNState s = null;
        switch (type) {
            case 0: {
                return null;
            }
            case 1: {
                s = new BasicState();
                break;
            }
            case 2: {
                s = new RuleStartState();
                break;
            }
            case 3: {
                s = new BasicBlockStartState();
                break;
            }
            case 4: {
                s = new PlusBlockStartState();
                break;
            }
            case 5: {
                s = new StarBlockStartState();
                break;
            }
            case 6: {
                s = new TokensStartState();
                break;
            }
            case 7: {
                s = new RuleStopState();
                break;
            }
            case 8: {
                s = new BlockEndState();
                break;
            }
            case 9: {
                s = new StarLoopbackState();
                break;
            }
            case 10: {
                s = new StarLoopEntryState();
                break;
            }
            case 11: {
                s = new PlusLoopbackState();
                break;
            }
            case 12: {
                s = new LoopEndState();
                break;
            }
            default: {
                final String message = String.format(Locale.getDefault(), "The specified state type %d is not valid.", type);
                throw new IllegalArgumentException(message);
            }
        }
        s.ruleIndex = ruleIndex;
        return s;
    }
    
    protected LexerAction lexerActionFactory(final LexerActionType type, final int data1, final int data2) {
        switch (type) {
            case CHANNEL: {
                return new LexerChannelAction(data1);
            }
            case CUSTOM: {
                return new LexerCustomAction(data1, data2);
            }
            case MODE: {
                return new LexerModeAction(data1);
            }
            case MORE: {
                return LexerMoreAction.INSTANCE;
            }
            case POP_MODE: {
                return LexerPopModeAction.INSTANCE;
            }
            case PUSH_MODE: {
                return new LexerPushModeAction(data1);
            }
            case SKIP: {
                return LexerSkipAction.INSTANCE;
            }
            case TYPE: {
                return new LexerTypeAction(data1);
            }
            default: {
                throw new IllegalArgumentException(String.format(Locale.getDefault(), "The specified lexer action type %s is not valid.", type));
            }
        }
    }
    
    public static IntegerList encodeIntsWith16BitWords(final IntegerList data) {
        final IntegerList data2 = new IntegerList((int)(data.size() * 1.5));
        for (int i = 0; i < data.size(); ++i) {
            int v = data.get(i);
            if (v == -1) {
                data2.add(65535);
                data2.add(65535);
            }
            else if (v <= 32767) {
                data2.add(v);
            }
            else {
                if (v >= Integer.MAX_VALUE) {
                    throw new UnsupportedOperationException("Serialized ATN data element[" + i + "] = " + v + " doesn't fit in 31 bits");
                }
                v &= Integer.MAX_VALUE;
                data2.add(v >> 16 | 0x8000);
                data2.add(v & 0xFFFF);
            }
        }
        return data2;
    }
    
    public static int[] decodeIntsEncodedAs16BitWords(final char[] data16) {
        return decodeIntsEncodedAs16BitWords(data16, false);
    }
    
    public static int[] decodeIntsEncodedAs16BitWords(final char[] data16, final boolean trimToSize) {
        final int[] data17 = new int[data16.length];
        int i = 0;
        int i2 = 0;
        while (i < data16.length) {
            final char v = data16[i++];
            if ((v & '\u8000') == 0x0) {
                data17[i2++] = v;
            }
            else {
                final char vnext = data16[i++];
                if (v == '\uffff' && vnext == '\uffff') {
                    data17[i2++] = -1;
                }
                else {
                    data17[i2++] = ((v & '\u7fff') << 16 | (vnext & '\uffff'));
                }
            }
        }
        if (trimToSize) {
            return Arrays.copyOf(data17, i2);
        }
        return data17;
    }
    
    static {
        SERIALIZED_VERSION = 4;
    }
}
