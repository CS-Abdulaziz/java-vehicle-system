import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.Date;
import javax.swing.border.Border;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;  
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.ArrayList;



public class VehicleSystem extends JFrame {

    public VehicleSystem() {

        super("Vehicle system");
        setLayout(null);
        setSize(1500, 1000);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ImageIcon logo = new ImageIcon("Image5.PNG");
        setIconImage(logo.getImage());
        addComponent();
        setVisible(true);

    }

    
    
    private void addComponent(){

        JLabel backGroundlabel = new JLabel();
        JLabel picture = new JLabel();
        picture.setBounds(-10, -50, 400, 300);
        picture.setIcon(new ImageIcon("Image4.PNG"));

        ImageIcon image = new ImageIcon("19366.jpg");
        backGroundlabel.setOpaque(true);
        backGroundlabel.setBounds(0, 0, 1500, 1000);
        backGroundlabel.setIcon(image);

        JLabel textBackGround = new JLabel();

        ImageIcon image2 = new ImageIcon("Image3.PNG");
        textBackGround.setIcon(image2);
        textBackGround.setBackground(Color.GRAY);
        textBackGround.setBounds(390, 50, 1050, 120);

        JLabel textlabel = new JLabel();

        textlabel.setText("Vehicle System");
        textlabel.setHorizontalAlignment(JLabel.CENTER);
        textlabel.setFont(new Font("Montserrat", Font.BOLD, 40));
        textlabel.setForeground(Color.BLACK);
        textlabel.setBounds(120, 50, 1000, 100);

        JLabel usernameLabel = new JLabel("Username:");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 20));
        usernameLabel.setBounds(50, 250, 200, 30);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(180, 250, 200, 30);

        JLabel emailLabel = new JLabel("Email:");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 20));
        emailLabel.setBounds(50, 300, 200, 30);

        JTextField emailField = new JTextField();
        emailField.setBounds(180, 300, 200, 30);

        JLabel passwordLabel = new JLabel("Password:");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 20));
        passwordLabel.setBounds(50, 350, 200, 30);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(180, 350, 200, 30);

        String[] options = {"", "Car", "Truck"};
        JComboBox<String> vehicleOption = new JComboBox<>(options);
        vehicleOption.setBounds(180, 400, 200, 30);

        JLabel vehicleType = new JLabel("Vehicle type");
        vehicleType.setFont(new Font("Arial", Font.BOLD, 20));
        vehicleType.setBounds(50, 400, 200, 30);

        JButton submitButton = new JButton("Register");
        Border buttonBorder = BorderFactory.createLineBorder(Color.RED, 2);
        submitButton.setBorder(buttonBorder);

        submitButton.setBounds(550, 500, 150, 50);
        submitButton.setBackground(Color.BLACK);
        submitButton.setForeground(Color.RED);
        submitButton.setFont(new Font("Montserrat", Font.BOLD, 16));
        submitButton.setFocusPainted(false);
        submitButton.setOpaque(true);

        JCheckBox termsCheck = new JCheckBox("I agree the terms and conditions");
        termsCheck.setBounds(50, 450, 300, 30);

        JButton termsButton = new JButton("View Terms and conditions");
        termsButton.setBounds(50, 500, 200, 50);
        termsButton.setBackground(Color.BLACK);
        termsButton.setForeground(Color.RED);
        termsButton.setFont(new Font("Montserrat", Font.BOLD, 13));
        termsButton.setBorder(buttonBorder);

        termsButton.addActionListener(e -> {

            showTerms();

        });

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0, 0, 1500, 1000);
        layeredPane.add(backGroundlabel, Integer.valueOf(0));
        layeredPane.add(textBackGround, Integer.valueOf(1));
        layeredPane.add(textlabel, Integer.valueOf(2));
        layeredPane.add(usernameLabel, Integer.valueOf(3));
        layeredPane.add(usernameField, Integer.valueOf(4));
        layeredPane.add(emailLabel, Integer.valueOf(5));
        layeredPane.add(emailField, Integer.valueOf(6));
        layeredPane.add(passwordLabel, Integer.valueOf(7));
        layeredPane.add(passwordField, Integer.valueOf(8));
        layeredPane.add(picture, Integer.valueOf(9));
        layeredPane.add(vehicleOption, Integer.valueOf(10));
        layeredPane.add(vehicleType, Integer.valueOf(11));
        layeredPane.add(submitButton, Integer.valueOf(12));
        layeredPane.add(termsButton, Integer.valueOf(13));
        layeredPane.add(termsCheck, Integer.valueOf(14));


        add(layeredPane);

        submitButton.addActionListener(e ->{

            String userName = usernameField.getText();
            String email = emailField.getText();
            String password = new String(passwordField.getPassword());
            String vehicle = (String) vehicleOption.getSelectedItem();

            if (userName.isEmpty() || email.isEmpty() || password.isEmpty() || vehicle.equals("") || !termsCheck.isSelected()) {
                
                JOptionPane.showMessageDialog(this, "Please complete all fields ");
                
            }else if (password.length() < 8) {
                
                JOptionPane.showMessageDialog(this, "The password should not be less than 8, try again");

            }else if (!email.endsWith("@gmail.com") && !email.endsWith("@hotmail.com")) {
                
                JOptionPane.showMessageDialog(this, "The email should contain @gmail.com or @hotmail.com, try again");
            }
            else{

                JOptionPane.showMessageDialog(this, "Registration successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
                dispose();
                
                if (vehicle.equals("Car")) {

                    nextPageForCar();

                }else{

                    nextPageForTruck();
                }
                
            }
        });

        Border blackBorder = BorderFactory.createLineBorder(Color.BLACK, 7);
        getRootPane().setBorder(blackBorder);
        setVisible(true);

    }


    public void nextPageForCar(){

        JFrame frame2 = new JFrame("Vehicle System");
        frame2.setLayout(null);
        frame2.setSize(1500, 1000);
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame2.setLayout(null);
        
        ImageIcon logo = new ImageIcon("Image5.PNG");
        frame2.setIconImage(logo.getImage());

        JLabel backGroundlabel = new JLabel();
        ImageIcon image = new ImageIcon("resources/19366.jpg");
        backGroundlabel.setOpaque(true);
        backGroundlabel.setBounds(0, 0, 1500, 1000);
        backGroundlabel.setIcon(image);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0,0,1500, 1000);
        layeredPane.add(backGroundlabel, Integer.valueOf(0));
        frame2.add(layeredPane);

        JLabel textlabel = new JLabel();

        textlabel.setText("Car information");
        textlabel.setHorizontalAlignment(JLabel.CENTER);
        textlabel.setFont(new Font("Montserrat", Font.BOLD, 35));
        textlabel.setForeground(Color.lightGray);
        textlabel.setBounds(120, -30, 1000, 100);
        layeredPane.add(textlabel, Integer.valueOf(1));

        JLabel ownerName = new JLabel("owner's name:");
        ownerName.setForeground(Color.RED);
        ownerName.setFont(new Font("Arial", Font.BOLD, 15));
        ownerName.setBounds(20, 100, 200, 30);
        layeredPane.add(ownerName, Integer.valueOf(2));

        JTextField ownerNameField = new JTextField();
        ownerNameField.setBounds(150, 100, 200, 30);
        layeredPane.add(ownerNameField, Integer.valueOf(3));
        ownerNameField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerNameField.setBackground(Color.WHITE);
        ownerNameField.setSize(130, 25);
        JSeparator verticalSeparator = new JSeparator(SwingConstants.VERTICAL);
        verticalSeparator.setBounds(300, 0, 50, 800);  
        layeredPane.add(verticalSeparator, Integer.valueOf(4));


        JLabel ownerPhone = new JLabel("owner's phone:");
        ownerPhone.setForeground(Color.RED);
        ownerPhone.setFont(new Font("Arial", Font.BOLD, 15));
        ownerPhone.setBounds(20, 190, 200, 30);
        layeredPane.add(ownerPhone, Integer.valueOf(5));

        JTextField ownerPhoneField = new JTextField();
        ownerPhoneField.setBounds(150, 190, 200, 30);
        layeredPane.add(ownerPhoneField, Integer.valueOf(6));
        ownerPhoneField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerPhoneField.setBackground(Color.WHITE);
        ownerPhoneField.setSize(130, 25);
        
        JLabel ownerAddress = new JLabel("owner's Addres:");
        ownerAddress.setForeground(Color.RED);
        ownerAddress.setFont(new Font("Arial", Font.BOLD, 15));
        ownerAddress.setBounds(20, 280, 200, 30);
        layeredPane.add(ownerAddress, Integer.valueOf(7));

        JTextField ownerAddressField = new JTextField();
        ownerAddressField.setBounds(150, 280, 200, 30);
        layeredPane.add(ownerAddressField, Integer.valueOf(8));
        ownerAddressField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerAddressField.setBackground(Color.WHITE);
        ownerAddressField.setSize(130, 25);

        JLabel ownerCountry = new JLabel("owner's country:");
        ownerCountry.setForeground(Color.RED);
        ownerCountry.setFont(new Font("Arial", Font.BOLD, 15));
        ownerCountry.setBounds(20, 370, 200, 30);
        layeredPane.add(ownerCountry, Integer.valueOf(9));


        String[] countries = {"","Afghanistan", "Albania", "Algeria", "Argentina", "Australia", "Austria", "Bahrain", "Bangladesh", "Belgium", "Bolivia", "Brazil", "Bulgaria", "Canada", "Chile", "China", "Colombia", "Comoros", "Cuba", "Czech Republic", "Denmark", "Djibouti", "Dominican Republic", "Ecuador", "Egypt", "Ethiopia", "Finland", "France", "Germany", "Ghana", "Greece", "Guatemala", "Haiti", "Honduras", "Hungary", "India", "Indonesia", "Iran", "Iraq", "Ireland", "Italy", "Jamaica", "Japan", "Jordan", "Kenya", "Kuwait", "Lebanon", "Libya", "Malaysia", "Mauritania", "Mexico", "Morocco", "Nepal", "Netherlands", "New Zealand", "Nigeria", "Norway", "Oman", "Pakistan", "Palestine", "Peru", "Philippines", "Poland", "Portugal", "Qatar", "Romania", "Russia", "Saudi Arabia", "Somalia", "South Africa", "South Korea", "Spain", "Sri Lanka", "Sudan", "Sweden", "Switzerland", "Syria", "Thailand", "Tunisia", "Turkey", "Uganda", "Ukraine", "United Arab Emirates", "United Kingdom", "United States", "Venezuela", "Vietnam", "Yemen", "Zambia", "Zimbabwe"};
        JComboBox<String> countriesOptions = new JComboBox<>(countries); 
        countriesOptions.setBounds(150, 370, 140, 30);
        layeredPane.add(countriesOptions, Integer.valueOf(10));

        JLabel ownerAge = new JLabel("owner's age:");
        ownerAge.setForeground(Color.RED);
        ownerAge.setFont(new Font("Arial", Font.BOLD, 15));
        ownerAge.setBounds(20, 460, 200, 30);
        layeredPane.add(ownerAge, Integer.valueOf(11));

        JTextField ownerAgeField = new JTextField();
        ownerAgeField.setBounds(150, 460, 200, 30);
        layeredPane.add(ownerAgeField, Integer.valueOf(12));
        ownerAgeField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerAgeField.setBackground(Color.WHITE);
        ownerAgeField.setSize(130, 25);
        
        String[] options = {"", "Male", "Female"};
        JComboBox<String> genderOption = new JComboBox<>(options);
        genderOption.setBounds(150, 550, 140, 30);
        layeredPane.add(genderOption, Integer.valueOf(13));

        JLabel gender = new JLabel("owner's gender");
        gender.setForeground(Color.RED);
        gender.setFont(new Font("Arial", Font.BOLD, 15));
        gender.setBounds(20, 550, 200, 30);
        layeredPane.add(gender, Integer.valueOf(14));


        String[] companyName = {"", "Al-taawnia", "Al-arabia", "Al-ettihad", "Salamah"};
        JComboBox<String> companyNameChoices = new JComboBox<>(companyName);
        companyNameChoices.setBounds(500, 100, 140, 30);
        layeredPane.add(companyNameChoices, Integer.valueOf(15));

        JLabel insuarnceCompany = new JLabel("Company name:");
        insuarnceCompany.setForeground(Color.RED);
        insuarnceCompany.setFont(new Font("Arial", Font.BOLD, 15));
        insuarnceCompany.setBounds(350, 100, 200, 30);
        layeredPane.add(insuarnceCompany, Integer.valueOf(16));

        JLabel ploicyNumber = new JLabel("Policy Number:");
        ploicyNumber.setForeground(Color.RED);
        ploicyNumber.setFont(new Font("Arial", Font.BOLD, 15));
        ploicyNumber.setBounds(350, 200, 200, 30);
        layeredPane.add(ploicyNumber, Integer.valueOf(17));

        JTextField policyNumberField = new JTextField();
        policyNumberField.setBounds(500, 200, 200, 30);
        layeredPane.add(policyNumberField, Integer.valueOf(18));
        policyNumberField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        policyNumberField.setBackground(Color.WHITE);
        policyNumberField.setSize(130, 25);

        JLabel expirationDate = new JLabel("Expiration Date:");
        expirationDate.setForeground(Color.RED);
        expirationDate.setFont(new Font("Arial", Font.BOLD, 15));
        expirationDate.setBounds(350, 300, 200, 30);
        layeredPane.add(expirationDate , Integer.valueOf(17));

        String[] days = {"", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
        JComboBox<String> daysOptions = new JComboBox<>(days);
        daysOptions.setBounds(500, 300, 50, 25);
        layeredPane.add(daysOptions, Integer.valueOf(18));

        String[] months = {"", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        JComboBox<String> monthsOptions = new JComboBox<>(months);
        monthsOptions.setBounds(570, 300, 50, 25);
        layeredPane.add(monthsOptions, Integer.valueOf(18));

        String[] years = {"", "2026", "2027", "2028", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035", "2036"};
        JComboBox<String> yearsOptions = new JComboBox<>(years);
        yearsOptions.setBounds(640, 300, 75, 25);
        layeredPane.add(yearsOptions, Integer.valueOf(18));

        JLabel day = new JLabel("Day");
        day.setFont(new Font("Arial", Font.BOLD, 12));
        day.setBounds(500, 275, 50, 25);
        layeredPane.add(day, Integer.valueOf(18));

        JLabel month = new JLabel("Month");
        month.setFont(new Font("Arial", Font.BOLD, 12));
        month.setBounds(570, 275, 50, 25);
        layeredPane.add(month, Integer.valueOf(18));

        JLabel year = new JLabel("Year");
        year.setFont(new Font("Arial", Font.BOLD, 12));
        year.setBounds(640, 275, 50, 25);
        layeredPane.add(year, Integer.valueOf(18));

        JSeparator verticalSeparator2 = new JSeparator(SwingConstants.VERTICAL);
        verticalSeparator2.setBounds(800, 0, 50, 800);
        layeredPane.add(verticalSeparator2, Integer.valueOf(19));

        JButton printInfoButton = new JButton("print info");
        Border  border = BorderFactory.createLineBorder(Color.RED, 2);
        printInfoButton.setBorder(border);

        printInfoButton.setBounds(500, 500, 150, 50);
        printInfoButton.setBackground(Color.BLACK);
        printInfoButton.setForeground(Color.RED);
        printInfoButton.setFont(new Font("Montserrat", Font.BOLD, 16));
        printInfoButton.setFocusPainted(false);
        printInfoButton.setOpaque(true);
        layeredPane.add(printInfoButton, Integer.valueOf(21));

        JLabel carBrand = new JLabel("Select a brand:");
        carBrand.setForeground(Color.RED);
        carBrand.setFont(new Font("Arial", Font.BOLD, 15));
        carBrand.setBounds(830, 100, 200, 30);
        layeredPane.add(carBrand, Integer.valueOf(22));

        String[] carBrands = {"", "TOYOTA", "Ford", "BMW", "Mercedes-Benz", "Audi", "Honda", "Hyundai", "Chevrolet", "Nissan", "Volkswagen", "Porsche", "Tesla", "Lexus", "Subaru", "Jeep", "Kia", "Dodge", "Mazda", "Ferrari", "Lamborghini", "Bentley", "Rolls-Royce", "Maserati", "Jaguar", "Land Rover"};

        HashMap<String, List<String>> carsByBrand= new HashMap<>();

        carsByBrand.put("TOYOTA", List.of("","Corolla", "Camry", "RAV4", "Highlander"));
        carsByBrand.put("Ford", List.of("","F-150", "Mustang", "Escape", "Explorer"));
        carsByBrand.put("BMW", List.of("","3 Series", "5 Series", "X5", "X7"));
        carsByBrand.put("Mercedes-Benz", List.of("","C-Class", "E-Class", "GLC", "GLE"));
        carsByBrand.put("Audi", List.of("","A4", "A6", "Q5", "Q7"));
        carsByBrand.put("Honda", List.of("","Civic", "Accord", "CR-V", "Pilot"));
        carsByBrand.put("Chevrolet", List.of("","Silverado", "Equinox", "Malibu", "Traverse"));
        carsByBrand.put("Tesla", List.of("","Model S", "Model 3", "Model X", "Model Y"));
        carsByBrand.put("Nissan", List.of("","Altima", "Maxima", "Rogue", "Pathfinder"));
        carsByBrand.put("Hyundai", List.of("","Elantra", "Sonata", "Tucson", "Santa Fe"));
        carsByBrand.put("Kia", List.of("","Forte", "Optima", "Sportage", "Sorento"));
        carsByBrand.put("Volkswagen", List.of("","Golf", "Passat", "Tiguan", "Jetta"));
        carsByBrand.put("Subaru", List.of("","Impreza", "Legacy", "Outback", "Forester"));
        carsByBrand.put("Mazda", List.of("","CX-5", "Mazda3", "Mazda6", "CX-9"));
        carsByBrand.put("Jaguar", List.of("","XE", "XF", "F-PACE", "E-PACE"));
        carsByBrand.put("Porsche", List.of("","911", "Cayenne", "Macan", "Panamera"));
        carsByBrand.put("Lexus", List.of("","IS", "ES", "RX", "NX"));
        carsByBrand.put("Land Rover", List.of("","Range Rover", "Discovery", "Defender", "Evoque"));
        carsByBrand.put("Fiat", List.of("","500", "Panda", "Tipo", "500X"));
        carsByBrand.put("Chrysler", List.of("","Pacifica", "Voyager", "300", "Dodge Charger"));
        carsByBrand.put("Buick", List.of("","Enclave", "Encore", "Regal", "LaCrosse"));
        carsByBrand.put("Lincoln", List.of("","Navigator", "Aviator", "Corsair", "Continental"));
        carsByBrand.put("Cadillac", List.of("","Escalade", "XT5", "CT6", "CTS"));
        carsByBrand.put("Volvo", List.of("","XC90", "S60", "V90", "XC60"));
        
        JComboBox<String> brandsOptions = new JComboBox<>(carBrands);
        brandsOptions.setBounds(970, 100, 150, 25);
        layeredPane.add(brandsOptions, Integer.valueOf(22));

        JLabel carName = new JLabel("Select a car:");
        carName.setFont(new Font("Arial", Font.BOLD, 15));
        carName.setBounds(830, 200, 200, 30);
        carName.setForeground(Color.RED);
        layeredPane.add(carName, Integer.valueOf(23));


        JComboBox<String> carNames = new JComboBox<>();
        carNames.setBounds(970, 200, 150, 25);
        layeredPane.add(carNames, Integer.valueOf(24));

        brandsOptions.addActionListener(e->{

            String selectedBrand = (String) brandsOptions.getSelectedItem();
            carNames.removeAllItems();

            if (carsByBrand.containsKey(selectedBrand)) {

                for(String model : carsByBrand.get(selectedBrand)){

                    carNames.addItem(model);
                }
                
            }

        });

        String[] carTypes = {"", "Sedan", "Hatchback", "Coupe", "SUV", "Pickup", "Convertible"};

        JLabel carType = new JLabel("Select a type:");
        carType.setBounds(830, 300, 200, 30);
        carType.setForeground(Color.RED);
        carType.setFont(new Font("Arial", Font.BOLD, 15));
        layeredPane.add(carType, Integer.valueOf(25));

        JComboBox<String> carTypesOptions = new JComboBox<>(carTypes);
        carTypesOptions.setBounds(970, 300, 150, 25);
        layeredPane.add(carTypesOptions, Integer.valueOf(26));

        JLabel carColor = new JLabel("Select a color:");
        carColor.setBounds(830, 400, 200, 30);
        carColor.setForeground(Color.RED);
        carColor.setFont(new Font("Arial", Font.BOLD, 15));
        layeredPane.add(carColor, Integer.valueOf(28));

        String[] colors = {"", "Red", "Blue", "Green", "Yellow", "Black", "White", "Silver", "Gray", "Orange", "Pink", "Purple", "Brown", "Beige", "Turquoise", "Lime", "Violet", "Gold", "Cyan", "Magenta", "Indigo"}; 

        JComboBox<String> carColorsOptions = new JComboBox<>(colors); 
        carColorsOptions.setBounds(970, 400, 150, 25);
        layeredPane.add(carColorsOptions, Integer.valueOf(27));

        JLabel licensePlate = new JLabel("License plate:");
        licensePlate.setBounds(830, 500, 200, 30);
        licensePlate.setForeground(Color.RED);
        licensePlate.setFont(new Font("Arial", Font.BOLD, 15));
        layeredPane.add(licensePlate, Integer.valueOf(30));

        JTextField licensePlateFieled = new JTextField();
        licensePlateFieled.setBounds(970, 500, 200, 30);
        layeredPane.add(licensePlateFieled , Integer.valueOf(31));
        licensePlateFieled.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        licensePlateFieled.setBackground(Color.WHITE);
        licensePlateFieled .setSize(150, 25);

        
        List<JComponent> checkList = new ArrayList<>();
        
        checkList.add(ownerNameField);
        checkList.add(ownerPhoneField);
        checkList.add(ownerAddressField);
        checkList.add(countriesOptions);
        checkList.add(ownerAgeField);
        checkList.add(genderOption);
        checkList.add(companyNameChoices);
        checkList.add(policyNumberField);
        checkList.add(daysOptions);
        checkList.add(monthsOptions);
        checkList.add(yearsOptions);
        checkList.add(brandsOptions);
        checkList.add(carNames);
        checkList.add(carTypesOptions);
        checkList.add(carColorsOptions);
        checkList.add(licensePlateFieled);



        printInfoButton.addActionListener(e -> {

            boolean isValid= true;
            String errorMessage = "";

                for(JComponent component : checkList){

                    if (component instanceof JTextField) {
                        
                        JTextField textFieldChecking = (JTextField) component;

                        if (textFieldChecking.getText().trim().isEmpty()) {
                            
                            isValid = false;
                            errorMessage = "Please Complete all fields";
                            break;
                        }

                    }else if (component instanceof JComboBox) {
                        
                        JComboBox<?> comboBox = (JComboBox<?>) component;

                        if (comboBox.getSelectedIndex() == 0) {
                            
                            isValid = false;
                            errorMessage = "Please Complete all selection fields";
                            break;
                        }
                    }
                }

                if (!isValid) {
                    
                    JOptionPane.showMessageDialog(this, errorMessage, "Empty field", JOptionPane.ERROR_MESSAGE);

                }else{

                    Owner owner = new Owner(ownerNameField.getText(), ownerPhoneField.getText(), ownerAddress.getText());
                    Insuarnce insuarnce = new Insuarnce((String) companyNameChoices.getSelectedItem(), policyNumberField.getText(), (String) daysOptions.getSelectedItem() + "/" +  (String) monthsOptions.getSelectedItem() + "/" + (String) yearsOptions.getSelectedItem());
                    Car car = new Car((String)brandsOptions.getSelectedItem(), (String) carNames.getSelectedItem(), (String)carTypesOptions.getSelectedItem(), (String) carColorsOptions.getSelectedItem(), owner, insuarnce, licensePlateFieled.getText(), ABORT);

                    ArrayList<Owner> storedOwnerInformations = new ArrayList<>();
                    ArrayList<Insuarnce> storedInsuarnceInformation = new ArrayList<>();
                    ArrayList<Car> storedCraInformation = new ArrayList<>();

                    frame2.dispose();
            
                    JFrame frame3 = new JFrame("Vehicle System");
                    frame3.setLayout(null);
                    frame3.setSize(1500, 1000);
                    frame3.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
                    ImageIcon printlogo = new ImageIcon("Image5.PNG");
                    frame3.setIconImage(printlogo.getImage());
            
                    JLayeredPane printlayeredPane = new JLayeredPane();
                    printlayeredPane.setBounds(0, 0, 1500, 1000);
                    frame3.add(printlayeredPane);
            
                    JLabel printTextLabel = new JLabel("Customer Information");
                    printTextLabel.setFont(new Font("Montserrat", Font.BOLD, 35));
                    printTextLabel.setForeground(Color.lightGray);
                    printTextLabel.setBounds(430, -10, 1000, 100);
                    printlayeredPane.add(printTextLabel, Integer.valueOf(1));

                    String[] columns = {"Data field", "Information"};
                    String[][] information = 
                    {
                    {"Name", owner.getName()}
                    ,{"Age", ownerAgeField.getText()}
                    ,{"Country", (String) countriesOptions.getSelectedItem()}
                    ,{"Address", ownerAddressField.getText()}
                    ,{"Gender", (String) genderOption.getSelectedItem()}
                    ,{"Phone's number", ownerPhoneField.getText()}
                    ,{"Company name", insuarnce.getCompanyName()}
                    ,{"Ploicy's number", insuarnce.getPolicyNumber()}
                    ,{"Expiration date", insuarnce.getExpirationDate()}
                    ,{"Car's brand", car.getType()}
                    ,{"Car's name", car.getName()}
                    ,{"Car's type", car.getModel()}
                    ,{"Car's color", car.getColor()}
                    ,{"Car's license plate", car.getLicensePlate()}};

                    DefaultTableModel tableModel = new DefaultTableModel(information, columns){

                        @Override
                        public boolean isCellEditable(int row, int column) {
                            return false;  
                        }
                    };


                    JTable table = new JTable(tableModel);
                    table.setRowHeight(30); 
                    table.setFont(new Font("Arial", Font.PLAIN, 14)); 
                    table.setGridColor(Color.BLACK); 
                    table.setSelectionBackground(Color.GRAY); 
                    table.setSelectionForeground(Color.WHITE); 
                    table.setBackground(Color.WHITE); 

                    JScrollPane scrollPane = new JScrollPane(table);
                    scrollPane.setBounds(250, 120, 700, 500); 
                    printlayeredPane.add(scrollPane, JLayeredPane.DEFAULT_LAYER);
            
                    frame3.setVisible(true);
                    


                }
        });

        frame2.setVisible(true);
    }

    public void nextPageForTruck(){

        JFrame frame2 = new JFrame("Vehicle System");
        frame2.setLayout(null);
        frame2.setSize(1500, 1000);
        frame2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame2.setLayout(null);
        
        ImageIcon logo = new ImageIcon("Image5.PNG");
        frame2.setIconImage(logo.getImage());

        JLabel backGroundlabel = new JLabel();
        ImageIcon image = new ImageIcon("19366.jpg");
        backGroundlabel.setOpaque(true);
        backGroundlabel.setBounds(0, 0, 1500, 1000);
        backGroundlabel.setIcon(image);

        JLayeredPane layeredPane = new JLayeredPane();
        layeredPane.setBounds(0,0,1500, 1000);
        layeredPane.add(backGroundlabel, Integer.valueOf(0));
        frame2.add(layeredPane);

        JLabel textlabel = new JLabel();

        textlabel.setText("Truck information");
        textlabel.setHorizontalAlignment(JLabel.CENTER);
        textlabel.setFont(new Font("Montserrat", Font.BOLD, 35));
        textlabel.setForeground(Color.lightGray);
        textlabel.setBounds(120, -30, 1000, 100);
        layeredPane.add(textlabel, Integer.valueOf(1));

        JLabel ownerName = new JLabel("owner's name:");
        ownerName.setForeground(Color.RED);
        ownerName.setFont(new Font("Arial", Font.BOLD, 15));
        ownerName.setBounds(20, 100, 200, 30);
        layeredPane.add(ownerName, Integer.valueOf(2));

        JTextField ownerNameField = new JTextField();
        ownerNameField.setBounds(150, 100, 200, 30);
        layeredPane.add(ownerNameField, Integer.valueOf(3));
        ownerNameField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerNameField.setBackground(Color.WHITE);
        ownerNameField.setSize(130, 25);
        JSeparator verticalSeparator = new JSeparator(SwingConstants.VERTICAL);
        verticalSeparator.setBounds(300, 0, 50, 800);  
        layeredPane.add(verticalSeparator, Integer.valueOf(4));


        JLabel ownerPhone = new JLabel("owner's phone:");
        ownerPhone.setForeground(Color.RED);
        ownerPhone.setFont(new Font("Arial", Font.BOLD, 15));
        ownerPhone.setBounds(20, 190, 200, 30);
        layeredPane.add(ownerPhone, Integer.valueOf(5));

        JTextField ownerPhoneField = new JTextField("966");
        ownerPhoneField.setBounds(150, 190, 200, 30);
        layeredPane.add(ownerPhoneField, Integer.valueOf(6));
        ownerPhoneField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerPhoneField.setBackground(Color.WHITE);
        ownerPhoneField.setSize(130, 25);
        
        JLabel ownerAddress = new JLabel("owner's Addres:");
        ownerAddress.setForeground(Color.RED);
        ownerAddress.setFont(new Font("Arial", Font.BOLD, 15));
        ownerAddress.setBounds(20, 280, 200, 30);
        layeredPane.add(ownerAddress, Integer.valueOf(7));

        JTextField ownerAddressField = new JTextField();
        ownerAddressField.setBounds(150, 280, 200, 30);
        layeredPane.add(ownerAddressField, Integer.valueOf(8));
        ownerAddressField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerAddressField.setBackground(Color.WHITE);
        ownerAddressField.setSize(130, 25);

        JLabel ownerCountry = new JLabel("owner's country:");
        ownerCountry.setForeground(Color.RED);
        ownerCountry.setFont(new Font("Arial", Font.BOLD, 15));
        ownerCountry.setBounds(20, 370, 200, 30);
        layeredPane.add(ownerCountry, Integer.valueOf(9));


        String[] countries = {"","Afghanistan", "Albania", "Algeria", "Argentina", "Australia", "Austria", "Bahrain", "Bangladesh", "Belgium", "Bolivia", "Brazil", "Bulgaria", "Canada", "Chile", "China", "Colombia", "Comoros", "Cuba", "Czech Republic", "Denmark", "Djibouti", "Dominican Republic", "Ecuador", "Egypt", "Ethiopia", "Finland", "France", "Germany", "Ghana", "Greece", "Guatemala", "Haiti", "Honduras", "Hungary", "India", "Indonesia", "Iran", "Iraq", "Ireland", "Italy", "Jamaica", "Japan", "Jordan", "Kenya", "Kuwait", "Lebanon", "Libya", "Malaysia", "Mauritania", "Mexico", "Morocco", "Nepal", "Netherlands", "New Zealand", "Nigeria", "Norway", "Oman", "Pakistan", "Palestine", "Peru", "Philippines", "Poland", "Portugal", "Qatar", "Romania", "Russia", "Saudi Arabia", "Somalia", "South Africa", "South Korea", "Spain", "Sri Lanka", "Sudan", "Sweden", "Switzerland", "Syria", "Thailand", "Tunisia", "Turkey", "Uganda", "Ukraine", "United Arab Emirates", "United Kingdom", "United States", "Venezuela", "Vietnam", "Yemen", "Zambia", "Zimbabwe"};
        JComboBox<String> countriesOptions = new JComboBox<>(countries); 
        countriesOptions.setBounds(150, 370, 140, 30);
        layeredPane.add(countriesOptions, Integer.valueOf(10));

        JLabel ownerAge = new JLabel("owner's age:");
        ownerAge.setForeground(Color.RED);
        ownerAge.setFont(new Font("Arial", Font.BOLD, 15));
        ownerAge.setBounds(20, 460, 200, 30);
        layeredPane.add(ownerAge, Integer.valueOf(11));

        JTextField ownerAgeField = new JTextField();
        ownerAgeField.setBounds(150, 460, 200, 30);
        layeredPane.add(ownerAgeField, Integer.valueOf(12));
        ownerAgeField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        ownerAgeField.setBackground(Color.WHITE);
        ownerAgeField.setSize(130, 25);
        
        String[] options = {"", "Male", "Female"};
        JComboBox<String> genderOption = new JComboBox<>(options);
        genderOption.setBounds(150, 550, 140, 30);
        layeredPane.add(genderOption, Integer.valueOf(13));

        JLabel gender = new JLabel("owner's gender");
        gender.setForeground(Color.RED);
        gender.setFont(new Font("Arial", Font.BOLD, 15));
        gender.setBounds(20, 550, 200, 30);
        layeredPane.add(gender, Integer.valueOf(14));


        String[] companyName = {"", "Al-taawnia", "Al-arabia", "Al-ettihad", "Salamah"};
        JComboBox<String> companyNameChoices = new JComboBox<>(companyName);
        companyNameChoices.setBounds(500, 100, 140, 30);
        layeredPane.add(companyNameChoices, Integer.valueOf(15));

        JLabel insuarnceCompany = new JLabel("Company name:");
        insuarnceCompany.setForeground(Color.RED);
        insuarnceCompany.setFont(new Font("Arial", Font.BOLD, 15));
        insuarnceCompany.setBounds(350, 100, 200, 30);
        layeredPane.add(insuarnceCompany, Integer.valueOf(16));

        JLabel ploicyNumber = new JLabel("Policy Number:");
        ploicyNumber.setForeground(Color.RED);
        ploicyNumber.setFont(new Font("Arial", Font.BOLD, 15));
        ploicyNumber.setBounds(350, 200, 200, 30);
        layeredPane.add(ploicyNumber, Integer.valueOf(17));

        JTextField policyNumberField = new JTextField();
        policyNumberField.setBounds(500, 200, 200, 30);
        layeredPane.add(policyNumberField, Integer.valueOf(18));
        policyNumberField.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        policyNumberField.setBackground(Color.WHITE);
        policyNumberField.setSize(130, 25);

        JLabel expirationDate = new JLabel("Expiration Date:");
        expirationDate.setForeground(Color.RED);
        expirationDate.setFont(new Font("Arial", Font.BOLD, 15));
        expirationDate.setBounds(350, 300, 200, 30);
        layeredPane.add(expirationDate , Integer.valueOf(17));

        String[] days = {"", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"};
        JComboBox<String> daysOptions = new JComboBox<>(days);
        daysOptions.setBounds(500, 300, 50, 25);
        layeredPane.add(daysOptions, Integer.valueOf(18));

        String[] months = {"", "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};
        JComboBox<String> monthsOptions = new JComboBox<>(months);
        monthsOptions.setBounds(570, 300, 50, 25);
        layeredPane.add(monthsOptions, Integer.valueOf(18));

        String[] years = {"", "2026", "2027", "2028", "2028", "2029", "2030", "2031", "2032", "2033", "2034", "2035", "2036"};
        JComboBox<String> yearsOptions = new JComboBox<>(years);
        yearsOptions.setBounds(640, 300, 75, 25);
        layeredPane.add(yearsOptions, Integer.valueOf(18));

        JLabel day = new JLabel("Day");
        day.setFont(new Font("Arial", Font.BOLD, 12));
        day.setBounds(500, 275, 50, 25);
        layeredPane.add(day, Integer.valueOf(18));

        JLabel month = new JLabel("Month");
        month.setFont(new Font("Arial", Font.BOLD, 12));
        month.setBounds(570, 275, 50, 25);
        layeredPane.add(month, Integer.valueOf(18));

        JLabel year = new JLabel("Year");
        year.setFont(new Font("Arial", Font.BOLD, 12));
        year.setBounds(640, 275, 50, 25);
        layeredPane.add(year, Integer.valueOf(18));

        JSeparator verticalSeparator2 = new JSeparator(SwingConstants.VERTICAL);
        verticalSeparator2.setBounds(800, 0, 50, 800);
        layeredPane.add(verticalSeparator2, Integer.valueOf(19));

        JButton printInfoButton = new JButton("print info");
        Border  border = BorderFactory.createLineBorder(Color.RED, 2);
        printInfoButton.setBorder(border);

        printInfoButton.setBounds(500, 500, 150, 50);
        printInfoButton.setBackground(Color.BLACK);
        printInfoButton.setForeground(Color.RED);
        printInfoButton.setFont(new Font("Montserrat", Font.BOLD, 16));
        printInfoButton.setFocusPainted(false);
        printInfoButton.setOpaque(true);
        layeredPane.add(printInfoButton, Integer.valueOf(21));

        JLabel truckBrand = new JLabel("Select a brand:");
        truckBrand.setForeground(Color.RED);
        truckBrand.setFont(new Font("Arial", Font.BOLD, 15));
        truckBrand.setBounds(830, 100, 200, 30);
        layeredPane.add(truckBrand, Integer.valueOf(22));

        String[] truckBrands = {"", "Ford", "Chevrolet", "Ram Trucks", "GMC", "Freightliner", "Kenworth", "Peterbilt", "International", "Mack", "Mercedes-Benz Trucks", "Volvo Trucks", "Scania", "MAN Trucks", "DAF Trucks", "Iveco", "Renault Trucks", "Isuzu", "Hino", "Fuso", "Tata Motors"};
        Map<String, List<String>> trucksByBrand = new HashMap<>();

        trucksByBrand.put("Ford", List.of("", "F-150", "Super Duty", "Ranger", "Transit"));
        trucksByBrand.put("Chevrolet", List.of("", "Silverado", "Colorado", "Avalanche", "Tahoe"));
        trucksByBrand.put("Ram", List.of("", "1500", "2500", "3500", "ProMaster"));
        trucksByBrand.put("GMC", List.of("", "Sierra", "Canyon", "Yukon", "Hummer EV"));
        trucksByBrand.put("Freightliner", List.of("", "Cascadia", "M2", "Coronado", "Argosy"));
        trucksByBrand.put("Kenworth", List.of("", "T680", "T880", "W900", "K270"));
        trucksByBrand.put("Peterbilt", List.of("", "579", "389", "567", "520"));
        trucksByBrand.put("International", List.of("", "LT", "RH", "MV", "HX"));
        trucksByBrand.put("Mack", List.of("", "Anthem", "Granite", "Pinnacle", "LR"));
        trucksByBrand.put("Mercedes-Benz", List.of("", "Actros", "Arocs", "Sprinter", "Econic"));
        trucksByBrand.put("Volvo", List.of("", "FH", "FMX", "VNL", "FE"));
        trucksByBrand.put("Scania", List.of("", "R-Series", "G-Series", "S-Series", "P-Series"));
        trucksByBrand.put("MAN", List.of("", "TGX", "TGS", "TGM", "TGL"));
        trucksByBrand.put("DAF", List.of("", "XF", "CF", "LF", "XG"));
        trucksByBrand.put("Iveco", List.of("", "Stralis", "Trakker", "Eurocargo", "Daily"));
        trucksByBrand.put("Renault", List.of("", "T-Series", "K-Series", "C-Series", "D-Series"));
        trucksByBrand.put("Isuzu", List.of("", "N-Series", "F-Series", "Giga", "D-Max"));
        trucksByBrand.put("Hino", List.of("", "500 Series", "300 Series", "700 Series", "Dutro"));
        trucksByBrand.put("Fuso", List.of("", "Canter", "Fighter", "Super Great", "Rosa"));
        trucksByBrand.put("Tata", List.of("", "Prima", "Signa", "Ultra", "Intra"));
        trucksByBrand.put("Ashok Leyland", List.of("", "Boss", "Captain", "Partner", "Dost"));

        
        JComboBox<String> brandsOptions = new JComboBox<>(truckBrands);
        brandsOptions.setBounds(970, 100, 150, 25);
        layeredPane.add(brandsOptions, Integer.valueOf(22));

        JLabel truckName = new JLabel("Select a truck:");
        truckName.setFont(new Font("Arial", Font.BOLD, 15));
        truckName.setBounds(830, 200, 200, 30);
        truckName.setForeground(Color.RED);
        layeredPane.add(truckName, Integer.valueOf(23));


        JComboBox<String> truckNames = new JComboBox<>();
        truckNames.setBounds(970, 200, 150, 25);
        layeredPane.add(truckNames, Integer.valueOf(24));

        brandsOptions.addActionListener(e->{

            String selectedBrand = (String) brandsOptions.getSelectedItem();
            truckNames.removeAllItems();

            if (trucksByBrand.containsKey(selectedBrand)) {

                for(String model : trucksByBrand.get(selectedBrand)){

                    truckNames.addItem(model);
                }
                
            }

        });

        String[] truckTypes = {"", "Light Duty Trucks", "Medium Duty Trucks", "Heavy Duty Trucks", "Semi-trucks", "Chassis Trucks", "Tanker Trucks", "Tow Trucks", "Garbage Trucks", "Custom Trucks", "Heavy Haul Trucks", "Flatbed Trucks", "Dump Trucks"};

        JLabel truckType = new JLabel("Select a type:");
        truckType.setBounds(830, 300, 200, 30);
        truckType.setForeground(Color.RED);
        truckType.setFont(new Font("Arial", Font.BOLD, 15));
        layeredPane.add(truckType, Integer.valueOf(25));

        JComboBox<String> truckTypesOptions = new JComboBox<>(truckTypes);
        truckTypesOptions.setBounds(970, 300, 150, 25);
        layeredPane.add(truckTypesOptions, Integer.valueOf(26));

        JLabel truckColor = new JLabel("Select a color:");
        truckColor.setBounds(830, 400, 200, 30);
        truckColor.setForeground(Color.RED);
        truckColor.setFont(new Font("Arial", Font.BOLD, 15));
        layeredPane.add(truckColor, Integer.valueOf(28));

        String[] colors = {"", "Red", "Blue", "Green", "Yellow", "Black", "White", "Silver", "Gray", "Orange", "Pink", "Purple", "Brown", "Beige", "Turquoise", "Lime", "Violet", "Gold", "Cyan", "Magenta", "Indigo"}; 

        JComboBox<String> truckColorsOptions = new JComboBox<>(colors); 
        truckColorsOptions.setBounds(970, 400, 150, 25);
        layeredPane.add(truckColorsOptions, Integer.valueOf(27));

        JLabel licensePlate = new JLabel("License plate:");
        licensePlate.setBounds(830, 500, 200, 30);
        licensePlate.setForeground(Color.RED);
        licensePlate.setFont(new Font("Arial", Font.BOLD, 15));
        layeredPane.add(licensePlate, Integer.valueOf(30));

        JTextField licensePlateFieled = new JTextField();
        licensePlateFieled.setBounds(970, 500, 200, 30);
        layeredPane.add(licensePlateFieled , Integer.valueOf(31));
        licensePlateFieled.setBorder(BorderFactory.createLineBorder(Color.BLUE, 2)); 
        licensePlateFieled.setBackground(Color.WHITE);
        licensePlateFieled .setSize(150, 25);

        List<JComponent> checkList = new ArrayList<>();

        checkList.add(ownerNameField);
        checkList.add(ownerPhoneField);
        checkList.add(ownerAddressField);
        checkList.add(countriesOptions);
        checkList.add(ownerAgeField);
        checkList.add(genderOption);
        checkList.add(companyNameChoices);
        checkList.add(policyNumberField);
        checkList.add(daysOptions);
        checkList.add(monthsOptions);
        checkList.add(yearsOptions);
        checkList.add(brandsOptions);
        checkList.add(truckNames);
        checkList.add(truckTypesOptions);
        checkList.add(truckColorsOptions);
        checkList.add(licensePlate);

        
        printInfoButton.addActionListener(e -> {

            boolean isValid= true;
            String showMessage = "";
    
            for(JComponent component: checkList){
    
                if (component instanceof JTextField) {
    
                    JTextField textField = (JTextField) component;
    
                    if (textField.getText().trim().isEmpty()) {
                            
                        isValid = false;
                        showMessage = "Complete all fields!";
                        break;
                            
                    }   
    
                    }else if (component instanceof JComboBox) {
                            
                        JComboBox<?> comboBox = (JComboBox<?>) component;
    
                        if (comboBox.getSelectedIndex() == 0) {
    
                            isValid = false;
                            showMessage = "Complete all selection fields";
                            break;
                        }
    
                    }
            }
    
            if (!isValid) {
                
                JOptionPane.showMessageDialog(this, showMessage, "Invalid field", JOptionPane.ERROR_MESSAGE);
                
            }else{

                Owner owner = new Owner(ownerNameField.getText(), ownerPhoneField.getText(), ownerAddress.getText());
                Insuarnce insuarnce = new Insuarnce((String) companyNameChoices.getSelectedItem(), policyNumberField.getText(), (String) daysOptions.getSelectedItem() + "/" +  (String) monthsOptions.getSelectedItem() + "/" + (String) yearsOptions.getSelectedItem());
                Truck truck = new Truck((String)brandsOptions.getSelectedItem(), (String) truckNames.getSelectedItem(), (String)truckTypesOptions.getSelectedItem(), (String) truckColorsOptions.getSelectedItem(), owner, insuarnce, licensePlateFieled.getText(), ABORT);

                ArrayList<Owner> storedOwnerInformations = new ArrayList<>();
                ArrayList<Insuarnce> storedInsuarnceInformation = new ArrayList<>();
                ArrayList<Car> storedTruckInformation = new ArrayList<>();

                frame2.dispose();
            
                JFrame frame3 = new JFrame("Vehicle System");
                frame3.setLayout(null);
                frame3.setSize(1500, 1000);
                frame3.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            
                ImageIcon printlogo = new ImageIcon("Image5.PNG");
                frame3.setIconImage(printlogo.getImage());
            
                JLayeredPane printlayeredPane = new JLayeredPane();
                printlayeredPane.setBounds(0, 0, 1500, 1000);
                frame3.add(printlayeredPane);
            
                JLabel printTextLabel = new JLabel("Customer Information");
                printTextLabel.setFont(new Font("Montserrat", Font.BOLD, 35));
                printTextLabel.setForeground(Color.lightGray);
                printTextLabel.setBounds(430, -10, 1000, 100);
                printlayeredPane.add(printTextLabel, Integer.valueOf(1));

                String[] columns = {"Data field", "Information"};
                String[][] information = 
                {
                {"Name", owner.getName()}
                ,{"Age", ownerAgeField.getText()}
                ,{"Country", (String) countriesOptions.getSelectedItem()}
                ,{"Address", ownerAddressField.getText()}
                ,{"Gender", (String) genderOption.getSelectedItem()}
                ,{"Phone's number", ownerPhoneField.getText()}
                ,{"Company name", insuarnce.getCompanyName()}
                ,{"Ploicy's number", insuarnce.getPolicyNumber()}
                ,{"Expiration date", insuarnce.getExpirationDate()}
                ,{"Truck's brand", truck.getType()}
                ,{"Truck's name", truck.getName()}
                ,{"Truck's type", truck.getType()}
                ,{"Truck's color", truck.getColor()}
                ,{"Truck's license plate", truck.getLicensePlate()}};

                DefaultTableModel tableModel = new DefaultTableModel(information, columns){

                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;  
                    }
                };


                JTable table = new JTable(tableModel);
                table.setRowHeight(30); 
                table.setFont(new Font("Arial", Font.PLAIN, 14)); 
                table.setGridColor(Color.BLACK); 
                table.setSelectionBackground(Color.GRAY); 
                table.setSelectionForeground(Color.WHITE); 
                table.setBackground(Color.WHITE); 

                JScrollPane scrollPane = new JScrollPane(table);
                scrollPane.setBounds(250, 120, 700, 500); 
                printlayeredPane.add(scrollPane, JLayeredPane.DEFAULT_LAYER);
        
                frame3.setVisible(true);
        
                }
        });
        
        frame2.setVisible(true);
    }

    private void showTerms(){

        JDialog termsDialog = new JDialog(this, "Terms and conditions", true);
        termsDialog.setSize(1200, 700);
        termsDialog.setLayout(new BorderLayout());
        

        JTextArea termsText = new JTextArea();

        Date todayDate = new Date(System.currentTimeMillis());
        
        termsText.append(" Terms and conditions:\n\n");
        termsText.append(" Last update: " + todayDate.toString() +"\n\n");
        termsText.append("1)Acceptance of Terms:\n\n" + 
        "By accessing or using the Vehicle Registration System (the \"System\"), you agree to comply with these Terms and Conditions, as well as any applicable local, state, and national laws. If you do not agree to these terms, you are prohibited from using the System.\n\n");
        termsText.append("2)User Obligations:\n\n" + "You agree to provide accurate, complete, and current information when registering or using the System. You are solely responsible for maintaining the confidentiality of your login credentials and for all activities conducted under your account.\n\n");
        termsText.append("3)Privacy and Data Protection:\n\n" + "We value your privacy and are committed to safeguarding your personal information. By using the System, you consent to the collection, use, and processing of your data in accordance with our Privacy Policy.\n\n");
        termsText.append("4)Permitted Use of the System:\n\n" + "You are authorized to use the System for lawful purposes only. You may not engage in activities that violate the laws, infringe upon intellectual property rights, or disrupt the functionality of the System in any way.\n\n");
        termsText.append("5)Account Suspension and Termination\n\n" + "We reserve the right to suspend or terminate your access to the System at our discretion, particularly if we detect suspicious activity or if you breach any of these Terms and Conditions.\n\n");
        termsText.append("6)Intellectual Property Rights\n\n" + "All content provided through the System, including, but not limited to, text, graphics, logos, images, and software, are owned by Vehicle company and protected by copyright laws. You may not use, reproduce, or distribute any of the System's content without express permission.\n\n");
        termsText.append("7)Limitation of Liability\n\n" + "Vehicle system shall not be liable for any direct, indirect, incidental, special, or consequential damages resulting from the use or inability to use the System. The System is provided \"as is\" and without warranties of any kind, either express or implied.\n\n");
        termsText.append("8)Modifications to Terms\n\n" + "We may update these Terms and Conditions from time to time. All changes will be posted on this page with a revised date. It is your responsibility to review these terms periodically. Continued use of the System after changes have been made constitutes your acceptance of the new terms.\n\n");
        termsText.append("9)Contact Information\n\n" + "If you have any questions or concerns regarding these Terms and Conditions, please contact us at:\n" + "VehicleSystem@gmail.com.\n\n");            
        termsText.setForeground(Color.RED);
        termsText.setBounds(100, 200, WIDTH, HEIGHT);
        termsText.setFont(new Font("Arial", Font.BOLD, 20));
        termsText.setLineWrap(true);
        termsText.setEditable(false);
        termsText.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(termsText);

        termsDialog.add(scrollPane, BorderLayout.CENTER);
        termsDialog.setVisible(true);

    }
}
