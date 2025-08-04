public class Insuarnce {
    
    private String companyName;
    private String policyNumber;
    private String expirationDate;

    public Insuarnce(String companyName, String policyNumber, String expirationDate) {
        
        this.companyName = companyName;
        this.policyNumber = policyNumber;
        this.expirationDate = expirationDate;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public void setPolicyNumber(String policyNumber) {
        this.policyNumber = policyNumber;
    }

    public void setExpirationDate(String expirationDate) {
        this.expirationDate = expirationDate;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getExpirationDate() {
        return expirationDate;
    }

    public String displayInsuarnce(){
        
        return "The information is\n" + 
                "#1 Company name : "+ getCompanyName() + 
                "\n#2 Policy number : "+ getPolicyNumber() +
                "\n#3 Expiration date "+ getExpirationDate() ;
    }
   
    
    
}
