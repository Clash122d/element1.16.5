// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.external.hocon.impl;

enum TokenType
{
    START, 
    END, 
    COMMA, 
    EQUALS, 
    COLON, 
    OPEN_CURLY, 
    CLOSE_CURLY, 
    OPEN_SQUARE, 
    CLOSE_SQUARE, 
    VALUE, 
    NEWLINE, 
    UNQUOTED_TEXT, 
    IGNORED_WHITESPACE, 
    SUBSTITUTION, 
    PROBLEM, 
    COMMENT, 
    PLUS_EQUALS;
}
