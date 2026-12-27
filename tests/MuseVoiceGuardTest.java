import com.gvoice.air.core.MuseVoiceGuard;

// javac -encoding UTF-8 -d build/tests src/com/gvoice/air/core/MuseVoiceGuard.java tests/MuseVoiceGuardTest.java
// java -cp build/tests MuseVoiceGuardTest
public final class MuseVoiceGuardTest {
    private static void check(boolean result, String scenario) {
        if (!result) throw new AssertionError(scenario);
    }

    public static void main(String[] args) {
        check(MuseVoiceGuard.isStartButton("", "发起语音通话"), "overlay call entry");
        check(MuseVoiceGuard.isEndButton("结束通话"), "overlay end control");
        check(MuseVoiceGuard.isMuteButton("静音"), "overlay mute control");
        check(MuseVoiceGuard.isMuteButton("取消静音"), "muted overlay");
        check(!MuseVoiceGuard.isEndButton("取消语音输入"), "dictation is not a call");
        String call = "hatch-voice-call-button";
        check(MuseVoiceGuard.isStartButton(call, null), "Muse call button without description");
        check(MuseVoiceGuard.isStartButton(MuseVoiceGuard.id("com.facebook.aura:id/" + call), null), "qualified id");
        check(!MuseVoiceGuard.isStartButton(MuseVoiceGuard.id("other:id/" + call), "voice call"), "foreign id");
        check(MuseVoiceGuard.isStartButton("", "开始语音通话"), "described button");
        check(MuseVoiceGuard.isStartButton("", "Talk to Muse"), "English button");
        for (String label : new String[] {"语音输入", "取消语音输入", "发消息", "拍照并发送", "分享截图",
                "静音", "结束通话", "结束语音通话", "话筒", "Voice input", "Mute", "End call",
                "Microphone", "邀请好友", "send", "start video call", "点击开始语音通话"}) {
            check(!MuseVoiceGuard.isStartButton("", label), label);
        }
        for (String control : new String[] {"hatch-voice-end-call-button", "hatch-voice-mute-button",
                "hatch-floating-call-controls", "hatch-voice-call-connecting"}) {
            check(MuseVoiceGuard.isCallControl(control), control);
            check(!MuseVoiceGuard.isStartButton(control, "语音通话"), "must not toggle " + control);
        }
        check(!MuseVoiceGuard.isStartButton("hatch-message-input", "语音通话"), "message field");
        check(!MuseVoiceGuard.isStartButton("hatch-voice-call-connected", null), "connected");
        System.out.println("MuseVoiceGuardTest passed");
    }
}
