package designpatterns.chainOfResponsibilty;

public class Test {
    public static void main(String[] args) {
        LogProcessor logProcessor = new InfoLogProcessor(new DebugLogProcessor(null));

        logProcessor.log(LogProcessor.INFO, "This is info message");
        logProcessor.log(LogProcessor.DEBUG, "This is debug message");
    }
}
