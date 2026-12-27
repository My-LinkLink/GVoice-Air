package com.gvoice.air.core;

/** 仅匹配同一前台窗口中的控件描述。聊天正文、听写和屏幕共享按钮不参与判断。 */
public final class AppVoiceControls {
    public enum Action { WAIT, START, IN_CALL }
    public enum Role { OTHER, ANCHOR, START }

    private final boolean chatGpt;
    private int starts;
    private boolean composer;
    private boolean end;
    private boolean mic;

    public AppVoiceControls(boolean chatGpt) {
        this.chatGpt = chatGpt;
    }

    public boolean isStart(CharSequence description) {
        return chatGpt
                ? matches(description, "开始语音对话", "Start voice conversation")
                : matches(description, "打开 Gemini Live", "Open Gemini Live", "Open Live");
    }

    public Role observe(CharSequence description) {
        if (description == null || description.length() == 0 || description.length() > 48) return Role.OTHER;
        if (isStart(description)) {
            starts++;
            return Role.START;
        }
        boolean anchor = chatGpt
                ? matches(description, "导航菜单", "Navigation menu", "Open navigation menu", "Open sidebar")
                : matches(description, "添加附件", "Add attachment", "Add attachments", "Add files");
        if (anchor) {
            composer = true;
            return Role.ANCHOR;
        }
        if (chatGpt) {
            end |= matches(description, "结束", "结束语音对话", "End", "End voice conversation", "End call");
            mic |= matches(description, "关闭麦克风", "打开麦克风", "开启麦克风", "Mute microphone",
                    "Unmute microphone", "Turn off microphone", "Turn on microphone");
        } else {
            end |= matches(description, "结束 Live 模式", "结束 Live", "End Live mode", "End Live");
            mic |= matches(description, "打开/关闭麦克风", "Toggle microphone", "Turn microphone on or off",
                    "Mute microphone", "Unmute microphone");
        }
        return Role.OTHER;
    }

    public Action action() {
        if (end && mic) return Action.IN_CALL;
        if (!end && !mic && composer && starts == 1) return Action.START;
        return Action.WAIT;
    }

    private static boolean matches(CharSequence description, String... labels) {
        if (description == null) return false;
        for (String label : labels) {
            if (label.equalsIgnoreCase(description.toString())) return true;
        }
        return false;
    }
}
