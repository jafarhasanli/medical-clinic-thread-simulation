public enum Complaint {
    COLD(1),
    NAUSEA(2),
    HEADACHE(3),
    FEVER(4);

    private final int secondsToTreatComplaint;

    private Complaint(int secondsToTreatComplaint) {
        this.secondsToTreatComplaint = secondsToTreatComplaint;
    }

    public int getSecondsToTreatComplaint() {
        return secondsToTreatComplaint;
    }
}