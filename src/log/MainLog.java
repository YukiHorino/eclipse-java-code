package log;

public class MainLog {
    public static void main(String[] args) {
        LogService.startProcess();

        for (int i = 1; i <= 3; i++) {
            LogService.executeStep(i);
        }

        LogService.endProcess();
    }
}
