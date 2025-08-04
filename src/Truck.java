public class Truck extends Vehicle {
    
    private String type;
    private String name;
    private String model;
    private String color;
    private Owner owner;
    private Insuarnce insuarnce;
    
    
    public Truck(String type, String name, String model, String color, Owner owner, Insuarnce insuarnce, String licensePlat, int year){
        
        super(licensePlat, year);
        
        this.type = type;
        this.name = name;
        this.model = model;
        this.color = color;
        this.owner = owner;
        this.insuarnce = insuarnce; 
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public String getModel() {
        return model;
    }

    public String getColor() {
        return color;
    }
    
    public int getYear(){
        
        return super.getYear();
    }
    
    public String getLicensePlate(){
        
        return super.getLicensePlate();
    }
    
    public Owner getOwner() {
        return owner;
    }

    public Insuarnce getInsuarnce() {
        return insuarnce;
    }
    
    public String displyTruck(){
        
        return "The informations are\n" + 
                "Vehicl is :\n" + super.displayVehicle() +
                "\n#1 Type : " + getType() + 
                "\n#2 Name: "+ getName() +
                "\n#3 Model: "+ getModel() +
                "\n#4 Color: "+ getColor() +
                "\nOwner info --------> :" + owner.displayOwner() + 
                "\nInsuarnce info --------> :" + insuarnce.displayInsuarnce();
    }
    
   
}
