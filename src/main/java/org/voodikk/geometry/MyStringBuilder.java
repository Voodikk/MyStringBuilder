package org.voodikk.geometry;

import java.util.Stack;

public class MyStringBuilder {

    private StringBuilder stringBuilder;

    private Stack<String> history;


    public MyStringBuilder(String s) {
        this.stringBuilder = new StringBuilder(s);
        this.history = new Stack<>();
    }

    private void saveSnapshot() {
        history.push(stringBuilder.toString());
    }

    public MyStringBuilder append(String str) {
        saveSnapshot();
        stringBuilder.append(str);
        return this;
    }

    public void undo() {
        if (!history.isEmpty()) {
            String prev = history.pop();
            stringBuilder = new StringBuilder(prev);
        }
    }

    @Override
    public String toString() {
        return stringBuilder.toString();
    }
}
