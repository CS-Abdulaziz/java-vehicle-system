public class Vehicle {
    
    private String licensePlat;
    private int year;

    public Vehicle(String licensePlat, int year) {
        
        this.licensePlat = licensePlat;
        this.year = year;
    }

    public void setLicensePlat(String licensePlat) {
        
        this.licensePlat = licensePlat;
    }

    public void setYear(int year) {
        
        this.year = year;
    }

    public String getLicensePlate() {
        
        return licensePlat;
    }

    public int getYear() {
        
        return year;
    }
    
    
    public String displayVehicle(){
        
        return String.format("LicensePlate : %s\nyear: %d", getLicensePlate(), getYear());
    }
    
}
