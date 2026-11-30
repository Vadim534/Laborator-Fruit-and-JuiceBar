package lab3;

public interface PreparabilLaComanda {
    String instructiuniPreparare();

    default int timpEstimatMinute() {
        return 3;
    }
}