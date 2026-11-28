public class Ticket {
    private int pnr;
    private String passengerName;
    private int age;
    private int trainNumber;
    private String trainName;
    private int seatsBooked;
    private double totalFare;
    private String status;

    public Ticket(int pnr, String passengerName, int age, int trainNumber, String trainName, int seatsBooked, double totalFare) {
        this.pnr = pnr;
        this.passengerName = passengerName;
        this.age = age;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.seatsBooked = seatsBooked;
        this.totalFare = totalFare;
        this.status = "CONFIRMED";
    }

    public int getPnr() { return pnr; }
    public String getPassengerName() { return passengerName; }
    public int getAge() { return age; }
    public int getTrainNumber() { return trainNumber; }
    public String getTrainName() { return trainName; }
    public int getSeatsBooked() { return seatsBooked; }
    public double getTotalFare() { return totalFare; }
    public String getStatus() { return status; }

    public void cancel() {
        this.status = "CANCELLED";
    }
    public void setStatus(String status) {
        this.status = status;
    }
}