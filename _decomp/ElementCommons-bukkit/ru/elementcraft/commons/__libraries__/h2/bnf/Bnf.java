// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.bnf;

import ru.elementcraft.commons.__libraries__.h2.bnf.context.DbContextRule;
import java.util.Iterator;
import java.util.StringTokenizer;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.h2.command.dml.Help;
import ru.elementcraft.commons.__libraries__.h2.tools.Csv;
import ru.elementcraft.commons.__libraries__.h2.util.StringUtils;
import java.io.IOException;
import java.sql.SQLException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.io.ByteArrayInputStream;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;

public class Bnf
{
    private final HashMap<String, RuleHead> ruleMap;
    private String syntax;
    private String currentToken;
    private String[] tokens;
    private char firstChar;
    private int index;
    private Rule lastRepeat;
    private ArrayList<RuleHead> statements;
    private String currentTopic;
    
    public Bnf() {
        this.ruleMap = new HashMap<String, RuleHead>();
    }
    
    public static Bnf getInstance(Reader reader) throws SQLException, IOException {
        final Bnf bnf = new Bnf();
        if (reader == null) {
            reader = new InputStreamReader(new ByteArrayInputStream(Utils.getResource("/ru/elementcraft/commons/__libraries__/h2/res/help.csv")), StandardCharsets.UTF_8);
        }
        bnf.parse(reader);
        return bnf;
    }
    
    public void addAlias(final String key, final String key2) {
        this.ruleMap.put(key, this.ruleMap.get(key2));
    }
    
    private void addFixedRule(final String s, final int n) {
        this.addRule(s, "Fixed", new RuleFixed(n));
    }
    
    private RuleHead addRule(final String str, final String s, final Rule rule) {
        final RuleHead value = new RuleHead(s, str, rule);
        if (this.ruleMap.putIfAbsent(StringUtils.toLowerEnglish(str.trim().replace(' ', '_')), value) != null) {
            throw new AssertionError((Object)("already exists: " + str));
        }
        return value;
    }
    
    private void parse(final Reader reader) throws SQLException, IOException {
        Rule rule = null;
        this.statements = new ArrayList<RuleHead>();
        final Csv csv = new Csv();
        csv.setLineCommentCharacter('#');
        final ResultSet read = csv.read(reader, null);
        while (read.next()) {
            final String trim = read.getString("SECTION").trim();
            if (trim.startsWith("System")) {
                continue;
            }
            final String string = read.getString("TOPIC");
            this.syntax = Help.stripAnnotationsFromSyntax(read.getString("SYNTAX"));
            this.currentTopic = trim;
            this.tokens = this.tokenize();
            this.index = 0;
            Rule rule2 = this.parseRule();
            if (trim.startsWith("Command")) {
                rule2 = new RuleList(rule2, new RuleElement(";\n\n", this.currentTopic), false);
            }
            final RuleHead addRule = this.addRule(string, trim, rule2);
            if (trim.startsWith("Function")) {
                if (rule == null) {
                    rule = rule2;
                }
                else {
                    rule = new RuleList(rule2, rule, true);
                }
            }
            else {
                if (!trim.startsWith("Commands")) {
                    continue;
                }
                this.statements.add(addRule);
            }
        }
        this.addRule("@func@", "Function", rule);
        this.addFixedRule("@ymd@", 0);
        this.addFixedRule("@hms@", 1);
        this.addFixedRule("@nanos@", 2);
        this.addFixedRule("anything_except_single_quote", 3);
        this.addFixedRule("single_character", 3);
        this.addFixedRule("anything_except_double_quote", 4);
        this.addFixedRule("anything_until_end_of_line", 5);
        this.addFixedRule("anything_until_comment_start_or_end", 6);
        this.addFixedRule("anything_except_two_dollar_signs", 8);
        this.addFixedRule("anything", 7);
        this.addFixedRule("@hex_start@", 10);
        this.addFixedRule("@concat@", 11);
        this.addFixedRule("@az_@", 12);
        this.addFixedRule("@af@", 13);
        this.addFixedRule("@digit@", 14);
        this.addFixedRule("@open_bracket@", 15);
        this.addFixedRule("@close_bracket@", 16);
        this.addFixedRule("json_text", 17);
    }
    
    public void visit(final BnfVisitor bnfVisitor, final String syntax) {
        this.syntax = syntax;
        this.tokens = this.tokenize();
        this.index = 0;
        final Rule rule = this.parseRule();
        rule.setLinks(this.ruleMap);
        rule.accept(bnfVisitor);
    }
    
    public static boolean startWithSpace(final String s) {
        return s.length() > 0 && Character.isWhitespace(s.charAt(0));
    }
    
    public static String getRuleMapKey(final String s) {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); ++i) {
            final char char1 = s.charAt(i);
            if (Character.isUpperCase(char1)) {
                sb.append('_').append(Character.toLowerCase(char1));
            }
            else {
                sb.append(char1);
            }
        }
        return sb.toString();
    }
    
    public RuleHead getRuleHead(final String key) {
        return this.ruleMap.get(key);
    }
    
    private Rule parseRule() {
        this.read();
        return this.parseOr();
    }
    
    private Rule parseOr() {
        Rule list = this.parseList();
        if (this.firstChar == '|') {
            this.read();
            list = new RuleList(list, this.parseOr(), true);
        }
        return this.lastRepeat = list;
    }
    
    private Rule parseList() {
        Rule token = this.parseToken();
        if (this.firstChar != '|' && this.firstChar != ']' && this.firstChar != '}' && this.firstChar != '\0') {
            token = new RuleList(token, this.parseList(), false);
        }
        return this.lastRepeat = token;
    }
    
    private RuleExtension parseExtension(final boolean b) {
        this.read();
        Rule rule;
        if (this.firstChar == '[') {
            this.read();
            rule = new RuleOptional(this.parseOr());
            if (this.firstChar != ']') {
                throw new AssertionError((Object)("expected ], got " + this.currentToken + " syntax:" + this.syntax));
            }
        }
        else if (this.firstChar == '{') {
            this.read();
            rule = this.parseOr();
            if (this.firstChar != '}') {
                throw new AssertionError((Object)("expected }, got " + this.currentToken + " syntax:" + this.syntax));
            }
        }
        else {
            rule = this.parseOr();
        }
        return new RuleExtension(rule, b);
    }
    
    private Rule parseToken() {
        Rule lastRepeat;
        if ((this.firstChar >= 'A' && this.firstChar <= 'Z') || (this.firstChar >= 'a' && this.firstChar <= 'z')) {
            lastRepeat = new RuleElement(this.currentToken, this.currentTopic);
        }
        else if (this.firstChar == '[') {
            this.read();
            lastRepeat = new RuleOptional(this.parseOr());
            if (this.firstChar != ']') {
                throw new AssertionError((Object)("expected ], got " + this.currentToken + " syntax:" + this.syntax));
            }
        }
        else if (this.firstChar == '{') {
            this.read();
            lastRepeat = this.parseOr();
            if (this.firstChar != '}') {
                throw new AssertionError((Object)("expected }, got " + this.currentToken + " syntax:" + this.syntax));
            }
        }
        else if (this.firstChar == '@') {
            if ("@commaDots@".equals(this.currentToken)) {
                lastRepeat = new RuleRepeat(new RuleList(new RuleElement(",", this.currentTopic), this.lastRepeat, false), true);
            }
            else if ("@dots@".equals(this.currentToken)) {
                lastRepeat = new RuleRepeat(this.lastRepeat, false);
            }
            else if ("@c@".equals(this.currentToken)) {
                lastRepeat = this.parseExtension(true);
            }
            else if ("@h2@".equals(this.currentToken)) {
                lastRepeat = this.parseExtension(false);
            }
            else {
                lastRepeat = new RuleElement(this.currentToken, this.currentTopic);
            }
        }
        else {
            lastRepeat = new RuleElement(this.currentToken, this.currentTopic);
        }
        this.lastRepeat = lastRepeat;
        this.read();
        return lastRepeat;
    }
    
    private void read() {
        if (this.index < this.tokens.length) {
            this.currentToken = this.tokens[this.index++];
            this.firstChar = this.currentToken.charAt(0);
        }
        else {
            this.currentToken = "";
            this.firstChar = '\0';
        }
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.index; ++i) {
            sb.append(this.tokens[i]).append(' ');
        }
        sb.append("[*]");
        for (int j = this.index; j < this.tokens.length; ++j) {
            sb.append(' ').append(this.tokens[j]);
        }
        return sb.toString();
    }
    
    private String[] tokenize() {
        final ArrayList list = new ArrayList();
        this.syntax = StringUtils.replaceAll(this.syntax, "yyyy-MM-dd", "@ymd@");
        this.syntax = StringUtils.replaceAll(this.syntax, "hh:mm:ss", "@hms@");
        this.syntax = StringUtils.replaceAll(this.syntax, "hh:mm", "@hms@");
        this.syntax = StringUtils.replaceAll(this.syntax, "mm:ss", "@hms@");
        this.syntax = StringUtils.replaceAll(this.syntax, "nnnnnnnnn", "@nanos@");
        this.syntax = StringUtils.replaceAll(this.syntax, "function", "@func@");
        this.syntax = StringUtils.replaceAll(this.syntax, "0x", "@hexStart@");
        this.syntax = StringUtils.replaceAll(this.syntax, ",...", "@commaDots@");
        this.syntax = StringUtils.replaceAll(this.syntax, "...", "@dots@");
        this.syntax = StringUtils.replaceAll(this.syntax, "||", "@concat@");
        this.syntax = StringUtils.replaceAll(this.syntax, "a-z|_", "@az_@");
        this.syntax = StringUtils.replaceAll(this.syntax, "A-Z|_", "@az_@");
        this.syntax = StringUtils.replaceAll(this.syntax, "A-F", "@af@");
        this.syntax = StringUtils.replaceAll(this.syntax, "0-9", "@digit@");
        this.syntax = StringUtils.replaceAll(this.syntax, "'['", "@openBracket@");
        this.syntax = StringUtils.replaceAll(this.syntax, "']'", "@closeBracket@");
        final StringTokenizer tokenizer = getTokenizer(this.syntax);
        while (tokenizer.hasMoreTokens()) {
            final String cache = StringUtils.cache(tokenizer.nextToken());
            if (cache.length() == 1 && " \r\n".indexOf(cache.charAt(0)) >= 0) {
                continue;
            }
            list.add(cache);
        }
        return list.toArray(new String[0]);
    }
    
    public HashMap<String, String> getNextTokenList(final String query) {
        final Sentence sentence = new Sentence();
        sentence.setQuery(query);
        try {
            for (final RuleHead ruleHead : this.statements) {
                if (!ruleHead.getSection().startsWith("Commands")) {
                    continue;
                }
                sentence.start();
                if (ruleHead.getRule().autoComplete(sentence)) {
                    break;
                }
            }
        }
        catch (final IllegalStateException ex) {}
        return sentence.getNext();
    }
    
    public void linkStatements() {
        final Iterator<RuleHead> iterator = this.ruleMap.values().iterator();
        while (iterator.hasNext()) {
            iterator.next().getRule().setLinks(this.ruleMap);
        }
    }
    
    public void updateTopic(String lowerEnglish, final DbContextRule rule) {
        lowerEnglish = StringUtils.toLowerEnglish(lowerEnglish);
        final RuleHead ruleHead = this.ruleMap.get(lowerEnglish);
        if (ruleHead == null) {
            final RuleHead ruleHead2 = new RuleHead("db", lowerEnglish, rule);
            this.ruleMap.put(lowerEnglish, ruleHead2);
            this.statements.add(ruleHead2);
        }
        else {
            ruleHead.setRule(rule);
        }
    }
    
    public ArrayList<RuleHead> getStatements() {
        return this.statements;
    }
    
    public static StringTokenizer getTokenizer(final String str) {
        return new StringTokenizer(str, " [](){}|.,\r\n<>:-+*/=\"!'$", true);
    }
}
