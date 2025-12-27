package log;

public class LogService {

    public static void startProcess() {
        System.out.println("[INFO] 処理開始");
    }

    public static void executeStep(int step) {
        System.out.println("[INFO] 処理ステップ開始: step=" + step);

        if (step == 2) {
            System.err.println("[ERROR] エラー発生: step=2で異常");
        }

        System.out.println("[INFO] 処理ステップ終了: step=" + step);
    }

    public static void endProcess() {
        System.out.println("[INFO] 処理終了");
    }
}
