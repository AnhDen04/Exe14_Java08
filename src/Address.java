class Address {
    //1. Fields
    private String city;

    //2. Constructors
    public Address() {}
    public Address(String city) {
        this.city = city;
    }

    //3. Methods
    //3.1. Getter/Setter
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
}