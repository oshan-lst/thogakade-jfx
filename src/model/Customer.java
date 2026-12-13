package model;

public class Customer {
    private String txtName;
    private String txtCity;

    public Customer() {
    }

    public Customer(String txtName, String txtCity) {
        this.txtName = txtName;
        this.txtCity = txtCity;
    }

    public String getTxtName() {
        return txtName;
    }

    public void setTxtName(String txtName) {
        this.txtName = txtName;
    }

    public String getTxtCity() {
        return txtCity;
    }

    public void setTxtCity(String txtCity) {
        this.txtCity = txtCity;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "txtName='" + txtName + '\'' +
                ", txtCity='" + txtCity + '\'' +
                '}';
    }
}
