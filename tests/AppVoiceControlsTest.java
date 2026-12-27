import com.gvoice.air.core.AppVoiceControls;
import com.gvoice.air.core.AppVoiceControls.Action;

/** 无需 Android SDK，直接用 javac 编译本文件和 AppVoiceControls.java。 */
public final class AppVoiceControlsTest {
    private static int checks;

    private static void check(boolean chatGpt, Action expected, String... labels) {
        AppVoiceControls controls = new AppVoiceControls(chatGpt);
        for (String label : labels) controls.observe(label);
        if (controls.action() != expected) {
            throw new AssertionError(java.util.Arrays.toString(labels) + " -> " + controls.action());
        }
        checks++;
    }

    public static void main(String[] args) {
        check(true, Action.START, "导航菜单", "开始语音对话", "附件", "语音输入");
        check(true, Action.START, "Start voice conversation", "Open navigation menu");
        check(false, Action.START, "添加附件", "麦克风", "打开 Gemini Live");
        check(false, Action.START, "Open Gemini Live", "Add attachments");
        check(true, Action.IN_CALL, "关闭麦克风", "结束");
        check(true, Action.IN_CALL, "End call", "Unmute microphone");
        check(false, Action.IN_CALL, "结束 Live 模式", "打开/关闭麦克风");
        check(false, Action.IN_CALL, "Toggle microphone", "End Live mode");
        check(true, Action.IN_CALL, "开始语音对话", "导航菜单", "结束", "开启麦克风");
        check(false, Action.IN_CALL, "添加附件", "打开 Gemini Live", "打开/关闭麦克风", "结束 Live 模式");
        check(true, Action.WAIT, "开始语音对话");
        check(false, Action.WAIT, "打开 Gemini Live");
        check(true, Action.WAIT, "导航菜单", "开始语音对话", "开始语音对话");
        check(false, Action.WAIT, "添加附件", "Open Live", "打开 Gemini Live");
        check(true, Action.WAIT, "导航菜单", "开始语音对话", "结束");
        check(false, Action.WAIT, "添加附件", "打开 Gemini Live", "打开/关闭麦克风");
        check(true, Action.WAIT, "导航菜单", "打开 Gemini Live", "语音输入", "听写", "共享屏幕", "打开视频");
        check(false, Action.WAIT, "添加附件", "开始语音对话", "麦克风", "相机", "屏幕共享");
        check(true, Action.WAIT, "导航菜单", "点击开始语音对话", "开始语音对话吗？", "Start voice conversation now");
        check(false, Action.WAIT, "添加附件", "如何打开 Gemini Live", "Live", "Voice Search");
        check(true, Action.WAIT, "结束 Live 模式", "打开/关闭麦克风");
        check(false, Action.WAIT, "结束", "关闭麦克风");
        check(true, Action.WAIT, null, "");
        check(false, Action.WAIT, null, "");
        System.out.println("AppVoiceControls: " + checks + " passed");
    }
}
